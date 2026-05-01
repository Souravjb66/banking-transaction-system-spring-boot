package main_account_service.service_one.controller;

import main_account_service.service_one.dto.UserDto;
import main_account_service.service_one.models.Users;
import main_account_service.service_one.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/auth/register")
    public void RegisterUser(@RequestBody UserDto user) throws Exception {
        System.out.println("-----in the controler function");
        this.userService.RegisterUser(user);

    }
    @PostMapping("/auth/login")
    public String LoginUser(@RequestParam String email){
        return this.userService.Login(email);


    }
//    @GetMapping("/user/{id}")
//    public Users getMe(@PathVariable String id){
//
//    }

}
