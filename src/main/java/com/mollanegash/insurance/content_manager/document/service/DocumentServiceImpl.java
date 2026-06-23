package com.mollanegash.insurance.content_manager.document.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.mollanegash.insurance.content_manager.dto.DocumentRequest;
import com.mollanegash.insurance.content_manager.dto.DocumentResponse;
import com.mollanegash.insurance.content_manager.model.Document;
import com.mollanegash.insurance.content_manager.repository.DocumentRepository;
import com.mollanegash.insurance.content_manager.storeage.service.StorageService;

@Service // Required for Spring to manage this bean
public class DocumentServiceImpl implements DocumentService {

	private final DocumentRepository repo;
	private final StorageService storageService;

	// Constructor Injection (Standard for Spring)
	public DocumentServiceImpl(DocumentRepository repo, StorageService storageService) {
		this.repo = repo;
		this.storageService = storageService;
	}

	@Override
	public DocumentResponse uploadDocument(MultipartFile file, String title, String ownerId) {
		String fileUri = storageService.storeFile(file);

		Document doc = Document.builder().title(title).owner(ownerId).filepath(fileUri).build();

		return new DocumentResponse(repo.save(doc));
	}

	@Override
	public DocumentResponse getDocumentById(String id) {
		return repo.findById(id).map(DocumentResponse::new)
				.orElseThrow(() -> new RuntimeException("Document not found with id: " + id));
	}

	@Override
	public void deleteDocument(String id) {
		repo.deleteById(id);
	}

	@Override
	public DocumentResponse createDocument(DocumentRequest request) {
		// If this creates a record without a file, keep it separate from
		// uploadDocument.
		// If it requires a file, ensure your request DTO also holds the MultipartFile.
		Document doc = Document.builder().title(request.title()).owner(request.ownerId())
				// .department(request.department()) // Add other fields as needed
				.build();

		return new DocumentResponse(repo.save(doc));
	}

	@Override
	public byte[] downloadDocument(String id) {
		// 1. Find the metadata in the DB
		Document doc = repo.findById(id).orElseThrow(() -> new RuntimeException("Document not found"));

		// 2. Fetch the actual file bytes from storage using the stored filepath
		return storageService.readFile(doc.getFilepath());
	}

}