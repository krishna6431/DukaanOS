package com.dukaanos.auth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AuthServiceTest {

    private final AuthService authService = new AuthService(new PasswordHasher());

    @Test
    void registerThenLoginReturnsWorkingSession() {
        authService.register("Owner@Shop.in", "correct horse", "sharma-kirana", StaffRole.OWNER);

        AuthService.Session session = authService.login("owner@shop.in", "correct horse");

        assertTrue(authService.authenticate(session.token()).isPresent());
        assertEquals(StaffRole.OWNER, session.user().role());
        // The stored value is a hash, never the plain password.
        assertNotEquals("correct horse", session.user().passwordHash().value());
    }

    @Test
    void wrongPasswordAndUnknownEmailFailTheSameWay() {
        authService.register("owner@shop.in", "correct horse", "sharma-kirana", StaffRole.OWNER);

        assertThrows(AuthService.InvalidCredentialsException.class,
                () -> authService.login("owner@shop.in", "wrong password"));
        assertThrows(AuthService.InvalidCredentialsException.class,
                () -> authService.login("nobody@shop.in", "correct horse"));
    }

    @Test
    void duplicateEmailIsRejectedCaseInsensitively() {
        authService.register("owner@shop.in", "correct horse", "sharma-kirana", StaffRole.OWNER);

        assertThrows(AuthService.DuplicateEmailException.class,
                () -> authService.register("OWNER@shop.in", "another password", "other-shop", StaffRole.STAFF));
    }

    @Test
    void unknownTokenDoesNotAuthenticate() {
        assertTrue(authService.authenticate("not-a-real-token").isEmpty());
        assertTrue(authService.authenticate(null).isEmpty());
    }
}
