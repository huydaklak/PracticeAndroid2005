package com.example.myapplication.manager;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import com.example.myapplication.database.DBConstant;
import com.example.myapplication.database.DBHelper;

public class ClassManager {
    private DBHelper dbHelper;

    public ClassManager(Context context) {
        dbHelper = new DBHelper(context);
    }
    public long addClass(String classCode, String className){
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBConstant.CLASS.CODE, classCode);
        contentValues.put(DBConstant.CLASS.NAME, className);

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        long result = db.insert(DBConstant.CLASS.TABLE, null, contentValues);
//        db.close();

        return result;
    }
}
