package za.co.telkom.isp.provisioning.customer.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "security.gateway")
public class SecurityGatewayProperties {

    private boolean enabled = true;
    private String userIdHeader = "X-User-Id";
    private String rolesHeader = "X-User-Roles";
    private String rolesSeparator = ",";
    private boolean enforceServiceRoles = false;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getUserIdHeader() {
        return userIdHeader;
    }

    public void setUserIdHeader(String userIdHeader) {
        this.userIdHeader = userIdHeader;
    }

    public String getRolesHeader() {
        return rolesHeader;
    }

    public void setRolesHeader(String rolesHeader) {
        this.rolesHeader = rolesHeader;
    }

    public String getRolesSeparator() {
        return rolesSeparator;
    }

    public void setRolesSeparator(String rolesSeparator) {
        this.rolesSeparator = rolesSeparator;
    }

    public boolean isEnforceServiceRoles() {
        return enforceServiceRoles;
    }

    public void setEnforceServiceRoles(boolean enforceServiceRoles) {
        this.enforceServiceRoles = enforceServiceRoles;
    }
}
