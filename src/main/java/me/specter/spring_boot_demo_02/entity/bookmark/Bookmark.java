package me.specter.spring_boot_demo_02.entity.bookmark;

import java.time.LocalDateTime;

import org.springframework.data.annotation.LastModifiedDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import me.specter.spring_boot_demo_02.entity.book.Book;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Bookmark {
    
    // Must init (For unique relationship)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    private String appUserId;

    @LastModifiedDate
    private LocalDateTime lastUpdated;
}
