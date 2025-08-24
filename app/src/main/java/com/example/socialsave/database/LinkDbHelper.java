package com.example.socialsave.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class LinkDbHelper extends SQLiteOpenHelper {

    // Database Name and Version
    private static final String DATABASE_NAME = "links.db";
    private static final int DATABASE_VERSION = 1;

    // SQL statement to create the links table
    private static final String SQL_CREATE_LINK_TABLE =
            "CREATE TABLE links (" +
                    "_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "category_name TEXT NOT NULL, " +
                    "link TEXT NOT NULL, " +
                    "note TEXT" +
                    ");";

    public LinkDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_LINK_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop the old table if it exists and recreate
        db.execSQL("DROP TABLE IF EXISTS links");
        onCreate(db);
    }

    public void deleteLink(String link) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("links", "link = ?", new String[]{link});
    }

    // Method to retrieve all links for a specific category
    public List<String> getLinksByCategory(String categoryName) {
        List<String> links = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                "links",                 // Table name
                new String[]{"link"},    // Columns to return
                "category_name = ?",     // WHERE clause
                new String[]{categoryName}, // WHERE argument (category)
                null, null, null);       // No group by, order by, or limit

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String link = cursor.getString(cursor.getColumnIndex("link"));
                links.add(link);
            }
            cursor.close();
        }

        return links;
    }
}