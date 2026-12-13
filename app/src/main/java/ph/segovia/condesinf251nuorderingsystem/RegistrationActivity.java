package ph.segovia.condesinf251nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class RegistrationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_registration);

        EditText edtFullName = findViewById(R.id.edtFullName);
        EditText edtAddress = findViewById(R.id.edtAddress);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtContactNo = findViewById(R.id.edtContactNo);
        EditText edtPassword = findViewById(R.id.edtPassword);
        EditText edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String fullName = edtFullName.getText().toString().trim();
            String address = edtAddress.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String contactNo = edtContactNo.getText().toString().trim();
            String password = edtPassword.getText().toString();
            String confirmPassword = edtConfirmPassword.getText().toString();

            if (fullName.isEmpty()) fullName = "Juan Dela Cruz";
            if (address.isEmpty()) address = "1234 Cavite st. Manila";
            if (email.isEmpty()) email = "Jdelacruz@gmail.com";
            if (contactNo.isEmpty()) contactNo = "09912345678";

            if (!password.isEmpty() && !password.equals(confirmPassword)) {
                Toast.makeText(RegistrationActivity.this, "Passwords do not match!", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(RegistrationActivity.this, ProfileActivity.class);
            intent.putExtra("fullName", fullName);
            intent.putExtra("address", address);
            intent.putExtra("email", email);
            intent.putExtra("contactNo", contactNo);
            startActivity(intent);
        });
    }
}