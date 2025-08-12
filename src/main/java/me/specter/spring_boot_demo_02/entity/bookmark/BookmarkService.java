package me.specter.spring_boot_demo_02.entity.bookmark;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.specter.spring_boot_demo_02.entity.book.Book;
import me.specter.spring_boot_demo_02.entity.book.BookRepository;
import me.specter.spring_boot_demo_02.exception.DataNotFoundException;
import me.specter.spring_boot_demo_02.exception.ErrorDescriptionConstants;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookmarkService {
    
    private final BookRepository bookRepository;
    private final BookmarkRepository bookmarkRepository;

    public List<Book> findTop3Books() {
        PageRequest pageRequest = PageRequest.of(0, 3);
        return bookmarkRepository.findTop3Books(pageRequest);
    }

    
    @Transactional
    public List<Book> findBookmarkedBooks(String appUserId){
         return 
            this.bookmarkRepository
                .findByAppUserId(appUserId)
                .stream()
                .map(bm -> bm.getBook())
                .toList();
    }
    

    public Book addBookmark(String appUserId, String bookId){
        Book book = this.bookRepository
            .findById(bookId)
            .orElseThrow(
                () -> new DataNotFoundException(ErrorDescriptionConstants.BOOK_WITH_ID_NOT_FOUND.formatted(bookId))
            );

        Bookmark bookmark = new Bookmark();
        bookmark.setAppUserId(appUserId);
        bookmark.setBook(book);
        bookmark.setLastUpdated(LocalDateTime.now());

        this.bookmarkRepository.save(bookmark);

        return book;
    }

    public void deleteBookmark(Integer bookmarkId){

        Bookmark bookmark = this.bookmarkRepository
            .findById(bookmarkId)
            .orElseThrow(() -> 
                new DataNotFoundException(ErrorDescriptionConstants.BOOKMARK_NOT_FOUND
            ));

        this.bookmarkRepository.delete(bookmark);

    }

}
