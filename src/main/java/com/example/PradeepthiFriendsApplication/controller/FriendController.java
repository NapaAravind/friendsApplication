package com.example.PradeepthiFriendsApplication.controller;

import com.example.PradeepthiFriendsApplication.entities.Friend;
import com.example.PradeepthiFriendsApplication.service.FriendService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/friends")
public class FriendController {

    private final FriendService service;

    public FriendController(FriendService service) {
        this.service = service;
    }

    @PostMapping
    public Friend save(@RequestBody Friend friend) {
        return service.saveFriend(friend);
    }

    @GetMapping
    public List<Friend> getAll() {
        return service.getAllFriends();
    }

    @GetMapping("/search")
    public List<Friend> search(@RequestParam String name) {
        return service.searchByName(name);
    }

    @PutMapping("/{id}")
    public Friend update(@PathVariable Long id,
                         @RequestBody Friend friend) {
        return service.updateFriend(id, friend);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteFriend(id);
        return "Friend deleted successfully";
    }
}