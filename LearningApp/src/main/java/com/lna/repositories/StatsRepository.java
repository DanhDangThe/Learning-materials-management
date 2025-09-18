/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.lna.repositories;

import java.util.List;

/**
 *
 * @author LAPTOP
 */
public interface StatsRepository {
    List<Object[]> statsRevenueByTime(String time, int year);
}
