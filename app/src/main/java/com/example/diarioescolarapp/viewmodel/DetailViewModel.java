package com.example.diarioescolarapp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.diarioescolarapp.data.model.Estudante;
import com.example.diarioescolarapp.data.repository.StudentRepository;

public class DetailViewModel extends ViewModel {
    private final StudentRepository repository = new StudentRepository();
    private final MutableLiveData<Estudante> student = new MutableLiveData<>();

    public void loadStudent(int id) {
        LiveData<Estudante> studentLiveData = repository.getStudent(id);
        studentLiveData.observeForever(student::setValue);
    }

    public LiveData<Estudante> getStudent() {
        return student;
    }
}