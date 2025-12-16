package com.thanglong.project.presentation.Controller;

import com.thanglong.project.domain.model.AddressModel;
import com.thanglong.project.usecase.DTO.Request.AddressDTO;
//import com.thanglong.project.usecase.DTO.Request.UpdateAddress;
import com.thanglong.project.usecase.DTO.Response.ApiResponse;
import com.thanglong.project.usecase.Service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<AddressModel> createAddress(@RequestBody AddressDTO dto) {
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        AddressModel created = addressService.createAddress(dto,username);
        return ApiResponse.<AddressModel>builder()
                .message("Address created successfully")
                .data(created)
                .build();
    }

//    @PutMapping("/{id}")
//    public ApiResponse<AddressModel> updateAddress(
//            @PathVariable Long id,
//            @RequestBody UpdateAddress dto
//    ) {
//        AddressModel updated = addressService.updateAddress(id, dto);
//        return ApiResponse.<AddressModel>builder()
//                .message("Address updated successfully")
//                .data(updated)
//                .build();
//    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteAddress(@PathVariable Long id) {
        addressService.deleteAddress(id);
        return ApiResponse.<Void>builder()
                .message("Address deleted successfully")
                .build();
    }

    @GetMapping
    public ApiResponse<List<AddressModel>> getAddressesByUsername() {
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        List<AddressModel> addresses = addressService.getAddressesByUsername(username);
        return ApiResponse.<List<AddressModel>>builder()
                .message("Addresses for user: " + username)
                .data(addresses)
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<AddressModel> getAddressById(@PathVariable Long id) {
        AddressModel address = addressService.getById(id);
        return ApiResponse.<AddressModel>builder()
                .message("Address details")
                .data(address)
                .build();
    }

    @PatchMapping("/{id}/default")
    public ApiResponse<AddressModel> setDefaultAddress(@PathVariable Long id) {
        AddressModel updated = addressService.setDefaultAddress(id);
        return ApiResponse.<AddressModel>builder()
                .message("Default address set successfully")
                .data(updated)
                .build();
    }

    @GetMapping("/default")
    public ApiResponse<AddressModel> getDefaultAddress(@RequestParam String username) {
        AddressModel address = addressService.getDefaultAddress(username);
        return ApiResponse.<AddressModel>builder()
                .message("Default address for user: " + username)
                .data(address)
                .build();
    }
}
