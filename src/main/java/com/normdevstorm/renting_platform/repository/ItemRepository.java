package com.normdevstorm.renting_platform.repository;

import com.normdevstorm.renting_platform.entity.Item;
import com.normdevstorm.renting_platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
@Repository
public interface ItemRepository extends JpaRepository<Item, UUID> {
    @Query("SELECT i FROM Item i WHERE i.owner.userId = :userId")
    List<Item> findAllByOwnerId(UUID userId);
}