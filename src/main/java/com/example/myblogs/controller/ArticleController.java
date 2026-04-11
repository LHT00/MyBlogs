package com.example.myblogs.controller;

import com.example.myblogs.config.JwtUtils;
import com.example.myblogs.dto.ArticleRequest;
import com.example.myblogs.entity.Article;
import com.example.myblogs.response.ApiResponse;
import com.example.myblogs.service.ArticleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

/**
 * 文章控制器
 */
@RestController
@RequestMapping("/api/articles")
@Tag(name = "文章接口", description = "文章的增删改查相关接口")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    /**
     * 获取文章列表（分页）
     * @param page 当前页码
     * @param size 每页大小
     * @return 文章列表
     */
    @GetMapping
    @Operation(summary = "获取文章列表", description = "分页获取文章列表，默认每页10条")
    public ApiResponse<?> getArticles(
            @Parameter(description = "页码，默认1") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "每页数量，默认10") @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.success(articleService.pageArticles(page, size));
    }

    /**
     * 获取文章详情
     * @param id 文章ID
     * @return 文章详情
     */
    @GetMapping("/{id}")
    @Operation(summary = "获取文章详情", description = "根据文章ID获取文章详细信息")
    public ApiResponse<?> getArticle(@Parameter(description = "文章ID") @PathVariable Long id) {
        Article article = articleService.getArticleById(id);
        if (article == null) {
            return ApiResponse.error(404, "文章不存在");
        }
        return ApiResponse.success(article);
    }

    /**
     * 创建文章
     * @param articleRequest 文章请求
     * @param request HttpServletRequest
     * @return 创建结果
     */
    @PostMapping
    @Operation(summary = "创建文章", description = "创建新文章，需要登录认证")
    public ApiResponse<?> createArticle(
            @Parameter(description = "文章请求体") @Validated @RequestBody ArticleRequest articleRequest,
            @Parameter(description = "HTTP请求对象") HttpServletRequest request) {
        // 从请求头中获取JWT令牌
        String authorizationHeader = request.getHeader("Authorization");
        String token = authorizationHeader.substring(7);

        // 从令牌中获取用户ID
        Long userId = JwtUtils.getUserIdFromToken(token);

        // 创建文章
        Article article = new Article();
        article.setTitle(articleRequest.getTitle());
        article.setContent(articleRequest.getContent());
        article.setAuthorId(userId);

        // 保存文章
        articleService.save(article);

        return ApiResponse.success(article);
    }

    /**
     * 更新文章
     * @param id 文章ID
     * @param articleRequest 文章请求
     * @param request HttpServletRequest
     * @return 更新结果
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新文章", description = "更新文章内容，需要登录认证且必须是文章作者")
    public ApiResponse<?> updateArticle(
            @Parameter(description = "文章ID") @PathVariable Long id,
            @Parameter(description = "文章请求体") @Validated @RequestBody ArticleRequest articleRequest,
            @Parameter(description = "HTTP请求对象") HttpServletRequest request) {
        // 从请求头中获取JWT令牌
        String authorizationHeader = request.getHeader("Authorization");
        String token = authorizationHeader.substring(7);

        // 从令牌中获取用户ID
        Long userId = JwtUtils.getUserIdFromToken(token);

        // 查找文章
        Article article = articleService.getArticleById(id);
        if (article == null) {
            return ApiResponse.error(404, "文章不存在");
        }

        // 检查是否是文章作者
        if (!article.getAuthorId().equals(userId)) {
            return ApiResponse.error(403, "无权修改此文章");
        }

        // 更新文章
        article.setTitle(articleRequest.getTitle());
        article.setContent(articleRequest.getContent());

        // 保存更新
        articleService.updateById(article);

        return ApiResponse.success(article);
    }

    /**
     * 删除文章
     * @param id 文章ID
     * @param request HttpServletRequest
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除文章", description = "删除文章，需要登录认证且必须是文章作者")
    public ApiResponse<?> deleteArticle(
            @Parameter(description = "文章ID") @PathVariable Long id,
            @Parameter(description = "HTTP请求对象") HttpServletRequest request) {
        // 从请求头中获取JWT令牌
        String authorizationHeader = request.getHeader("Authorization");
        String token = authorizationHeader.substring(7);

        // 从令牌中获取用户ID
        Long userId = JwtUtils.getUserIdFromToken(token);

        // 查找文章
        Article article = articleService.getArticleById(id);
        if (article == null) {
            return ApiResponse.error(404, "文章不存在");
        }

        // 检查是否是文章作者
        if (!article.getAuthorId().equals(userId)) {
            return ApiResponse.error(403, "无权删除此文章");
        }

        // 删除文章
        articleService.removeById(id);

        return ApiResponse.success("删除成功");
    }
}
