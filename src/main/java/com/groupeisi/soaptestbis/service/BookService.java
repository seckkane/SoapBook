package com.groupeisi.soaptestbis.service;

import com.groupeisi.soaptestbis.model.Book;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Service qui gère la logique métier des livres
 * Simule une base de données en mémoire
 */
@Service
public class BookService {

    // Simule une base de données en mémoire
    private final Map<Long, Book> bookDatabase = new HashMap<>();

    // Compteur pour générer des IDs automatiquement
    private final AtomicLong idCounter = new AtomicLong(1);

    // Constructeur | initialise quelques livres d'exemple
    public BookService() {
        // Ajouter des livres de test
        addBook("Le Petit Prince", "Antoine de Saint-Exupéry", "978-2070612758", 1943, 12.90);
        addBook("1984", "George Orwell", "978-0451524935", 1949, 15.50);
        addBook("L'Étranger", "Albert Camus", "978-2070360024", 1942, 10.00);
    }

    /**
     * Récupérer un livre par son ID
     */
    public Book getBookById(Long id) {
        Book book = bookDatabase.get(id);
        if (book == null) {
            throw new RuntimeException("Livre non trouvé avec l'ID : " + id);
        }
        return book;
    }

    /**
     * Récupérer tous les livres
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(bookDatabase.values());
    }

    /**
     * Ajouter un nouveau livre
     */
    public Book addBook(String title, String author, String isbn, Integer publishedYear, Double price) {
        Long id = idCounter.getAndIncrement();
        Book book = new Book(id, title, author, isbn, publishedYear, price);
        bookDatabase.put(id, book);
        System.out.println("Livre ajouté : " + book);
        return book;
    }

    /**
     * Mettre à jour un livre existant
     */
    public Book updateBook(Long id, String title, String author, String isbn, Integer publishedYear, Double price) {
        Book existingBook = getBookById(id); // Vérifie que le livre existe

        existingBook.setTitle(title);
        existingBook.setAuthor(author);
        existingBook.setIsbn(isbn);
        existingBook.setPublishedYear(publishedYear);
        existingBook.setPrice(price);

        bookDatabase.put(id, existingBook);
        System.out.println("Livre mis à jour : " + existingBook);
        return existingBook;
    }

    /**
     * Supprimer un livre
     */
    public boolean deleteBook(Long id) {
        Book removedBook = bookDatabase.remove(id);
        if (removedBook != null) {
            System.out.println("Livre supprimé : " + removedBook);
            return true;
        }
        return false;
    }

    /**
     * Vérifier si un livre existe
     */
    public boolean bookExists(Long id) {
        return bookDatabase.containsKey(id);
    }
}