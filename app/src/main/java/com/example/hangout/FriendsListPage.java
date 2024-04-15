package com.example.hangout;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.SearchView;
import android.widget.TextView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.Vector;

public class FriendsListPage extends AppCompatActivity {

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
        View.OnClickListener textViewClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TextView textView = (TextView) v;
                String ClickedUserName = textView.getText().toString();
                Log.d("TextViewClick", "Clicked: " + textView.getText());
                AvailabilityDisplay(ClickedUserName);
            }
        };

        for (int i = 1; i <= 10; i++) {
            String textViewId = "textView" + i;
            int resId = getResources().getIdentifier(textViewId, "id", getPackageName());
            TextView textView = findViewById(resId);
            if (textView != null) {
                textView.setOnClickListener(textViewClickListener);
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


    //Function to check Availability
    private void AvailabilityDisplay(String Username) {
        Log.d("SearchButton", "Search Query: " + Username);
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        db.collection("HangoutUsers").document(Username).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                if (task.isSuccessful()) {
                    DocumentSnapshot document = task.getResult();
                    if (document.exists()) {
                        Vector<String> AvailabilityCache = new Vector<>();
                        // Loop to fetch each Availability field from the document
                        for (int count = 1; count <= 10; count++) {
                            String CountInString = String.valueOf(count);
                            String fieldName = "Availibility" + CountInString;
                            String AvailableDatesFromDatabase = document.getString(fieldName);
                            if (AvailableDatesFromDatabase != null) {
                                AvailabilityCache.add(AvailableDatesFromDatabase);
                            } else {
                                AvailabilityCache.add("Null"); // Add "Null" if the value is null
                            }
                        }

                        // Log the entire contents of the AvailabilityCache
                        Log.d("AvailabilityDisplay1", "Complete Availability Cache: " + AvailabilityCache);
                    } else {
                        Log.d("AvailabilityDisplay", "No such document");
                    }
                } else {
                    Log.d("FriendsListPage", "get failed with ", task.getException());
                }
            }
        });
    }


}