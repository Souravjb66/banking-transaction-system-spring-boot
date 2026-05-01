package main_account_service.service_one.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import main_account_service.service_one.dto.TransactionDto;
import main_account_service.service_one.models.Accounts;
import main_account_service.service_one.models.Transactions;
import main_account_service.service_one.msg_producer.MsgProduce;
import main_account_service.service_one.repositories.AccountsRepository;
import main_account_service.service_one.repositories.TransactionRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.math.BigDecimal;
import java.util.Optional;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final MsgProduce msgProduce;
    private final AccountsRepository accountsRepository;
    public TransactionService(TransactionRepository transactionRepository, MsgProduce msgProduce,AccountsRepository accountsRepository) {
        this.transactionRepository = transactionRepository;
        this.msgProduce = msgProduce;
        this.accountsRepository = accountsRepository;
    }
    public Optional<Transactions> findById(String id){
        return transactionRepository.findById(id);
    }
//    @Async
    public void InitiateTransaction(TransactionDto dto){
        Transactions transaction = new Transactions();
        transaction.setAmount(dto.getAmount());
        transaction.setStatus("PENDING");
        transaction.setFrom_account_id(dto.getFrom_account_id());
        transaction.setTo_account_id(dto.getTo_account_id());
//        transaction.setTransaction_id("asasasjjsas");
        transactionRepository.save(transaction);
        ObjectMapper mapper = new ObjectMapper();
        try{
//            Accounts ac=new Accounts();
            Optional<main_account_service.service_one.models.Accounts> ac =accountsRepository.findById(dto.getFrom_account_id());
            if(ac.isPresent()){


                BigDecimal bl=ac.get().getBalance();
                if(bl.compareTo(dto.getAmount())>=0){
                    System.out.println("if true--------------------------------------");
//                    byte[] b=convertObjectToBytes(transaction);
                    String json=mapper.writeValueAsString(transaction);
                    byte[] bytes=json.getBytes();
//                    System.out.println("arrr------------------"+ b+" "+b.length);
                    this.msgProduce.sendMessage(bytes);
                    System.out.println("send msg");



                }
//                System.out.println("else case -----------------------------------");
            }else{
                System.out.println("didinot find account----------------------");

            }

//            String json=mapper.writeValueAsString(transaction);
//            byte[] bytes=json.getBytes();


        }catch(Exception e){
            System.out.println(e.getMessage());

        }






    }
    public static byte[] convertObjectToBytes(Object obj) throws IOException {
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream();
             ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(obj);
            return bos.toByteArray();
        }
    }

}
