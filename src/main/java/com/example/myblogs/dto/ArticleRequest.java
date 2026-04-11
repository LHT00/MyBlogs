package com.example.myblogs.dto;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 文章请求DTO
 */
@Data
public class ArticleRequest {
    /**
     * 文章标题
     */
    @NotBlank(message = "标题不能为空")
    @Size(min = 1, max = 200, message = "标题长度必须在1-200之间")
    private String title;

    /**
     * 文章内容
     */
    @NotBlank(message = "内容不能为空")
    private String content;
}
