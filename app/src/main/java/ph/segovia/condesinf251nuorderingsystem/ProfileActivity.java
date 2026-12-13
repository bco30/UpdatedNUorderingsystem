package ph.segovia.condesinf251nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        TextView txtProfileName = findViewById(R.id.txtProfileName);
        TextView txtProfileAddress = findViewById(R.id.txtProfileAddress);
        TextView txtProfileEmail = findViewById(R.id.txtProfileEmail);
        TextView txtProfileContact = findViewById(R.id.txtProfileContact);
        Button btnConfirm = findViewById(R.id.btnConfirm);

        String fullName = getIntent().getStringExtra("fullName");
        String address = getIntent().getStringExtra("address");
        String email = getIntent().getStringExtra("email");
        String contactNo = getIntent().getStringExtra("contactNo");

        if (fullName == null || fullName.isEmpty()) fullName = "Juan Dela Cruz";
        if (address == null || address.isEmpty()) address = "1234 Cavite st. Manila";
        if (email == null || email.isEmpty()) email = "Jdelacruz@gmail.com";
        if (contactNo == null || contactNo.isEmpty()) contactNo = "09912345678";

        txtProfileName.setText(fullName);
        txtProfileAddress.setText(address);
        txtProfileEmail.setText(email);
        txtProfileContact.setText(contactNo);

        final String finalName = fullName;
        final String finalAddress = address;
        final String finalEmail = email;
        final String finalContact = contactNo;

        btnConfirm.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, ConfirmationActivity.class);
            intent.putExtra("fullName", finalName);
            intent.putExtra("address", finalAddress);
            intent.putExtra("email", finalEmail);
            intent.putExtra("contactNo", finalContact);
            startActivity(intent);
        });
    }
}