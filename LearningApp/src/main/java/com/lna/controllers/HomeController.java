/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.controllers;


import com.lna.pojo.Subject;
import com.lna.services.LearningLevelService;
import com.lna.services.MaterialService;
import com.lna.services.SubjectService;
import com.lna.services.TopicService;
import jakarta.persistence.Query;
import java.util.Map;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author LAPTOP
 */
@Controller
@ControllerAdvice
public class HomeController {
    
    @Autowired
    private SubjectService subService;
    
    @Autowired
    private TopicService topicService;
    
    @Autowired
    private MaterialService materiService;
    
    @Autowired
    private LearningLevelService levelService;
    
    @ModelAttribute
    public void commonResponse(Model model, @RequestParam Map<String, String>params){
        model.addAttribute("subjects", this.subService.getSubs());
        model.addAttribute("topics", this.topicService.getTopics(params));
        model.addAttribute("learningLevel", this.levelService.getLevels());
    }
    
    @RequestMapping("/")
    public String Index(Model model, @RequestParam Map<String, String>params){
        model.addAttribute("materials", this.materiService.getMaterials(params));
        return "index";
    }
    
    
    
}
