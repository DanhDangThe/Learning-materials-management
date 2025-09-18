/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lna.repositories;

import com.lna.pojo.Material;
import java.util.List;
import java.util.Map;

/**
 *
 * @author LAPTOP
 */

public interface MaterialRepository {
    List<Material> getMaterials(Map<String, String> params);
    void addOrUpdatdeMaterial(Material m);
    Material getMaterialById(int id);
    void deleteMaterial(int id);
}
