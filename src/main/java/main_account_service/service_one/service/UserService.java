package main_account_service.service_one.service;

import main_account_service.service_one.dto.UserDto;
import main_account_service.service_one.models.Users;
import main_account_service.service_one.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public void RegisterUser(UserDto dto) throws Exception {
        try{
            Users user = new Users();
            user.setUsername(dto.getUsername());
            user.setEmail(dto.getEmail());
            user.setOtp("12345");  //for test only
            this.userRepository.save(user);

        }catch(Exception e){
            throw new Exception("problem in register user :"+e.getMessage());

        }


    }
    public String Login(String email){
        Optional<Users> u=this.userRepository.findByEmail(email);
        if(u.isPresent()){
            return u.get().getToken();

        }else{
            System.out.println(new Exception("user not registered"));
            return "error";
        }


    }
}
