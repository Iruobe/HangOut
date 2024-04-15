package com.example.hangout;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.TextView;
import android.widget.Toast;

import com.prolificinteractive.materialcalendarview.MaterialCalendarView;
import com.prolificinteractive.materialcalendarview.OnDateSelectedListener;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.jakewharton.threetenabp.AndroidThreeTen;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;


public class CentralPage extends AppCompatActivity {
    // Define a list to store selected dates
    List<CalendarDay> selectedDates = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_central_page);
        AndroidThreeTen.init(this);

        // Initialize the MaterialCalendarView
        MaterialCalendarView calendarView = findViewById(R.id.calendarView);



        // Set up the OnDateSelectedListener
        calendarView.setOnDateChangedListener(new OnDateSelectedListener() {
            @Override
            public void onDateSelected(@NonNull MaterialCalendarView widget, @NonNull CalendarDay date, boolean selected) {
                if (selected) {
                    // Add the date to selectedDates if it's not already included
                    if (!selectedDates.contains(date)) {
                        selectedDates.add(date);
                    }
                } else {
                    // Remove the date from selectedDates if it gets deselected
                    selectedDates.remove(date);
                }
            }
        });

        //button to process and log the selected dates
        Button buttonConfirmSelection = findViewById(R.id.button);

        buttonConfirmSelection.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Log each selected date
                for (CalendarDay day : selectedDates) {
                    Log.d("SelectedDate", day.getDate().toString());
                }
            }
        });

        //OnClickLister for page change for friends button
        TextView customerRegistration = findViewById(R.id.FriendsButton);
        customerRegistration.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Intent intent = new Intent(CentralPage.this, FriendsListPage.class);
                startActivity(intent);
            }
        });

    }
}