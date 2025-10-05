package com.codeartist.blogpost.services;

import com.codeartist.blogpost.dto.BlogDto;
import com.codeartist.blogpost.entity.BlogEntity;
import com.codeartist.blogpost.repository.BlogRepo;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.expression.AccessException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BlogService {
    @Autowired
    BlogRepo blogRepo;
    public BlogEntity saveInDb(BlogEntity blogEntity){
        BlogEntity  blogEntity1= new BlogEntity();
        try{
            blogEntity1= blogRepo.save(blogEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blogEntity;
    }

    public  BlogDto fetchBlog(Long id) throws AccessException {
        Optional<BlogEntity> optionalBlogDto = blogRepo.findById(id);
        if(optionalBlogDto.isEmpty()){
            throw new AccessException("No data present") ;
        }
        return convertToDto(optionalBlogDto.get());
    }



    public List<BlogEntity> getAllBlog() throws AccessException {
        Iterable<BlogEntity> iterable ;
        try {
             iterable = blogRepo.findAll();

        }catch (Exception e){
            throw new AccessException("No data found");
        }
        List<BlogEntity> blogEntities= new ArrayList<>();
        iterable.forEach(blogEntity -> {
            blogEntities.add(blogEntity);
        });
        return blogEntities;
    }

    public BlogDto updateBlog(Long id,BlogEntity blogEntity) throws AccessException {
        Optional<BlogEntity> blogEntityOptional = blogRepo.findById(id);
        if(blogEntityOptional.isEmpty()){
            throw new AccessException("no data to update");
        }
        BlogEntity blogEntityToSave = BlogEntity.builder()
                .id(id)
                .tags(blogEntity.getTags())
                .title(blogEntity.getTitle())
                .category(blogEntity.getCategory())
                .content(blogEntity.getContent()).createdAt(blogEntityOptional.get().getCreatedAt()).build();

      BlogDto blogDto= convertToDto(blogRepo.save(blogEntityToSave));
      return blogDto;
    }
    public void deleteBlog(Long id) throws AccessException {
        if(blogRepo.findById(id).isEmpty()){
            throw new AccessException("no data to delte ");
        }
        blogRepo.deleteById(id);
        return;
    }

    public List<BlogDto> getAllBlogForTerm(String term){
        Optional<List<BlogEntity>> optionalBlogEntities = blogRepo.findByTags(term);

        List<BlogDto> blogDto = new ArrayList<>();
        if(optionalBlogEntities.isEmpty()){
            System.out.println("returing from here ");
            return blogDto;
        }
        for(BlogEntity entity : optionalBlogEntities.get()){
            System.out.println("coming here ");
            blogDto.add(convertToDto(entity));
        }
        return blogDto;
    }

    public  BlogDto convertToDto(BlogEntity blogEntity){
        return  BlogDto.builder().id(blogEntity.getId())
                .content(blogEntity.getContent())
                .title(blogEntity.getTitle())
                .tags(blogEntity.getTags())
                .category(blogEntity.getCategory())
                .createdAt(blogEntity.getCreatedAt())
                .updatedAt(blogEntity.getUpdatedAt()).build();
    }
}

