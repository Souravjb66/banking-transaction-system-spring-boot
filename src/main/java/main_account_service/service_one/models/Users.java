package main_account_service.service_one.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name="users")
public class Users {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private String Id;

    private String username;

    private String phone_no;

    private String email;

    private String otp;

    private int total_accounts;
    private String token;
    @CreationTimestamp
    private Date created_at;
    @UpdateTimestamp
    private Date updated_at;
    public Users(){}
    public Users(String username,String phone_no,String email, int total_accounts,String otp,String token){
        this.username = username;
        this.phone_no = phone_no;
        this.email = email;
        this.otp = otp;
        this.total_accounts = total_accounts;
        this.token = token;

    }
    public String getToken(){
        return token;
    }
    public void setToken(String token){
        this.token = token;
    }
    public String getOtp(){
        return otp;
    }
    public  void setOtp(String otp){
        this.otp = otp;
    }
    public String getId(){
        return Id;
    }
    public void setId(String id){
        this.Id = id;
    }
    public String getUsername(){
        return username;
    }
    public void setUsername(String username){
        this.username = username;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getPhoneNo(){
        return phone_no;
    }
    public void setPhoneNo(String phone_no){
        this.phone_no = phone_no;
    }
    public int getTotalAccounts(){
        return total_accounts;
    }
    public void setTotal_accounts(int total_accounts){
        this.total_accounts = total_accounts;
    }
    public Date getCreated_at(){
        return created_at;
    }
    public void setCreated_at(Date created_at){
        this.created_at = created_at;
    }




}
