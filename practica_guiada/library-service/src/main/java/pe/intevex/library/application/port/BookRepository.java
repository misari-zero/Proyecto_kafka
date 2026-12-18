package pe.intevex.library.application.port;

import org.springframework.stereotype.Repository;
import pe.intevex.library.domain.Book;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository {
    List<Book> findAll();

    Optional<Book> findByIsbn(String isbn);

    boolean existsByIsbn(String isbn);

    void save(Book book);

    void deleteByIsbn(String isbn);
}
