package com.example.ktra08.service;

import com.example.ktra08.repository.BookRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiService {
    private final ChatClient chatClient;
    private final BookRepository bookRepository;

    public AiService(ChatClient.Builder builder, BookRepository bookRepository) {
        this.chatClient = builder.build();
        this.bookRepository = bookRepository;
    }

    public String ask(String question) {
        var books = bookRepository.findAll();

        StringBuilder dbContext = new StringBuilder();
        for (var book : books) {
            dbContext.append("ID: ").append(book.getId())
                    .append(", Ten sach: ").append(book.getTitle())
                    .append(", Tac gia: ").append(book.getAuthor())
                    .append(", Gia: ").append(book.getPrice())
                    .append(", So luong: ").append(book.getQuantity())
                    .append("\n");
        }

        String systemPrompt = """
                Ban la tro ly ban sach cho website bookstore.
                Chi tra loi ve sach trong database duoi day.
                Khong viet code, khong giai thich lap trinh, khong tao ung dung moi.
                Neu nguoi dung hoi goi y sach, hay chon sach phu hop tu database va neu ly do ngan gon.
                Neu database khong co sach phu hop, hay noi database hien khong co sach phu hop.
                Tra loi bang tieng Viet co dau, ngan gon.
                """;

        String userPrompt = """
                Du lieu sach trong database:
                %s

                Cau hoi cua khach hang:
                %s
                """.formatted(dbContext, question);

        try {
            return chatClient.prompt()
                    .system(systemPrompt)
                    .user(userPrompt)
                    .call()
                    .content();
        } catch (Exception e) {
            return "Khong the goi AI. Hay kiem tra API key, model va ket noi mang. Loi: "
                    + e.getMessage();
        }
    }
}
