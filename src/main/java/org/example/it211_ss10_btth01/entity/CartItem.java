package org.example.it211_ss10_btth01.entity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Builder
public class CartItem {

    private Long id;

    private String userId;

    private String productId;

    private Integer quantity;
}
