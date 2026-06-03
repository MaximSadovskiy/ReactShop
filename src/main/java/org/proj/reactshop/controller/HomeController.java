package org.proj.reactshop.controller;

import jakarta.servlet.http.HttpSession;
import org.proj.reactshop.model.CartItem;
import org.proj.reactshop.model.Product;
import org.proj.reactshop.service.CartService;
import org.proj.reactshop.repository.CartRepository;
import org.proj.reactshop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Vector;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@Controller
@RequestMapping("/")
public class HomeController {
    @Autowired
    CartService cartService;
    @Autowired
    ProductRepository productRepository;

    @GetMapping("")
    public String home(Model model, HttpSession session) {
        Object principal = SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();

        if (principal instanceof OAuth2User oauth2User) {
            String email = oauth2User.getAttribute("email");
            String name   = oauth2User.getAttribute("name");
            int f = 1;
            f += 1;
        }
        var cartId = cartService.retriveCartId(session);
        var cartItemSet = cartService.getCartList(cartId);
        Long cartSize = cartService.getCartItemsSize(cartId);

        var cartItems = cartItemSet.stream()
                .map(CartItem::getProduct)
                .map(Product::getId)
                .toList();
        model.addAttribute("cartSize", cartSize);
        model.addAttribute("cartId", cartId);
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("cartItems", cartItems);

        return "MainPage";
    }

    @GetMapping("Cart")
    public String cart(Model model, HttpSession session) {
        var cartId = cartService.retriveCartId(session);
        var list = cartService.getCartList(cartId);
        var products = new Vector<Product>();
        list.forEach(item ->
            products.add(item.getProduct())
        );
        model.addAttribute("productList", products);
        model.addAttribute("totalAmount", cartService.getTotalAmount(cartId));
        return "Cart";
    }

    @GetMapping("Blog")
    public String blog() {
        return "Blog";
    }

    @GetMapping("Contact")
    public String conteact() {
        return "Contact";
    }

    @GetMapping("About")
    public String about() {
        return "About";
    }
}
