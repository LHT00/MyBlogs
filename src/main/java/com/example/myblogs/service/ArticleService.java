package com.example.myblogs.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.myblogs.entity.Article;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * 文章服务接口
 */
public interface ArticleService extends IService<Article> {
    /**
     * 分页查询文章列表
     * @param page 当前页码
     * @param size 每页大小
     * @return 分页结果
     */
    IPage<Article> pageArticles(int page, int size);
    
    /**
     * 根据作者ID分页查询文章
     * @param authorId 作者ID
     * @param page 当前页码
     * @param size 每页大小
     * @return 分页结果
     */
    IPage<Article> pageArticlesByAuthorId(Long authorId, int page, int size);
    
    /**
     * 根据ID获取文章详情
     * @param id 文章ID
     * @return 文章详情
     */
    Article getArticleById(Long id);
}