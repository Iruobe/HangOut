package com.example.hangout;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class RegistrationPage extends AppCompatActivity {
    private FirebaseAuth mAuth;//shared instance of the FirebaseAuth object
    FirebaseFirestore db = FirebaseFirestore.getInstance();// Intitialize firebase firestore database
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_page);
        mAuth= FirebaseAuth.getInstance();// Initialize FirebaseAuth instance to handle user authentication tasks

        Button signupButton = (Button) findViewById(R.id.button);//Signup Button
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){signupButtonClicked(view);}
        });
    }

    @Override
    public void onStart() {
        super.onStart();
        // Check if user is signed in (non-null) and update UI accordingly.
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if(currentUser != null){
            //User is signed in use an intent to move to another activity
//            Intent intent = new Intent(RegistrationPage.this, CentralPage.class);
//            startActivity(intent);
        }
    }

    public void signup(String email, String password,String fullName, String location){
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            //Log.d("CustomerRegistration","createUserWithEmail:success");
                            FirebaseUser user = mAuth.getCurrentUser();
                            Toast.makeText(RegistrationPage.this, "Authentication success. Use an intent to move to a new activity", Toast.LENGTH_SHORT).show(); ////////////ASK IN LAB
                            //Handymen details to be added to database
                            //Map Storing the retrieved data from UI and handyman input
                            Map<String, Object> users = new HashMap<>();
                            users.put("Full Name", fullName);
                            users.put("Email", email);
                            users.put("Location", location);
                            for (int i=1;i<=3;i++){
                                users.put("Availibility"+String.valueOf(i),"null");
                            }

                            // Add a new document with full name as ID
                            db.collection("HangoutUsers").document(fullName)
                                    .set(users).addOnSuccessListener(new OnSuccessListener<Void>() {
                                        @Override
                                        public void onSuccess(Void unused) {
                                            Log.d("RegistrationPage","DocumentSnapshot successfully written!");
                                        }
                                    })

                                    .addOnFailureListener(new OnFailureListener() {
                                        @Override
                                        public void onFailure(@org.checkerframework.checker.nullness.qual.NonNull Exception e) {
                                            Log.w("RegistrationPage", "Error adding document", e);
                                        }
                                    });

                            //user has been signed in, use an intent to move to the next activity
                            Intent intent = new Intent(RegistrationPage.this, CentralPage.class);
                            startActivity(intent);

                        } else {// If sign in fails, display a message to the user.
                            Log.w("RegistrationPage","createUserWithEmail:failure", task.getException());
                            Toast.makeText(RegistrationPage.this, "Authentication failed.",Toast.LENGTH_SHORT).show(); ////////////ASK IN LAB
                        }
                    }
                });
    }

    //Method called when signup button clicked.
    public void signupButtonClicked(View view){
        EditText email = findViewById(R.id.editTextTextEmailAddress);
        EditText password = findViewById(R.id.editTextTextPassword);
        //User details
        EditText FullName = findViewById(R.id.FullNameEditTextText);
        EditText Location = findViewById(R.id.LocationEditTextText);
        //Casting user input to string.Format to be added to database
        String sEmail = email.getText().toString();
        String sPassword = password.getText().toString();
        String FullNameInString = FullName.getText().toString();
        String LocationInString = Location.getText().toString();

        signup(sEmail, sPassword, FullNameInString, LocationInString);
    }

}