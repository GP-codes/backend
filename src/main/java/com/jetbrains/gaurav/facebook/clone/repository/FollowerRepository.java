package com.jetbrains.gaurav.facebook.clone.repository;

import com.jetbrains.gaurav.facebook.clone.model.Follower;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FollowerRepository extends JpaRepository<Follower, Long> {

    List<Follower> findByFollowingId(Long followingId);
    
}
