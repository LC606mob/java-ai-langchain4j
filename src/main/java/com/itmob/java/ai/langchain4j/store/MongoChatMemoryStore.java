package com.itmob.java.ai.langchain4j.store;

import com.itmob.java.ai.langchain4j.bean.ChatMessages;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.ChatMessageDeserializer;
import dev.langchain4j.data.message.ChatMessageSerializer;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;

/**
 * MongoDB 实现的 ChatMemoryStore
 * 用于将 LangChain4j 的对话历史存储到 MongoDB 数据库
 */
@Component
public class MongoChatMemoryStore implements ChatMemoryStore {
    /**
     * 注入 MongoDB 操作模板
     */
    @Autowired
    private MongoTemplate mongoTemplate;

    /**
     * 根据 memoryId 获取对话消息
     *
     * @param memoryId 会话ID
     * @return 消息列表
     */
    @Override
    public List<ChatMessage> getMessages(Object memoryId) {
        // 构建查询条件
        Criteria criteria = Criteria.where("memoryId").is(memoryId);
        Query query = new Query(criteria);

        // 查询对话文档
        ChatMessages chatMessages = mongoTemplate.findOne(query, ChatMessages.class);

        // 判空并反序列化 JSON 为 ChatMessage 列表
        if (chatMessages == null) {
            return new LinkedList<>();
        }
        return ChatMessageDeserializer.messagesFromJson(chatMessages.getContent());
    }

    /**
     * 更新/保存对话消息
     *
     * @param memoryId 会话ID
     * @param messages 待保存的消息列表
     */
    @Override
    public void updateMessages(Object memoryId, List<ChatMessage> messages) {
        // 构建查询条件
        Criteria criteria = Criteria.where("memoryId").is(memoryId);
        Query query = new Query(criteria);

        // 构建更新操作：将消息列表序列化为 JSON 字符串
        Update update = new Update();
        update.set("content", ChatMessageSerializer.messagesToJson(messages));

        // 存在则更新，不存在则新增 (upsert 特性)
        mongoTemplate.upsert(query, update, ChatMessages.class);
    }

    /**
     * 根据 memoryId 删除指定对话历史
     *
     * @param memoryId 会话ID
     */
    @Override
    public void deleteMessages(Object memoryId) {
        // 构建删除条件
        Criteria criteria = Criteria.where("memoryId").is(memoryId);
        Query query = new Query(criteria);

        // 执行删除
        mongoTemplate.remove(query, ChatMessages.class);
    }
}
