package org.proj.reactshop.service;

import org.proj.reactshop.model.CartItem;
import org.proj.reactshop.model.Product;
import org.proj.reactshop.repository.CartItemRepository;
import org.proj.reactshop.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@Service
public class CartItemService {
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private CartItemRepository cartItemRepository;

    CartItem findItem(Long cartId, Product product) {
        return cartRepository.findById(cartId)
                .flatMap(cart -> cart.getItems().stream()
                        .filter(item -> item.getProduct().getId().equals(product.getId()))
                        .findFirst())
                .orElse(null);
    }

    Set<CartItem> findList(Long cartId) {
        var cart = cartRepository.findById(cartId).orElse(null);
        if (cart != null) return cart.getItems();

        return new HashSet<>();
    }

    Boolean addItem(CartItem item) {
        if (item == null) return false;

        cartItemRepository.saveAndFlush(item);
        return true;
    }

    boolean removeFromCart(Long cartId, Long productId) {
        var cart = cartRepository.findById(cartId).orElse(null);
        if (cart == null) return false;

        Iterator<CartItem> iterator = cart.getItems().iterator();
        while (iterator.hasNext()) {
            var item = iterator.next();
            if (item.getProduct().getId().equals(productId)) {
                iterator.remove();
                cartItemRepository.deleteById(item.getId());
            }
        }
        return true;
    }

    void cleanCart(Long cartId) {
        var cart = cartRepository.findById(cartId).orElse(null);
        if (cart == null) return;

        Iterator<CartItem> iterator = cart.getItems().iterator();
        while (iterator.hasNext()) {
            var item = iterator.next();
            iterator.remove();
            cartItemRepository.deleteById(item.getId());
        }
    }

    Long getSize(Long cartId) {
        return cartItemRepository.findAll()
                .stream()
                .filter(item -> item.getCart().getId().equals(cartId))
                .count();
    }
}
