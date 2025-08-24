package com.example.diarioescolarapp.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import com.example.diarioescolarapp.R;

public class MainActivity extends AppCompatActivity {

    private NavController navController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Configurar NavController
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        if (navHostFragment != null) {
            navController = navHostFragment.getNavController();
        }
    }

    @Override
    public void onBackPressed() {
        if (navController != null) {
            // Verificar se estamos no StudentListFragment
            if (navController.getCurrentDestination() != null &&
                    navController.getCurrentDestination().getId() == R.id.studentListFragment) {
                // Se já estamos no StudentListFragment, fechar o aplicativo
                super.onBackPressed();
            } else {
                // Caso contrário, navegar para o fragmento anterior
                navController.navigateUp();
            }
        } else {
            super.onBackPressed();
        }
    }
}