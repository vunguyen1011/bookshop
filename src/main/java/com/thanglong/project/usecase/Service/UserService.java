package com.thanglong.project.usecase.Service;

import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.model.UserModel;
import com.thanglong.project.domain.repository.UserRepository;
import com.thanglong.project.usecase.DTO.Request.UpdateUser;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;

    public List<UserModel> getAll() {
        return userRepository.getAll()
                .stream()
                .filter(user -> !user.isDeleted()) // loại bỏ user đã xóa mềm
                .toList();
    }

    public UserModel update(UpdateUser updateUser,String username) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));
        if (updateUser.getFirstName() != null) {
            user.setFirstName(updateUser.getFirstName());
        }
        if (updateUser.getLastName() != null) {
            user.setLastName(updateUser.getLastName());
        }
        if (updateUser.getGender() != null) {
            user.setGender(updateUser.getGender());
        }
        return userRepository.save(user);
    }

    public void softDelete(String username) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));
        if (user.isDeleted()) {
            throw new WebErrorConfig(ErrorCode.USER_IS_DELETED);
        }
        user.setDeleted(true);
        userRepository.save(user);
    }
    public UserModel  getDetail(String username){
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));
        return user;
    }
}
