package com.dukaanos.auth;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

/**
 * The single place that maps a role to its permissions.
 *
 * Least privilege: staff can bill customers, managers run the day-to-day
 * catalogue and reports, and only the owner can change the shop itself
 * or who works in it. Login (authentication) comes next; this answers
 * the separate question of what a logged-in person may do (authorisation).
 */
public final class RolePermissions {

    private static final Map<StaffRole, Set<Permission>> BY_ROLE = new EnumMap<>(StaffRole.class);

    static {
        BY_ROLE.put(StaffRole.OWNER, EnumSet.allOf(Permission.class));
        BY_ROLE.put(StaffRole.MANAGER, EnumSet.of(
                Permission.MANAGE_PRODUCTS,
                Permission.CREATE_BILL,
                Permission.VIEW_REPORTS));
        BY_ROLE.put(StaffRole.STAFF, EnumSet.of(
                Permission.CREATE_BILL));
    }

    private RolePermissions() {
    }

    public static boolean can(StaffRole role, Permission permission) {
        return BY_ROLE.getOrDefault(role, Set.of()).contains(permission);
    }

    public static Set<Permission> permissionsFor(StaffRole role) {
        return Set.copyOf(BY_ROLE.getOrDefault(role, Set.of()));
    }
}
