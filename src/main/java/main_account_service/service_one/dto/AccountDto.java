package main_account_service.service_one.dto;

import java.math.BigDecimal;

public class AccountDto {
    private String name;

    private String account_no;

    private String ifsc_code;

    private String pin_code;

    private BigDecimal balance;

    public String getName() {
        return name;
    }
    public String getAccount_no() {
        return account_no;
    }
    public String getIfsc_code() {
        return ifsc_code;
    }
    public String getPin_code() {
        return pin_code;
    }
    public BigDecimal getBalance() {
        return balance;
    }

}
