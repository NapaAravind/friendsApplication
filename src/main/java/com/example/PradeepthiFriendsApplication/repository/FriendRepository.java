package com.example.PradeepthiFriendsApplication.repository;



import com.example.PradeepthiFriendsApplication.entities.Friend;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FriendRepository extends JpaRepository<Friend, Long> {

    List<Friend> findByNameContainingIgnoreCase(String name);

}