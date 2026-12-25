package com.dukaanos.auth;

/**
 * Who can do what inside one shop.
 *
 * Roles are per shop, not global: the same person can own one shop and
 * work as staff in another. Permissions are checked against the role,
 * never against a person's name, so access can change without code changes.
 */
public enum StaffRole {
    OWNER,
    MANAGER,
    STAFF
}
