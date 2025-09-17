/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.controllers;

import com.lna.pojo.Material;
import com.lna.services.MaterialService;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LAPTOP
 */@RestController
@RequestMapping("/api")
@CrossOrigin
public class ApiMaterialController {
     @Autowired
    private MaterialService mateService;
     
     @GetMapping("/materials")
    public ResponseEntity<List<Material>> list(@RequestParam Map<String, String> params) {
        return new ResponseEntity<>(this.mateService.getMaterials(params), HttpStatus.OK);
    } 
    
    @GetMapping("/materials/{materialId}")
    public ResponseEntity<Material> getMaterialById(@PathVariable(value = "materialId") int id) {
        Material material = this.mateService.getMaterialById(id);
        return new ResponseEntity<>(material, HttpStatus.OK);
        
    }
}
