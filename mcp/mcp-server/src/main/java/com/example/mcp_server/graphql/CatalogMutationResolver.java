package com.example.mcp_server.graphql;

import com.coxautodev.graphql.tools.GraphQLMutationResolver;
import com.example.mcp_server.model.Author;
import com.example.mcp_server.model.Book;
import com.example.mcp_server.repository.AuthorRepository;
import com.example.mcp_server.repository.BookRepository;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class CatalogMutationResolver implements GraphQLMutationResolver {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public CatalogMutationResolver(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    public Author createAuthor(String name) {
        Author author = new Author(name);
        return authorRepository.save(author);
    }

    public Author updateAuthor(Long id, String name) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        author.setName(name);
        return authorRepository.save(author);
    }

    public Boolean deleteAuthor(Long id) {
        authorRepository.deleteById(id);
        return true;
    }

    public Book createBook(String title, List<Long> authorIds) {
        Book book = new Book(title);

        // Add authors
        Set<Author> authors = new HashSet<>(authorRepository.findAllById(authorIds));
        book.setAuthors(authors);

        Book savedBook = bookRepository.save(book);

        // Update authors' books collections
        for (Author author : authors) {
            author.getBooks().add(savedBook);
            authorRepository.save(author);
        }

        return savedBook;
    }

    public Book updateBook(Long id, String title) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        book.setTitle(title);
        return bookRepository.save(book);
    }

    public Boolean deleteBook(Long id) {
        bookRepository.deleteById(id);
        return true;
    }

    // Relations
    public Book addAuthorToBook(Long bookId, Long authorId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found"));

        book.getAuthors().add(author);
        author.getBooks().add(book);

        authorRepository.save(author);
        return bookRepository.save(book);
    }

    public Book removeAuthorFromBook(Long bookId, Long authorId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found"));

        book.getAuthors().remove(author);
        author.getBooks().remove(book);

        authorRepository.save(author);
        return bookRepository.save(book);
    }

}