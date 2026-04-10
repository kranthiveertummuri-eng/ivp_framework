package domain.web.page_objects_unified.pages;


import data.models.caseprocessing.LocalProductModel;

public interface ILocalPacketProdView {

    ILocalPacketProdVaccineView clickOnVaccineInGrid(String vaccineProductName);

    ILocalPacketProdVaccineFullViewEdit clickOnVaccineEditInGrid(String vaccineProductName);

    ILocalPacketProdDeviceView clickOnDeviceInGrid(String deviceProductName);

    ILocalPacketProdDeviceFullViewEdit clickOnDeviceEditInGrid(String deviceProductName);

    ILocalPacketProdView verifyProductName(String value);

    ILocalPacketProdView verifyApprovalNameFormula(String value);

    ILocalPacketProdView verifyProductIndicator(String value);

    ILocalPacketProdView verifyProductCategory(String value);

    ILocalPacketProdView verifyAllFields(LocalProductModel localProductModel);
}
