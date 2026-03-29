package com.itmob.java.ai.langchain4j;

import com.itmob.java.ai.langchain4j.assistant.Assistant;
import com.itmob.java.ai.langchain4j.assistant.ChatAssistant;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.service.AiServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AIServiceTest {
    @Autowired
    private QwenChatModel qwenChatModel;
    @Test
    public void testChat() {
    //创建AIService
        Assistant assistant = AiServices.create(Assistant.class, qwenChatModel);
    //调用service的接口
        String answer = assistant.chat("你是什么模型");
        System.out.println(answer);
    }

    @Autowired
    private Assistant assistant;
    @Test
    public void testAssistant() {
        String answer = assistant.chat("我是谁");
        System.out.println(answer);
    }

    @Autowired
    private ChatAssistant separateChatAssistant;
    @Test
    public void testChatMemory() {
        String answer1 = separateChatAssistant.chat(1,"我是环环");
        System.out.println(answer1);
        String answer2 = separateChatAssistant.chat(1,"我是谁");
        System.out.println(answer2);
        String answer3 = separateChatAssistant.chat(2,"我是谁");
        System.out.println(answer3);
    }
}
