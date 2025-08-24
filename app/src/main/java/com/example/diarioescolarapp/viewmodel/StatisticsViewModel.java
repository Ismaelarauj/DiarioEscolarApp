package com.example.diarioescolarapp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.diarioescolarapp.data.model.Estudante;
import com.example.diarioescolarapp.data.repository.StudentRepository;

import java.util.List;

public class StatisticsViewModel extends ViewModel {
    private final StudentRepository repository = new StudentRepository();

    public LiveData<List<Estudante>> getAllStudents() {
        return repository.getAllFullStudents();
    }
}