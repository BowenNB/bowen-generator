package com.bowen.model;

import lombok.Data;

/**
 * 静态模板配置类
 */
@Data

public class MainTemplateConfig {
    /**
     * 作者
     */
    private String author;

    /**
     * 输出信息
     */
    private String outputText;

    /**
     * 是否循环（开关）
     */
    private boolean loop;
}
