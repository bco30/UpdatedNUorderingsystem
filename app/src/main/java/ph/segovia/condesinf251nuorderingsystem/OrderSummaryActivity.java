package ph.segovia.condesinf251nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class OrderSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        TextView txtFoodItem = findViewById(R.id.txtFoodItem);
        TextView txtTotalPrice = findViewById(R.id.txtTotalPrice);
        TextView txtCustomer = findViewById(R.id.txtCustomer);
        Button btnShareOrder = findViewById(R.id.btnShareOrder);
        Button btnLogout = findViewById(R.id.btnLogout);

        String username = getIntent().getStringExtra("username");
        String food = getIntent().getStringExtra("food");
        String price = getIntent().getStringExtra("price");

        if (username == null || username.isEmpty()) username = "Guest";
        if (food == null || food.isEmpty()) food = "No item selected";
        if (price == null || price.isEmpty()) price = "₱0.00";

        txtFoodItem.setText(food);
        txtTotalPrice.setText("Price: " + price);
        txtCustomer.setText("Customer: " + username);

        final String shareMessage =
                "NU Ordering System\n" +
                        "Order: " + food + "\n" +
                        "Price: " + price + "\n" +
                        "Customer: " + username;

        btnShareOrder.setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, shareMessage);
            startActivity(Intent.createChooser(share, "Share Order"));
        });

        btnLogout.setOnClickListener(v -> {
            Toast.makeText(OrderSummaryActivity.this, "Logged out successfully!", Toast.LENGTH_SHORT).show();
            Intent logoutIntent = new Intent(OrderSummaryActivity.this, MainActivity.class);
            logoutIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(logoutIntent);
            finish();
        });
    }
}