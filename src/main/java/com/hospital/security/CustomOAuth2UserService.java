
package com.hospital.security;

import com.hospital.entity.Role;
import com.hospital.entity.RoleName;
import com.hospital.entity.User;
import com.hospital.repository.RoleRepository;
import com.hospital.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Map;
import java.util.UUID;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomOAuth2UserService(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest)
            throws OAuth2AuthenticationException {

        OAuth2User oauth2User = super.loadUser(userRequest);

        String email = oauth2User.getAttribute("email");
        String name = oauth2User.getAttribute("name");
        Boolean emailVerified = oauth2User.getAttribute("email_verified");

        if (email == null || !Boolean.TRUE.equals(emailVerified)) {
            throw new OAuth2AuthenticationException(
                    "Google account must have a verified email");
        }

        User user = userRepository.findByEmail(email)
                .orElseGet(() -> createPatient(email, name));

        return oauth2User;
    }

    private User createPatient(String email, String name) {

        Role patientRole = roleRepository.findByName(RoleName.PATIENT)
                .orElseThrow(() ->
                        new IllegalStateException("PATIENT role not found"));

        User user = new User();
        user.setEmail(email);
        user.setFullName(name != null ? name : email);
        user.setPassword(passwordEncoder.encode(UUID.randomUUID().toString()));
        user.setEnabled(true);

        user.setRoles(new HashSet<>());
        user.getRoles().add(patientRole);

        return userRepository.save(user);
    }
}
