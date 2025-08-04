package kh.edu.istad.mobileapi.repository;

import kh.edu.istad.mobileapi.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    // Derived Query Method
    Boolean existsByEmail(String email);
    Boolean existsByPhoneNumber(String phoneNumber);
    Optional<Customer> findByPhoneNumber(String phoneNumber);
    Optional<Customer> findByPhoneNumberAndIsDeletedFalse(String phoneNumber);
    List<Customer> findAllByIsDeletedFalse();


    //JPQL
    @Modifying
    @Query(value = """
    UPDATE Customer c SET c.isDeleted = TRUE 
    WHERE c.phoneNumber = :phone
""")
    void disableByPhone(String phone);


    @Query(value = """
    SELECT EXISTS (SELECT c.id 
            FROM Customer c 
                    WHERE c.phoneNumber = ?1)
""")
    boolean isExistsByPhone(String phone);

}
