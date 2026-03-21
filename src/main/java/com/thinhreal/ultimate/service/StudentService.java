package com.thinhreal.ultimate.service;

import com.thinhreal.ultimate.model.dto.StudentRequestDTO;
import com.thinhreal.ultimate.model.dto.StudentResponseDTO;
import com.thinhreal.ultimate.model.entity.StudentEntity;
import com.thinhreal.ultimate.model.value.Address;
import com.thinhreal.ultimate.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor // Tự động inject Repository và ModelMapper qua Constructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    // 1. Create new student
    public StudentResponseDTO createStudent(StudentRequestDTO request) {
        // Create Address from Request
        Address address = new Address(request.getStreet(), request.getCity(), request.getDistrict());

        // Create Entity
        StudentEntity entity = new StudentEntity(
                request.getFirstName(),
                request.getLastName(),
                request.getEmail(),
                request.getInternalNote(),
                address
        );

        // Sava into the database
        StudentEntity savedEntity = studentRepository.save(entity);

        // Map again into responseDTO to send to the front end
        return modelMapper.map(savedEntity, StudentResponseDTO.class);
    }

    // Read the list of all Student
    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(entity -> modelMapper.map(entity, StudentResponseDTO.class))
                .collect(Collectors.toList());
    }
}