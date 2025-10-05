package com.codeartist.blogpost.dto;

import com.codeartist.blogpost.entity.BlogEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class BlogDto  {
    private Long id;
    private String title;
    private String content;
    private String category;
    private List<String> tags;

    private LocalDateTime createdAt;


    private LocalDateTime updatedAt;
}
