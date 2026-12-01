package ph.segovia.condesinf251nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        String rawUsername = getIntent().getStringExtra("username");
        final String username = (rawUsername == null || rawUsername.isEmpty()) ? "Guest" : rawUsername;
        txtWelcome.setText("Welcome, " + username + "!");

        RadioGroup rgFood = findViewById(R.id.rgFood);
        Button btnShare = findViewById(R.id.btnShare);

        btnShare.setOnClickListener(v -> {
            int selectedId = rgFood.getCheckedRadioButtonId();
            String foodName;
            String price;

            if (selectedId == R.id.rbSinigang) {
                foodName = "Sinigang";
                price = "₱90.00";
            } else if (selectedId == R.id.rbBE) {
                foodName = "Bicol Express";
                price = "₱75.00";
            } else if (selectedId == R.id.rbCoke) {
                foodName = "Coke";
                price = "₱25.00";
            } else {
                Toast.makeText(DashboardActivity.this, "Please select a food item first!", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(DashboardActivity.this, OrderSummaryActivity.class);
            intent.putExtra("username", username);
            intent.putExtra("food", foodName);
            intent.putExtra("price", price);
            startActivity(intent);
        });
    }
}