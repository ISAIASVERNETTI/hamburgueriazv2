package com.hamburgueriaz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.bumptech.glide.Glide;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referências das imagens
        ImageView heroImage = findViewById(R.id.hero_image);
        ImageView imgEspecialCapita = findViewById(R.id.img_especial_capita);
        ImageView imgBurgerClassico = findViewById(R.id.img_burger_classico);
        ImageView imgTesouroBacon = findViewById(R.id.img_tesouro_bacon);
        ImageView imgGrogue = findViewById(R.id.img_grogue_tropical);
        ImageView imgRum = findViewById(R.id.img_rum_netuno);
        ImageView imgCoca = findViewById(R.id.img_coca_cola);

        CardView cardEspecial = findViewById(R.id.card_especial_capita);
        CardView cardClassico = findViewById(R.id.card_classico_marujo);
        CardView cardBacon = findViewById(R.id.card_tesouro_bacon);
        CardView cardGrogue = findViewById(R.id.card_grogue_tropical);
        CardView cardRum = findViewById(R.id.card_rum_netuno);
        CardView cardCoca = findViewById(R.id.card_coca_cola);
        
        View btnPagar = findViewById(R.id.btn_pagar);

        // Imagens locais
        heroImage.setImageResource(R.drawable.capita_img);
        imgEspecialCapita.setImageResource(R.drawable.capita_img);

        // Imagens Web para novos itens
        String burgerUrl = "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?auto=format&fit=crop&q=80&w=800";
        String baconBurgerUrl = "https://images.unsplash.com/photo-1553979459-d2229ba7433b?auto=format&fit=crop&q=80&w=800";
        String drink1Url = "https://images.unsplash.com/photo-1513558161293-cdaf765ed2fd?auto=format&fit=crop&q=80&w=800";
        String drink2Url = "https://images.unsplash.com/photo-1556679343-c7306c1976bc?auto=format&fit=crop&q=80&w=800";
        String cocaUrl = "https://images.unsplash.com/photo-1622483767028-3f66f32aef97?auto=format&fit=crop&q=80&w=800";

        Glide.with(this).load(burgerUrl).into(imgBurgerClassico);
        Glide.with(this).load(baconBurgerUrl).into(imgTesouroBacon);
        Glide.with(this).load(drink1Url).into(imgGrogue);
        Glide.with(this).load(drink2Url).into(imgRum);
        Glide.with(this).load(cocaUrl).into(imgCoca);

        // Click listeners com preços
        cardEspecial.setOnClickListener(v -> openDetailLocal("Especial da Capitã", "Ingredientes: Pão brioche, 2x carnes 180g, queijo cheddar, bacon crocante e molho secreto.", 35.0, R.drawable.capita_img));
        cardClassico.setOnClickListener(v -> openDetailWeb("Clássico Marujo", "Ingredientes: Pão australiano, carne 180g, queijo prato, cebola caramelizada e maionese da casa.", 25.0, burgerUrl));
        cardBacon.setOnClickListener(v -> openDetailWeb("Tesouro de Bacon", "Ingredientes: Pão brioche, carne 180g, muito bacon crocante, cheddar cremoso e barbecue.", 32.0, baconBurgerUrl));
        
        cardGrogue.setOnClickListener(v -> openDetailWeb("Grogue Tropical", "Ingredientes: Mix de Runs (claro e escuro), suco de abacaxi fresco, água de coco, limão e xarope de mel.", 18.0, drink1Url));
        cardRum.setOnClickListener(v -> openDetailWeb("Rum de Netuno", "Ingredientes: Rum branco, rum de coco, limoncello, suco de abacaxi e Curaçau Blue para a cor do mar.", 22.0, drink2Url));
        
        cardCoca.setOnClickListener(v -> openDetailWeb("Coca Cola Gelada", "Refrescante Coca-Cola original servida trincando de gelada.", 8.0, cocaUrl));

        btnPagar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CartActivity.class);
            startActivity(intent);
        });
    }

    private void openDetailLocal(String title, String ingredients, double price, int imageRes) {
        Intent intent = new Intent(this, ProductDetailActivity.class);
        intent.putExtra("PRODUCT_TITLE", title);
        intent.putExtra("PRODUCT_INGREDIENTS", ingredients);
        intent.putExtra("PRODUCT_PRICE", price);
        intent.putExtra("PRODUCT_IMAGE_RES", imageRes);
        startActivity(intent);
    }

    private void openDetailWeb(String title, String ingredients, double price, String imageUrl) {
        Intent intent = new Intent(this, ProductDetailActivity.class);
        intent.putExtra("PRODUCT_TITLE", title);
        intent.putExtra("PRODUCT_INGREDIENTS", ingredients);
        intent.putExtra("PRODUCT_PRICE", price);
        intent.putExtra("PRODUCT_IMAGE_URL", imageUrl);
        startActivity(intent);
    }
}