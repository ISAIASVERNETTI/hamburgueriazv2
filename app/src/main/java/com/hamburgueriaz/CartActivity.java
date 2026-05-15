package com.hamburgueriaz;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class CartActivity extends AppCompatActivity {

    private EditText etAddress, etPhone;
    private TextView tvTotalValue, tvItemsList;
    private RadioGroup rgDelivery;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        preferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);

        ImageView heroImage = findViewById(R.id.cart_hero_image);
        View btnFinish = findViewById(R.id.btn_finish_payment);
        View btnRegister = findViewById(R.id.btn_register);
        View btnUseMyData = findViewById(R.id.btn_use_my_data);

        etAddress = findViewById(R.id.et_address);
        etPhone = findViewById(R.id.et_phone);
        tvTotalValue = findViewById(R.id.tv_total_value);
        tvItemsList = findViewById(R.id.tv_items_list);
        rgDelivery = findViewById(R.id.rg_delivery_option);

        heroImage.setImageResource(R.drawable.carrinho_img);

        updateCartSummary();

        rgDelivery.setOnCheckedChangeListener((group, checkedId) -> {
            CartManager.getInstance().setDelivery(checkedId == R.id.rb_delivery);
            updateCartSummary();
            
            // Oculta/Mostra campo de endereço baseado na opção
            etAddress.setVisibility(checkedId == R.id.rb_delivery ? View.VISIBLE : View.GONE);
        });

        btnRegister.setOnClickListener(v -> showRegisterDialog());
        
        btnUseMyData.setOnClickListener(v -> {
            String savedAddress = preferences.getString("address", "");
            String savedPhone = preferences.getString("whatsapp", "");
            
            if (savedAddress.isEmpty() && savedPhone.isEmpty()) {
                Toast.makeText(this, "Nenhum dado salvo encontrado!", Toast.LENGTH_SHORT).show();
            } else {
                etAddress.setText(savedAddress);
                etPhone.setText(savedPhone);
                Toast.makeText(this, "Dados carregados!", Toast.LENGTH_SHORT).show();
            }
        });

        btnFinish.setOnClickListener(v -> {
            if (CartManager.getInstance().getItems().isEmpty()) {
                Toast.makeText(this, "Seu carrinho está vazio!", Toast.LENGTH_SHORT).show();
                return;
            }
            showPaymentDialog();
        });
    }

    private void updateCartSummary() {
        // Mostra lista de itens
        StringBuilder itemsText = new StringBuilder("Itens selecionados:\n");
        for (CartManager.CartItem item : CartManager.getInstance().getItems()) {
            itemsText.append("- ").append(item.getQuantity()).append("x ")
                    .append(item.getName()).append(" (R$ ")
                    .append(String.format(Locale.getDefault(), "%.2f", item.getPrice() * item.getQuantity()))
                    .append(")\n");
        }
        tvItemsList.setText(itemsText.toString());

        // Atualiza o total
        double total = CartManager.getInstance().calculateTotal();
        tvTotalValue.setText(String.format(Locale.getDefault(), "R$ %.2f", total));
    }

    private void showRegisterDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_register, null);
        builder.setView(dialogView);

        EditText etRegName = dialogView.findViewById(R.id.et_reg_name);
        EditText etRegAddress = dialogView.findViewById(R.id.et_reg_address);
        EditText etRegWhatsapp = dialogView.findViewById(R.id.et_reg_whatsapp);

        etRegName.setText(preferences.getString("name", ""));
        etRegAddress.setText(preferences.getString("address", ""));
        etRegWhatsapp.setText(preferences.getString("whatsapp", ""));

        builder.setPositiveButton("Salvar", (dialog, which) -> {
            String name = etRegName.getText().toString();
            String address = etRegAddress.getText().toString();
            String whatsapp = etRegWhatsapp.getText().toString();

            if (name.isEmpty() || address.isEmpty() || whatsapp.isEmpty()) {
                Toast.makeText(this, "Por favor, preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences.Editor editor = preferences.edit();
            editor.putString("name", name);
            editor.putString("address", address);
            editor.putString("whatsapp", whatsapp);
            editor.apply();

            Toast.makeText(this, "Dados salvos com sucesso!", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Cancelar", null);
        builder.create().show();
    }

    private void showPaymentDialog() {
        String[] options = {"Cartão de Crédito", "PIX", "Transferência Bancária"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this, android.R.style.Theme_DeviceDefault_Dialog_Alert);
        builder.setTitle("Selecione a forma de pagamento");
        builder.setItems(options, (dialog, which) -> {
            CartManager.getInstance().clear();
            Intent intent = new Intent(CartActivity.this, TrackingActivity.class);
            startActivity(intent);
            finish();
        });
        builder.show();
    }
}