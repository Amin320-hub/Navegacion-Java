package com.example.navigation; // <- ¡CORREGIDO!

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

// ¡IMPORT CORREGIDO!
import com.example.navigation.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private NavController navController;
    private AppBarConfiguration appBarConfiguration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Configura ViewBinding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 1. Configura la Toolbar
        setSupportActionBar(binding.toolbar);

        // 2. Obtén el NavController
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        navController = navHostFragment.getNavController();

        // 3. Define los destinos de nivel superior
        appBarConfiguration = new AppBarConfiguration.Builder(
                // IDs del Menú Inferior
                R.id.bottom1Fragment, R.id.bottom2Fragment, R.id.bottom3Fragment,
                // IDs del Menú Lateral
                R.id.drawer1Fragment, R.id.drawer2Fragment, R.id.drawer3Fragment
        )
                .setOpenableLayout(binding.drawerLayout) // Vincula el DrawerLayout
                .build();

        // 4. Conecta la Toolbar
        NavigationUI.setupWithNavController(binding.toolbar, navController, appBarConfiguration);

        // 5. Conecta el NavigationView (Menú Lateral)
        NavigationUI.setupWithNavController(binding.navView, navController);

        // 6. Conecta el BottomNavigationView (Menú Inferior)
        NavigationUI.setupWithNavController(binding.bottomNavView, navController);
    }

    // 7. Infla el Menú de Opciones (el de 3 puntos)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    // 8. Maneja los clics en el Menú de Opciones
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        return NavigationUI.onNavDestinationSelected(item, navController)
                || super.onOptionsItemSelected(item);
    }

    // 9. Maneja el botón "arriba" (flecha/hamburguesa)
    @Override
    public boolean onSupportNavigateUp() {
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }
}