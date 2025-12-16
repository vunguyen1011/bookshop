package com.thanglong.project.infrastructure.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "book_category",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"book_id", "category_id"})
        }
)
@NoArgsConstructor
@AllArgsConstructor
public class BookCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "book_id", nullable = false)
    private Integer bookId;

    @Column(name = "category_id", nullable = false)
    private Integer categoryId;
}
