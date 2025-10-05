package com.codeartist.blogpost.controllers;

import com.codeartist.blogpost.dto.BlogDto;
import com.codeartist.blogpost.entity.BlogEntity;
import com.codeartist.blogpost.services.BlogService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.AccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class BlogController {
    @Autowired
    BlogService blogService;
    @PostMapping("post")
    public ResponseEntity<BlogEntity> postBlog(@RequestBody BlogEntity blogEntity){
        BlogEntity blogDto = blogService.saveInDb(blogEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body(blogDto);
    }

    @GetMapping("posts/{id}")
    public ResponseEntity<BlogDto> getBlogById (@PathVariable("id") Long id){
        BlogDto blogDto1 = new BlogDto();
        try{
             blogDto1 = blogService.fetchBlog(id);
        }
        catch (AccessException e){
           return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.FOUND).body(blogDto1);
    }

    @GetMapping("posts")
    public ResponseEntity<List<BlogEntity>>getAllBlogs(){

        try {
            return ResponseEntity.status(HttpStatus.FOUND).body(blogService.getAllBlog());
        } catch (AccessException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("posts/{id}")
    public ResponseEntity<BlogDto> updateBlog(@PathVariable("id")Long id,@RequestBody BlogEntity blogEntity){
        BlogDto blogDto =  new BlogDto();
        try {
            blogDto =blogService.updateBlog(id, blogEntity);
        } catch (AccessException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(blogDto);
    }

    @DeleteMapping("posts/{id}")
    public ResponseEntity<String> deleteBlog(@PathVariable("id") Long id){

        try{
            blogService.deleteBlog(id);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body("Data deleted as per Request for id"+id);
    }

    @GetMapping("posts/term")
    public ResponseEntity<List<BlogDto>> getAllBlogForTerm(@RequestParam("term") String term){
      return ResponseEntity.status(HttpStatus.FOUND).body(blogService.getAllBlogForTerm(term))  ;
    }
}
