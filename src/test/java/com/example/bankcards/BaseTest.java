package com.example.bankcards;

import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;

import javax.sql.DataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("test")
@SpringBootTest
public class BaseTest {
    @Autowired
    private DataSource dataSource;

    @Test
    void should_insert_and_read_user () throws Exception {
        try (Connection conn = dataSource.getConnection()) {
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO users (username, password_hash, role) VALUES (?, ?, ?)")) {
                ps.setString(1, "john_doe");
                ps.setString(2, "hashed_password");
                ps.setString(3, "USER");
                ps.executeUpdate();
            }

            // читаем обратно
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT username, role FROM users WHERE username = ?")) {
                ps.setString(1, "john_doe");
                try (ResultSet rs = ps.executeQuery()) {
                    assertThat(rs.next()).isTrue();
                    assertThat(rs.getString("username")).isEqualTo("john_doe");
                    assertThat(rs.getString("role")).isEqualTo("USER");
                }
            }
        }
    }

}
