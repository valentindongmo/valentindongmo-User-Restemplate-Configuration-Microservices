package com.example.consulting.services;


import com.example.consulting.model.PatientModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PatientService {

    public PatientModel savePatient(PatientModel patientModel);

    public PatientModel updatePatient(int id, PatientModel patientModel);

    public List<PatientModel> getPatient();

    public Boolean deletePatient(int id);
}
