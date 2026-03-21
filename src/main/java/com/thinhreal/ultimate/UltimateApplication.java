package com.thinhreal.ultimate;

import com.thinhreal.ultimate.model.dto.StudentRequestDTO;
import com.thinhreal.ultimate.model.dto.StudentResponseDTO;
import com.thinhreal.ultimate.model.entity.StudentEntity;
import com.thinhreal.ultimate.model.value.Address;
import com.thinhreal.ultimate.service.StudentService;
import org.modelmapper.ModelMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UltimateApplication {

	public static void main(String[] args) {
		SpringApplication.run(UltimateApplication.class, args);
	}

	@Bean
	public CommandLineRunner initData(StudentService studentService) {
		return args -> {
			// Nạp sinh viên 1
			StudentRequestDTO s1 = new StudentRequestDTO("Thinh", "Real", "thinh@rmit.edu.vn", "Top Student", "702 Nguyen Van Linh", "HCMC", "D7");
			studentService.createStudent(s1);

			// Nạp sinh viên 2
			StudentRequestDTO s2 = new StudentRequestDTO("John", "Wick", "john@assassin.com", "Don't touch the dog", "123 Wall Street", "New York", "Manhattan");
			studentService.createStudent(s2);

			System.out.println(">>> ĐÃ NẠP 2 SINH VIÊN MẪU. HÃY KIỂM TRA TRÌNH DUYỆT!");
		};
	}
}
