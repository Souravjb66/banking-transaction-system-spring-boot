package main_account_service.service_one.dto;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

public class TransactionDto {
    private String from_account_id;
    private String transaction_id;
    private BigDecimal amount;
    private String to_account_id;
    public String getFrom_account_id() {
        return from_account_id;
    }
    public String getTransaction_id() {
        return transaction_id;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public String getTo_account_id() {
        return to_account_id;
    }
}
