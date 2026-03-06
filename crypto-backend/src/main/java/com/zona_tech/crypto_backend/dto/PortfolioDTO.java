package com.zona_tech.crypto_backend.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class PortfolioDTO {

    private String coinId;
    private BigDecimal amountOwned;
    private BigDecimal totalInvestedBrl;
}
