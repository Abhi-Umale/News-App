package com.example.newsapp.data.repository

import com.example.newsapp.data.network.ApiService
import com.example.newsapp.domain.model.Article
import com.example.newsapp.domain.repository.GetNewsArticleRepo
import com.example.newsapp.mappers.toDomain
import com.example.newsapp.utils.SafeApiRequest
import javax.inject.Inject

class GetNewsArticleRepoImpl @Inject constructor(private val apiService: ApiService):
    GetNewsArticleRepo, SafeApiRequest() {
    override suspend fun getNewsArticles(category: String?, query: String?): List<Article> {
        val response = safeApiRequest { apiService.getNewsArticles(category = category, query = query) }
        return response?.articles?.toDomain() ?: emptyList()
    }
}