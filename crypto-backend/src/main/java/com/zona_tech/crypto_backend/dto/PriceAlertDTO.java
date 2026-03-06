package com.zona_tech.crypto_backend.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PriceAlertDTO {

    private Long id;
    private String coinId;
    private BigDecimal targetPrice;
    private String conditionType;
    private boolean active;

    public PriceAlertDTO() {}
}
