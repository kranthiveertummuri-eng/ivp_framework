package domain.web.page_objects_unified.pages;

public interface IProductInformationFullViewEdit {

    IProductInformationFullViewEdit VerifyProductFields();

    IProductInformationFullViewEdit VerifyEncodeGreenIconSuccess();

    IProductInformationFullViewEdit ClickOnEditButton();

    IProductInformationFullViewEdit VerifyCpdIconGreenColor();

    IProductInformationFullViewEdit VerifyProductFieldValues(String fieldName, String expectedValue);
}
