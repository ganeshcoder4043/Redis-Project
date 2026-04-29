package com.api.redis.Controller;

import com.api.redis.Dao.UserDao;
import com.api.redis.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("redis/api/user")
public class UserController {

    @Autowired
    private UserDao userDao;

    @PostMapping
    public User createUser(@RequestBody User user){
        user.setUserId(UUID.randomUUID().toString()); // random id generate
        return userDao.save(user);
    }

    @GetMapping("/{userId}")
    public User getSingleUser(@PathVariable String userId){
        return userDao.get(userId);
    }

    @GetMapping
    public Map<Object, Object> getAllUsers(){
        return userDao.getAll();
    }

    @PutMapping("/{userId}")
    public User updateUser(@PathVariable String userId, @RequestBody User user){
        return userDao.update(userId, user);
    }

    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable String userId){
        userDao.delete(userId);
    }

}
