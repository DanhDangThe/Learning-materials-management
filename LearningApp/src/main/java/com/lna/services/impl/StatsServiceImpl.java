/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.services.impl;

import com.lna.repositories.StatsRepository;
import com.lna.services.StatsService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LAPTOP
 */
@Service
public class StatsServiceImpl implements StatsService{
     @Autowired
    private StatsRepository statsRepository;

    

    @Override
    public List<Object[]> statsRevenueByTime(String time, int year) {
        return this.statsRepository.statsRevenueByTime(time, year);
    }
}
