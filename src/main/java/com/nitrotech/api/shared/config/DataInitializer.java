package com.nitrotech.api.shared.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final JdbcClient jdbcClient;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email:admin@nitrotech.com}")
    private String adminEmail;

    @Value("${app.admin.password:Admin@123456}")
    private String adminPassword;

    @Value("${app.admin.name:Admin}")
    private String adminName;

    public DataInitializer(JdbcClient jdbcClient, PasswordEncoder passwordEncoder) {
        this.jdbcClient = jdbcClient;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        boolean exists = Boolean.TRUE.equals(
                jdbcClient.sql("SELECT EXISTS(SELECT 1 FROM users WHERE email = :email)")
                        .param("email", adminEmail)
                        .query(Boolean.class)
                        .single()
        );

        if (exists) {
            log.info("Admin user already exists, skipping initialization");
            return;
        }

        String hashed = passwordEncoder.encode(adminPassword);

        Long userId = jdbcClient.sql("""
                INSERT INTO users (name, email, password, status, provider)
                VALUES (:name, :email, :password, 'active', 'local')
                RETURNING id
                """)
                .param("name", adminName)
                .param("email", adminEmail)
                .param("password", hashed)
                .query(Long.class)
                .single();

        jdbcClient.sql("""
                INSERT INTO user_roles (user_id, role_id)
                SELECT :userId, id FROM roles WHERE slug = 'admin'
                ON CONFLICT DO NOTHING
                """)
                .param("userId", userId)
                .update();

        log.info("Admin user created: {}", adminEmail);
    }
}
