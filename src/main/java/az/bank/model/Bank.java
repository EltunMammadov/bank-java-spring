package az.bank.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "bank")
public class Bank {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(name = "bank_name", unique = true, nullable = false)
    String bankName;

    @OneToMany(mappedBy = "bank",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    List<Account> accounts = new ArrayList<>();

    @OneToMany(mappedBy = "bank",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    List<Customer> customers = new ArrayList<>();

    @OneToMany(mappedBy = "bank",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    List<Transaction> transactions = new ArrayList<>();
}
