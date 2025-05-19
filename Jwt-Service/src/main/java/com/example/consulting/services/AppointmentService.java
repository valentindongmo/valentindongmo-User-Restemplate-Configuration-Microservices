package com.example.consulting.services;

import com.example.consulting.model.AppointmentModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AppointmentService {

    public AppointmentModel saveAppointment(AppointmentModel appointmentModel);

    public List<AppointmentModel> getAppointment();

    public AppointmentModel updateAppointment(int id, AppointmentModel appointmentModel);

    public Boolean deleteAppointment(int id);

}
