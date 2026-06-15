package ra.edu.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.dto.ProductResponseDTO;
import ra.edu.entity.ProductEntity;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @GetMapping("/demo")
    public ResponseEntity<ProductResponseDTO> getDemoProduct() {
        ProductEntity entity = ProductEntity.builder()
                .id(1L)
                .name("Laptop Dell XPS 15")
                .sku("DELL-XPS-001")
                .importPrice(new BigDecimal("1500.00"))
                .sellPrice(new BigDecimal("2000.00"))
                .stockQuantity(50)
                .build();

        ProductResponseDTO responseDTO = ProductResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .sellPrice(entity.getSellPrice())
                .build();

        return ResponseEntity.ok(responseDTO);
    }
}
