
package com.etned.modules.patient.service;

import com.etned.modules.patient.dto.CreatePatientRequest;
import com.etned.modules.patient.entity.Patient;
import com.etned.modules.patient.repository.PatientRepository;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient createPatient(CreatePatientRequest request) {

        String cpf = request.getCpf().replaceAll("\\D", "");

        if (patientRepository.existsByCpf(cpf)) {
            throw new DuplicateCpfException("CPF já cadastrado.");
        }

        Patient patient = new Patient();

        patient.setCpf(cpf);
        patient.setFullName(request.getFullName());
        patient.setBirthDate(request.getBirthDate());
        patient.setSex(request.getSex());
        patient.setPhone(request.getPhone());
        patient.setEmail(request.getEmail());
        patient.setAddress(request.getAddress());

        return patientRepository.save(patient);
    }
}
