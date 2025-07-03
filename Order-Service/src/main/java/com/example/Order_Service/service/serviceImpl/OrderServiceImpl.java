package com.example.Order_Service.service.serviceImpl;

import com.example.Order_Service.Dto.OrderRequestDto;
import com.example.Order_Service.Dto.OrderResponseDto;
import com.example.Order_Service.mapper.OrderMapper;
import com.example.Order_Service.model.OrderModel;
import com.example.Order_Service.repository.OrderRepository;
import com.example.Order_Service.service.OrderService;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public OrderServiceImpl(OrderRepository orderRepository, OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
    }

    /**
     * Saves a new order in the system.
     *
     * <p>
     * Converts the incoming OrderRequestDto to an entity, persists it using the
     * repository,
     * then converts the saved entity back to a OrderResponseDto for return.
     * </p>
     *
     * @param orderRequestDto the data transfer object containing order details to
     *                        save
     * @return the saved order as an OrderResponseDto
     * @throws RuntimeException if any error occurs during the save operation
     */
    @Override
    public OrderResponseDto saveOrder(OrderRequestDto orderRequestDto) {
        OrderModel entity = orderMapper.toEntity(orderRequestDto);
        OrderModel saved = orderRepository.save(entity);
        return orderMapper.toDto(saved);
    }

    /**
     * Retrieves all orders from the database.
     *
     * <p>
     * Fetches all order entities using the repository, then maps each entity
     * to an {@link OrderResponseDto} using the mapper to prepare data for API
     * response.
     * </p>
     *
     * @return a list of {@link OrderResponseDto} representing all stored orders
     */
    @Override
    public List<OrderResponseDto> getOrders() {
        List<OrderModel> orders = this.orderRepository.findAll();
        return orders.stream()
                .map(orderMapper::toDto)
                .toList();

    }

    /**
     * Updates an existing order based on the provided ID and request data.
     *
     * <p>
     * Checks if the order with the given ID exists in the database. If it exists,
     * maps the {@link OrderRequestDto} to an {@link OrderModel}, sets the ID, then
     * saves and returns
     * the updated order as an {@link OrderResponseDto}. Returns {@code null} if the
     * order is not found.
     * </p>
     *
     * @param id              the ID of the order to update
     * @param orderRequestDto the request DTO containing updated order data
     * @return the updated {@link OrderResponseDto}, or {@code null} if no matching
     *         order is found
     */
    @Override
    public OrderResponseDto updateOrder(Long id, OrderRequestDto orderRequestDto) {
        Optional<OrderModel> foundOrder = this.orderRepository.findById(id);
        if (foundOrder.isPresent()) {
            OrderModel updatedOrder = orderMapper.toEntity(orderRequestDto);
            updatedOrder.setId_Order(id);
            OrderModel savedOrder = orderRepository.save(updatedOrder);
            return orderMapper.toDto(savedOrder);
        }

        return null;
    }

    /**
     * Deletes an existing order by its ID.
     *
     * <p>
     * Attempts to retrieve the order entity corresponding to the given ID. If
     * found,
     * deletes the order from the database and returns {@code true}. Otherwise,
     * returns {@code false}
     * indicating the order was not found and no deletion occurred.
     * </p>
     *
     * @param id the ID of the order to be deleted
     * @return {@code true} if the order was successfully deleted; {@code false} if
     *         the order does not exist
     */
    @Override
    public boolean deleteOrder(Long id) {
        Optional<OrderModel> foundOrder = this.orderRepository.findById(id);
        if (foundOrder.isPresent()) {
            OrderModel u = foundOrder.get();
            this.orderRepository.delete(u);
            return true;
        }
        return false;
    }
}
