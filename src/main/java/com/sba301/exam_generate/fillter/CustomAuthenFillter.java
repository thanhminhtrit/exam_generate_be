package com.sba301.exam_generate.fillter;

import com.sba301.exam_generate.entity.AppUser;
import com.sba301.exam_generate.reporitory.AppUserRepository;
import com.sba301.exam_generate.utils.JwtHelper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class CustomAuthenFillter extends OncePerRequestFilter {
    @Autowired
    private JwtHelper jwtHelper;
    @Autowired
    private AppUserRepository appUserRepository;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        String token = authHeader.substring(7);

        try {
            String email = jwtHelper.extractUsername(token);
            if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                AppUser user = appUserRepository.findByEmail(email.trim().toLowerCase()).orElse(null);
                if (user == null || Boolean.FALSE.equals(user.getActive())) {
                    filterChain.doFilter(request, response);
                    return;
                }

                if (!jwtHelper.isTokenValid(token, email)) {
                    filterChain.doFilter(request, response);
                    return;
                }

                String roleFromClaim = null;
                try {
                    Object r = jwtHelper.extractAllClaims(token).get("role");
                    if (r != null) roleFromClaim = String.valueOf(r);
                } catch (Exception ignore) {}

                String role = (roleFromClaim != null ? roleFromClaim : user.getRole());
                if (role == null) {
                    filterChain.doFilter(request, response);
                    return;
                }

                String springRole = role.startsWith("ROLE_") ? role : ("ROLE_" + role.toUpperCase());
                var authorities = List.of(new SimpleGrantedAuthority(springRole));

                var authToken = new UsernamePasswordAuthenticationToken(email, null, authorities);
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        } catch (Exception ex) {
        }

        filterChain.doFilter(request, response);
    }
}
