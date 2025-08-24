package com.example.socialsave.database;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class CategoryDbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "categories.db";
    private static final int DATABASE_VERSION = 1;

    private static final String SQL_CREATE_CATEGORY_TABLE =
            "CREATE TABLE " + CategoryContract.CategoryEntry.TABLE_NAME + " (" +
                    CategoryContract.CategoryEntry._ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    CategoryContract.CategoryEntry.COLUMN_NAME + " TEXT NOT NULL);";

    public CategoryDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        final String SQL_CREATE_CATEGORIES_TABLE = "CREATE TABLE " +
                CategoryContract.CategoryEntry.TABLE_NAME + " (" +
                CategoryContract.CategoryEntry._ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                CategoryContract.CategoryEntry.COLUMN_NAME + " TEXT UNIQUE NOT NULL" + ")";

        // Create links table
        final String SQL_CREATE_LINKS_TABLE = "CREATE TABLE " +
                CategoryContract.LinkEntry.TABLE_NAME + " (" +
                CategoryContract.LinkEntry._ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                CategoryContract.LinkEntry.COLUMN_CATEGORY_ID + " INTEGER NOT NULL, " +
                CategoryContract.LinkEntry.COLUMN_LINK + " TEXT, " +
                CategoryContract.LinkEntry.COLUMN_NOTE + " TEXT, " +
                CategoryContract.LinkEntry.COLUMN_TIMESTAMP + " TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY(" + CategoryContract.LinkEntry.COLUMN_CATEGORY_ID + ") REFERENCES " +
                CategoryContract.CategoryEntry.TABLE_NAME + "(" + CategoryContract.CategoryEntry._ID + "))";

        db.execSQL(SQL_CREATE_CATEGORIES_TABLE);
        db.execSQL(SQL_CREATE_LINKS_TABLE);
        db.execSQL(SQL_CREATE_CATEGORY_TABLE);
    }
    public long insertLink(int categoryId, String link, String note) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(CategoryContract.LinkEntry.COLUMN_CATEGORY_ID, categoryId);
        values.put(CategoryContract.LinkEntry.COLUMN_LINK, link);
        values.put(CategoryContract.LinkEntry.COLUMN_NOTE, note);

        return db.insert(CategoryContract.LinkEntry.TABLE_NAME, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS categories");
        onCreate(db);
    }

    public List<String> getLinksByCategory(int categoryId) {
        List<String> linkList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM " + CategoryContract.LinkEntry.TABLE_NAME +
                " WHERE " + CategoryContract.LinkEntry.COLUMN_CATEGORY_ID + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(categoryId)});

        while (cursor.moveToNext()) {
            String link = cursor.getString(cursor.getColumnIndexOrThrow(CategoryContract.LinkEntry.COLUMN_LINK));
            String note = cursor.getString(cursor.getColumnIndexOrThrow(CategoryContract.LinkEntry.COLUMN_NOTE));
            linkList.add(link + " - " + note);
        }
        cursor.close();
        return linkList;
    }
}

