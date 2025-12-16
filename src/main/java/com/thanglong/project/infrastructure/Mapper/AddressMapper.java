package com.thanglong.project.infrastructure.Mapper;

import com.thanglong.project.domain.model.AddressModel;
import com.thanglong.project.infrastructure.Entity.Address;
import com.thanglong.project.usecase.DTO.Request.AddressDTO;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {

    public AddressModel toModel(Address entity) {
        if (entity == null) return null;
        return AddressModel.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .city(entity.getCity())
                .province(entity.getProvince())
                .ward(entity.getWard())
                .fullname(entity.getFullname())
                .phone(entity.getPhone())
                .note(entity.getNote())
                .addressDetail(entity.getAddressDetail())
                .isDefault(entity.isDefault())
                .build();
    }

    public Address toEntity(AddressModel model) {
        if (model == null) return null;
        Address entity = new Address();
        entity.setId(model.getId());
        entity.setUsername(model.getUsername());
        entity.setCity(model.getCity());
        entity.setProvince(model.getProvince());
        entity.setWard(model.getWard());
        entity.setFullname(model.getFullname());
        entity.setPhone(model.getPhone());
        entity.setNote(model.getNote());
        entity.setDefault(model.isDefault());
        entity.setAddressDetail(model.getAddressDetail());
        return entity;
    }
    public AddressModel toModel(AddressDTO dto,String username) {
        if (dto == null) return null;
        return AddressModel.builder()
                .username(username)
                .city(dto.getCity())
                .province(dto.getProvince())
                .ward(dto.getWard())
                .fullname(dto.getFullname())
                .phone(dto.getPhone())
                .note(dto.getNote())
                .addressDetail(dto.getAddressDetail())
                .build();
    }
}
