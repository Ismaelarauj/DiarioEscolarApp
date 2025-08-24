package com.example.diarioescolarapp.data.repository;

import android.net.SSLCertificateSocketFactory;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.diarioescolarapp.data.model.Estudante;
import com.example.diarioescolarapp.data.model.EstudanteDTO;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.net.ssl.HttpsURLConnection;


public class StudentRepository {
    private static final String BASE_URL = "https://192.168.10.105:8080/estudantes/";
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Gson gson = new Gson();

    public LiveData<List<EstudanteDTO>> getStudents() {
        MutableLiveData<List<EstudanteDTO>> data = new MutableLiveData<>();
        executor.execute(() -> {
            try {
                URL url = new URL(BASE_URL);
                HttpsURLConnection con = (HttpsURLConnection) url.openConnection();
                con.setRequestMethod("GET");
                con.setSSLSocketFactory(SSLCertificateSocketFactory.getInsecure(0, null));
                con.setHostnameVerifier((hostname, session) -> true);
                BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
                String inputLine;
                StringBuilder content = new StringBuilder();
                while ((inputLine = in.readLine()) != null) {
                    content.append(inputLine);
                }
                in.close();
                con.disconnect();
                Log.d("API_RESPONSE", "JSON: " + content.toString());
                List<EstudanteDTO> list = gson.fromJson(content.toString(), new TypeToken<List<EstudanteDTO>>(){}.getType());
                data.postValue(list);
            } catch (Exception e) {
                Log.e("API_ERROR", "Erro ao buscar estudantes", e);
                data.postValue(new ArrayList<>());
            }
        });
        return data;
    }

    public LiveData<Estudante> getStudent(int id) {
        MutableLiveData<Estudante> data = new MutableLiveData<>();
        executor.execute(() -> {
            try {
                URL url = new URL(BASE_URL + id);
                HttpsURLConnection con = (HttpsURLConnection) url.openConnection();
                con.setRequestMethod("GET");
                con.setSSLSocketFactory(SSLCertificateSocketFactory.getInsecure(0, null));
                con.setHostnameVerifier((hostname, session) -> true);
                BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
                String inputLine;
                StringBuilder content = new StringBuilder();
                while ((inputLine = in.readLine()) != null) {
                    content.append(inputLine);
                }
                in.close();
                con.disconnect();
                Log.d("API_RESPONSE", "JSON do estudante " + id + ": " + content.toString());
                Estudante student = gson.fromJson(content.toString(), Estudante.class);
                data.postValue(student);
            } catch (Exception e) {
                Log.e("API_ERROR", "Erro ao buscar estudante " + id, e);
                data.postValue(null);
            }
        });
        return data;
    }

    public LiveData<List<Estudante>> getAllFullStudents() {
        MutableLiveData<List<Estudante>> data = new MutableLiveData<>();
        executor.execute(() -> {
            try {
                URL url = new URL(BASE_URL);
                HttpsURLConnection con = (HttpsURLConnection) url.openConnection();
                con.setRequestMethod("GET");
                con.setSSLSocketFactory(SSLCertificateSocketFactory.getInsecure(0, null));
                con.setHostnameVerifier((hostname, session) -> true);
                BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
                StringBuilder content = new StringBuilder();
                String inputLine;
                while ((inputLine = in.readLine()) != null) {
                    content.append(inputLine);
                }
                in.close();
                con.disconnect();
                List<EstudanteDTO> dtos = gson.fromJson(content.toString(), new TypeToken<List<EstudanteDTO>>(){}.getType());

                List<Estudante> fullList = new ArrayList<>();
                for (EstudanteDTO dto : dtos) {
                    URL detailUrl = new URL(BASE_URL + dto.id);
                    HttpsURLConnection detailCon = (HttpsURLConnection) detailUrl.openConnection();
                    detailCon.setRequestMethod("GET");
                    detailCon.setSSLSocketFactory(SSLCertificateSocketFactory.getInsecure(0, null));
                    detailCon.setHostnameVerifier((hostname, session) -> true);
                    BufferedReader detailIn = new BufferedReader(new InputStreamReader(detailCon.getInputStream()));
                    StringBuilder detailContent = new StringBuilder();
                    while ((inputLine = detailIn.readLine()) != null) {
                        detailContent.append(inputLine);
                    }
                    detailIn.close();
                    detailCon.disconnect();
                    Estudante student = gson.fromJson(detailContent.toString(), Estudante.class);
                    fullList.add(student);
                }
                data.postValue(fullList);
            } catch (Exception e) {
                Log.e("API_ERROR", "Erro ao buscar todos os estudantes", e);
                data.postValue(new ArrayList<>());
            }
        });
        return data;
    }
}
