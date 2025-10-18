package cz.ivosahlik.foodapp.config;

import cz.ivosahlik.foodapp.auth_users.entity.User;
import cz.ivosahlik.foodapp.auth_users.repository.UserRepository;
import cz.ivosahlik.foodapp.role.entity.Role;
import cz.ivosahlik.foodapp.role.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Create roles if they don't exist
        createRoleIfNotExists("ADMIN");
        createRoleIfNotExists("USER");

        // Create admin user if it doesn't exist
        if (!userRepository.existsByEmail("admin@example.com")) {
            Optional<Role> adminRole = roleRepository.findByName("admin");
            if (adminRole.isPresent()) {
                User adminUser = User.builder()
                        .phoneNumber("123456789")
                        .password(passwordEncoder.encode("admin123"))
                        .email("admin@example.com")
                        .roles(List.of(adminRole.get()))
                        .build();
                userRepository.save(adminUser);
            }
        }

        // Create a regular test user if it doesn't exist
        if (!userRepository.existsByEmail("user@example.com")) {
            Optional<Role> userRole = roleRepository.findByName("user");
            if (userRole.isPresent()) {
                User regularUser = User.builder()
                        .phoneNumber("123456789")
                        .password(passwordEncoder.encode("user123"))
                        .email("user@example.com")
                        .roles(List.of(userRole.get()))
                        .build();
                userRepository.save(regularUser);
            }
        }
    }

    private void createRoleIfNotExists(String roleName) {
        Optional<Role> existingRole = roleRepository.findByName(roleName);
        if (existingRole.isEmpty()) {
            Role newRole = Role.builder()
                    .name(roleName)
                    .build();
            roleRepository.save(newRole);
        }
    }
}
