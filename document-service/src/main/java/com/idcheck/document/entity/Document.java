package com.idcheck.document.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "documents")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Document {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    private String fileName;
    private String originalFileName;
    private String fileType;
    private Long fileSize;
    
    @CreationTimestamp
    private LocalDateTime uploadDate;
    
    @UpdateTimestamp
    private LocalDateTime lastModifiedDate;
    
    @Enumerated(EnumType.STRING)
    private DocumentType documentType;
    
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private VerificationStatus status = VerificationStatus.PENDING;
    
    private String ownerUserId;
    private String filePath;
    private String description;
}
