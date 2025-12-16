package com.thanglong.project.presentation.Controller;

import com.thanglong.project.domain.model.VnPayModel;
import com.thanglong.project.infrastructure.Entity.Payment;
import com.thanglong.project.usecase.DTO.Response.ApiResponse;
import com.thanglong.project.usecase.Service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class TestController {
    private final PaymentService paymentService;
    @GetMapping("/success")
    public String success(@RequestParam String accessToken,
                          @RequestParam String refreshToken) {
        return "Login thành công! AccessToken: " + accessToken + "<br>RefreshToken: " + refreshToken;
    }
//    @PostMapping("/vnpay")
//    public ApiResponse<String> paymentWithVnPay(@RequestBody VnPayModel request) throws  Exception{
//        return ApiResponse.<String>builder()
//                .message("Thanh toán   với Vnpay")
//                .data(paymentService.paymentWithVnPay(request))
//                .build();
//    }
    @GetMapping("/callback")
    public  String callback(){
        return "Hello word";
    }
}
