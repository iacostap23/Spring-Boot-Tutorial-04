package com.example.demo.controllers;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class ProductController {

    
    private static final List<Map<String, Object>> products = new ArrayList<>(List.of(
        Map.of("id", 1, "name", "TV", "description", "Best TV", "price", 1000),
        Map.of("id", 2, "name", "iPhone", "description", "Best iPhone", "price", 900),
        Map.of("id", 3, "name", "Chromecast", "description", "Best Chromecast", "price", 50),
        Map.of("id", 4, "name", "Glasses", "description", "Best Glasses", "price", 40)
    ));

    
    @GetMapping("/products")
    public String index(Model model) {
        model.addAttribute("title", "Products - Online Store");
        model.addAttribute("subtitle", "List of products");
        model.addAttribute("products", products);
        return "product/index";
    }

    
    @GetMapping("/products/{id}")
    public String show(@PathVariable Integer id, Model model) {
        Optional<Map<String, Object>> productOpt = products.stream()
                .filter(p -> p.get("id").equals(id))
                .findFirst();

        if (productOpt.isEmpty()) {
            return "redirect:/";
        }

        Map<String, Object> product = productOpt.get();
        model.addAttribute("title", product.get("name") + " - Online Store");
        model.addAttribute("subtitle", product.get("name") + " - Product Information");
        model.addAttribute("product", product);

        return "product/show";
    }

    // Formulario de creación
    @GetMapping("/products/create")
    public String create(Model model) {
        model.addAttribute("title", "Create Product");
        model.addAttribute("productForm", new ProductForm());
        return "product/create";
    }

    // Guardar nuevo producto 
    @PostMapping("/products/save")
    public String save(
            @Valid @ModelAttribute("productForm") ProductForm productForm,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("title", "Create Product");
            return "product/create";
        }

        
        Map<String, Object> newProduct = new HashMap<>();
        newProduct.put("id", products.size() + 1);
        newProduct.put("name", productForm.getName());
        newProduct.put("description", "Nuevo producto creado");
        newProduct.put("price", productForm.getPrice());

        products.add(newProduct);

        return "product/success";
    }
}
