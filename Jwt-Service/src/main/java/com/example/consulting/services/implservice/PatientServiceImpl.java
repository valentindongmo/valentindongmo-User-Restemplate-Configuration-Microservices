package com.example.consulting.services.implservice;


import com.example.consulting.exeption.PatientNotFoundExeption;
import com.example.consulting.model.PatientModel;
import com.example.consulting.repository.PatientRepository;
import com.example.consulting.services.PatientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
@Slf4j
public class PatientServiceImpl implements  PatientService  {

    @Autowired
    private PatientRepository patientRepository;

    @Override
    public PatientModel savePatient(PatientModel patientModel) {
        try {
            log.info("add patient");
            return this.patientRepository.save(patientModel);
        } catch (RuntimeException e) {
            log.error("not add patient");
            throw new RuntimeException(e);
        }
    }
    @Override
    public PatientModel updatePatient(int id, PatientModel patientModel) {
        Optional<PatientModel>  foundPatient = this.patientRepository.findById(id);
        if (id==patientModel.getId_Patient() && foundPatient.isEmpty()){
            log.info("update patient {id}");
            return this.patientRepository.save(patientModel);
        }
        log.error("not update patient");
        throw new PatientNotFoundExeption(id);
    }
    @Override
    public List<PatientModel> getPatient() {
        try {
            log.info("list patient ");
            return this.patientRepository.findAll();
        } catch (RuntimeException e) {
            log.error("not list patient");
          throw new RuntimeException(e.getMessage());
        }
    }
    @Override
    public Boolean deletePatient(int id) {
        Optional<PatientModel> foundPatient =this.patientRepository.findById(id);
        if (foundPatient.isPresent()){
            log.info("delete patient {id}");
            PatientModel u =foundPatient.get();
            this.patientRepository.delete(u);
            return true;
        }
        log.error("not delete patient");
        throw new PatientNotFoundExeption(id);
    }
}
