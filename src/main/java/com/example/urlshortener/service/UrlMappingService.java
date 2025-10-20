package com.example.urlshortener.service;

import com.example.urlshortener.dto.UrlMappingDTO;
import com.example.urlshortener.entity.UrlMapping;
import com.example.urlshortener.repository.UrlMappingRepo;
import com.example.urlshortener.util.Base62Encoder;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UrlMappingService {

    @Value("${app.base.url}")
    private String baseUrl;
    private final UrlMappingRepo urlMappingRepo;

    @Transactional
    public String insertUrlMapping(UrlMappingDTO urlMappingDTO){
        UrlMapping prevUrlMapping = urlMappingRepo.findTopByOrderByIdDesc();
        if(prevUrlMapping != null){
            Long lastId = prevUrlMapping.getId();
            UrlMapping newUrlMapping = new UrlMapping();
            newUrlMapping.setLongUrl(urlMappingDTO.getLongUrl());
            newUrlMapping.setCreatedAt(LocalDateTime.parse(urlMappingDTO.getDateTime()));
            newUrlMapping.setShortKey(Base62Encoder.encode(lastId));
            urlMappingRepo.save(newUrlMapping);
            return baseUrl+"/tny/"+newUrlMapping.getShortKey();
        }
        UrlMapping newUrlMapping = new UrlMapping();
        newUrlMapping.setLongUrl(urlMappingDTO.getLongUrl());
        newUrlMapping.setCreatedAt(LocalDateTime.parse(urlMappingDTO.getDateTime()));
        newUrlMapping.setShortKey(Base62Encoder.encode(0));
        urlMappingRepo.save(newUrlMapping);
        return baseUrl+"/tny/"+newUrlMapping.getShortKey();
    }

    public Optional<String> getLongUrl(String shortKey){
        return urlMappingRepo.getLongUrlByShortKey(shortKey);
    }
}
