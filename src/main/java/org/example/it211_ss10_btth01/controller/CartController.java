package org.example.it211_ss10_btth01.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.it211_ss10_btth01.dto.CartItemDTO;
import org.example.it211_ss10_btth01.entity.CartItem;
import org.example.it211_ss10_btth01.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {
    private final CartService cartService;
    @RequestMapping("/add")
    public ResponseEntity<?> addToCart(
            @Valid @RequestBody CartItemDTO dto,
            BindingResult result
    ){
        // Validation lỗi
        if (result.hasErrors()) {

            String errorMessage = result
                    .getFieldError() != null
                    ? result.getFieldError().getDefaultMessage()
                    : "Dữ liệu không hợp lệ";

            log.warn("Dữ liệu không hợp lệ: {}", errorMessage);

            return ResponseEntity.badRequest().body(errorMessage);
        }

        CartItem cartItem = cartService.addToCart(dto);

        return ResponseEntity.ok(cartItem);
    }
    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(
            @PathVariable String userId
    ) {

        List<CartItem> cartItems = cartService.getCartByUserId(userId);

        return ResponseEntity.ok(cartItems);
    }
}
