package MdAllama.Iqbal.config;

import MdAllama.Iqbal.entity.AdminUser;
import MdAllama.Iqbal.repository.AdminUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class AdminInitializer implements ApplicationRunner {

    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.username}")
    private String username;

    @Value("${app.admin.password}")
    private String password;

    @Override
    public void run(ApplicationArguments args) {
        if (adminUserRepository.count() > 0) return;
        if (username.isBlank() || password.isBlank()) {
            log.warn("Koi admin nahi hai. ADMIN_USERNAME aur ADMIN_PASSWORD set karein.");
            return;
        }
        AdminUser admin = new AdminUser();
        admin.setUsername(username);
        admin.setPasswordHash(passwordEncoder.encode(password));
        adminUserRepository.save(admin);
        log.info("Admin user : {}", username);
    }
}