package com.thanglong.project.infrastructure.Impl;

import com.thanglong.project.domain.model.AddressModel;
import com.thanglong.project.domain.repository.AddressRepository;
import com.thanglong.project.infrastructure.Entity.Address;
import com.thanglong.project.infrastructure.Mapper.AddressMapper;
import com.thanglong.project.infrastructure.repository.AddressJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AddressRepositoryImpl implements AddressRepository {

    private final AddressJpaRepository addressJpaRepository;
    private final AddressMapper addressMapper;

    @Override
    public List<AddressModel> findByUsername(String username) {
        return addressJpaRepository.findByUsername(username)
                .stream()
                .map(addressMapper::toModel)
                .toList();
    }

    @Override
    public Optional<AddressModel> findDefaultByUsername(String username) {
        return addressJpaRepository.findByUsernameAndIsDefaultTrue(username)
                .map(addressMapper::toModel);
    }

    @Override
    public AddressModel save(AddressModel model) {
        Address entity = addressMapper.toEntity(model);
        Address saved = addressJpaRepository.save(entity);
        return addressMapper.toModel(saved);
    }

    @Override
    public void deleteById(Long id) {
        addressJpaRepository.deleteById(id);
    }

    @Override
    public Optional<AddressModel> findById(Long id) {
        return addressJpaRepository.findById(id)
                .map(addressMapper::toModel);
    }

    @Override
    public void clearDefaultAddress(String username) {
        addressJpaRepository.clearDefaultAddress(username);
    }

    @Override
    public boolean existsDefaultAddress(String username) {
        return addressJpaRepository.existsByUsernameAndIsDefaultTrue(username);
    }

    @Override
    public AddressModel update(AddressModel model) {
        Address entity = addressMapper.toEntity(model);
        Address updated = addressJpaRepository.save(entity);
        return addressMapper.toModel(updated);
    }
}
