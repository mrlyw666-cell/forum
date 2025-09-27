package com.lyw.forum.chatbot.repository;


import com.lyw.forum.chatbot.model.ChatInfo;

import java.util.List;

public interface ChatHistoryRepository {

    void save(String chatId, String title);

    void clearByChatId(String chatId);

    List<ChatInfo> getChats();
}
