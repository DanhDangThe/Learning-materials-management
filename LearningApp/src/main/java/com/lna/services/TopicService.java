/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lna.services;

import com.lna.pojo.Topic;
import java.util.List;
import java.util.Map;

/**
 *
 * @author LAPTOP
 */
public interface TopicService {
   List<Topic> getTopics(Map<String, String> params);
}
