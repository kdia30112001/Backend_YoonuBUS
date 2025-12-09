package com.yoonubus.notification_service.repository;

import com.yoonubus.notification_service.entities.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByDestinataireIdOrderByDateEnvoiDesc(Long destinataireId);

    List<Notification> findByDestinataireIdAndLuFalseOrderByDateEnvoiDesc(Long destinataireId);
}
