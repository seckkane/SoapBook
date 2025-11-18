package com.groupeisi.soaptestbis.endpoint;

import com.groupeisi.soaptestbis.generated.*;
import com.groupeisi.soaptestbis.model.Book;
import com.groupeisi.soaptestbis.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

/**
 * Endpoint SOAP pour gérer les requêtes sur les livres
 * Cette classe reçoit les requêtes SOAP et renvoie les réponses
 */
@Endpoint
public class BookEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/books";

    @Autowired
    private BookService bookService;

    /**
     * Récupérer un livre par son ID
     * URL: /ws avec action GetBookRequest
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetBookRequest")
    @ResponsePayload
    public GetBookResponse getBook(@RequestPayload GetBookRequest request) {
        GetBookResponse response = new GetBookResponse();

        // Récupérer le livre depuis le service
        Book book = bookService.getBookById(request.getId());

        // Convertir vers l'objet SOAP
        com.groupeisi.soaptestbis.generated.Book soapBook = convertToSoapBook(book);
        response.setBook(soapBook);

        return response;
    }

    /**
     * Récupérer tous les livres
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetAllBooksRequest")
    @ResponsePayload
    public GetAllBooksResponse getAllBooks(@RequestPayload GetAllBooksRequest request) {
        GetAllBooksResponse response = new GetAllBooksResponse();

        // Récupérer tous les livres
        List<Book> books = bookService.getAllBooks();

        // Convertir chaque livre vers l'objet SOAP
        for (Book book : books) {
            response.getBooks().add(convertToSoapBook(book));
        }

        return response;
    }

    /**
     * Ajouter un nouveau livre
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "AddBookRequest")
    @ResponsePayload
    public AddBookResponse addBook(@RequestPayload AddBookRequest request) {
        AddBookResponse response = new AddBookResponse();

        // Ajouter le livre
        Book book = bookService.addBook(
                request.getTitle(),
                request.getAuthor(),
                request.getIsbn(),
                request.getPublishedYear(),
                request.getPrice()
        );

        // Renvoyer le livre créé apres conversion
        response.setBook(convertToSoapBook(book));
        return response;
    }

    /**
     * Mettre à jour un livre existant
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "UpdateBookRequest")
    @ResponsePayload
    public UpdateBookResponse updateBook(@RequestPayload UpdateBookRequest request) {
        UpdateBookResponse response = new UpdateBookResponse();

        // Mettre à jour le livre
        Book book = bookService.updateBook(
                request.getId(),
                request.getTitle(),
                request.getAuthor(),
                request.getIsbn(),
                request.getPublishedYear(),
                request.getPrice()
        );

        // Renvoyer le livre mis à jour
        response.setBook(convertToSoapBook(book));

        return response;
    }

    /**
     * Supprimer un livre
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "DeleteBookRequest")
    @ResponsePayload
    public DeleteBookResponse deleteBook(@RequestPayload DeleteBookRequest request) {
        DeleteBookResponse response = new DeleteBookResponse();

        // Supprimer le livre
        boolean success = bookService.deleteBook(request.getId());

        response.setSuccess(success);
        if (success) {
            response.setMessage("Livre supprimé avec succès");
        } else {
            response.setMessage("Livre non trouvé");
        }

        return response;
    }

    /**
     * Méthode utilitaire pour convertir un Book Java en Book SOAP
     */
    private com.groupeisi.soaptestbis.generated.Book convertToSoapBook(Book book) {
        com.groupeisi.soaptestbis.generated.Book soapBook = new com.groupeisi.soaptestbis.generated.Book();
        soapBook.setId(book.getId());
        soapBook.setTitle(book.getTitle());
        soapBook.setAuthor(book.getAuthor());
        soapBook.setIsbn(book.getIsbn());
        soapBook.setPublishedYear(book.getPublishedYear());
        soapBook.setPrice(book.getPrice());
        return soapBook;
    }
}
