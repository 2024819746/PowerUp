package com.example.powerup;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context,
                "PowerUpDB",
                null,
                1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE bill (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "month TEXT," +
                        "unit REAL," +
                        "rebate REAL," +
                        "totalCharges REAL," +
                        "finalCost REAL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL(
                "DROP TABLE IF EXISTS bill");

        onCreate(db);
    }
    public void deleteBill(int id){

        SQLiteDatabase db =
                this.getWritableDatabase();

        db.delete(
                "bill",
                "id=?",
                new String[]{String.valueOf(id)});
    }
}