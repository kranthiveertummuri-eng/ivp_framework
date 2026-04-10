package data.enums;

public enum ProductEncoding {
    PRODUCT_ENCODED("product_encoded"),
    PRODUCT_PARTIALLY_ENCODED("product_partially_encoded"),
    PRODUCT_NOT_ENCODED("product_not_encoded"),
    ;

    private final String encodingText;
    public String getEncodingText() {
        return encodingText;
    }
    ProductEncoding(String encodingText) {
        this.encodingText = encodingText;
    }
}
