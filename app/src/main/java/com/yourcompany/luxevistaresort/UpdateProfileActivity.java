package com.yourcompany.luxevistaresort;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class UpdateProfileActivity extends AppCompatActivity {

    EditText editName, editPhone, editPreferences;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_profile);

        editName = findViewById(R.id.editName);
        editPhone = findViewById(R.id.editPhone);
        editPreferences = findViewById(R.id.editPreferences);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String name = editName.getText().toString();
            String phone = editPhone.getText().toString();
            String pref = editPreferences.getText().toString();

            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("users").child("user@example.com".replace(".", "_"));
            ref.child("name").setValue(name);
            ref.child("phone").setValue(phone);
            ref.child("preferences").setValue(pref);

            Toast.makeText(this, "✅ Profile updated!", Toast.LENGTH_SHORT).show();
        });
    }
}
