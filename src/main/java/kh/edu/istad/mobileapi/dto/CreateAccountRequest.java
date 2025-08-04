package kh.edu.istad.mobileapi.dto;


import kh.edu.istad.mobileapi.util.CurrencyUtil;
import lombok.*;

import java.math.BigDecimal;

@Builder
public record CreateAccountRequest(
        String actNo,
        String actName,
        CurrencyUtil actCurrency,
        BigDecimal balance,
        String phoneNumber,
        String accountType
){
}

