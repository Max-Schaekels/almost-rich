package be.maximilien.almostrich.user.controller;

import be.maximilien.almostrich.user.service.UserService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import be.maximilien.almostrich.user.dto.CreateCustomerRequest;
import be.maximilien.almostrich.user.dto.UserResponse;
import be.maximilien.almostrich.user.entity.User;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
@RequestMapping("/api/users")
public class UserController
{

    private final UserService userService;

    public UserController(UserService userService)
    {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createCustomer(@Valid @RequestBody CreateCustomerRequest request)
    {
        User user = userService.createCustomer(request.email(), request.password() );

        return UserResponse.from(user);
    }
}