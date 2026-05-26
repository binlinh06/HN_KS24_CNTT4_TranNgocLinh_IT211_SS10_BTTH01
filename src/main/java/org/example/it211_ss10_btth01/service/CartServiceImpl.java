package org.example.it211_ss10_btth01.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.it211_ss10_btth01.dto.CartItemDTO;
import org.example.it211_ss10_btth01.entity.CartItem;
import org.example.it211_ss10_btth01.repositoy.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepository;
    @Override
    public CartItem addToCart(CartItemDTO dto) {
        log.info(
                "Request thêm sản phẩm vào giỏ: userId={}, productId={}, quantity={}",
                dto.getUserId(),
                dto.getProductId(),
                dto.getQuantity()
        );
        CartItem existingItem = cartRepository
                .findByUserIdAndProductId(
                        dto.getUserId(),
                        dto.getProductId()
                )
                .orElse(null);

        // Nếu đã tồn tại -> cộng dồn
        if (existingItem != null) {

            existingItem.setQuantity(
                    existingItem.getQuantity() + dto.getQuantity()
            );

            log.info(
                    "Cập nhật số lượng sản phẩm thành công: productId={}, quantity={}",
                    existingItem.getProductId(),
                    existingItem.getQuantity()
            );

            return existingItem;
        }

        // Nếu chưa tồn tại -> tạo mới
        CartItem newItem = new CartItem();

        newItem.setUserId(dto.getUserId());
        newItem.setProductId(dto.getProductId());
        newItem.setQuantity(dto.getQuantity());

        CartItem savedItem = cartRepository.save(newItem);

        log.info(
                "Thêm sản phẩm mới vào giỏ thành công: id={}, productId={}",
                savedItem.getId(),
                savedItem.getProductId()
        );

        return savedItem;
    }

    @Override
    public List<CartItem> getCartByUserId(String userId) {
        log.info("Lấy danh sách giỏ hàng của userId={}", userId);

        return cartRepository.findByUserId(userId);
    }
}
