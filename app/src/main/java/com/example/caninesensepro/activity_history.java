package com.example.caninesensepro;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;

import java.util.ArrayList;
import java.util.HashMap;

public class activity_history extends AppCompatActivity {

    LineChart lineChartHistory;
    Spinner spinnerDate;
    TextView tvSensorInfo;
    LinearLayout daysLabelsLayout;

    HashMap<String, ArrayList<Entry>> dateDataMap = new HashMap<>();
    HashMap<String, String> dateInfoMap = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        lineChartHistory = findViewById(R.id.lineChartHistory);
        spinnerDate = findViewById(R.id.spinnerDate);
        tvSensorInfo = findViewById(R.id.tvSensorInfo);
        daysLabelsLayout = findViewById(R.id.daysLabelsLayout);

        initSampleData();
        setupSpinner();
        addDayLabels();
    }

    private void initSampleData() {
        ArrayList<Entry> entries1 = new ArrayList<>();
        entries1.add(new Entry(1, 80));
        entries1.add(new Entry(2, 85));
        entries1.add(new Entry(3, 78));
        entries1.add(new Entry(4, 90));
        dateDataMap.put("12 Sep 2025", entries1);
        dateInfoMap.put("12 Sep 2025", "HR: 80-90 | Temp: 36-38°C | Emotion: Calm");

        ArrayList<Entry> entries2 = new ArrayList<>();
        entries2.add(new Entry(1, 75));
        entries2.add(new Entry(2, 82));
        entries2.add(new Entry(3, 88));
        entries2.add(new Entry(4, 85));
        dateDataMap.put("13 Sep 2025", entries2);
        dateInfoMap.put("13 Sep 2025", "HR: 75-88 | Temp: 36.5-37.5°C | Emotion: Alert");
    }

    private void setupSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new ArrayList<>(dateDataMap.keySet()));
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDate.setAdapter(adapter);

        spinnerDate.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedDate = (String) parent.getItemAtPosition(position);
                updateChart(selectedDate);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        if (!dateDataMap.isEmpty()) {
            String firstDate = new ArrayList<>(dateDataMap.keySet()).get(0);
            updateChart(firstDate);
        }
    }

    private void updateChart(String date) {
        ArrayList<Entry> entries = dateDataMap.get(date);
        if (entries == null) return;

        LineDataSet dataSet = new LineDataSet(entries, "Heart Rate (bpm)");
        dataSet.setColor(0xFFFF9800); // bright orange line
        dataSet.setValueTextColor(0xFFFFFFFF); // white text
        dataSet.setLineWidth(3f);
        dataSet.setCircleColor(0xFFFF9800);
        dataSet.setCircleRadius(5f);
        dataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER); // smooth curve

        LineData lineData = new LineData(dataSet);
        lineChartHistory.setData(lineData);
        lineChartHistory.getDescription().setEnabled(false);
        lineChartHistory.getLegend().setTextColor(0xFFFFFFFF);
        lineChartHistory.getXAxis().setTextColor(0xFFFFFFFF);
        lineChartHistory.getAxisLeft().setTextColor(0xFFFFFFFF);
        lineChartHistory.getAxisRight().setTextColor(0xFFFFFFFF);
        lineChartHistory.invalidate();

        tvSensorInfo.setText(dateInfoMap.get(date));
    }

    private void addDayLabels() {
        daysLabelsLayout.removeAllViews();
        for (String date : dateDataMap.keySet()) {
            TextView dayLabel = new TextView(this);
            dayLabel.setText(date);
            dayLabel.setTextColor(0xFF004D4D);
            dayLabel.setGravity(android.view.Gravity.CENTER);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f // weight = 1 for equal spacing
            );
            dayLabel.setLayoutParams(params);
            daysLabelsLayout.addView(dayLabel);
        }
    }
}
