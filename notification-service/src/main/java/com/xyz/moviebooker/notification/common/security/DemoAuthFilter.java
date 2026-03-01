package com.xyz.moviebooker.notification.common.security;

import jakarta.servlet.*; import jakarta.servlet.http.*; import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component; import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException; import java.util.List;
@Component
public class DemoAuthFilter extends OncePerRequestFilter {
  @Override protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
      throws ServletException, IOException {
    String auth = request.getHeader(HttpHeaders.AUTHORIZATION);
    if (auth != null && auth.startsWith("Bearer ")) {
      String token = auth.substring("Bearer ".length()).trim();
      if ("demo-partner-token".equals(token)) {
        SecurityContextHolder.getContext().setAuthentication(
          new UsernamePasswordAuthenticationToken("partner-admin", null, List.of(new SimpleGrantedAuthority("ROLE_PARTNER"))));
      } else if ("demo-user-token".equals(token)) {
        SecurityContextHolder.getContext().setAuthentication(
          new UsernamePasswordAuthenticationToken("user-123", null, List.of(new SimpleGrantedAuthority("ROLE_USER"))));
      } else if ("demo-internal-token".equals(token)) {
        SecurityContextHolder.getContext().setAuthentication(
          new UsernamePasswordAuthenticationToken("internal-service", null, List.of(new SimpleGrantedAuthority("ROLE_INTERNAL"))));
      }
    }
    chain.doFilter(request, response);
  }
}
