package main_account_service.service_one.models;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SoftDelete;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name="accounts")
public class Accounts {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String Id;

    private String name;

    private String account_no;

    private String ifsc_code;

    private String pin_code;

    private BigDecimal balance;

    @CreationTimestamp
    private Date created_at;
    @UpdateTimestamp
    private Date updated_at;
    @SoftDelete
    private Date deleted_at;

    public Accounts(){}
    public Accounts(String id, String name, String account_no, String ifsc_code, String pin_code, BigDecimal balance) {
        this.Id = id;
        this.name = name;
        this.account_no = account_no;
        this.ifsc_code = ifsc_code;
        this.pin_code = pin_code;
        this.balance = balance;
        this.created_at = new Date();
        this.updated_at = new Date();
    }

    public String getId(){
        return Id;
    }
    public void setId(String id){
        this.Id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getAccount_no(){
        return account_no;
    }
    public void setAccount_no(String account_no){
        this.account_no = account_no;
    }
    public String getIfsc_code(){
        return ifsc_code;
    }
    public void setIfsc_code(String ifsc_code){
        this.ifsc_code = ifsc_code;
    }
    public String getPin_code(){
        return pin_code;
    }
    public void setPin_code(String pin_code){
        this.pin_code = pin_code;
    }
    public BigDecimal getBalance(){
        return balance;
    }
    public void setBalance(BigDecimal balance){
        this.balance = balance;
    }
    public Date getCreated_at(){
        return created_at;
    }
    public void setCreated_at(Date created_at){
        this.created_at = created_at;
    }

}
