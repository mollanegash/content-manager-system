package com.mollanegash.insurance.content_manager.search.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.mollanegash.insurance.content_manager.dto.DocumentResponse;
import com.mollanegash.insurance.content_manager.repository.DocumentRepository;

@Service
public class SearchServiceImpl implements SearchService {

	private final DocumentRepository repository;

	SearchServiceImpl(DocumentRepository repository) {
		this.repository = repository;

	}

	@Override
	public List<DocumentResponse> findByTitle(String title) {
		// TODO Auto-generated method stub
		return repository.findByTitleContainingIgnoreCase(title).stream().map(DocumentResponse::new)
				.collect(Collectors.toList());
	}

	@Override
	public List<DocumentResponse> findByOwner(String ownerId) {

		return repository.findByOwner(ownerId).stream().map(DocumentResponse::new).collect(Collectors.toList());
	}

	@Override
	public List<DocumentResponse> findAll() {

		return repository.findAll().stream().map(DocumentResponse::new).collect(Collectors.toList());

	}

}
