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
    // 3. READ: Tìm 1 sinh viên theo ID
    public StudentResponseDTO getStudentById(Long id) {
        StudentEntity entity = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
        return modelMapper.map(entity, StudentResponseDTO.class);
    }

    // 4. UPDATE: Cập nhật thông tin (Email, Địa chỉ...)
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO request) {
        StudentEntity existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Sức mạnh ModelMapper: Đè dữ liệu từ DTO vào Entity hiện có
        modelMapper.map(request, existingStudent);

        // Cập nhật thủ công Address (vì đây là Object lồng nhau)
        Address newAddress = new Address(request.getStreet(), request.getCity(), request.getDistrict());
        // Lưu ý: Bạn cần thêm @Setter vào StudentEntity để dùng dòng dưới
        // existingStudent.setAddress(newAddress);

        StudentEntity updatedEntity = studentRepository.save(existingStudent);
        return modelMapper.map(updatedEntity, StudentResponseDTO.class);
    }

    // 5. DELETE: Xóa sinh viên
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}