package com.normdevstorm.renting_platform.mapper.booking;

import com.normdevstorm.renting_platform.common.annotation.GetCreatedAt;
import com.normdevstorm.renting_platform.common.annotation.MapItemIdToItem;
import com.normdevstorm.renting_platform.common.annotation.MapRenterIdToUser;
import com.normdevstorm.renting_platform.entity.Item;
import com.normdevstorm.renting_platform.entity.User;
import com.normdevstorm.renting_platform.service.ItemService;
import com.normdevstorm.renting_platform.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class BookingMapperHelper {

    private final ItemService itemService;
    private final UserService userService;

    @Autowired
    public BookingMapperHelper(ItemService itemService, UserService userService) {
        this.itemService = itemService;
        this.userService = userService;
    }

    @MapItemIdToItem
    public Item mapItemIdToItem(UUID itemId) {
        return itemService.findById(itemId);
    }

    @MapRenterIdToUser
    public User mapRenterIdToUser(UUID renterId) {
        return userService.findUserById(renterId);
    }

    @GetCreatedAt
    public LocalDateTime currentTimestamp() {
        return LocalDateTime.now();

    }

}
