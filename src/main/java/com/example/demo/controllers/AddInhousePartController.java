package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.service.InhousePartService;
import com.example.demo.service.InhousePartServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import javax.validation.Valid;

@Controller
public class AddInhousePartController {
    @Autowired
    private ApplicationContext context;

    @GetMapping("/showFormAddInPart")
    public String showFormAddInhousePart(Model theModel) {
        InhousePart inhousepart = new InhousePart();
        theModel.addAttribute("inhousepart", inhousepart);
        return "InhousePartForm";
    }

    @PostMapping("/showFormAddInPart")
    public String submitForm(@Valid @ModelAttribute("inhousepart") InhousePart part,
                             BindingResult binding,
                             Model theModel) {
        theModel.addAttribute("inhousepart", part);

        // Specific messages
        if (part.getInv() < part.getMinInv()) {
            binding.rejectValue("inv", "error.inhousepart", "Inventory cannot be below the minimum.");
        }
        if (part.getInv() > part.getMaxInv()) {
            binding.rejectValue("inv", "error.inhousepart", "Inventory cannot be above the maximum.");
        }

        if (binding.hasErrors()) {
            return "InhousePartForm";
        }

        InhousePartService repo = context.getBean(InhousePartServiceImpl.class);
        InhousePart existing = repo.findById((int) part.getId());
        if (existing != null) {
            part.setProducts(existing.getProducts());
        }
        repo.save(part);
        return "confirmationaddpart";
    }
}
