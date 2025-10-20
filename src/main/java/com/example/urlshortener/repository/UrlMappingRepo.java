package com.example.urlshortener.repository;

import com.example.urlshortener.entity.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UrlMappingRepo extends JpaRepository<UrlMapping, Long> {

    UrlMapping findTopByOrderByIdDesc();

    @Query(value = "SELECT long_url FROM url_mapping WHERE short_key = :shortKey", nativeQuery = true)
    Optional<String> getLongUrlByShortKey(@Param("shortKey") String shortKey);

}
