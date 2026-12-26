package com.dukaanos.auth;

import java.security.SecureRandom;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

/**
 * Authentication: proving who you are. Day 5 handled authorisation
 * (what a logged-in role may do); this slice adds register + login.
 *
 * Storage is in-memory for now, same as shops — the JPA tables come
 * with the database slice. Login failures use one generic message so
 * an attacker cannot probe which emails are registered.
 */
@Service
public class AuthService {

    static final Duration SESSION_TTL = Duration.ofHours(12);

    public record UserAccount(UUID id, String email, PasswordHasher.Hash passwordHash,
                              String shopSlug, StaffRole role) {
    }

    public record Session(String token, Instant expiresAt, UserAccount user) {
    }

    public static class DuplicateEmailException extends RuntimeException {
        public DuplicateEmailException() {
            super("An account with this email already exists");
        }
    }

    public static class InvalidCredentialsException extends RuntimeException {
        public InvalidCredentialsException() {
            super("Invalid email or password");
        }
    }

    private final Map<String, UserAccount> usersByEmail = new ConcurrentHashMap<>();
    private final Map<String, Session> sessionsByToken = new ConcurrentHashMap<>();
    private final PasswordHasher passwordHasher;
    private final SecureRandom secureRandom = new SecureRandom();
    private final Clock clock;

    public AuthService(PasswordHasher passwordHasher) {
        this(passwordHasher, Clock.systemUTC());
    }

    AuthService(PasswordHasher passwordHasher, Clock clock) {
        this.passwordHasher = passwordHasher;
        this.clock = clock;
    }

    public UserAccount register(String email, String password, String shopSlug, StaffRole role) {
        String normalized = normalize(email);
        UserAccount account = new UserAccount(UUID.randomUUID(), normalized,
                passwordHasher.hash(password), shopSlug, role);
        if (usersByEmail.putIfAbsent(normalized, account) != null) {
            throw new DuplicateEmailException();
        }
        return account;
    }

    public Session login(String email, String password) {
        UserAccount account = usersByEmail.get(normalize(email));
        if (account == null || !passwordHasher.matches(password, account.passwordHash())) {
            throw new InvalidCredentialsException();
        }
        byte[] tokenBytes = new byte[32];
        secureRandom.nextBytes(tokenBytes);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(tokenBytes);
        Session session = new Session(token, clock.instant().plus(SESSION_TTL), account);
        sessionsByToken.put(token, session);
        return session;
    }

    public Optional<UserAccount> authenticate(String token) {
        if (token == null || token.isBlank()) {
            return Optional.empty();
        }
        Session session = sessionsByToken.get(token);
        if (session == null) {
            return Optional.empty();
        }
        if (clock.instant().isAfter(session.expiresAt())) {
            sessionsByToken.remove(token);
            return Optional.empty();
        }
        return Optional.of(session.user());
    }

    private String normalize(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
