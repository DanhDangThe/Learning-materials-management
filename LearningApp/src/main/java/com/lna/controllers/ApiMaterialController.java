/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.controllers;

import com.lna.pojo.LearningLevel;
import com.lna.pojo.Material;
import com.lna.pojo.Topic;
import com.lna.pojo.User;
import com.lna.repositories.UserRepository;
import com.lna.services.MaterialService;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author LAPTOP
 */
@RestController
@RequestMapping("/api")
@CrossOrigin
public class ApiMaterialController {

    @Autowired
    private MaterialService mateService;

    @Autowired
    private UserRepository userRepo;

    @GetMapping("/materials")
    public ResponseEntity<List<Material>> list(@RequestParam Map<String, String> params) {
        return new ResponseEntity<>(this.mateService.getMaterials(params), HttpStatus.OK);
    }

    @GetMapping("/materials/{materialId}")
    public ResponseEntity<Material> getMaterialById(@PathVariable(value = "materialId") int id) {
        Material material = this.mateService.getMaterialById(id);
        return new ResponseEntity<>(material, HttpStatus.OK);

    }

    @GetMapping("/materials/user/{userId}")
    public ResponseEntity<List<Material>> getMaterialsByUserId(@PathVariable("userId") Integer userId) {
        Map<String, String> params = Map.of("uploaderId", String.valueOf(userId));
        List<Material> materials = this.mateService.getMaterials(params);
        return new ResponseEntity<>(materials, HttpStatus.OK);
    }

    @PostMapping("/secure/material")
    public ResponseEntity<String> addOrUpdate(
            @ModelAttribute Material m,
            @RequestParam(value = "file", required = false) MultipartFile file) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User uploader = userRepo.getUserByUsername(username);

        m.setUploaderId(uploader);

        if (file != null && !file.isEmpty()) {
            m.setFile(file);
        }

        mateService.addOrUpdatdeMaterial(m);

        return new ResponseEntity<>("Saved successfully", HttpStatus.CREATED);
    }

    @PutMapping("/secure/material/{id}")
    public ResponseEntity<String> updateMaterial(
            @PathVariable int id,
            @ModelAttribute Material m,
            @RequestParam(value = "file", required = false) MultipartFile file) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User uploader = userRepo.getUserByUsername(username);

        m.setUploaderId(uploader);
        m.setId(id);

        if (file != null && !file.isEmpty()) {
            m.setFile(file);
        }

        mateService.addOrUpdatdeMaterial(m);
        return ResponseEntity.ok("Updated successfully");
    }
    
    
    @DeleteMapping("/materials/{materialId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable(value = "materialId") int id){
        this.mateService.deleteMaterial(id);
    }

}
