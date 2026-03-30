package com.example.hibernatedemo.service;

import com.example.hibernatedemo.dto.ClazzWithStudentsDTO;
import com.example.hibernatedemo.dto.StudentDTO;
import com.example.hibernatedemo.entity.Clazz;
import com.example.hibernatedemo.entity.Student;
import com.example.hibernatedemo.repository.ClazzRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ClazzService {

    @Autowired
    private ClazzRepository clazzRepository;

    public Optional<Clazz> findClazzById(Long id) {

        Optional<Clazz> clazz = clazzRepository.findById(id);
        return clazz;
    }

    public Optional<ClazzWithStudentsDTO> findClazzWithStudentsById(Long id) {
        Optional<Clazz> clazzOpt = clazzRepository.findWithStudentsById(id);
        if (clazzOpt.isPresent()) {
            Clazz clazz = clazzOpt.get();
            List<StudentDTO> studentDTOs = convertStudentsToDTOs(clazz.getStudents());
            return Optional.of(new ClazzWithStudentsDTO(
                clazz.getId(),
                clazz.getName(),
                clazz.getGrade(),
                studentDTOs
            ));
        }
        return Optional.empty();
    }

    public Clazz saveClazz(Clazz clazz) {
        return clazzRepository.save(clazz);
    }

    public List<Clazz> findAllClazzes() {
        return clazzRepository.findAll();
    }

    private List<StudentDTO> convertStudentsToDTOs(List<Student> students) {
        if (students == null) {
            return List.of();
        }
        return students.stream()
            .map(student -> new StudentDTO(student.getId(), student.getName(), student.getAge()))
            .collect(Collectors.toList());
    }
}
