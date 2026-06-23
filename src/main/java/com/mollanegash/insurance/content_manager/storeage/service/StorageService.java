package com.mollanegash.insurance.content_manager.storeage.service;

import org.springframework.web.multipart.MultipartFile;

public interface StorageService {
	// Saves the file and returns the path/URI string
	String storeFile(MultipartFile file);

	// Reads file content from storage into a byte array
	byte[] readFile(String filepath);
}