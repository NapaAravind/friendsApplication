package com.example.PradeepthiFriendsApplication.service;


import com.example.PradeepthiFriendsApplication.entities.Friend;
import com.example.PradeepthiFriendsApplication.repository.FriendRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FriendService {

    private final FriendRepository repository;

    public FriendService(FriendRepository repository) {
        this.repository = repository;
    }

    public Friend saveFriend(Friend friend) {
        return repository.save(friend);
    }

    public List<Friend> getAllFriends() {
        return repository.findAll();
    }

    public List<Friend> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    public Friend updateFriend(Long id, Friend friend) {

        Friend existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Friend not found"));

        existing.setName(friend.getName());
        existing.setAge(friend.getAge());
        existing.setGender(friend.getGender());
        existing.setPhoneNumber(friend.getPhoneNumber());
        existing.setAddress(friend.getAddress());
        existing.setFriendshipType(friend.getFriendshipType());

        return repository.save(existing);
    }

    public void deleteFriend(Long id) {
        repository.deleteById(id);
    }
}