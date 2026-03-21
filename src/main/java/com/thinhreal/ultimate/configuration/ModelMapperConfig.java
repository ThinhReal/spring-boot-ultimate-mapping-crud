package com.thinhreal.ultimate.configuration;

import com.thinhreal.ultimate.model.dto.StudentResponseDTO;
import com.thinhreal.ultimate.model.entity.StudentEntity;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT);

        //Config before returning
        configureStudentMapping(modelMapper);

        return modelMapper;
    }
    // mapp first name + last name
    private void configureStudentMapping(ModelMapper modelMapper) {
        modelMapper.createTypeMap(StudentEntity.class, StudentResponseDTO.class)
                .addMappings(mapper -> {
                    mapper.map(src -> src.getAddress().getCity(), StudentResponseDTO::setAddressCity);
                    mapper.map(src -> src.getAddress().getStreet(), StudentResponseDTO::setAddressStreet);
                    mapper.map(src -> src.getAddress().getDistrict(), StudentResponseDTO::setAddressDistrict);
                    // 2. Map FullName
                    mapper.using(ctx -> {
                        StudentEntity s = (StudentEntity) ctx.getSource();
                        return (s.getFirstName() + " " + s.getLastName()).trim();
                    }).map(src -> src, StudentResponseDTO::setFullName);
                });

    }
}
