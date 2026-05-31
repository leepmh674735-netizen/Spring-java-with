package com.winter.minor.securtity;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.winter.minor.service.Product;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final List<Product> products = List.of(
        new Product(1L, "애플워치", "애플에서 출시한 스마트와치"),
        new Product(2L, "갤럭시와치", "삼성에서 출시한 스마트 와치"),
        new Product(3L, "미밴드", "샤오미에서 출시한 스마트밴드")
    );
   
    @GetMapping("/product/list")
    public String getProducts(Model model) {
        model.addAttribute("products", products);
        return "product-list";
    }
}