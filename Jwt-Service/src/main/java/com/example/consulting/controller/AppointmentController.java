package com.example.consulting.controller;

import com.example.consulting.model.AppointmentModel;
import com.example.consulting.services.AppointmentService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/save")
    public ResponseEntity<AppointmentModel> saveAppointment(@RequestBody AppointmentModel appointmentModel) {
        return ResponseEntity.status(org.springframework.http.HttpStatus.CREATED).body(this.appointmentService.saveAppointment(appointmentModel));
    }

    @GetMapping
    public ResponseEntity<List<AppointmentModel>> getAppointment() {
        return ResponseEntity.status(org.springframework.http.HttpStatus.OK).body(this.appointmentService.getAppointment());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<AppointmentModel> updateAppointment(@PathVariable("id") int id, @RequestBody AppointmentModel appointmentModel) {
        AppointmentModel found = this.appointmentService.updateAppointment(id, appointmentModel);
        if (found != null) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.OK).body(found);
        }
        return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(found);

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Boolean> deleteAppointment(@PathVariable("id") int id) {
        Boolean Appointment = this.appointmentService.deleteAppointment(id);
        if (Appointment) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.OK).body(Appointment);
        }
        return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(Appointment);
    }

}
