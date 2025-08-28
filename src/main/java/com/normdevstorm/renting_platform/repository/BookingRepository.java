package com.normdevstorm.renting_platform.repository;

import com.normdevstorm.renting_platform.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface BookingRepository extends JpaRepository<Booking, UUID> {
}