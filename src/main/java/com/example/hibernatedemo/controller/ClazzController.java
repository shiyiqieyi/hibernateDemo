package com.example.hibernatedemo.controller;

import com.example.hibernatedemo.dto.ClazzWithStudentsDTO;
import com.example.hibernatedemo.entity.Clazz;
import com.example.hibernatedemo.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clazzes")
public class ClazzController {

    @Autowired
    private ClazzService clazzService;

    @GetMapping
    public ResponseEntity<List<Clazz>> getAllClazzes() {
        List<Clazz> clazzes = clazzService.findAllClazzes();
        return ResponseEntity.ok(clazzes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Clazz> getClazzById(@PathVariable Long id) {
        Optional<Clazz> clazz = clazzService.findClazzById(id);
        ResponseEntity responseEntity = ResponseEntity.ok(clazz);
        return responseEntity;
    }

    @GetMapping("/{id}/with-students")
    public ResponseEntity<ClazzWithStudentsDTO> getClazzWithStudentsById(@PathVariable Long id) {
        return clazzService.findClazzWithStudentsById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Clazz> createClazz(@RequestBody Clazz clazz) {
        Clazz savedClazz = clazzService.saveClazz(clazz);
        return ResponseEntity.ok(savedClazz);
    }
}
