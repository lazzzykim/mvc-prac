package hello.productservice.web.controller;

import hello.productservice.domain.product.Product;
import hello.productservice.domain.product.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductRepository productRepository;

    @GetMapping
    public String products(Model model) {
        List<Product> products = productRepository.findAll();
        model.addAttribute("products", products);
        return "product/items";
    }

    @GetMapping("/{productId}")
    public String product(@PathVariable long productId, Model model) {
        Product product = productRepository.findById(productId);
        model.addAttribute("product", product);
        return "product/item";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("product", new Product());
        return "product/addForm";
    }
    public String addProduct(@ModelAttribute Product product, RedirectAttributes redirectAttributes, Model model) {
        Product save = productRepository.save(product);
        redirectAttributes.addAttribute("productId", save.getId());
        redirectAttributes.addAttribute("status", true);
        return "redirect:/product/products/{productId}";
    }

    @GetMapping("/{productId}/edit")
    public String editForm(@PathVariable Long productId, Model model) {
        Product product = productRepository.findById(productId);
        model.addAttribute("product", product);
        return "product/editform";
    }

    @PostMapping("/{productId}/edit")
    public String edit(@PathVariable Long productId, @ModelAttribute Product product) {
        productRepository.update(productId, product);
        return "redirect:/products/{productId}";
    }
}
