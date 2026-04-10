package data.dto;

import data.enums.ProductEncoding;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class ProductsGridDto {
    private String productNameAsReported;
    private ProductEncoding productEncoding;
    private String productIdentifier;
    private String productIndicator;
    private String genericName;
    private String productType;
    private String productCategory;
}
