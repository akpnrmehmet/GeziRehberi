package com.finalprojem.GeziRehberi.repository;

import com.finalprojem.GeziRehberi.entity.Blog;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Blog, Long> {
	List<Blog> findByCityId(Long cityId);
}