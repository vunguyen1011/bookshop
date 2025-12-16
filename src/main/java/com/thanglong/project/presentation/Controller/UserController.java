package com.thanglong.project.presentation.Controller;

import com.thanglong.project.domain.model.UserModel;
import com.thanglong.project.usecase.DTO.Request.UpdateUser;
import com.thanglong.project.usecase.DTO.Response.ApiResponse;
import com.thanglong.project.usecase.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<List<UserModel>> getAll(){
        return ApiResponse.<List<UserModel>>builder()
                .message("All users")
                .data(userService.getAll())
                .build();
    }
    @PatchMapping("/delete/{username}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<UserModel> softDelete(@PathVariable String username){
        userService.softDelete(username);
        return ApiResponse.<UserModel>builder()
                .message("User soft deleted successfully")
                .build();
    }
    @PatchMapping("/update")
    public ApiResponse<UserModel> updateUser(@RequestBody UpdateUser updateUser){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        UserModel updatedUser = userService.update(updateUser,username);
        return ApiResponse.<UserModel>builder()
                .message("User updated successfully")
                .data(updatedUser)
                .build();
    }
    @GetMapping("my-profile")
    public ApiResponse<UserModel> myProfile(){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
       UserModel user= userService.getDetail(username);
        return ApiResponse.<UserModel>builder()
                .message("Get user  successfully")
                .data(user)
                .build();
    }
    @GetMapping("get_User")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<UserModel> getUser(@RequestParam String username){
        UserModel user= userService.getDetail(username);
        return ApiResponse.<UserModel>builder()
                .message("Get user  successfully")
                .data(user)
                .build();
    }


}
