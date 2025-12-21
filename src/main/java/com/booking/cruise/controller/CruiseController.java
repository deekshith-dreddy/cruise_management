package com.booking.cruise.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.booking.cruise.entity.CruisePackage;
import com.booking.cruise.service.CruiseService;

@Controller
@RequestMapping("/cruise")
public class CruiseController {

    @Autowired
    private CruiseService cruiseService;

    // LIST
    @GetMapping("/list")
    public String listCruises(Model model) {
        model.addAttribute("cruises", cruiseService.getAllCruises());
        return "cruise-list";
    }

    // ADD PAGE
    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("cruisePackage", new CruisePackage());
        return "cruise-add";
    }

    // SAVE
    @PostMapping("/save")
    public String saveCruise(@ModelAttribute("cruisePackage") CruisePackage cruisePackage) {
        cruiseService.addCruisePackage(cruisePackage);
        return "redirect:/cruise/list";
    }

    // VIEW
    @GetMapping("/details/{id}")
    public String viewCruise(@PathVariable int id, Model model) {

        CruisePackage cruisePackage = cruiseService.getCruiseById(id);

        model.addAttribute("cruisePackage", cruisePackage);

        return "cruise-details";
    }



     //EDIT PAGE
//    @GetMapping("/edit/{id}")
//    public String editPage(@PathVariable Integer id, Model model) {
//        model.addAttribute("cruisePackage",
//                cruiseService.getCruiseById(id));   // ✅ CORRECT
//        return "cruise-edit";
//    }
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable int id, Model model) {

        CruisePackage cruisePackage = cruiseService.getCruiseById(id);

        model.addAttribute("cruisePackage", cruisePackage);

        return "cruise-edit";
    }


//    @GetMapping("/edit/{id}")
//    public String editCruise(@PathVariable int id, Model model) {
//        model.addAttribute("cruisePackage", cruiseService.getCruiseById(id));
//        return "cruise-edit";
//    }

    // UPDATE
    @PostMapping("/update")
    public String updateCruise(@ModelAttribute("cruisePackage") CruisePackage cruisePackage) {
        cruiseService.updateCruisePackage(cruisePackage);
        return "redirect:/cruise/list";
    }
}
