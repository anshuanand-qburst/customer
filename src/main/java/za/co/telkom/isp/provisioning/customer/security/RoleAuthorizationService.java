package za.co.telkom.isp.provisioning.customer.security;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RoleAuthorizationService {

    private static final String ROLE_PREFIX = "ROLE_";
    private final SecurityGatewayProperties securityGatewayProperties;

    public RoleAuthorizationService(SecurityGatewayProperties securityGatewayProperties) {
        this.securityGatewayProperties = securityGatewayProperties;
    }

    public void requireAnyRole(String... allowedRoles) {
        if (!securityGatewayProperties.isEnforceServiceRoles()) {
            return;
        }

        Set<String> requiredAuthorities = normalizeRoles(allowedRoles);
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (requiredAuthorities.isEmpty()) {
            return;
        }

        if (authentication == null) {
            throw new AccessDeniedException("No authentication context is available.");
        }

        Set<String> grantedAuthorities = authentication.getAuthorities().stream()
                .map(grantedAuthority -> grantedAuthority.getAuthority().toUpperCase(Locale.ROOT))
                .collect(Collectors.toSet());

        boolean hasRole = grantedAuthorities.stream().anyMatch(requiredAuthorities::contains);
        if (!hasRole) {
            throw new AccessDeniedException("Insufficient role privileges for this action.");
        }
    }

    private Set<String> normalizeRoles(String... roles) {
        if (roles == null || roles.length == 0) {
            return Set.of();
        }

        return Arrays.stream(roles)
                .filter(StringUtils::hasText)
                .map(String::trim)
                .map(role -> role.toUpperCase(Locale.ROOT))
                .map(role -> role.startsWith(ROLE_PREFIX) ? role : ROLE_PREFIX + role)
                .collect(Collectors.toSet());
    }
}
