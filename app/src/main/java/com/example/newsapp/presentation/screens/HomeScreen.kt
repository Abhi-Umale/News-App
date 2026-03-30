package com.example.newsapp.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.newsapp.R
import com.example.newsapp.domain.model.Article
import com.example.newsapp.presentation.view_model.NewsViewModel
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: NewsViewModel = hiltViewModel(), navController: NavController) {

    val res = viewModel.article.value
    val focusManager = LocalFocusManager.current

    var searchText by remember { mutableStateOf("") }
    var selectedItem by remember { mutableStateOf("All") }
    var selectedArticle by remember { mutableStateOf<Article?>(null) }

    if (selectedArticle != null) {
        DetailScreen(article = selectedArticle!!, onBack = { selectedArticle = null }, navController )
    } else {
        val filterRows = listOf("All", "Business", "Entertainment", "General", "Health", "Science", "Sports", "Technology")

        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            "NEWS",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    },
                    navigationIcon = {
                        Icon(
                            painterResource(R.drawable.outline_grid_view_24),
                            contentDescription = "Menu",
                            modifier = Modifier
                                .size(45.dp)
                                .padding(8.dp),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    },
                    actions = {
                        Icon(
                            painterResource(R.drawable.baseline_notifications_24),
                            contentDescription = "Notification",
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier
                                .size(45.dp)
                                .padding(8.dp)
                        )
                    },
                    modifier = Modifier.background(MaterialTheme.colorScheme.onSurface)
                )
            }
        ) { paddingValues ->

            Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
                if (res.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                if (res.error.isNotEmpty()) {
                    Text(
                        text = res.error,
                        modifier = Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                res.data?.let { articles ->
                    ConstraintLayout(modifier = Modifier.fillMaxSize()) {
                        val (searchBar, latestNewsText, latestNewsRow, filterRow, mainColumn) = createRefs()

                        LazyColumn(modifier = Modifier.fillMaxSize()) {

                            item {
                                OutlinedTextField(
                                    value = searchText,
                                    onValueChange = { searchText = it },
                                    placeholder = { Text("Search News...") },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Default.Search,
                                            contentDescription = "Search Icon",
                                            modifier = Modifier.size(30.dp)
                                        )
                                    },
                                    trailingIcon = {
                                        IconButton(onClick = {
                                            viewModel.getNewsArticles(query = searchText)
                                            focusManager.clearFocus()
                                        }) {
                                            Icon(
                                                imageVector = Icons.Default.ArrowForward,
                                                contentDescription = "Search Icon",
                                                tint = MaterialTheme.colorScheme.background,
                                                modifier = Modifier.size(40.dp)
                                                    .clip(CircleShape)
                                                    .background(color = MaterialTheme.colorScheme.onBackground)
                                                    .padding(6.dp),
                                            )
                                        }
                                    },
                                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                                    keyboardActions = KeyboardActions(onSearch = {
                                        viewModel.getNewsArticles(query = searchText)
                                        focusManager.clearFocus()
                                    }),
                                    textStyle = TextStyle(
                                        color = MaterialTheme.colorScheme.surface,
                                        fontSize = 18.sp
                                    ),
                                    modifier = Modifier
                                        .constrainAs(searchBar) {
                                            top.linkTo(parent.top)
                                            start.linkTo(parent.start)
                                            end.linkTo(parent.end)
                                        }
                                        .padding(16.dp)
                                        .fillMaxWidth()
                                        .height(50.dp)
                                        .shadow(12.dp, RoundedCornerShape(25.dp), true),
                                    colors = TextFieldDefaults.colors(
                                        focusedIndicatorColor = Color.Transparent,
                                        unfocusedIndicatorColor = Color.Transparent,
                                        focusedContainerColor = MaterialTheme.colorScheme.background,
                                        unfocusedContainerColor = MaterialTheme.colorScheme.background
                                    ),
                                    shape = RoundedCornerShape(25.dp)
                                )
                                
                                Text(
                                    "Latest News",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.constrainAs(latestNewsText) {
                                        top.linkTo(searchBar.bottom)
                                        start.linkTo(parent.start)
                                    }
                                        .padding(vertical = 10.dp, horizontal = 16.dp)
                                )

                                //Filter row
                                LazyRow(
                                    modifier = Modifier.fillMaxWidth()
                                        .constrainAs(filterRow) {
                                            top.linkTo(latestNewsRow.bottom)
                                            start.linkTo(parent.start)
                                            end.linkTo(parent.end)
                                        }.padding(vertical = 10.dp)
                                ) {
                                    items(filterRows) { filterData ->
                                        TextButton(
                                            onClick = { 
                                                selectedItem = filterData
                                                val category = if (filterData == "All") null else filterData.lowercase()
                                                viewModel.getNewsArticles(category = category)
                                            },
                                            modifier = Modifier.padding(4.dp)
                                                .shadow(12.dp, RoundedCornerShape(16.dp), true),
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = if (selectedItem == filterData) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onSurface,
                                            ),
                                            shape = RoundedCornerShape(16.dp)
                                        ) {
                                            Text(
                                                filterData,
                                                fontSize = 18.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = if (selectedItem == filterData) Color.White else Color.Gray
                                            )
                                        }
                                    }
                                }
                            }
                            
                            items(articles) { article ->
                                NewsRow(article = article, onClick = { selectedArticle = article })
                            }
                        }
                    }
                }
            }
        }
    }
}