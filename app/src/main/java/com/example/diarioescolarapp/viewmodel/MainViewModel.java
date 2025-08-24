package com.example.diarioescolarapp.viewmodel;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.diarioescolarapp.data.model.EstudanteDTO;
import com.example.diarioescolarapp.data.repository.StudentRepository;

import java.util.List;

public class MainViewModel extends ViewModel {
    private final StudentRepository repository = new StudentRepository();
    private LiveData<List<EstudanteDTO>> students;

    public LiveData<List<EstudanteDTO>> getStudents() {
        if (students == null) {
            Log.d("MainViewModel", "Buscando estudantes do repositório");
            students = repository.getStudents();
        }
        return students;
    }
}