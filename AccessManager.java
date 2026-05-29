package com.crm.access;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class AccessManager {
    // role -> allowed actions
    private static final Map<String, Set<String>> ROLE_PERMISSIONS = new HashMap<>();

    static {
        ROLE_PERMISSIONS.put("admin",    Set.of("CREATE", "READ", "UPDATE", "DELETE"));
        ROLE_PERMISSIONS.put("user",     Set.of("CREATE", "READ", "UPDATE"));
        ROLE_PERMISSIONS.put("readonly", Set.of("READ"));
    }

    public boolean canPerform(String role, String action) {
        Set<String> permissions = ROLE_PERMISSIONS.get(role);
        if (permissions == null) return false;
        return permissions.contains(action.toUpperCase());
    }

    public Set<String> getPermissions(String role) {
        return ROLE_PERMISSIONS.getOrDefault(role, Set.of());
    }

    public void checkAccess(String role, String action) throws SecurityException {
        if (!canPerform(role, action)) {
            throw new SecurityException("Role '" + role + "' is not authorized to perform: " + action);
        }
    }
}
