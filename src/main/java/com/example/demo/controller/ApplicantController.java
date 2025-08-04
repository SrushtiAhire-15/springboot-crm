package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;

import com.example.demo.entity.Applicant;
import com.example.demo.repositories.ApplicantRepository;

@Controller
public class ApplicantController {
	
	@Autowired
    private ApplicantRepository applicantRepo;

    // --- Counsellor: Add Applicant ---
    @GetMapping("/counsellor/applicant-form")
    public String showApplicantForm(Model model) {
        model.addAttribute("applicant", new Applicant());
        return "counsellor/applicant-form";
    }

    @PostMapping("/counsellor/save-applicant")
    public String saveApplicant(@ModelAttribute Applicant applicant) {
        applicantRepo.save(applicant);
        return "redirect:/counsellor/home?success";
    }

    // --- Admin: View All Applicants ---
    @GetMapping("/admin/applicants")
    public String viewAllApplicants(Model model) {
        model.addAttribute("applicants", applicantRepo.findAll());
        return "admin/applicant-list";
    }

}
