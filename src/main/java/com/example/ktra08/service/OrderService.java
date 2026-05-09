package com.example.ktra08.service;

import com.example.ktra08.entity.Book;
import com.example.ktra08.entity.Order;
import com.example.ktra08.entity.OrderItem;
import com.example.ktra08.entity.User;
import com.example.ktra08.repository.BookRepository;
import com.example.ktra08.repository.OrderRepository;
import com.example.ktra08.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class OrderService {
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public OrderService(BookRepository bookRepository, UserRepository userRepository, OrderRepository orderRepository) {
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public Order buyBook(Long bookId, int quantity, String username) {
        Book book = bookRepository.findById(bookId).orElseThrow();
        User user = userRepository.findByUsername(username).orElseThrow();

        if (book.getQuantity() < quantity) {
            throw new RuntimeException("Không đủ số lượng sách");
        }

        book.setQuantity(book.getQuantity() - quantity);
        bookRepository.save(book);

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PAID");
        order.setTotalAmount(book.getPrice() * quantity);

        OrderItem item = new OrderItem();
        item.setOrder(order);
        item.setBook(book);
        item.setQuantity(quantity);
        item.setPrice(book.getPrice());

        order.getItems().add(item);

        return orderRepository.save(order);
    }
}
