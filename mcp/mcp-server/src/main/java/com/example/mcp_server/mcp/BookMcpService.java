package com.example.mcp_server.mcp;

import com.example.mcp_server.graphql.CatalogMutationResolver;
import com.example.mcp_server.graphql.CatalogQueryResolver;
import com.example.mcp_server.model.Book;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookMcpService {

    private final CatalogQueryResolver catalogQueryResolver;
    private final CatalogMutationResolver catalogMutationResolver;

    public BookMcpService(CatalogQueryResolver catalogQueryResolver,
                          CatalogMutationResolver catalogMutationResolver) {
        this.catalogQueryResolver = catalogQueryResolver;
        this.catalogMutationResolver = catalogMutationResolver;
    }

    @McpTool(name = "get_books", description = "Get all books from the library")
    public List<Book> getBooks() {
        return catalogQueryResolver.books();
    }

    @McpTool(name = "get_book", description = "Get book by ID")
    public Book getBook(@McpToolParam(description = "Book ID", required = true) Long bookId) {
        return catalogQueryResolver.book(bookId);
    }

    @McpTool(name = "search_books", description = "Search books by title")
    public List<Book> searchBooks(@McpToolParam(description = "Book title to search", required = true) String title) {
        return catalogQueryResolver.searchBooks(title);
    }

    @McpTool(name = "get_books_by_author", description = "Get all books by specific author")
    public List<Book> getBooksByAuthor(@McpToolParam(description = "Author ID", required = true) Long authorId) {
        return catalogQueryResolver.booksByAuthor(authorId);
    }

    @McpTool(name = "create_book", description = "Create a new book with authors")
    public Book createBook(
            @McpToolParam(description = "Book title", required = true) String title,
            @McpToolParam(description = "List of author IDs", required = true) List<Long> authorIds) {
        return catalogMutationResolver.createBook(title, authorIds);
    }

    @McpTool(name = "update_book", description = "Update book title")
    public Book updateBook(
            @McpToolParam(description = "Book ID", required = true) Long bookId,
            @McpToolParam(description = "New book title", required = true) String title) {
        return catalogMutationResolver.updateBook(bookId, title);
    }

    @McpTool(name = "delete_book", description = "Delete book by ID")
    public Boolean deleteBook(@McpToolParam(description = "Book ID", required = true) Long bookId) {
        return catalogMutationResolver.deleteBook(bookId);
    }

}