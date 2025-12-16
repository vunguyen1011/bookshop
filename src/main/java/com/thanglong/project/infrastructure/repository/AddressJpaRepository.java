package com.thanglong.project.infrastructure.repository;

import com.thanglong.project.infrastructure.Entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface AddressJpaRepository extends JpaRepository<Address, Long> {

    List<Address> findByUsername(String username);

    Optional<Address> findByUsernameAndIsDefaultTrue(String username);

    @Transactional
    @Modifying
    @Query("UPDATE Address a SET a.isDefault = false WHERE a.username = :username")
    void clearDefaultAddress(String username);
    boolean existsByUsernameAndIsDefaultTrue(String username);
}
