package com.hamburgueriaz;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ImageButton;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class ProductDetailActivity extends AppCompatActivity {

    private int quantity = 1;
    private double price = 0;
    private String title = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        ImageView productImage = findViewById(R.id.detail_product_image);
        TextView productTitle = findViewById(R.id.detail_product_title);
        TextView productIngredients = findViewById(R.id.detail_product_ingredients);
        TextView tvQuantity = findViewById(R.id.tv_quantity);
        ImageButton btnMinus = findViewById(R.id.btn_minus);
        ImageButton btnPlus = findViewById(R.id.btn_plus);
        Button btnAddToCart = findViewById(R.id.btn_add_to_cart);

        title = getIntent().getStringExtra("PRODUCT_TITLE");
        String ingredients = getIntent().getStringExtra("PRODUCT_INGREDIENTS");
        price = getIntent().getDoubleExtra("PRODUCT_PRICE", 0);
        String imageUrl = getIntent().getStringExtra("PRODUCT_IMAGE_URL");
        int imageRes = getIntent().getIntExtra("PRODUCT_IMAGE_RES", -1);

        if (title != null) {
            productTitle.setText(title);
        }

        if (ingredients != null) {
            productIngredients.setText(ingredients);
        }

        if (imageRes != -1) {
            productImage.setImageResource(imageRes);
        } else if (imageUrl != null) {
            Glide.with(this)
                    .load(imageUrl)
                    .into(productImage);
        }

        // Lógica de quantidade
        btnPlus.setOnClickListener(v -> {
            quantity++;
            tvQuantity.setText(String.valueOf(quantity));
        });

        btnMinus.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                tvQuantity.setText(String.valueOf(quantity));
            }
        });

        // Adiciona ao carrinho e volta
        btnAddToCart.setOnClickListener(v -> {
            CartManager.getInstance().addItem(title, quantity, price);
            Toast.makeText(this, title + " adicionado ao carrinho!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}