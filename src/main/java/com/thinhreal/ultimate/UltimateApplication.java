package com.thinhreal.ultimate;

import com.thinhreal.ultimate.model.dto.StudentResponseDTO;
import com.thinhreal.ultimate.model.entity.StudentEntity;
import com.thinhreal.ultimate.model.value.Address;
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

//	@Bean
//	public CommandLineRunner testMapping(ModelMapper modelMapper) {
//		return args -> {
//			System.out.println("=== Test CHALLENGE 13 ===");
//
//			// 1. Tạo dữ liệu giả (Mock Data)
//			Address mockAddress = new Address("123 Vo Van Kiet", "Ho Chi Minh City", "District 1");
//			StudentEntity mockStudent = new StudentEntity("Thinh", "Real", "thinh@example.com", "Học rất giỏi", mockAddress);
//
//			// 2. (Mapping) Entity to DTO
//			StudentResponseDTO response = modelMapper.map(mockStudent, StudentResponseDTO.class);
//
//			// 3. Print in console for checking
//			System.out.println("Full Name (Gộp): " + response.getFullName());
//			System.out.println("City (Phẳng hóa): " + response.getAddressCity());
//			System.out.println("Email: " + response.getEmail());
//
//			System.out.println("================================");
//		};
//	}
}
