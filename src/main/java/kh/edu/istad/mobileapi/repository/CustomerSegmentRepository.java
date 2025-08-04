package kh.edu.istad.mobileapi.repository;

import kh.edu.istad.mobileapi.domain.CustomerSegment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerSegmentRepository extends JpaRepository<CustomerSegment, Integer> {
    Optional<CustomerSegment> findBySegment(String segment);
}
