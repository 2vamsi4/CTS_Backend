package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.AddToCartRequest;
import com.example.demo.entity.Cart;
import com.example.demo.service.CartService;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin("*")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping("/{userId}")
    public Cart getCart(@PathVariable Long userId) {
        return cartService.getCartByUser(userId);
    }

    @PostMapping("/add/{userId}")
    public Cart addToCart(@PathVariable Long userId,
                          @RequestBody AddToCartRequest request) {
        return cartService.addToCart(userId, request);
    }

    @PutMapping("/update/{userId}/{itemId}")
    public Cart updateQuantity(@PathVariable Long userId,
                               @PathVariable Long itemId,
                               @RequestParam int quantity) {
        return cartService.updateQuantity(userId, itemId, quantity);
    }

    @DeleteMapping("/remove/{userId}/{itemId}")
    public Cart removeItem(@PathVariable Long userId,
                           @PathVariable Long itemId) {
        return cartService.removeItem(userId, itemId);
    }
}

