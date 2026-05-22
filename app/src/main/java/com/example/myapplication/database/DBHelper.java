package com.example.myapplication.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "school.db";
    public static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createClass = "CREATE TABLE " + DBConstant.CLASS.TABLE + " ("
                + DBConstant.CLASS.ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + DBConstant.CLASS.CODE + " TEXT UNIQUE, "
                + DBConstant.CLASS.NAME + " TEXT UNIQUE) ";

        db.execSQL(createClass);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
