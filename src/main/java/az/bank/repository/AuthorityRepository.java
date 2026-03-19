package az.bank.repository;

import az.bank.enumm.Role;
import az.bank.model.Authority;
import az.bank.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorityRepository extends JpaRepository<Authority, Long> {
    Authority findByRole(Role role);
}
