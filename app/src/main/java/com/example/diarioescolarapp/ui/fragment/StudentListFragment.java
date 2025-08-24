package com.example.diarioescolarapp.ui.fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.example.diarioescolarapp.R;
import com.example.diarioescolarapp.data.model.EstudanteDTO;
import com.example.diarioescolarapp.ui.adapter.StudentAdapter;
import com.example.diarioescolarapp.viewmodel.MainViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class StudentListFragment extends Fragment {
    private RecyclerView recyclerView;
    private StudentAdapter adapter;
    private MainViewModel viewModel;
    private LottieAnimationView lottieAnimationView;
    private View progressBar;
    private TextView tvError;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_student_list, container, false);

        // Inicializar componentes
        recyclerView = view.findViewById(R.id.recyclerView);
        progressBar = view.findViewById(R.id.progressBar);
        lottieAnimationView = view.findViewById(R.id.lottieAnimationView);
        tvError = view.findViewById(R.id.tvError);

        // Configurar RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new StudentAdapter(new ArrayList<>(), student -> {
            Bundle bundle = new Bundle();
            bundle.putInt("student_id", student.id);
            NavController navController = Navigation.findNavController(view);
            navController.navigate(R.id.action_studentListFragment_to_studentDetailFragment, bundle);
        });
        recyclerView.setAdapter(adapter);

        // Configurar botão de estatísticas
        FloatingActionButton statsButton = view.findViewById(R.id.statsButton);
        statsButton.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(view);
            navController.navigate(R.id.action_studentListFragment_to_statisticsFragment);
        });

        // Observar dados do ViewModel
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
        viewModel.getStudents().observe(getViewLifecycleOwner(), students -> {
            Log.d("StudentListFragment", "Dados recebidos: " + (students != null ? students.size() : "nulo"));
            if (students != null && !students.isEmpty()) {
                adapter.setStudents(students);
                // Esconder ProgressBar e mensagem de erro, manter Lottie visível
                progressBar.setVisibility(View.GONE);
                tvError.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);
            } else {
                progressBar.setVisibility(View.GONE);
                tvError.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
                Log.w("StudentListFragment", "Lista de estudantes vazia ou nula");
            }
        });

        return view;
    }
}