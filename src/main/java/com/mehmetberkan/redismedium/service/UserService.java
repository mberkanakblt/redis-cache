package com.mehmetberkan.redismedium.service;

import com.mehmetberkan.redismedium.dto.CreateUserDto;
import com.mehmetberkan.redismedium.dto.UpdateUserDto;
import com.mehmetberkan.redismedium.entity.User;
import com.mehmetberkan.redismedium.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    //user_id yi uçurmaya eklemeye gerek yok
    @CacheEvict(value = {"users", "user_id"}, allEntries = true)
    public User createUser(CreateUserDto dto) {
        User user = User.builder()
                .username(dto.username())
                .password(dto.password())
                .build();
        userRepository.save(user);
        return user;
    }

    @Cacheable(value = "users", key = "#root.methodName", unless = "#result==null")
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    /**
     * cacheNames value ile aynıdır sadece görelim diye yazdık.
     */
    @Cacheable(cacheNames = "user_id", key = "#root.methodName + #id", unless = "#result==null")
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @CachePut(cacheNames = "user_id" ,key="'getUserById'+#dto.id()",unless = "#result == null")
    public User updateUser(UpdateUserDto dto) {
        User user = userRepository.findById(dto.id())
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setUsername(dto.username());
        user.setPassword(dto.password());
        userRepository.save(user);
        return user;
    }

    @CacheEvict(value = {"users", "user_id"}, allEntries = true)
    public String deleteUser(Long id) {
        userRepository.deleteById(id);
        return "User deleted";
    }

}
