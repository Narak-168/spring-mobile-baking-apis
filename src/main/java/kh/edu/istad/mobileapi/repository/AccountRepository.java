package kh.edu.istad.mobileapi.repository;

import kh.edu.istad.mobileapi.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AccountRepository
        extends JpaRepository<Account, Integer> {
    boolean existsByActNo(String actNo);
}
