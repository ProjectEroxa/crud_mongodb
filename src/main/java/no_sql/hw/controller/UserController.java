package no_sql.hw.controller;

import no_sql.hw.dto.CreateUserRequest;
import no_sql.hw.model.User;
import no_sql.hw.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/getusers")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAll();
        return ResponseEntity.ok(users);
    }

    @PostMapping("/postuser")
    public ResponseEntity<?> postUser(@Validated @RequestBody CreateUserRequest createUserRequest) {

        userService.create(new User(createUserRequest.getId(),
                createUserRequest.getEmail(),
                createUserRequest.getName(),
                createUserRequest.getPassword()));
        return ResponseEntity.ok().build();
    }

    @PutMapping("/putusers/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id,
                                        @RequestBody CreateUserRequest createUserRequest) {

        User updated = userService.update(id,
                new User(createUserRequest.getId(),
                        createUserRequest.getEmail(),
                        createUserRequest.getName(),
                        createUserRequest.getPassword()));

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/deleteusers/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) {
        userService.delete(id);
        return ResponseEntity.ok("User: " + id + " deleted.");
    }
}
