package com.example.hangout;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SearchView;
import android.widget.TextView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.prolificinteractive.materialcalendarview.CalendarMode;
import com.prolificinteractive.materialcalendarview.DayViewDecorator;
import com.prolificinteractive.materialcalendarview.DayViewFacade;
import com.prolificinteractive.materialcalendarview.MaterialCalendarView;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.threeten.bp.LocalDate;
import org.threeten.bp.format.DateTimeFormatter;

import java.util.HashSet;
import java.util.Set;
import java.util.Vector;

public class FriendsListPage extends AppCompatActivity {
    public Vector<String> availabilityData = new Vector<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_friends_list_page);
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        db.collection("HangoutUsers").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                if (task.isSuccessful()) {
                    // User list Cache
                    Vector<String> Users = new Vector<>();
                    for (QueryDocumentSnapshot document : task.getResult()) {
                        String fullname = document.getString("Full Name");
                        Users.add(fullname);
                    }
                    // Update UI after collecting all users
                    runOnUiThread(() -> {
                        for (int counter = 1; counter <= 10; counter++) {
                            String textViewID = "textView" + counter;
                            int resID = getResources().getIdentifier(textViewID, "id", getPackageName());
                            TextView ScrollAreaTextView = findViewById(resID);

                            if (counter <= Users.size()) {
                                ScrollAreaTextView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
                                ScrollAreaTextView.setText(Users.get(counter - 1));
                            } else {
                                ScrollAreaTextView.setVisibility(View.GONE);
                            }
                        }
                    });

                } else {
                    Log.d("FriendsListPage", "get failed with ", task.getException());
                }

            }
        });

        //SearchView and searchButton ids
        SearchView searchView = findViewById(R.id.searchView);
        Button searchButton = findViewById(R.id.SearchButton);

        //OnClickListener for search button
        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Retrieve the query text from the SearchView
                String InputedSearchString = searchView.getQuery().toString();
                // Call the DatabaseSearch function with the search string
                DatabaseSearch(InputedSearchString);
            }
        });

        //onclick listener for displayed names
//        View.OnClickListener textViewClickListener = new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                TextView textView = (TextView) v;
//                String ClickedUserName = textView.getText().toString();
//                availabilityData=AvailabilityDisplay(ClickedUserName);
//                showCalendarDialog(v.getContext(),availabilityData);
//                Log.d("AvailibilityData", "Contents: " + availabilityData);
//            }
//        };
//
//        for (int i = 1; i <= 10; i++) {
//            String textViewId = "textView" + i;
//            int resId = getResources().getIdentifier(textViewId, "id", getPackageName());
//            TextView textView = findViewById(resId);
//            if (textView != null) {
//                textView.setOnClickListener(textViewClickListener);
//            }
//        }
        // Set onClick listener for each TextView
        for (int i = 1; i <= 10; i++) {
            String textViewId = "textView" + i;
            int resId = getResources().getIdentifier(textViewId, "id", getPackageName());
            TextView textView = findViewById(resId);
            if (textView != null) {
                textView.setOnClickListener(v -> {
                    String ClickedUserName = ((TextView) v).getText().toString();
                    AvailabilityDisplay(ClickedUserName, new AvailabilityCallback() {
                        @Override
                        public void onAvailabilityFetched(Vector<String> availabilityData) {
                            showCalendarDialog(v.getContext(), availabilityData);
                            Log.d("AvailibilityData", "Contents: " + availabilityData);
                        }
                    });
                });
            }
        }
    }

    //DatabaseSearch function that processes the search string input
    private void DatabaseSearch(String searchString) {
        Log.d("SearchButton", "Search Query: " + searchString);
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("HangoutUsers").document(searchString).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@androidx.annotation.NonNull Task<DocumentSnapshot> task) {
                if (task.isSuccessful()) {
                    DocumentSnapshot document = task.getResult();
                    String fullname = document.getString("Email");
                    Log.d("SearchButton", "Search Query Success: " + fullname);


                } else {
                    Log.d("FriendsListPage", "get failed with ", task.getException());
                }
            }

        });

    }

    //to populate a
    public interface AvailabilityCallback {
        void onAvailabilityFetched(Vector<String> availabilityData); //availabilityData
    }


    //Function to check Availability
//     public Vector<String> AvailabilityDisplay(String Username) {
//        Log.d("SearchButton", "Search Query: " + Username);
//        FirebaseFirestore db = FirebaseFirestore.getInstance();
//        Vector<String> AvailabilityCache = new Vector<>();
//
//        db.collection("HangoutUsers").document(Username).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
//            @Override
//            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
//                if (task.isSuccessful()) {
//                    DocumentSnapshot document = task.getResult();
//                    if (document.exists()) {
//
//                        // Loop to fetch each Availability field from the document
//                        for (int count = 1; count <= 10; count++) {
//                            String CountInString = String.valueOf(count);
//                            String fieldName = "Availibility" + CountInString;//typo in name but its the same with the name in the database
//                            String AvailableDatesFromDatabase = document.getString(fieldName);
//                            if (AvailableDatesFromDatabase != null) {
//                                AvailabilityCache.add(AvailableDatesFromDatabase);
//                            } else {
//                                AvailabilityCache.add("Null"); // Add "Null" if the value is null
//                            }
//                        }
//
//                        // Log the entire contents of the AvailabilityCache
//                        Log.d("AvailabilityDisplay1", "Complete Availability Cache: " + AvailabilityCache);
//
//                    } else {
//                        Log.d("AvailabilityDisplay", "No such document");
//                    }
//                } else {
//                    Log.d("FriendsListPage", "get failed with ", task.getException());
//                }
//            }
//        });
//        return AvailabilityCache;
//    }
    public void AvailabilityDisplay(String Username, AvailabilityCallback callback) {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("HangoutUsers").document(Username).get().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                DocumentSnapshot document = task.getResult();
                if (document.exists()) {
                    Vector<String> AvailabilityCache = new Vector<>();
                    for (int count = 1; count <= 10; count++) {
                        String fieldName = "Availibility" + count;
                        String availableDate = document.getString(fieldName);
                        AvailabilityCache.add(availableDate != null ? availableDate : "Null");
                    }
                    Log.d("AvailabilityDisplay", "Complete Availability Cache: " + AvailabilityCache);
                    callback.onAvailabilityFetched(AvailabilityCache);
                } else {
                    Log.d("AvailabilityDisplay", "No such document");
                }
            } else {
                Log.d("FriendsListPage", "Error fetching document: ", task.getException());
            }
        });
    }



//    public void showCalendarDialog(Context context,Vector<String> dates ) {
//        Dialog dialog = new Dialog(context);
//        dialog.setContentView(R.layout.calendar_dialog_box); // Make sure you have this layout file
//
//        MaterialCalendarView calendarView = dialog.findViewById(R.id.calendarView);
//        calendarView.setSelectionMode(MaterialCalendarView.SELECTION_MODE_NONE);
//        calendarView.state().edit()
//                .setCalendarDisplayMode(CalendarMode.WEEKS)
//                .commit();
//
//        if (calendarView == null) {
//            // create programmatically
//            calendarView = new MaterialCalendarView(context);
//            calendarView.setSelectionMode(MaterialCalendarView.SELECTION_MODE_NONE);
//            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
//                    LinearLayout.LayoutParams.MATCH_PARENT,
//                    LinearLayout.LayoutParams.MATCH_PARENT
//            );
//            dialog.addContentView(calendarView, layoutParams);
//        }
//
//        dialog.show();
//    }

    //Version 2
    public void showCalendarDialog(Context context, Vector<String> dates) {
        Dialog dialog = new Dialog(context);
        dialog.setContentView(R.layout.calendar_dialog_box); // Make sure you have this layout file

        MaterialCalendarView calendarView = dialog.findViewById(R.id.calendarView);
        if (calendarView == null) {
            calendarView = new MaterialCalendarView(context);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.MATCH_PARENT
            );
            dialog.addContentView(calendarView, layoutParams);
        }

        // Convert strings to CalendarDay and highlight them
        Set<CalendarDay> daysToHighlight = new HashSet<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (String dateStr : dates) {
            if (dateStr != null && !dateStr.equalsIgnoreCase("null")) {
                try {
                    LocalDate date = LocalDate.parse(dateStr, formatter);
                    daysToHighlight.add(CalendarDay.from(date));
                } catch (Exception e) {
                    // Handle parsing errors if needed
                }
            }
        }

        calendarView.addDecorator(new DayViewDecorator() {
            @Override
            public boolean shouldDecorate(CalendarDay day) {
                return daysToHighlight.contains(day);
            }

            @Override
            public void decorate(DayViewFacade view) {
                view.setBackgroundDrawable(new ColorDrawable(0x66FF6666)); // Light red color in ARGB format
            }
        });

        calendarView.setSelectionMode(MaterialCalendarView.SELECTION_MODE_NONE);
        calendarView.state().edit()
                .setCalendarDisplayMode(CalendarMode.WEEKS)
                .commit();

        dialog.show();

    }


}