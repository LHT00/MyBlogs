package com.example.myblogs.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.myblogs.entity.Article;
import com.example.myblogs.mapper.ArticleMapper;
import com.example.myblogs.service.ArticleService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;

/**
 * 文章服务实现类
 */
@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {
    @Override
    @Cacheable(value = "articleList", key = "#page + '-' + #size")
    public IPage<Article> pageArticles(int page, int size) {
        return baseMapper.selectPage(new Page<>(page, size), null);
    }
    
    @Override
    @Cacheable(value = "articleList", key = "#authorId + '-' + #page + '-' + #size")
    public IPage<Article> pageArticlesByAuthorId(Long authorId, int page, int size) {
        return baseMapper.selectPage(new Page<>(page, size), 
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Article>()
                        .eq(Article::getAuthorId, authorId));
    }
    
    @Override
    @Cacheable(value = "article", key = "#id")
    public Article getArticleById(Long id) {
        return baseMapper.selectById(id);
    }
    
    @Override
    @CacheEvict(value = {"article", "articleList"}, allEntries = true)
    public boolean save(Article entity) {
        return super.save(entity);
    }
    
    @Override
    @CacheEvict(value = {"article", "articleList"}, allEntries = true)
    public boolean updateById(Article entity) {
        return super.updateById(entity);
    }


    @CacheEvict(value = {"article", "articleList"}, allEntries = true)
    public boolean removeById(Long id) {
        return super.removeById(id);
    }
}