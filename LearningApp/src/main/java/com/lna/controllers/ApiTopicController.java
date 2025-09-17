/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.controllers;

import com.lna.pojo.Topic;
import com.lna.services.TopicService;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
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
 */
@RestController
@RequestMapping("/api")
@CrossOrigin
public class ApiTopicController {
    @Autowired
    private TopicService topicService;

    @GetMapping("/topics")
    public ResponseEntity<List<Topic>> list(@RequestParam Map<String, String> params) {
        return ResponseEntity.ok(this.topicService.getTopics(params));
    }
    
    @GetMapping("/topics/{subjectId}")
    public ResponseEntity<List<Topic>> getTopicsBySubject(
            @PathVariable(value = "subjectId") int subjectId) {

        Map<String, String> params = Map.of("subjectId", String.valueOf(subjectId));

        return ResponseEntity.ok(this.topicService.getTopics(params));
    }
}
