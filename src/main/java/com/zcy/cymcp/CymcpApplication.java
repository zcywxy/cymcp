package com.zcy.cymcp;

import com.zcy.cymcp.tools.MathTool;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CymcpApplication {

    public static void main(String[] args) {
        SpringApplication.run(CymcpApplication.class, args);
    }

    @Bean
    public ToolCallbackProvider mathTools(MathTool mathTool) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(mathTool)
                .build();
    }

}
