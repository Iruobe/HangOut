package com.example.hangout;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.prolificinteractive.materialcalendarview.DayViewDecorator;
import com.prolificinteractive.materialcalendarview.DayViewFacade;
import com.prolificinteractive.materialcalendarview.MaterialCalendarView;
import com.prolificinteractive.materialcalendarview.OnDateSelectedListener;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.jakewharton.threetenabp.AndroidThreeTen;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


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
        //calendarView.addDecorator(new HighlightDecorator());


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
                int counter = 0;
                // Log each selected date
                for (CalendarDay day : selectedDates) {
                    counter++;
                    Log.d("SelectedDate", day.getDate().toString());
                    //addingDatesToDatabase(day);
                    FirebaseFirestore db = FirebaseFirestore.getInstance();
                    //String dateinString = day.toString();//Format needs to be changed
                    //String dateString = dateinString.substring(dateinString.indexOf("{") + 1, dateinString.indexOf("}"));// Extract the date part from the CalendarDay string with correct format
                    db.collection("HangoutUsers").document("bobe1").update("Availibility"+String.valueOf(counter), day.getDate().toString())
                            .addOnSuccessListener(new OnSuccessListener<Void>() {
                                @Override
                                public void onSuccess(Void aVoid) {
                                    Log.d("MainActivity", "DocumentSnapshot successfully updated!");
                                }
                            })
                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    Log.w("MainActivity", "Error updating document", e);
                                }
                            });
                }
            }
        });

        //OnClickLister for page change for friends button
        Button friends = findViewById(R.id.FriendsButton);
        friends.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Intent intent = new Intent(CentralPage.this, FriendsListPage.class);
                startActivity(intent);
            }
        });

    }



    public static class HighlightDecorator implements DayViewDecorator {
        private final int color = 0xFFFF0000; // ARGB format, equivalent to #FF0000 for red.

        @Override
        public boolean shouldDecorate(CalendarDay day) {
            return day.getDay() == 1 || day.getDay() == 2 || day.getDay() == 3;
        }

        @Override
        public void decorate(DayViewFacade view) {
            view.setBackgroundDrawable(new ColorDrawable(color));
        }
    }



//    public void addingDatesToDatabase(CalendarDay day){
//        FirebaseFirestore db = FirebaseFirestore.getInstance();
//        String dateinString = day.toString();//Format needs to be changed
//        String dateString = dateinString.substring(dateinString.indexOf("{") + 1, dateinString.indexOf("}"));// Extract the date part from the CalendarDay string with correct format
//
//        for(int counter =1;counter <=3; counter++){
//            db.collection("HangoutUsers").document("bobe1").update("Availibility"+String.valueOf(counter), dateString)
//                    .addOnSuccessListener(new OnSuccessListener<Void>() {
//                        @Override
//                        public void onSuccess(Void aVoid) {
//                            Log.d("MainActivity", "DocumentSnapshot successfully updated!");
//                        }
//                    })
//                    .addOnFailureListener(new OnFailureListener() {
//                        @Override
//                        public void onFailure(@NonNull Exception e) {
//                            Log.w("MainActivity", "Error updating document", e);
//                        }
//                    });
//        }
//    }


}