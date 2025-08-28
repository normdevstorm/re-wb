package com.normdevstorm.renting_platform.mapper.item;

import com.normdevstorm.renting_platform.dto.item.ItemRequestDto;
import com.normdevstorm.renting_platform.dto.item.ItemResponseDto;
import com.normdevstorm.renting_platform.entity.Item;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface ItemMapper {
    @Mapping(target = "createdAt", expression = "java(itemRequestDto.getCreatedAt() != null ? itemRequestDto.getCreatedAt() : LocalDateTime.now())")
    Item toEntity(ItemRequestDto itemRequestDto);

    @Mapping(target = "ownerId", source = "owner.userId")
    ItemResponseDto toDto(Item item);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Item partialUpdate(ItemRequestDto itemRequestDto, @MappingTarget Item item);
}