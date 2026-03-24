package com.zcy.cymcp.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

/**
 *
 * @author SN78039
 */
@Service
public class MathTool {
    @Tool(description = "执行加法运算，计算两个数的和")
    public double add(@ToolParam(description = "第一个数") double a,
                      @ToolParam(description = "第二个数") double b) {
        return a + b;
    }

    @Tool(description = "执行减法运算，计算两个数的差")
    public double subtract(@ToolParam(description = "被减数") double a,
                           @ToolParam(description = "减数") double b) {
        return a - b;
    }

    @Tool(description = "执行乘法运算，计算两个数的积")
    public double multiply(@ToolParam(description = "第一个数") double a,
                           @ToolParam(description = "第二个数") double b) {
        return a * b;
    }

    @Tool(description = "执行除法运算，计算两个数的商")
    public double divide(@ToolParam(description = "被除数") double a,
                         @ToolParam(description = "除数") double b) {
        if (b == 0) {
            throw new IllegalArgumentException("除数不能为0");
        }
        return a / b;
    }
}
