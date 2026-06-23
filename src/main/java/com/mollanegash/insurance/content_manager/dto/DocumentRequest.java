package com.mollanegash.insurance.content_manager.dto;

// Ensure your record fields match the names you call in the service
public record DocumentRequest(String title, String ownerId) {
}