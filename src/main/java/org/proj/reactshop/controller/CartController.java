package org.proj.reactshop.controller;

import jakarta.servlet.http.HttpSession;
import org.proj.reactshop.model.Product;
import org.proj.reactshop.service.CartService;
import org.proj.reactshop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@Controller
@RequestMapping("/cart")
public class CartController {
    @Autowired
    ProductRepository productRepository;
    @Autowired
    CartService cartService;

    @PostMapping("/add")
    @ResponseBody
    public ResponseEntity<?> addToCart(@RequestParam Long cartId,
                                       @RequestParam Long productId,
                                       @RequestParam(defaultValue = "1") Long quantity) {
        Product product = productRepository.findById(productId).orElse(null);
        if (product != null) {

            if (cartService.addToCart(cartId, product, quantity)) {
                var cartSize = cartService.getCartItemsSize(cartId);
                return ResponseEntity.ok(new HashMap<String, Object>() {{
                    put("success", true);
                    put("message", "Item added to cart!");
                    put("cartSize", cartSize);
                }});
            }
        }

        return ResponseEntity.badRequest().body(new HashMap<String, Object>() {{
            put("success", false);
            put("message", "Product not available or insufficient inventory");
        }});
    }

    @PostMapping("/delete")
    @ResponseBody
    public ResponseEntity<?> deleteFromCart(@RequestParam Long productId,
                                            HttpSession session) {
        var cartId = cartService.retriveCartId(session);
        if (cartService.removeFromCart(cartId, productId)) {
            var cartSize = cartService.getCartItemsSize(cartId);
            return ResponseEntity.ok(new HashMap<String, Object>() {{
                put("success", true);
                put("message", "Item removed from cart!");
                put("cartSize", cartSize);
            }});
        }

        return ResponseEntity.badRequest().body(new HashMap<String, Object>() {{
            put("success", false);
            put("message", "Product not available");
        }});
    }

    @PostMapping("/apply")
    @ResponseBody
    public ResponseEntity<?> applyPayment(HttpSession session) {
        var cartId = cartService.retriveCartId(session);
        cartService.cleanCart(cartId);

        return ResponseEntity.ok(new HashMap<String, Object>() {{
            put("success", true);
            put("message", "Payment successful!");
       }});
    }

}
