package com.example.ktra08;

import com.example.ktra08.entity.Book;
import com.example.ktra08.entity.User;
import com.example.ktra08.repository.BookRepository;
import com.example.ktra08.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Ktra08Application {
    public static void main(String[] args) {
        SpringApplication.run(Ktra08Application.class, args);
    }

    @Bean
    CommandLineRunner initAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("123456"));
                admin.setRole("ROLE_ADMIN");
                userRepository.save(admin);
            }
        };
    }

    @Bean
    CommandLineRunner initBooks(BookRepository bookRepository) {
        return args -> {
            saveBookIfMissing(bookRepository,
                    "Lap trinh Java co ban",
                    "Nguyen Van A",
                    120000,
                    20,
                    "https://images.unsplash.com/photo-1515879218367-8466d910aaa4"
            );
            saveBookIfMissing(bookRepository,
                    "Spring Boot thuc chien",
                    "Tran Thi B",
                    180000,
                    15,
                    "https://images.unsplash.com/photo-1532012197267-da84d127e765"
            );
            saveBookIfMissing(bookRepository,
                    "Co so du lieu MySQL",
                    "Le Van C",
                    95000,
                    30,
                    "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c"
            );
            saveBookIfMissing(bookRepository,
                    "Thiet ke Web voi HTML CSS",
                    "Pham Thi D",
                    85000,
                    25,
                    "https://images.unsplash.com/photo-1498050108023-c5249f4df085"
            );
            saveBookIfMissing(bookRepository,
                    "Spring Security can ban",
                    "Hoang Van E",
                    150000,
                    12,
                    "https://images.unsplash.com/photo-1555949963-aa79dcee981c"
            );
            saveBookIfMissing(bookRepository,
                    "Tri tue nhan tao ung dung",
                    "Do Thi F",
                    210000,
                    10,
                    "https://images.unsplash.com/photo-1677442136019-21780ecad995"
            );
        };
    }

    private void saveBookIfMissing(BookRepository bookRepository, String title, String author,
                                   double price, int quantity, String coverImage) {
        if (!bookRepository.existsByTitle(title)) {
            bookRepository.save(createBook(title, author, price, quantity, coverImage));
        }
    }

    private Book createBook(String title, String author, double price, int quantity, String coverImage) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setPrice(price);
        book.setQuantity(quantity);
        book.setCoverImage(coverImage);
        return book;
    }
}
