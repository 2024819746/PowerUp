package com.example.powerup;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    TextView tvDetail;
    Button btnDelete;

    DBHelper dbHelper;

    int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvDetail =
                findViewById(R.id.tvDetail);

        btnDelete =
                findViewById(R.id.btnDelete);

        dbHelper =
                new DBHelper(this);

        id =
                getIntent().getIntExtra(
                        "id",
                        -1);

        SQLiteDatabase db =
                dbHelper.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM bill WHERE id=?",
                        new String[]{
                                String.valueOf(id)
                        });

        if(cursor.moveToFirst()){

            String month =
                    cursor.getString(1);

            double unit =
                    cursor.getDouble(2);

            double rebate =
                    cursor.getDouble(3);

            double finalCost =
                    cursor.getDouble(5);

            tvDetail.setText(
                    "Month : " + month +
                            "\nUnit : " + unit +
                            "\nRebate : " + rebate +
                            "%" +
                            "\nFinal Cost : RM " +
                            String.format("%.2f",
                                    finalCost));
        }

        btnDelete.setOnClickListener(v -> {

            dbHelper.deleteBill(id);

            Toast.makeText(
                            this,
                            "Record Deleted",
                            Toast.LENGTH_SHORT)
                    .show();

            finish();
        });
    }
}