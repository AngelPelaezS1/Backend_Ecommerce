package com.tienda.bolsos.curso.application;

import com.tienda.bolsos.curso.domain.model.Product;
import com.tienda.bolsos.curso.domain.model.User;
import com.tienda.bolsos.curso.domain.model.UserType;
import com.tienda.bolsos.curso.domain.port.IUserRepository;

import java.time.LocalDateTime;
import java.util.UUID;

public class UserService {

    private final IUserRepository iUserRepository;

    public UserService(IUserRepository iUserRepository) {
        this.iUserRepository = iUserRepository;
    }

    public User save(User user){
        return iUserRepository.save(user);
    }

    public User findByEmail(String email){
        return iUserRepository.findByEmail(email);
    }

    public Iterable<User> findAll(){
        return iUserRepository.findAll();

    }
    public User findById(UUID id){
        return iUserRepository.findByID(id);
    }

    public void deleteById(UUID id){
        iUserRepository.deletedById(id);
    }


    public User update(UUID id, User user) {
        User existing = iUserRepository.findByID(id);
        if (existing == null) {
            throw new RuntimeException("User with id " + id + " not found");
        }

        existing.setFirstName(user.getFirstName());
        existing.setUserName(user.getUserName());
        existing.setLastName(user.getLastName());
        existing.setEmail(user.getEmail());
        existing.setAddress(user.getAddress());
        existing.setCellPhone(user.getCellPhone());
        existing.setPassword(user.getPassword());
        existing.setUserType(user.getUserType());

        existing.setDateUpdated(LocalDateTime.now());
        return iUserRepository.save(existing);
    }
}
