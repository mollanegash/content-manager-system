package com.mollanegash.insurance.content_manager.model;

import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
//Metadata

@Table(name = "documents")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Document {
	@Id // Required: Marks this as the primary key
	@GeneratedValue(strategy = GenerationType.UUID) // Automatically generates a unique ID
	private String id;
	private String title;
	private String owner;
	private String department;
	private String filepath;
	private LocalDateTime createdAt;

	// This method runs automatically before the object is saved to the DB
	@PrePersist
	protected void onCreate() {
		this.createdAt = LocalDateTime.now();
	}
}
