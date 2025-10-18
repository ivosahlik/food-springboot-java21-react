package cz.ivosahlik.foodapp.cart.services;

import cz.ivosahlik.foodapp.cart.dtos.CartDTO;
import cz.ivosahlik.foodapp.response.Response;

public interface CartService {

    Response<?> addItemToCart(CartDTO cartDTO);
    Response<?> incrementItem(Long menuId);
    Response<?> decrementItem(Long menuId);
    Response<?> removeItem(Long cartItemId);
    Response<CartDTO> getShoppingCart();
    Response<?> clearShoppingCart();
}
