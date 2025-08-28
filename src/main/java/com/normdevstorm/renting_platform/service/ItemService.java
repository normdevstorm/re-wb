package com.normdevstorm.renting_platform.service;
import com.normdevstorm.renting_platform.common.exception.custom.CustomEntityNotFoundException;
import com.normdevstorm.renting_platform.dto.item.ItemRequestDto;
import com.normdevstorm.renting_platform.dto.item.ItemResponseDto;
import com.normdevstorm.renting_platform.entity.Item;
import com.normdevstorm.renting_platform.entity.User;
import com.normdevstorm.renting_platform.mapper.item.ItemMapper;
import com.normdevstorm.renting_platform.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ItemService {
    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;
    private final JwtService jwtService;

    @Autowired
    public ItemService(ItemRepository itemRepository, ItemMapper itemMapper, JwtService jwtService) {
        this.itemRepository = itemRepository;
        this.itemMapper = itemMapper;
        this.jwtService = jwtService;
    }

    public Item findById(UUID itemId) {
        return itemRepository.findById(itemId).orElseThrow(() ->
        {
            return new RuntimeException("Item not found with id: " + itemId);
        });
    }

    @Transactional
    public ItemResponseDto addItem(ItemRequestDto itemRequestDto) {
        //TODO: Implement the logic to add an iteM WITHOUT DUPLICATIO
        User user = jwtService.getUserFromContext();
        Item newItem = itemMapper.toEntity(itemRequestDto);
        newItem.setOwner(user);
        return itemMapper.toDto(itemRepository.save(newItem));
    }

    public List<ItemResponseDto> getAllItems() {
        // get all items of the user who executed the request only
        User user = jwtService.getUserFromContext();
        List<Item> items = itemRepository.findAllByOwnerId(user.getUserId());
        return items.stream().map(itemMapper::toDto).collect(Collectors.toList());
    }

    public ItemResponseDto getItemById(String itemId) {
        User user = jwtService.getUserFromContext();
        Item item = findById(UUID.fromString(itemId));
        return itemMapper.toDto(item);
    }

    public void deleteItem(String itemId) {
        Item item = findById(UUID.fromString(itemId));
        if(item != null) {
            itemRepository.delete(item);
        } else {
            throw new CustomEntityNotFoundException("Item not found with id: " + itemId);
        }
    }
}
