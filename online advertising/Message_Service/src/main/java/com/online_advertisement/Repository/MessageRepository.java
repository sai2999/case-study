package com.online_advertisement.Repository;




import com.online_advertisement.Entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;

public interface MessageRepository
        extends JpaRepository<Message, Long> {

   // List<Message> findByChatId(Long chatId);

	Collection<Message> findBySellerId(Long sellerId);

	Collection<Message> findByBuyerId(Long buyerId);

	Collection<Message> findByProductId(Long productId);
}