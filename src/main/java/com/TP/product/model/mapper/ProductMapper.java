package com.TP.product.mapper;

import com.TP.product.model.Product;
import com.TP.product.model.dto.CreateProductRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    // Convertit une entité Product en DTO
    ProductDTO toDTO(Product product);

    // Convertit une liste d'entités Product en liste de DTO
    List<ProductDTO> toDTOList(List<Product> products);

    // Convertit une requête CreateProductRequest en entité Product
    Product toEntity(CreateProductRequest request);

    // Met à jour une entité Product existante à partir d'une requête
    @Mapping(target = "id", ignore = true)
    void updateEntity(CreateProductRequest request, @MappingTarget Product product);
}