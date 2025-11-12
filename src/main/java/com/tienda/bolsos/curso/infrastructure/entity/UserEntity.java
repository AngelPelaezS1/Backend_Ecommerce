package com.tienda.bolsos.curso.infrastructure.entity;

import com.tienda.bolsos.curso.domain.model.UserType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;


@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String userName;
    private String firstName;
    private String lastName;

    @Column(unique = true)
    private String email;

    private String address;
    private String cellPhone;
    private String password;

    @Enumerated(EnumType.STRING)
    private UserType userType;

    @CreationTimestamp
    private LocalDateTime dateCreated;

    @UpdateTimestamp
    private LocalDateTime dateUpdated;

}
    /*
    email unico
    CreationTime, guarda hora de creacion sin codigo
    UpdateTime, guarda hora de actualizacion sin codigo.
     */
