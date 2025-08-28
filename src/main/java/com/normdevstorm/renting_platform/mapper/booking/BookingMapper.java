package com.normdevstorm.renting_platform.mapper.booking;
import com.normdevstorm.renting_platform.common.annotation.GetCreatedAt;
import com.normdevstorm.renting_platform.common.annotation.MapItemIdToItem;
import com.normdevstorm.renting_platform.common.annotation.MapRenterIdToUser;
import com.normdevstorm.renting_platform.dto.booking.BookingRequestDto;
import com.normdevstorm.renting_platform.dto.booking.BookingResponseDto;
import com.normdevstorm.renting_platform.entity.Booking;
import org.mapstruct.*;
import java.util.UUID;

@Mapper(componentModel = "spring", uses = {BookingMapperHelper.class})
public interface BookingMapper {

    @Mapping(target = "renterId",resultType =  UUID.class, expression = "java(booking.getRenter().getUserId())")
    BookingResponseDto toDto(Booking booking);

    // TODO: create a method to get Item by itemId in service layer and use it here

    @Mapping(target = "item", source = "itemId", qualifiedBy = MapItemIdToItem.class)
    @Mapping(target = "renter", source = "renterId", qualifiedBy = MapRenterIdToUser.class)
    @Mapping(target = "createdAt", expression = "java(bookingRequestDto.getCreatedAt() != null ? bookingRequestDto.getCreatedAt() : LocalDateTime.now())")
    Booking toEntity(BookingRequestDto bookingRequestDto);

//    // TODO: Implement partial update if needed (usually for PATCH requests ???)
//    @InheritConfiguration(name = "toEntity")
//    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
//    Booking partialUpdate(BookingResponseDto bookingResponseDto, @MappingTarget Booking booking);

}