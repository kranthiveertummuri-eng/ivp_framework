package domain.web.page_objects_unified.pages;


public interface IProductIndicationFullView {

    IProductIndicationFullView clickOnProductIndicationEditButton();

    IProductIndicationFullView clickOnSaveButtonFullView();

    IProductIndicationFullView verifyProductIndication(String prodIndication);

    IProductIndicationFullView verifyProductIndicationNFValue(String nfValue);

    IProductIndicationFullView verifyProdIndicationMedDRALLT(String LLT);

    IProductIndicationFullView verifyProdIndicationMedDRAPT(String PT);
}
