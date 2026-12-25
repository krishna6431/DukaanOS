package com.dukaanos.auth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RolePermissionsTest {

    @Test
    void ownerCanDoEverything() {
        assertEquals(Permission.values().length,
                RolePermissions.permissionsFor(StaffRole.OWNER).size());
    }

    @Test
    void staffCanBillButCannotManageShopOrStaff() {
        assertTrue(RolePermissions.can(StaffRole.STAFF, Permission.CREATE_BILL));
        assertFalse(RolePermissions.can(StaffRole.STAFF, Permission.MANAGE_SHOP));
        assertFalse(RolePermissions.can(StaffRole.STAFF, Permission.MANAGE_STAFF));
        assertFalse(RolePermissions.can(StaffRole.STAFF, Permission.VIEW_REPORTS));
    }

    @Test
    void managerRunsDayToDayButCannotManageStaff() {
        assertTrue(RolePermissions.can(StaffRole.MANAGER, Permission.MANAGE_PRODUCTS));
        assertTrue(RolePermissions.can(StaffRole.MANAGER, Permission.VIEW_REPORTS));
        assertFalse(RolePermissions.can(StaffRole.MANAGER, Permission.MANAGE_STAFF));
    }
}
