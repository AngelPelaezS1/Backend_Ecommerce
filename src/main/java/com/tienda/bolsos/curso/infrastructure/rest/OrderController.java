package com.tienda.bolsos.curso.infrastructure.rest;

import com.tienda.bolsos.curso.application.OrderService;
import com.tienda.bolsos.curso.domain.model.Order;
import com.tienda.bolsos.curso.domain.model.OrderState;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/orders")
@Slf4j
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // http://localhost:8085/api/v1/orders/save
    @PostMapping("/save")
    public ResponseEntity<Order> save(@RequestBody Order order) {
        if (order.getOrderState() == OrderState.CANCELED) {
            order.setOrderState(OrderState.CANCELED);
        } else {
            order.setOrderState(OrderState.CONFIRMED);
        }
        return ResponseEntity.status(201).body(orderService.save(order));
    }

    // http://localhost:8085/api/v1/orders/update/state
    @PutMapping("/update/state")
    public ResponseEntity<Void> updateStateById(@RequestParam UUID id, @RequestParam OrderState state) {
        orderService.updateStateById(id, state);
        return ResponseEntity.ok().build();
    }

    // http://localhost:8085/api/v1/orders/findAll
    @GetMapping("/findAll")
    public ResponseEntity<Iterable<Order>> findAll() {
        return ResponseEntity.ok(orderService.findAll());
    }

    // http://localhost:8085/api/v1/orders/id
    @GetMapping("{id}")
    public ResponseEntity<Order> findById(@PathVariable UUID id){
        return ResponseEntity.ok(orderService.findById(id));
    }

    // http://localhost:8085/api/v1/orders/id/findByUserId
    @GetMapping("{id}/findByUserId")
    public ResponseEntity<List<Order>> findByUserId(@PathVariable UUID id){
        return ResponseEntity.ok(orderService.findByUserId(id));
    }
}
