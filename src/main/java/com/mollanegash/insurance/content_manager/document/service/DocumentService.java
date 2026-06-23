package com.mollanegash.insurance.content_manager.document.service;

import org.springframework.web.multipart.MultipartFile;
import com.mollanegash.insurance.content_manager.dto.DocumentRequest;
import com.mollanegash.insurance.content_manager.dto.DocumentResponse;

public interface DocumentService {
	DocumentResponse createDocument(DocumentRequest request);

	DocumentResponse uploadDocument(MultipartFile file, String title, String ownerId);

	DocumentResponse getDocumentById(String id);

	void deleteDocument(String id);

	// Updated: Returning byte[] allows the controller to send the actual file to
	// the user
	byte[] downloadDocument(String id);// Returns the actual file data
	
}