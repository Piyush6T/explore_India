package com.exploreindia.repository;

import com.exploreindia.entity.Booking;
import com.exploreindia.entity.UserReg;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(UserReg user);
}
