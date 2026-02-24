package repository;

import entity.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserRepo {

    private final Map<String, User> users = new HashMap<>();

    public void save(User u){
        users.put(u.getUserId(),u);
    }

    public User getUser(String userId){
        return users.get(userId);
    }

    public List<User> findUserByName(String name){
        List<User> users = findAll();

        return users.stream().filter(u -> u.getName().toLowerCase().contains(name)).toList();
    }

    public List<User> findAll(){
        return new ArrayList<>(users.values());
    }
}
