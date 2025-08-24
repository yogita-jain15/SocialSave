package com.example.socialsave.database;

import android.provider.BaseColumns;

public final class CategoryContract {

    private CategoryContract() {}

    public static class CategoryEntry implements BaseColumns {
        public static final String TABLE_NAME = "categories";
        public static final String COLUMN_NAME = "name";
    }

    public static class LinkEntry implements BaseColumns {
        public static final String TABLE_NAME = "links";
        public static final String COLUMN_CATEGORY_ID = "category_id";
        public static final String COLUMN_LINK = "link";
        public static final String COLUMN_NOTE = "note";
        public static final String COLUMN_TIMESTAMP = "timestamp";
    }
}

