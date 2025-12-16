package com.thanglong.project.domain.repository;

import com.thanglong.project.domain.model.AddressModel;

import java.util.List;
import java.util.Optional;

public interface AddressRepository {
    AddressModel save(AddressModel address);
    List<AddressModel> findByUsername(String username);
    Optional<AddressModel> findById(Long id);
    void deleteById(Long id);
    boolean existsDefaultAddress(String username);
    AddressModel update(AddressModel address);
    Optional<AddressModel> findDefaultByUsername(String username);
    void clearDefaultAddress(String username);
}
