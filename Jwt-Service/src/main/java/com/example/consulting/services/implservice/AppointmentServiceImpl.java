package com.example.consulting.services.implservice;

import com.example.consulting.model.AppointmentModel;
import com.example.consulting.repository.AppointmentRepository;
import com.example.consulting.services.AppointmentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public AppointmentModel saveAppointment(AppointmentModel appointmentModel) {
        return this.appointmentRepository.save(appointmentModel);
    }

    @Override
    public List<AppointmentModel> getAppointment() {
        return this.appointmentRepository.findAll();
    }

    @Override
    public AppointmentModel updateAppointment(int id, AppointmentModel appointmentModel) {
        Optional<AppointmentModel> foundAppointment = this.appointmentRepository.findById(id);
        if (id == appointmentModel.getId_Appointment() && foundAppointment.isPresent()) {
            return this.appointmentRepository.save(appointmentModel);
        }
        return null;
    }

    @Override
    public Boolean deleteAppointment(int id) {
        Optional<AppointmentModel> foundAppointment = this.appointmentRepository.findById(id);
        if (foundAppointment.isPresent()) {
            AppointmentModel u = foundAppointment.get();
            this.appointmentRepository.delete(u);
            return true;
        }
        return false;
    }
}
