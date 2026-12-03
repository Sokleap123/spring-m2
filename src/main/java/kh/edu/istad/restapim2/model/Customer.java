package kh.edu.istad.restapim2.model;

import com.google.errorprone.annotations.InlineMeValidationDisabled;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "customers_m2")
public class Customer {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true, length = 64)
    private String email;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false,unique = true, length = 12)
    private String phoneNumber;

    @Column(nullable = false)
    private Boolean isDeleted;

    @OneToOne
    private User user;
}