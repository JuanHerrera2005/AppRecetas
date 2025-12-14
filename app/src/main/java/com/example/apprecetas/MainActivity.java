package com.example.apprecetas;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    TextView txtBienvenida;
    Toolbar toolbar;
    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Inicializar y Configurar Toolbar (Barra Superior)
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Opcional: Quitar el título que configuramos en el XML para usar uno personalizado
        // getSupportActionBar().setDisplayShowTitleEnabled(false);

        // 2. Inicializar Bottom Navigation (Barra Inferior)
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Seleccionar "Casa" por defecto
        bottomNavigationView.setSelectedItemId(R.id.nav_home);

        // 3. Obtener el nombre del usuario
        txtBienvenida = findViewById(R.id.txtBienvenida);
        String nombreUsuario = getIntent().getStringExtra("nombreUsuario");

        // Personalizar el mensaje de bienvenida
        if (nombreUsuario != null && !nombreUsuario.isEmpty()) {
            txtBienvenida.setText("¡Bienvenido, " + nombreUsuario + "!");
        } else {
            txtBienvenida.setText("¡Bienvenido!");
        }

        // Aquí puedes seguir con la configuración de listeners para la navegación
    }
}