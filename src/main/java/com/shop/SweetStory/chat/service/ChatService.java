package com.shop.SweetStory.chat.service;

import com.shop.SweetStory.auth.repository.UserRepository;
import com.shop.SweetStory.chat.entity.ChatMessage;
import com.shop.SweetStory.chat.repository.ChatMessageRepository;
import com.shop.SweetStory.chat.repository.ChatRoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional(readOnly = true)
@Service
public class ChatService {

    private final ChatMessageRepository chatMessageRepository;
    private final ChatRoomRepository chatRoomRepository;
    private final UserRepository userRepository;

    public ChatService(ChatMessageRepository chatMessageRepository, ChatRoomRepository chatRoomRepository, UserRepository userRepository) {
        this.chatMessageRepository = chatMessageRepository;
        this.chatRoomRepository = chatRoomRepository;
        this.userRepository = userRepository;
    }

    @Transactional




}
