package com.itmob.java.ai.langchain4j;

import com.itmob.java.ai.langchain4j.assistant.ChatAssistant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class PromptTest {
    @Autowired
    private ChatAssistant chatAssistant;
    @Test
    public void testSystemMessage() {
        String answer = chatAssistant.chat(3,"今天几号");
        System.out.println(answer);
    }

    @Test
    public void testSystemMessage1() {
        String answer = chatAssistant.chat(4,"今天几号");
        System.out.println(answer);
    }

    @Test
    public void testUserInfo() {
        String username = "熊大";
        int age = 18;
        String answer = chatAssistant.chat3(1, "我是谁，我多大了", username, age);
        System.out.println(answer);
    }
}

