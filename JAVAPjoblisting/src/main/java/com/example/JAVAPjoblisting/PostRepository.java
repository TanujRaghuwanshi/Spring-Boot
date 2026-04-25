package com.example.JAVAPjoblisting;

import com.example.JAVAPjoblisting.models.Post;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PostRepository extends MongoRepository<Post, String> {

    
} 
