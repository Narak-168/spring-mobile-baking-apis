package kh.edu.istad.mobileapi.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private Boolean isEnabled;


    @ManyToMany
    @JoinTable(name = "users_roles",
            joinColumns = @JoinColumn(referencedColumnName = "id",name = "user_id"),
            inverseJoinColumns = @JoinColumn(referencedColumnName = "id",name = "role_id"))
    private List<Role> roles;
}
