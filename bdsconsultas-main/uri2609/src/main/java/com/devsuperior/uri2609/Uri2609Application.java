package com.devsuperior.uri2609;

import com.devsuperior.uri2609.dto.CategorySumDTO;
import com.devsuperior.uri2609.projections.CategorySumProjection;
import com.devsuperior.uri2609.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.stream.Collectors;

@SpringBootApplication
public class Uri2609Application implements CommandLineRunner {

    @Autowired
    private CategoryRepository repository;

    public static void main(String[] args) {
        org.springframework.boot.SpringApplication.run(Uri2609Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        //SQL Query
        List<CategorySumProjection> list1 = repository.search1();
        List<CategorySumDTO> result1 = list1.stream().map(x -> new CategorySumDTO(x)).collect(Collectors.toList());
        for(CategorySumDTO obj : result1) {
            System.out.println(obj);
        }

        //JPQL Query
        List<CategorySumDTO> result2 = repository.search2();
        for(CategorySumDTO obj : result2) {
            System.out.println(obj);
        }
    }
}
