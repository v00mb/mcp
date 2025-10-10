package com.example.mcp_server.mcp;

import com.example.mcp_server.graphql.CatalogMutationResolver;
import com.example.mcp_server.model.Book;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

@Service
public class RelationMcpService {

    private final CatalogMutationResolver catalogMutationResolver;

    public RelationMcpService(CatalogMutationResolver catalogMutationResolver) {
        this.catalogMutationResolver = catalogMutationResolver;
    }

    @McpTool(name = "add_author_to_book", description = "Add author to book")
    public Book addAuthorToBook(
            @McpToolParam(description = "Book ID", required = true) Long bookId,
            @McpToolParam(description = "Author ID", required = true) Long authorId) {
        return catalogMutationResolver.addAuthorToBook(bookId, authorId);
    }

    @McpTool(name = "remove_author_from_book", description = "Remove author from book")
    public Book removeAuthorFromBook(
            @McpToolParam(description = "Book ID", required = true) Long bookId,
            @McpToolParam(description = "Author ID", required = true) Long authorId) {
        return catalogMutationResolver.removeAuthorFromBook(bookId, authorId);
    }

//    @McpTool(name = "get_authors_by_book", description = "Get all authors of a specific book")
//    public List<Author> getAuthorsByBook(@McpToolParam(description = "Book ID", required = true) Long bookId) {
//        // return catalogMutationResolver.getAuthorsByBook(bookId);
//    }

}