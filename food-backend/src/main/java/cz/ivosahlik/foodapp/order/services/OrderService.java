package cz.ivosahlik.foodapp.order.services;

import cz.ivosahlik.foodapp.enums.OrderStatus;
import cz.ivosahlik.foodapp.order.dtos.OrderDTO;
import cz.ivosahlik.foodapp.order.dtos.OrderItemDTO;
import cz.ivosahlik.foodapp.response.Response;
import org.springframework.data.domain.Page;

import java.util.List;

public interface OrderService {

    Response<?> placeOrderFromCart();
    Response<OrderDTO> getOrderById(Long id);
    Response<Page<OrderDTO>> getAllOrders(OrderStatus orderStatus, int page, int size);
    Response<List<OrderDTO>> getOrdersOfUser();
    Response<OrderItemDTO> getOrderItemById(Long orderItemId);
    Response<OrderDTO> updateOrderStatus(OrderDTO orderDTO);
    Response<Long> countUniqueCustomers();
}
