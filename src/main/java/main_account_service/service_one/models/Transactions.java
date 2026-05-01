package main_account_service.service_one.models;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.util.Date;

enum TransactionStatus{
    PENDING,
    FAILED,
    SUCCESS
}
@Entity
@Table(name = "transactions")
public class Transactions {
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private String Id;
    private String from_account_id;
//    private String transaction_id;
    private BigDecimal amount;
    private String to_account_id;
    private String status;
    @CreationTimestamp
    private Date created_at;
    @UpdateTimestamp
    private Date updated_at;

    public Transactions(){}
    public Transactions(String from_account_id, BigDecimal amount, String to_account_id, String status){
        this.from_account_id = from_account_id;
//        this.transaction_id = transaction_id;
        this.amount = amount;
        this.to_account_id = to_account_id;
        this.status = status;

    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }
    public String getId() {
        return Id;
    }
    public void setId(String id) {
        this.Id = id;
    }
    public String getFrom_account_id() {
        return from_account_id;
    }
    public void setFrom_account_id(String from_account_id) {
        this.from_account_id = from_account_id;
    }
//    public String getTransaction_id() {
//        return transaction_id;
//    }
//    public void setTransaction_id(String transaction_id) {
//        this.transaction_id = transaction_id;
//    }
    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public String getTo_account_id() {
        return to_account_id;
    }
    public void setTo_account_id(String to_account_id) {
        this.to_account_id = to_account_id;
    }
    public Date getCreated_at() {
        return created_at;
    }
    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }
    public Date getUpdated_at() {
        return updated_at;
    }
    public void setUpdated_at(Date updated_at) {
        this.updated_at = updated_at;
    }
}
