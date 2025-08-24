package com.example.diarioescolarapp.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.diarioescolarapp.R;
import java.util.ArrayList;
import java.util.List;

public class NameAdapter extends RecyclerView.Adapter<NameAdapter.ViewHolder> {
    private List<StudentStatus> studentStatuses;

    // Classe para armazenar nome e status de aprovação
    public static class StudentStatus {
        public String name;
        public boolean isApproved;

        public StudentStatus(String name, boolean isApproved) {
            this.name = name;
            this.isApproved = isApproved;
        }
    }

    public NameAdapter(List<StudentStatus> studentStatuses) {
        this.studentStatuses = studentStatuses != null ? studentStatuses : new ArrayList<>();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_name, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        StudentStatus studentStatus = studentStatuses.get(position);
        holder.textView.setText(studentStatus.name != null ? studentStatus.name : "Desconhecido");
        holder.textView.setContentDescription("Nome: " + (studentStatus.name != null ? studentStatus.name : "Desconhecido"));
        holder.itemView.setContentDescription("Item: " + (studentStatus.name != null ? studentStatus.name : "Desconhecido") +
                (studentStatus.isApproved ? ", aprovado" : ", reprovado"));

        // Definir ícone de status
        holder.statusIcon.setImageResource(studentStatus.isApproved ? R.drawable.ic_approved : R.drawable.ic_reproved);
        holder.statusIcon.setContentDescription(studentStatus.isApproved ? "Aprovado" : "Reprovado");

        // Animação de entrada
        holder.itemView.setAlpha(0f);
        holder.itemView.animate().alpha(1f).setDuration(300).setStartDelay(position * 100L).start();
    }

    @Override
    public int getItemCount() {
        return studentStatuses.size();
    }

    public void setStudentStatuses(List<StudentStatus> studentStatuses) {
        this.studentStatuses.clear();
        this.studentStatuses.addAll(studentStatuses != null ? studentStatuses : new ArrayList<>());
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textView;
        ImageView statusIcon;

        ViewHolder(View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.textView);
            statusIcon = itemView.findViewById(R.id.ivStatusIcon);
        }
    }
}