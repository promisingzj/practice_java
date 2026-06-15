package org.example.TransactionalTest;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/required")
    public String testRequiredPropagation(@RequestBody User user) {
        try {
            userService.createUserWithRequired(user);
        } catch (Exception e) {
            return "Exception: " + e.getMessage();
        }
        return "Operation completed";
    }

    @PostMapping("/requires-new")
    public String testRequiresNewPropagation(@RequestBody User user) {
        try {
            userService.createUserWithRequiresNew(user);
        } catch (Exception e) {
            return "Exception: " + e.getMessage();
        }
        return "Operation completed";
    }

    @PostMapping("/nested")
    public String testNestedPropagation(@RequestBody User user) {
        try {
            userService.createUserWithNested(user);
        } catch (Exception e) {
            return "Exception: " + e.getMessage();
        }
        return "Operation completed";
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.findUserById(id);
    }

    @GetMapping
    public List<User> getUserList() {
        return userService.findAllUsers();
    }
}    