package za.co.telkom.isp.provisioning.customer.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

@Component
public class GatewayHeaderAuthenticationFilter extends OncePerRequestFilter {

    private static final String ROLE_PREFIX = "ROLE_";
    private static final String DEFAULT_PRINCIPAL = "gateway-user";

    private final SecurityGatewayProperties securityGatewayProperties;

    public GatewayHeaderAuthenticationFilter(SecurityGatewayProperties securityGatewayProperties) {
        this.securityGatewayProperties = securityGatewayProperties;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return !securityGatewayProperties.isEnabled();
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        if (SecurityContextHolder.getContext().getAuthentication() == null) {
            String userId = request.getHeader(securityGatewayProperties.getUserIdHeader());
            String rolesHeader = request.getHeader(securityGatewayProperties.getRolesHeader());

            List<SimpleGrantedAuthority> authorities = parseAuthorities(rolesHeader);
            if (!authorities.isEmpty() || StringUtils.hasText(userId)) {
                String principal = StringUtils.hasText(userId) ? userId : DEFAULT_PRINCIPAL;
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(principal, null, authorities);
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }

        filterChain.doFilter(request, response);
    }

    private List<SimpleGrantedAuthority> parseAuthorities(String rolesHeader) {
        if (!StringUtils.hasText(rolesHeader)) {
            return List.of();
        }

        String separator = securityGatewayProperties.getRolesSeparator();
        String splitRegex = StringUtils.hasText(separator) ? Pattern.quote(separator) : ",";
        return Arrays.stream(rolesHeader.split(splitRegex))
                .map(String::trim)
                .filter(StringUtils::hasText)
                .map(role -> role.toUpperCase(Locale.ROOT))
                .map(role -> role.startsWith(ROLE_PREFIX) ? role : ROLE_PREFIX + role)
                .distinct()
                .map(SimpleGrantedAuthority::new)
                .toList();
    }
}
