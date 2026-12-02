package com.example.powerup;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class HistoryActivity extends AppCompatActivity {

    ListView listView;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        listView = findViewById(R.id.listView);

        dbHelper = new DBHelper(this);

        SQLiteDatabase db =
                dbHelper.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM bill",
                        null);

        ArrayList<String> list =
                new ArrayList<>();

        ArrayList<Integer> idList =
                new ArrayList<>();

        while(cursor.moveToNext()) {

            idList.add(
                    cursor.getInt(0));

            String month =
                    cursor.getString(1);

            double finalCost =
                    cursor.getDouble(5);

            list.add(
                    month +
                            " - RM " +
                            String.format("%.2f",
                                    finalCost));
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        list);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Intent intent =
                            new Intent(
                                    HistoryActivity.this,
                                    DetailActivity.class);

                    intent.putExtra(
                            "id",
                            idList.get(position));

                    startActivity(intent);

                });
    }
}