package com.kashtakala.app.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.kashtakala.app.models.Quote;

import java.util.List;

@Dao
public interface QuoteDao {

    @Insert
    void insertQuote(Quote quote);

    @Delete
    void deleteQuote(Quote quote);

    @Query("SELECT * FROM quotes ORDER BY timestamp DESC")
    LiveData<List<Quote>> getAllQuotes();

    @Query("SELECT * FROM quotes WHERE id = :id")
    Quote getQuoteById(int id);
}
