package domain.web.page_objects_unified.pages;


public interface IBatchInformationFullView {


    IBatchInformationFullViewEdit clickOnEditButtonFullView();

    IBatchInformationFullView clickOnSaveButtonFullView();

    IBatchInformationFullView verifyBatchLotNumber(String lotNumber);

    IBatchInformationFullView verifyBatchLotNumberNullFlavor(String lotNumber);

    IBatchInformationFullView verifyExpirationDate(String expDate);

    IBatchInformationFullView verifyBatchLotNumberToolTipValue(String expValue);
}
