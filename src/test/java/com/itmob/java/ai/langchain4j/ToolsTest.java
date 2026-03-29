package com.itmob.java.ai.langchain4j;

import com.itmob.java.ai.langchain4j.assistant.ChatAssistant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ToolsTest {
    @Autowired
    private ChatAssistant chatAssistant;
    @Test
    public void testCalculatorTools() {
        String answer = chatAssistant.chat(99, "1+2等于几，475695037565的平方根是多少？");
//答案：3，689706.4865
                System.out.println(answer);
    }
}