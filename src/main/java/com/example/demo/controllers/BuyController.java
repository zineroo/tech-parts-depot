package com.example.demo.controllers;

import com.example.demo.repositories.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/products")
public class BuyController {

    private final ProductRepository productRepo;

    public BuyController(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    @PostMapping("/{id}/buy")
    @Transactional
    public String buy(@PathVariable("id") Long id, RedirectAttributes ra) {
        int updated = productRepo.decrementInventoryIfInStock(id);
        if (updated == 1) {
            ra.addFlashAttribute("buyMessage", "Purchase successful.");
        } else {
            ra.addFlashAttribute("buyMessage", "Purchase failed: out of stock.");
        }
        return "redirect:/mainscreen";
    }
}
