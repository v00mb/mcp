package com.example.mcp_server.util;

import com.example.mcp_server.model.Author;
import com.example.mcp_server.model.Book;
import com.example.mcp_server.repository.AuthorRepository;
import com.example.mcp_server.repository.BookRepository;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
public class DataInitializer {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public DataInitializer(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @PostConstruct
    @Transactional
    public void init() {
        if (authorRepository.count() > 0) {
            return;
        }

        Author author1 = new Author("J.K. Rowling");
        Author author2 = new Author("George Orwell");
        Author author3 = new Author("Isaac Asimov");
        Author author4 = new Author("Stephen King");

        Book book1 = new Book("Harry Potter and the Philosopher's Stone");
        Book book2 = new Book("1984");
        Book book3 = new Book("Animal Farm");
        Book book4 = new Book("Foundation");
        Book book5 = new Book("I, Robot");
        Book book6 = new Book("The Shining");
        Book book7 = new Book("Science Fiction Anthology");

        authorRepository.saveAll(List.of(author1, author2, author3, author4));
        bookRepository.saveAll(List.of(book1, book2, book3, book4, book5, book6, book7));

        author1.getBooks().addAll(Set.of(book1, book7));
        author2.getBooks().addAll(Set.of(book2, book3));
        author3.getBooks().addAll(Set.of(book4, book5, book7));
        author4.getBooks().add(book6);

        book1.getAuthors().add(author1);
        book2.getAuthors().add(author2);
        book3.getAuthors().add(author2);
        book4.getAuthors().add(author3);
        book5.getAuthors().add(author3);
        book6.getAuthors().add(author4);
        book7.getAuthors().addAll(Set.of(author1, author3));

        authorRepository.saveAll(List.of(author1, author2, author3, author4));
        bookRepository.saveAll(List.of(book1, book2, book3, book4, book5, book6, book7));
    }

}