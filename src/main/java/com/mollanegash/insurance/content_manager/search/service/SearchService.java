package com.mollanegash.insurance.content_manager.search.service;
import com.mollanegash.insurance.content_manager.dto.DocumentResponse;
import java.util.List;

public interface SearchService {
	List<DocumentResponse> findByTitle(String title);
    List<DocumentResponse> findByOwner(String ownerId);
    List<DocumentResponse> findAll();

}
