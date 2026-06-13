package org.example.ecommercespring.services;

import org.example.ecommercespring.dto.ProductDTO;
import org.example.ecommercespring.dto.ProductWithCategoryDTO;
import org.example.ecommercespring.entity.Category;
import org.example.ecommercespring.exception.ProductNotFoundException;
import org.example.ecommercespring.mappers.ProductMapper;
import org.example.ecommercespring.entity.Product;
import org.example.ecommercespring.repository.CategoryRepository;
import org.example.ecommercespring.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService implements IProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository repo;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository repo, CategoryRepository categoryRepository) {
        this.repo = repo;
        this.categoryRepository = categoryRepository;
    }

    public ProductDTO getProductById(Long id) {
        log.debug("Looking up product " + id);
        Product product = repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product with ID " + id + " not found"));

        return ProductMapper.toDto(product);
    }

    @Override
    public ProductDTO createProduct(ProductDTO dto) throws Exception {
        try {
            Category category = categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new Exception("Category not found"));

            Product saved = repo.save(ProductMapper.toEntity(dto, category));
            return ProductMapper.toDto(saved);
        } catch (Exception e) {
            log.error("Failed to create product");
            return null;
        }
    }

    @Override
    public ProductWithCategoryDTO getProductWithCategory(Long id) throws Exception {

        Product product = repo.findById(id)
                .orElseThrow(() -> new Exception("Product not found"));
        return ProductMapper.toProductWithCategoryDTO(product);
    }

    public List<ProductDTO> getProductsByIds(List<Long> ids) {
        List<ProductDTO> result = new ArrayList<>();
        for (Long id : ids) {
            Product p = repo.findById(id).get();
            result.add(ProductMapper.toDto(p));
        }
        return result;
    }
}
