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
public class StudyProductsGridDto {
    private String productNameAsReported;
    private String blindingStatus;
    private String unblindingDate;
    private String unblindingUser;
    private ProductEncoding coded;

}
