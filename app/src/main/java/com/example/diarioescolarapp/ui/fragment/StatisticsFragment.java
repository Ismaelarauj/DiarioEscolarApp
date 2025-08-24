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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.diarioescolarapp.R;
import com.example.diarioescolarapp.data.model.Estudante;
import com.example.diarioescolarapp.ui.adapter.NameAdapter;
import com.example.diarioescolarapp.viewmodel.StatisticsViewModel;

import java.util.ArrayList;
import java.util.List;

public class StatisticsFragment extends Fragment {
    private TextView tvClassAvg, tvMaxGradeStudent, tvMinGradeStudent, tvAvgAge;
    private RecyclerView rvApproved, rvReproved;
    private NameAdapter approvedAdapter, reprovedAdapter;
    private StatisticsViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_statistics, container, false);

        tvClassAvg = view.findViewById(R.id.tvClassAvg);
        tvMaxGradeStudent = view.findViewById(R.id.tvMaxGradeStudent);
        tvMinGradeStudent = view.findViewById(R.id.tvMinGradeStudent);
        tvAvgAge = view.findViewById(R.id.tvAvgAge);
        rvApproved = view.findViewById(R.id.rvApproved);
        rvReproved = view.findViewById(R.id.rvReproved);

        rvApproved.setLayoutManager(new LinearLayoutManager(getContext()));
        rvReproved.setLayoutManager(new LinearLayoutManager(getContext()));
        approvedAdapter = new NameAdapter(new ArrayList<>());
        reprovedAdapter = new NameAdapter(new ArrayList<>());
        rvApproved.setAdapter(approvedAdapter);
        rvReproved.setAdapter(reprovedAdapter);

        viewModel = new ViewModelProvider(this).get(StatisticsViewModel.class);
        viewModel.getAllStudents().observe(getViewLifecycleOwner(), students -> {
            if (students != null && !students.isEmpty()) {
                double classAvg = 0;
                double maxAvg = -1;
                double minAvg = Double.MAX_VALUE;
                String maxStudent = "";
                String minStudent = "";
                double ageSum = 0;
                List<NameAdapter.StudentStatus> approved = new ArrayList<>();
                List<NameAdapter.StudentStatus> reproved = new ArrayList<>();

                for (Estudante s : students) {
                    // Calcular média das notas
                    double avgGrade = 0.0;
                    if (s.notas != null && !s.notas.isEmpty()) {
                        double sum = 0.0;
                        for (Double nota : s.notas) {
                            sum += nota != null ? nota : 0.0;
                        }
                        avgGrade = sum / s.notas.size();
                    }

                    // Calcular percentual de presença
                    double attPerc = 0.0;
                    if (s.presenca != null && !s.presenca.isEmpty()) {
                        int presentCount = 0;
                        for (Boolean present : s.presenca) {
                            if (present != null && present) {
                                presentCount++;
                            }
                        }
                        attPerc = (presentCount * 100.0) / s.presenca.size();
                    }

                    boolean isApproved = avgGrade >= 7 && attPerc >= 75;

                    classAvg += avgGrade;
                    ageSum += s.idade;

                    if (avgGrade > maxAvg) {
                        maxAvg = avgGrade;
                        maxStudent = s.nome != null ? s.nome : "Desconhecido";
                    }
                    if (avgGrade < minAvg) {
                        minAvg = avgGrade;
                        minStudent = s.nome != null ? s.nome : "Desconhecido";
                    }

                    String studentName = s.nome != null ? s.nome : "Desconhecido";
                    if (isApproved) {
                        approved.add(new NameAdapter.StudentStatus(studentName, true));
                    } else {
                        reproved.add(new NameAdapter.StudentStatus(studentName, false));
                    }
                }

                classAvg /= students.size();
                double avgAge = ageSum / students.size();

                tvClassAvg.setText("Média Geral da Turma: " + String.format("%.2f", classAvg));
                tvClassAvg.setContentDescription("Média geral da turma: " + String.format("%.2f", classAvg));
                tvMaxGradeStudent.setText("Aluno com Maior Nota: " + maxStudent);
                tvMaxGradeStudent.setContentDescription("Aluno com maior nota: " + maxStudent);
                tvMinGradeStudent.setText("Aluno com Menor Nota: " + minStudent);
                tvMinGradeStudent.setContentDescription("Aluno com menor nota: " + minStudent);
                tvAvgAge.setText("Média de Idade: " + String.format("%.2f", avgAge));
                tvAvgAge.setContentDescription("Média de idade: " + String.format("%.2f", avgAge));
                approvedAdapter.setStudentStatuses(approved);
                reprovedAdapter.setStudentStatuses(reproved);
            } else {
                tvClassAvg.setText("Nenhum dado disponível");
                tvClassAvg.setContentDescription("Nenhum dado disponível");
                tvMaxGradeStudent.setText("");
                tvMaxGradeStudent.setContentDescription("");
                tvMinGradeStudent.setText("");
                tvMinGradeStudent.setContentDescription("");
                tvAvgAge.setText("");
                tvAvgAge.setContentDescription("");
                approvedAdapter.setStudentStatuses(new ArrayList<>());
                reprovedAdapter.setStudentStatuses(new ArrayList<>());
            }
        });

        return view;
    }
}