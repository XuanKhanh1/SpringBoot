package com.ou.springcode.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "users", indexs = {
    @Index(name = "idx_users_username", columnList = "username", unique = true)
    @Index(name = "idx_users_username", columnList = "email", unique = true)
})
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    @Column(name = "full_name", length = 255)
    private String fullname;

    @Column(name = "create_at", nullable = false, updatable = false)
    private Instant createAt;

    @Column(name = "update_at")
    private Instant updateAt;

    public User() {
    }

    @PrePersist
    protected void onCreate() {
        createAt = Instant.now();
        updateAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updateAt = Instant.now();
    }

    // ===== Getter & Setter =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public Instant getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Instant createAt) {
        this.createAt = createAt;
    }

    public Instant getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(Instant updateAt) {
        this.updateAt = updateAt;
    }

    // ===== Builder Pattern =====

    public static final class UserBuilder {

        private Long id;
        private String username;
        private String email;
        private String passwordHash;
        private Role role;
        private String fullname;
        private Instant createAt;
        private Instant updateAt;

        public UserBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public UserBuilder username(String username) {
            this.username = username;
            return this;
        }

        public UserBuilder email(String email) {
            this.email = email;
            return this;
        }

        public UserBuilder passwordHash(String passwordHash) {
            this.passwordHash = passwordHash;
            return this;
        }

        public UserBuilder role(Role role) {
            this.role = role;
            return this;
        }

        public UserBuilder fullname(String fullname) {
            this.fullname = fullname;
            return this;
        }

        public UserBuilder createAt(Instant createAt) {
            this.createAt = createAt;
            return this;
        }

        public UserBuilder updateAt(Instant updateAt) {
            this.updateAt = updateAt;
            return this;
        }

        public User build() {
            User user = new User();

            user.setId(this.id);
            user.setUsername(this.username);
            user.setEmail(this.email);
            user.setPasswordHash(this.passwordHash);
            user.setRole(this.role);
            user.setFullname(this.fullname);
            user.setCreateAt(this.createAt);
            user.setUpdateAt(this.updateAt);

            return user;
        }
    }
}