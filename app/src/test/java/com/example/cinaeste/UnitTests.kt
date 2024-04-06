package com.example.cinaeste

import com.example.cinaeste.MovieRepository.getFavoriteMovies
import org.junit.Assert.assertEquals
import org.hamcrest.CoreMatchers.`is` as Is
import org.hamcrest.MatcherAssert.*
import org.hamcrest.Matchers.hasItem
import org.hamcrest.Matchers.not
import org.hamcrest.beans.HasPropertyWithValue.hasProperty
import org.junit.Test

class UnitTests {
    @Test
    fun testGetFavoriteMovies(){
        val movies = getFavoriteMovies()
        assertEquals(movies.size, 4)
        assertThat(movies, hasItem<Movie>(hasProperty("title", Is("Romeo + Juliet"))))
        assertThat(movies, not(hasItem<Movie>(hasProperty("title", Is("Semper Fi")))))
    }
}