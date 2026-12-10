package com.igor.perguntex.domain.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.checkerframework.checker.units.qual.C;
import org.hibernate.annotations.CreationTimestamp;
import java.time.Instant;

@Entity
@Table(name = "tb_document")
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",nullable = false, updatable = false)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(name = "original_name_file", nullable = false)
    private String originalNameFile;

    @Column(name = "file_size",nullable = false)
    private Long fileSize;

    @CreationTimestamp
    @Column(name = "created_at",nullable = false)
    private Instant createdAt;

    protected Document() {
    }

    @Builder
    public Document(Long id, String originalNameFile, Long fileSize, Instant createdAt) {
        this.id = id;
        this.originalNameFile = originalNameFile;
        this.fileSize = fileSize;
        this.createdAt = createdAt;
    }
}
