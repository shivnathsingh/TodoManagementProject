package com.example.NewToDoMangement.entity;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name="users")
public class User {
//    id,name,username,email,password;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long Id;
    @Column(nullable = false)
    String name;
    @Column(unique = true,nullable = false)
    String userName;
    @Column(unique = true,nullable = false)
    String email;
    String mobile;
    @Column(unique = true,nullable = false)
    String password;

    @ManyToMany(fetch=FetchType.EAGER,cascade = CascadeType.ALL)
    @JoinTable( name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id",referencedColumnName = "Id"),
            inverseJoinColumns = @JoinColumn(name = "role_id",referencedColumnName = "Id")
    )
    private Set<Role> userRoleMapping;


    public User(Long id, String name, String userName, String email, String mobile, String password, Set<Role> userRoleMapping) {
        Id = id;
        this.name = name;
        this.userName = userName;
        this.email = email;
        this.mobile = mobile;
        this.password = password;
        this.userRoleMapping = userRoleMapping;
    }

    public User() {

    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<Role> getUserRoleMapping() {
        return userRoleMapping;
    }

    public void setUserRoleMapping(Set<Role> userRoleMapping) {
        this.userRoleMapping = userRoleMapping;
    }
}
