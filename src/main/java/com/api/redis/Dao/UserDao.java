package com.api.redis.Dao;

import com.api.redis.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserDao {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final String KEY = "USERSKEY";

    public User save(User user){
        redisTemplate.opsForHash().put(KEY, user.getUserId(), user);
        return user;
    }

    public User get(String userId){
        return (User) redisTemplate.opsForHash().get(KEY, userId);
    }

    public Map<Object, Object> getAll(){
       return redisTemplate.opsForHash().entries(KEY);
    }

   public User update(String userId, User user){
        User newUser = (User) redisTemplate.opsForHash().get(KEY, userId);
        newUser.setName(user.getName());
        newUser.setCity(user.getCity());
        newUser.setPhone(user.getPhone());
        newUser.setEmail(user.getEmail());
      redisTemplate.opsForHash().put(KEY, userId, user);
      return newUser;
    }



    public void delete(String userId){
        redisTemplate.opsForHash().delete(KEY, userId);
    }
}
