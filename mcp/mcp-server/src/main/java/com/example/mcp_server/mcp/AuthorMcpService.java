package com.example.mcp_server.mcp;

import com.example.mcp_server.graphql.CatalogMutationResolver;
import com.example.mcp_server.graphql.CatalogQueryResolver;
import com.example.mcp_server.model.Author;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorMcpService {

    private final CatalogQueryResolver catalogQueryResolver;
    private final CatalogMutationResolver catalogMutationResolver;

    public AuthorMcpService(CatalogQueryResolver catalogQueryResolver,
                            CatalogMutationResolver catalogMutationResolver) {
        this.catalogQueryResolver = catalogQueryResolver;
        this.catalogMutationResolver = catalogMutationResolver;
    }

    @McpTool(name = "get_authors", description = "Get all authors from the library")
    public List<Author> getAuthors() {
        return catalogQueryResolver.authors();
    }

    @McpTool(name = "get_author", description = "Get author by ID")
    public Author getAuthor(@McpToolParam(description = "Author ID", required = true) Long authorId) {
        return catalogQueryResolver.author(authorId);
    }

    @McpTool(name = "search_authors", description = "Search authors by name")
    public List<Author> searchAuthors(@McpToolParam(description = "Author name to search", required = true) String name) {
        return catalogQueryResolver.searchAuthors(name);
    }

    @McpTool(name = "create_author", description = "Create a new author")
    public Author createAuthor(@McpToolParam(description = "Author name", required = true) String name) {
        return catalogMutationResolver.createAuthor(name);
    }

    @McpTool(name = "update_author", description = "Update author name")
    public Author updateAuthor(
            @McpToolParam(description = "Author ID", required = true) Long authorId,
            @McpToolParam(description = "New author name", required = true) String name) {
        return catalogMutationResolver.updateAuthor(authorId, name);
    }

    @McpTool(name = "delete_author", description = "Delete author by ID")
    public Boolean deleteAuthor(@McpToolParam(description = "Author ID", required = true) Long authorId) {
        return catalogMutationResolver.deleteAuthor(authorId);
    }

}