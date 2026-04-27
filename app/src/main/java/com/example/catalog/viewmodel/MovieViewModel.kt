package com.example.catalog.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.catalog.model.Movie

class MovieViewModel : ViewModel() {

    private val _movies = MutableLiveData<List<Movie>>()
    val movies: LiveData<List<Movie>> get() = _movies

    init {
        loadMovies()
    }

    private fun loadMovies() {
        val movieList = listOf(
            Movie(1, "Побег из Шоушенка", "Бухгалтер Энди Дюфрейн обвинён в убийстве собственной жены и её любовника. Оказавшись в тюрьме Шоушенк, он сталкивается с жестокостью и беззаконием...", 9.3),
            Movie(2, "Крестный отец", "Криминальная сага, повествующая о нью-йоркской сицилийской мафиозной семье Корлеоне. Охватывает период 1945—1955 годов.", 9.2),
            Movie(3, "Темный рыцарь", "Бэтмен поднимает ставки в войне с криминалом. С помощью лейтенанта Джима Гордона и прокурора Харви Дента он намерен очистить улицы Готэма от преступности...", 9.0),
            Movie(4, "Криминальное чтиво", "Двое бандитов Винсент Вега и Джулс Винфилд ведут философские беседы в перерывах между разборками и решением проблем с должниками своего криминального босса...", 8.9),
            Movie(5, "Список Шиндлера", "Реальная история загадочного Оскара Шиндлера, члена нацистской партии, преуспевающего фабриканта, который спас во время Второй мировой войны почти 1200 евреев.", 8.9)
        )
        _movies.value = movieList
    }
}
