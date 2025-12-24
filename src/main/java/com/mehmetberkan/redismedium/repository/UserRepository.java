package com.mehmetberkan.redismedium.repository;

import com.mehmetberkan.redismedium.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
