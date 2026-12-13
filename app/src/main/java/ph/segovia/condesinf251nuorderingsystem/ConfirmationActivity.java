package ph.segovia.condesinf251nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        TextView txtStatus = findViewById(R.id.txtStatus);
        TextView txtConfirmedName = findViewById(R.id.txtConfirmedName);
        TextView txtShareSummary = findViewById(R.id.txtShareSummary);
        Button btnHome = findViewById(R.id.btnHome);

        String fullName = getIntent().getStringExtra("fullName");
        String address = getIntent().getStringExtra("address");
        String email = getIntent().getStringExtra("email");
        String contactNo = getIntent().getStringExtra("contactNo");

        if (fullName == null || fullName.isEmpty()) fullName = "Juan Dela Cruz";
        if (address == null || address.isEmpty()) address = "1234 Cavite st. Manila";
        if (email == null || email.isEmpty()) email = "Jdelacruz@gmail.com";
        if (contactNo == null || contactNo.isEmpty()) contactNo = "09912345678";

        txtStatus.setText("✓ Registration complete");
        txtConfirmedName.setText(fullName);

        final String summaryText = "Registration complete\n"
                + "Name: " + fullName + "\n"
                + "Address: " + address + "\n"
                + "Email: " + email + "\n"
                + "Contact No.: " + contactNo;

        txtShareSummary.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, summaryText);
            startActivity(Intent.createChooser(shareIntent, "Share summary"));
        });

        btnHome.setOnClickListener(v -> {
            Intent homeIntent = new Intent(ConfirmationActivity.this, MainActivity.class);
            homeIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(homeIntent);
            finish();
        });
    }
}