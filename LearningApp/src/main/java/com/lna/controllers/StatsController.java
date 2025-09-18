package com.lna.controllers;

import com.lna.services.StatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class StatsController {

    @Autowired
    private StatsService statsService;

   @GetMapping("/stats")
    public String stats(Model model,
                        @RequestParam(name = "year", required = false) Integer year) {

        if (year == null) {
            year = java.time.Year.now().getValue();
        }

        List<Object[]> statsByMonth = this.statsService.statsRevenueByTime("MONTH", year);
        model.addAttribute("statsByMonth", statsByMonth);

        model.addAttribute("selectedYear", year);

        return "stats";
    }

}
