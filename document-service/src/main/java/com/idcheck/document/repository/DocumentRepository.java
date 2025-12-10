package com.idcheck.document.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.idcheck.document.entity.Document;

@Repository
public interface DocumentRepository extends JpaRepository<Document, String> {
    List<Document> findByOwnerUserId(String ownerUserId);
    Optional<Document> findByIdAndOwnerUserId(String id, String ownerUserId);
}