package com.tienda.bolsos.curso.infrastructure.rest;

import com.tienda.bolsos.curso.application.UserService;
import com.tienda.bolsos.curso.domain.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/user")
// http://localhost:8085/api/v1/users
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // http://localhost:8085/api/v1/user/save
    @PostMapping("/save")
    public User save(@RequestBody User user) {
        return userService.save(user);
    }

    // http://localhost:8085/api/v1/user/findAll
    @GetMapping("/findAll")
    public ResponseEntity<Iterable<User>> findAll(){
        return ResponseEntity.ok(userService.findAll());
    }

    // http://localhost:8085/api/v1/user/{id}
    @GetMapping("/{id}")
    public User findById(@PathVariable UUID id) {
        return userService.findById(id);
    }

    // http://localhost:8085/api/v1/user/{id}/delete
    @DeleteMapping("/{id}/delete")
    public void deleteById(@PathVariable UUID id){
        userService.deleteById(id);
    }

    // http://localhost:8085/api/v1/user/{id}/update
    @PutMapping("/{id}/update")
    public User update(@PathVariable UUID id, @RequestBody User user) {
        return userService.update(id, user);
    }
}
