package data.enums.salesforce;

public enum SharingRoles {
    ROLES("Roles"),
    ROLES_AND_SUB("Roles and Subordinates"),
    QUEUES("Queues");

    private final String roles;

    SharingRoles(String role) {
        this.roles = role;
    }

    public String getRole() {
        return roles;
    }

    public String getRoleWithoutS() {
        if (roles.contains(" ")) {
            return roles.substring(0, roles.indexOf(" ")).replace("s", "") + roles.substring(roles.indexOf(" "));
        } else {
            return roles.replace("s", "");
        }

    }
}
