package org.proj.reactshop.service;

import jakarta.servlet.http.HttpSession;
import org.proj.reactshop.model.Cart;
import org.proj.reactshop.model.CartItem;
import org.proj.reactshop.model.Product;
import org.proj.reactshop.repository.CartRepository;
import org.proj.reactshop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Set;

@Service
public class CartService {
    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemService cartItemService;

    @Autowired
    private ProductRepository productRepository;

    public Long createCart() {
        return cartRepository.save(new Cart()).getId();
    }

    public Long createCartIfNotExist(Long cartId) {
        if (cartRepository.existsById(cartId)) return cartId;
        return cartRepository.save(new Cart()).getId();
    }

    public Long retriveCartId(HttpSession session) {
        var cartId = (Long) session.getAttribute("cartId");
        if (cartId == null) {
            cartId = createCart();
            session.setAttribute("cartId", cartId);
        }
        return cartId;
    }

    public boolean addToCart(Long cartId, Product product, Long quantity) {
        var cart = cartRepository.findById(cartId);
        if (cart.isEmpty()) return false;

        var item = cartItemService.findItem(cartId, product);
        if (item == null) {
            var newItem = new CartItem();
            newItem.setCart(cart.get());
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            newItem.setUnitPrice(product.getPrice());
            return cartItemService.addItem(newItem);
        }
        item.setQuantity(quantity);
        return true;
    }

    public boolean removeFromCart(Long cartId, Long productId) {
        return cartItemService.removeFromCart(cartId, productId);
    }

    public void cleanCart(Long cartId) {
        cartItemService.cleanCart(cartId);
    }

    public Set<CartItem> getCartList(Long cartId) { return cartItemService.findList(cartId); }
    public Long getCartItemsSize(Long cartId) {
        return cartItemService.getSize(cartId);
    }

    public BigDecimal getTotalAmount(Long cartId) {
        BigDecimal total = BigDecimal.ZERO;
        var cart = cartRepository.findById(cartId);
        if (cart.isEmpty()) return total;

        for (CartItem item : cart.get().getItems()) {
            BigDecimal itemPrice = item.getUnitPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));
            total = total.add(itemPrice);
        }
        return total;
    }

}
