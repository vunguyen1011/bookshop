package com.thanglong.project.domain.gateway;

import com.thanglong.project.domain.model.PaymentModel;
import com.thanglong.project.domain.model.VnPayModel;

import java.util.Map;

public interface VnPayGateway {
    String createUrl(VnPayModel vnPayModel) throws Exception;
    boolean verifySignature(Map<String, String> params);

}
