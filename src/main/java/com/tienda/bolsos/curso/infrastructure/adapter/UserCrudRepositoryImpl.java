package com.tienda.bolsos.curso.infrastructure.adapter;

import com.tienda.bolsos.curso.domain.model.User;
import com.tienda.bolsos.curso.domain.port.IUserRepository;
import com.tienda.bolsos.curso.infrastructure.mapper.UserMapper;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public class UserCrudRepositoryImpl implements IUserRepository {
    private final IUserCrudRepository iUserCrudRepository;
    private final UserMapper userMapper;

    public UserCrudRepositoryImpl(IUserCrudRepository iUserCrudRepository, UserMapper userMapper) {
        this.iUserCrudRepository = iUserCrudRepository;
        this.userMapper = userMapper;
    }

    @Override
    public User save(User user) {
        return userMapper.toUser(iUserCrudRepository.save(userMapper.toUserEntity(user)));
    }

    @Override
    public User findByEmail(String email) {
        return null;
    }

    @Override
    public Iterable<User> findAll() {
        return userMapper.toUsersList(iUserCrudRepository.findAll());
    }

    @Override
    public User findByID(UUID id) {
        return userMapper.toUser(iUserCrudRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("User with id " +id+ " , does not exist.")
        ));
    }

    @Override
    public void deletedById(UUID id) {
        iUserCrudRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("User with id " +id+ " , does not exist.")
        );
        iUserCrudRepository.deleteById(id);
    }
}
