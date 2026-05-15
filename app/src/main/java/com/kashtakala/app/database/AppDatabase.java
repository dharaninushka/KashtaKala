package com.kashtakala.app.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.kashtakala.app.models.Quote;

@Database(entities = {Quote.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;

    public abstract QuoteDao quoteDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "kashta_kala_db"
            )
            .fallbackToDestructiveMigration()
            .build();
        }
        return instance;
    }
}
