package ma.fstg.security.config;

import jakarta.transaction.Transactional;
import ma.fstg.security.entities.Role;
import ma.fstg.security.entities.User;
import ma.fstg.security.repositories.RoleRepository;
import ma.fstg.security.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DatabaseInitializer {

    @Bean
    @Transactional
    public CommandLineRunner initializeDatabase(RoleRepository roleRepository,
                                                UserRepository userRepository,
                                                BCryptPasswordEncoder passwordEncoder) {
        return args -> {
            Role adminRole = roleRepository.save(new Role(null, "ROLE_ADMIN"));
            Role userRole = roleRepository.save(new Role(null, "ROLE_USER"));

            User regularUser = new User();
            regularUser.setUsername("user");
            regularUser.setPassword(passwordEncoder.encode("1111"));
            regularUser.setEnabled(true);
            regularUser.setRoles(Set.of(userRole));
            userRepository.save(regularUser);

            User adminUser = new User();
            adminUser.setUsername("admin");
            adminUser.setPassword(passwordEncoder.encode("1234"));
            adminUser.setEnabled(true);
            adminUser.setRoles(Set.of(adminRole));
            userRepository.save(adminUser);

            System.out.println("Données initialisées avec succès : user et admin sont créés !");
        };
    }
}