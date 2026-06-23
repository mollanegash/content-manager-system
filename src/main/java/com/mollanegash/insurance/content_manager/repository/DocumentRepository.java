package com.mollanegash.insurance.content_manager.repository;

import com.mollanegash.insurance.content_manager.model.Document;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentRepository extends JpaRepository<Document, String> {
	// Standard JpaRepository provides save(), findById(), findAll(), deleteById(),
	// etc.
	List<Document> findByTitleContainingIgnoreCase(String title);

	List<Document> findByOwner(String ownerId);

}