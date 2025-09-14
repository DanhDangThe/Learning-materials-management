/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.controllers;

import com.lna.pojo.Material;
import com.lna.services.MaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 *
 * @author LAPTOP
 */
@Controller
public class MaterialController {
    @Autowired
    private MaterialService mateService;
    
    @GetMapping("/materials")
    public String listMaterials (Model model){
        model.addAttribute("material", new Material());
        
        return "materials";
    }
    
    @PostMapping("/materials")
    public String addMaterial(@ModelAttribute(value = "material") Material m){
        this.mateService.addOrUpdatdeMaterial(m);
        return "redirect:/";
    }
    
    @GetMapping("/materials/{materialId}")
    public String updateMaterial(Model model, @PathVariable(value="materialId") int id){
        model.addAttribute("material", this.mateService.getMaterialById(id));
        return "materials";
    }
}

