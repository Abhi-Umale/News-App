package com.example.newsapp.domain.repository

import com.example.newsapp.domain.model.Article

interface GetNewsArticleRepo {

    suspend fun getNewsArticles(category: String?, query: String?): List<Article>
}