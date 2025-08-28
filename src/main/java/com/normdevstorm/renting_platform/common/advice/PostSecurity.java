package com.normdevstorm.renting_platform.common.advice;

import com.normdevstorm.renting_platform.service.ItemService;
import com.normdevstorm.renting_platform.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component("postSecurity")
public class PostSecurity {

    @Autowired
    private ItemService itemService;

    public boolean isItemOwner(UUID itemId, String username){
        return itemService.findById(itemId).getOwner().getUsername().equals(username);
    }
}
