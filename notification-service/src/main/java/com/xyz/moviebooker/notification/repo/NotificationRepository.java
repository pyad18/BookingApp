package com.xyz.moviebooker.notification.repo;

import com.xyz.moviebooker.notification.domain.Notification; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*; public interface NotificationRepository extends JpaRepository<Notification,UUID>{} 
