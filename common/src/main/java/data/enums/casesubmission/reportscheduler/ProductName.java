package data.enums.casesubmission.reportscheduler;

public enum ProductName {
    COLDREX("Coldrex"),
    TYLENOL("Tylenol"),
    IVP_PRODUCT_1("IVP Product 1"),
    IBUPROFEN("Ibuprofen"),
    A_TO_Z("A to z"),
    A_LA_MING("A la ming"),
    EMPTY_PROD("");

    private final String productName;

    ProductName(String productName){
        this.productName = productName;
    }

    public String getProductName(){
        return productName;
    }
}