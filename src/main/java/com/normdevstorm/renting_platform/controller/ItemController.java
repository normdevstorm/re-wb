package com.normdevstorm.renting_platform.controller;

import com.normdevstorm.renting_platform.dto.item.ItemRequestDto;
import com.normdevstorm.renting_platform.dto.item.ItemResponseDto;
import com.normdevstorm.renting_platform.model.response.GenericResponse;
import com.normdevstorm.renting_platform.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @PostMapping("/add")
    public ResponseEntity<GenericResponse<ItemResponseDto>> addItem(@RequestBody ItemRequestDto itemRequestDto) {
        ItemResponseDto itemResponseDto = itemService.addItem(itemRequestDto);
        return ResponseEntity.ok( GenericResponse.<ItemResponseDto>builder().data(itemResponseDto).message("Item added successfully").success(true).build());
    }

    @GetMapping("/all")
    public ResponseEntity<GenericResponse<List<ItemResponseDto>>> getAllItems() {
        List<ItemResponseDto> items = itemService.getAllItems();
        return ResponseEntity.ok(GenericResponse.<List<ItemResponseDto>>builder().data(items).message("All items retrieved successfully").success(true).build());
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'OWNER', 'RENTER') and @postSecurity.isItemOwner(#itemId, authentication.principal.username)")
    @GetMapping("/{itemId}")
    public ResponseEntity<GenericResponse<ItemResponseDto>> getItemById(@PathVariable String itemId) {
        ItemResponseDto item = itemService.getItemById(itemId);
        return ResponseEntity.ok(GenericResponse.<ItemResponseDto>builder().data(item).message("Item retrieved successfully").success(true).build());
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'OWNER') and @postSecurity.isItemOwner(#itemId, authentication.principal.username)")
    @DeleteMapping("/{itemId}")
    public ResponseEntity<GenericResponse<Void>> deleteItem(@PathVariable String itemId) {
        itemService.deleteItem(itemId);
        return ResponseEntity.ok(GenericResponse.<Void>builder().message("Item deleted successfully").success(true).build());
    }

}
