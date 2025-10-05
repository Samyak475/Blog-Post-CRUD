package com.codeartist.blogpost.repository;

import com.codeartist.blogpost.dto.BlogDto;
import com.codeartist.blogpost.entity.BlogEntity;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BlogRepo extends CrudRepository<BlogEntity, Long> {
//    public Optional<List<BlogEntity>> findAllByTitleContaining(String title);
//    public Optional<List<BlogEntity>> findALlByContentContaining(String content);
//    public Optional<List<BlogEntity>> findAllByCategoryContaining(String category);
    public Optional<List<BlogEntity>> findAllByTitleContainingOrContentContainingOrCategoryContaining(String title,String content,String category);
    @Query("select b from BlogEntity b JOIN b.tags t where t like %:tags%")
    public Optional<List<BlogEntity>> findByTags(@Param("tags") String tags);
    //Element collection not application with Containing keyword thats why  need to use JPQL
//    public Optional<BlogEntity> findAllByTags(String)

}
