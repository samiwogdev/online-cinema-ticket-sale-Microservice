package com.samiwogdev.movieService.business.abstracts;

import com.samiwogdev.movieService.entity.Category;

import java.util.List;

public interface CategoryService {

    List<Category> getall();

    Category getCategoryById(int categoryId);
}
