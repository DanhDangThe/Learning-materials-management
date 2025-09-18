/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.services.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.lna.pojo.Material;
import com.lna.repositories.MaterialRepository;
import com.lna.services.MaterialService;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LAPTOP
 */
@Service
public class MaterialServiceImpl implements MaterialService {

    @Autowired
    private MaterialRepository mateRepo;

    @Autowired
    private Cloudinary cloudinary;

    @Override
    public List<Material> getMaterials(Map<String, String> params) {
        return this.mateRepo.getMaterials(params);
    }

    @Override
    public void addOrUpdatdeMaterial(Material m) {
        if (m.getFile() != null && !m.getFile().isEmpty()) {
            try {
                Map res = cloudinary.uploader().upload(m.getFile().getBytes(),
                        ObjectUtils.asMap("resource_type", "auto"));
                m.setFileUrl(res.get("secure_url").toString());
            } catch (IOException ex) {
                Logger.getLogger(MaterialServiceImpl.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {
            Material old = this.mateRepo.getMaterialById(m.getId());
            if (old != null) {
                m.setFileUrl(old.getFileUrl());
            }
        }
        this.mateRepo.addOrUpdatdeMaterial(m);
    }

    @Override
    public Material getMaterialById(int id) {
        return this.mateRepo.getMaterialById(id);
    }

    @Override
    public void deleteMaterial(int id) {
            this.mateRepo.deleteMaterial(id);
    }
    
    

}
