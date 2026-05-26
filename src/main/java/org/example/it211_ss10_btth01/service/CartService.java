package org.example.it211_ss10_btth01.service;

import org.example.it211_ss10_btth01.dto.CartItemDTO;
import org.example.it211_ss10_btth01.entity.CartItem;

import java.util.List;

public interface CartService {
    CartItem addToCart(CartItemDTO dto);
    List<CartItem> getCartByUserId(String userId);
}
