package com.example.diarioescolarapp.ui.fragment;

import android.os.Bundle;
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
import com.example.diarioescolarapp.R;
import com.example.diarioescolarapp.data.model.Estudante;
import com.example.diarioescolarapp.viewmodel.DetailViewModel;
import com.google.android.material.button.MaterialButton;

public class StudentDetailFragment extends Fragment {
    private TextView tvStudentName, tvFinalGrade, tvAttendance, tvStatus;
    private DetailViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_student_detail, container, false);

        tvStudentName = view.findViewById(R.id.tvStudentName);
        tvFinalGrade = view.findViewById(R.id.tvFinalGrade);
        tvAttendance = view.findViewById(R.id.tvAttendance);
        tvStatus = view.findViewById(R.id.tvStatus);

        // Configurar botão de voltar
        MaterialButton btnBack = view.findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(v);
            navController.navigateUp();
        });

        int studentId = getArguments() != null ? getArguments().getInt("student_id", -1) : -1;
        if (studentId == -1) {
            NavController navController = Navigation.findNavController(view);
            navController.navigateUp();
            return view;
        }

        viewModel = new ViewModelProvider(this).get(DetailViewModel.class);
        viewModel.loadStudent(studentId);
        viewModel.getStudent().observe(getViewLifecycleOwner(), student -> {
            if (student != null) {
                // Exibir nome do aluno
                String studentName = student.nome != null ? student.nome : "Desconhecido";
                tvStudentName.setText(studentName);
                tvStudentName.setContentDescription("Nome: " + studentName);

                // Calcular média das notas
                double avgGrade = 0.0;
                if (student.notas != null && !student.notas.isEmpty()) {
                    double sum = 0.0;
                    for (Double nota : student.notas) {
                        sum += nota != null ? nota : 0.0;
                    }
                    avgGrade = sum / student.notas.size();
                }

                // Calcular percentual de presença
                double attendancePerc = 0.0;
                if (student.presenca != null && !student.presenca.isEmpty()) {
                    int presentCount = 0;
                    for (Boolean present : student.presenca) {
                        if (present != null && present) {
                            presentCount++;
                        }
                    }
                    attendancePerc = (presentCount * 100.0) / student.presenca.size();
                }

                // Determinar situação
                boolean approved = avgGrade >= 7 && attendancePerc >= 75;
                tvFinalGrade.setText("Nota Final: " + String.format("%.2f", avgGrade));
                tvFinalGrade.setContentDescription("Nota final: " + String.format("%.2f", avgGrade));
                tvAttendance.setText("Presença: " + String.format("%.2f%%", attendancePerc));
                tvAttendance.setContentDescription("Percentual de presença: " + String.format("%.2f%%", attendancePerc));
                tvStatus.setText("Situação: " + (approved ? "Aprovado" : "Reprovado"));
                tvStatus.setContentDescription("Situação: " + (approved ? "Aprovado" : "Reprovado"));
            } else {
                tvStudentName.setText("Erro ao carregar dados");
                tvStudentName.setContentDescription("Erro ao carregar dados");
                tvFinalGrade.setText("Erro ao carregar dados");
                tvFinalGrade.setContentDescription("Erro ao carregar dados");
                tvAttendance.setText("");
                tvAttendance.setContentDescription("");
                tvStatus.setText("");
                tvStatus.setContentDescription("");
            }
        });

        return view;
    }
}