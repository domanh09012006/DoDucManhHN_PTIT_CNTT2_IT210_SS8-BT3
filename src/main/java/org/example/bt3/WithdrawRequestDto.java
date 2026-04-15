package org.example.bt3;

import jakarta.validation.constraints.NotNull;

public class WithdrawRequestDto {
    @NotNull(message = "Số tiền rút không được để trống")
    @ValidWithdrawAmount
    private Long withdrawAmount;

    private String bankCode;
    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }
}