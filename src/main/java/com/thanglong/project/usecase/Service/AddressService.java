package com.thanglong.project.usecase.Service;

import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.model.AddressModel;
import com.thanglong.project.domain.repository.AddressRepository;
import com.thanglong.project.domain.repository.UserRepository;
import com.thanglong.project.infrastructure.Mapper.AddressMapper;
import com.thanglong.project.usecase.DTO.Request.AddressDTO;
//import com.thanglong.project.usecase.DTO.Request.UpdateAddress;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;
    private final AddressMapper addressMapper;

    @Transactional
    public AddressModel createAddress(AddressDTO dto,String username) {
        userRepository.findByUsername(username)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));
        AddressModel model = addressMapper.toModel(dto,username);
        boolean hasDefault = addressRepository.findDefaultByUsername(username).isPresent();
        if (!hasDefault) {
            model.setDefault(true);
        }
        return addressRepository.save(model);
    }

//    @Transactional
//    public AddressModel updateAddress(Long id, UpdateAddress dto) {
//        AddressModel existing = addressRepository.findById(id)
//                .orElseThrow(() -> new WebErrorConfig(ErrorCode.ADDRESS_NOT_FOUND));
//
//        userRepository.findByUsername(existing.getUsername())
//                .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));
//
//        existing.setFullname(dto.getFullname());
//        existing.setCity(dto.getCity());
//        existing.setProvince(dto.getProvince());
//        existing.setWard(dto.getWard());
//        existing.setPhone(dto.getPhone());
//        existing.setNote(dto.getNote());
//
//        return addressRepository.save(existing);
//    }

    @Transactional
    public void deleteAddress(Long id) {
        AddressModel existing = addressRepository.findById(id)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.ADDRESS_NOT_FOUND));

        userRepository.findByUsername(existing.getUsername())
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));

        addressRepository.deleteById(id);
    }

    public List<AddressModel> getAddressesByUsername(String username) {
        userRepository.findByUsername(username)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));
        return addressRepository.findByUsername(username);
    }

    public AddressModel getDefaultAddress(String username) {
        userRepository.findByUsername(username)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));
        return addressRepository.findDefaultByUsername(username)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.ADDRESS_NOT_FOUND));
    }

    @Transactional
    public AddressModel setDefaultAddress(Long id) {
        AddressModel address = addressRepository.findById(id)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.ADDRESS_NOT_FOUND));

        userRepository.findByUsername(address.getUsername())
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));

        addressRepository.clearDefaultAddress(address.getUsername());
        address.setDefault(true);

        return addressRepository.save(address);
    }

    public AddressModel getById(Long id) {
        AddressModel address = addressRepository.findById(id)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.ADDRESS_NOT_FOUND));

        userRepository.findByUsername(address.getUsername())
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));

        return address;
    }
}
