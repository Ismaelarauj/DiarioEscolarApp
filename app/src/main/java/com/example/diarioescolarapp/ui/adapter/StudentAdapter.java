package com.example.diarioescolarapp.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.diarioescolarapp.R;
import com.example.diarioescolarapp.data.model.EstudanteDTO;
import java.util.ArrayList;
import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.ViewHolder> {
    private List<EstudanteDTO> students;
    private final OnStudentClickListener listener;

    public interface OnStudentClickListener {
        void onStudentClick(EstudanteDTO student);
    }

    public StudentAdapter(List<EstudanteDTO> students, OnStudentClickListener listener) {
        this.students = students != null ? students : new ArrayList<>();
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        EstudanteDTO student = students.get(position);
        holder.bind(student, listener);
        // Animação de entrada
        holder.itemView.setAlpha(0f);
        holder.itemView.animate().alpha(1f).setDuration(300).setStartDelay(position * 100L).start();
    }

    @Override
    public int getItemCount() {
        return students.size();
    }

    public void setStudents(List<EstudanteDTO> students) {
        this.students.clear();
        this.students.addAll(students != null ? students : new ArrayList<>());
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView nameTextView;
        private final TextView ageTextView;
        private final ImageView studentIcon;

        ViewHolder(View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.student_name);
            ageTextView = itemView.findViewById(R.id.student_age);
            studentIcon = itemView.findViewById(R.id.ivStudentIcon);
        }

        void bind(EstudanteDTO student, OnStudentClickListener listener) {
            nameTextView.setText(student.nome != null ? student.nome : "Desconhecido");
            nameTextView.setContentDescription("Nome do estudante: " + (student.nome != null ? student.nome : "Desconhecido"));
            ageTextView.setText(String.valueOf(student.idade));
            ageTextView.setContentDescription("Idade do estudante: " + student.idade);
            itemView.setContentDescription("Estudante: " + (student.nome != null ? student.nome : "Desconhecido") + ", idade: " + student.idade);
            itemView.setOnClickListener(v -> listener.onStudentClick(student));
        }
    }
}