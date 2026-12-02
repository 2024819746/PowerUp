package com.example.powerup;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    Spinner spMonth;
    EditText etUnit;
    SeekBar sbRebate;
    TextView tvResult;
    TextView tvRebate;
    Button btnCalculate;
    Button btnHistory;
    Button btnAbout;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



        spMonth = findViewById(R.id.spMonth);
        etUnit = findViewById(R.id.etUnit);
        sbRebate = findViewById(R.id.sbRebate);

        tvResult = findViewById(R.id.tvResult);
        tvRebate = findViewById(R.id.tvRebate);

        btnCalculate = findViewById(R.id.btnCalculate);
        btnHistory = findViewById(R.id.btnHistory);
        btnAbout = findViewById(R.id.btnAbout);


        sbRebate.setMax(5);

        dbHelper = new DBHelper(this);



            String[] months = {
                    "January",
                    "February",
                    "March",
                    "April",
                    "May",
                    "June",
                    "July",
                    "August",
                    "September",
                    "October",
                    "November",
                    "December"
            };

            ArrayAdapter<String> adapter =
                    new ArrayAdapter<>(
                            this,
                            android.R.layout.simple_spinner_item,
                            months);

            adapter.setDropDownViewResource(
                    android.R.layout.simple_spinner_dropdown_item);

            spMonth.setAdapter(adapter);

            sbRebate.setOnSeekBarChangeListener(
                    new SeekBar.OnSeekBarChangeListener() {

                        @Override
                        public void onProgressChanged(
                                SeekBar seekBar,
                                int progress,
                                boolean fromUser) {

                            tvRebate.setText(progress + "%");
                        }

                        @Override
                        public void onStartTrackingTouch(
                                SeekBar seekBar) {
                        }

                        @Override
                        public void onStopTrackingTouch(
                                SeekBar seekBar) {
                        }
                    });
        btnHistory.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            HistoryActivity.class);

            startActivity(intent);

        });

            btnAbout.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, AboutActivity.class);
                startActivity(intent);
        });

            btnCalculate.setOnClickListener(v -> {

                if (etUnit.getText().toString().isEmpty()) {

                    tvResult.setText(
                            "Please enter unit used");

                    return;
                }


                double unit =
                        Double.parseDouble(
                                etUnit.getText().toString());

                if(unit <= 0){

                    tvResult.setText("Please enter a valid usage.");
                    return;
                }

                if(unit > 1000){

                    tvResult.setText("Maximum usage is 1000 kWh.");
                    return;
                }

                double rebate =
                        sbRebate.getProgress();

                double totalCharges = 0;

                if(unit <= 200){

                    totalCharges =
                            unit * 0.218;

                }
                else if(unit <= 300){

                    totalCharges =
                            (200 * 0.218)
                                    +
                                    ((unit - 200) * 0.334);

                }
                else if(unit <= 600){

                    totalCharges =
                            (200 * 0.218)
                                    +
                                    (100 * 0.334)
                                    +
                                    ((unit - 300) * 0.516);

                }
                else if(unit <= 1000){

                    totalCharges =
                            (200 * 0.218)
                                    +
                                    (100 * 0.334)
                                    +
                                    (300 * 0.516)
                                    +
                                    ((unit - 600) * 0.546);
                }

                double finalCost =
                        totalCharges -
                                (totalCharges * rebate / 100);
                String month =
                        spMonth.getSelectedItem().toString();

                SQLiteDatabase db =
                        dbHelper.getWritableDatabase();

                ContentValues cv =
                        new ContentValues();

                cv.put("month", month);
                cv.put("unit", unit);
                cv.put("rebate", rebate);
                cv.put("totalCharges", totalCharges);
                cv.put("finalCost", finalCost);

                db.insert(
                        "bill",
                        null,
                        cv);

                Toast.makeText(
                                this,
                                "Record Saved",
                                Toast.LENGTH_SHORT)
                        .show();

                tvResult.setText(
                        "Total Charges: RM "
                                + String.format("%.2f", totalCharges)
                                +
                                "\nFinal Cost: RM "
                                + String.format("%.2f", finalCost)
                );
            });

        }
    }