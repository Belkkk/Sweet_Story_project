package com.shop.SweetStory.chat.dto;

import com.shop.SweetStory.chat.entity.ChatMessage;

import java.util.List;

public record ChatListResponse (
        List<ChatMessageResponse> messages
) {
}
