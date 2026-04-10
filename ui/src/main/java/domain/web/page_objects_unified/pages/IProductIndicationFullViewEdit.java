package domain.web.page_objects_unified.pages;


import java.util.List;

public interface IProductIndicationFullViewEdit {

    IProductIndicationFullViewEdit clickOnProductIndicationEditButton();

    IProductIndicationFullViewEdit VerifyMedraFieldAutoPopulationInEditPage(String medraLLT, String medraPT);

    IProductIndicationFullViewEdit VerifyEncodedSuccessfullMessageEditPage(String indicationName);

    IProductIndicationFullViewEdit setIndicationAsReportedAndPressEnter(String indicationAsReported);

    IProductIndicationFullViewEdit selectIndicationAsReportedNFValue(String nfValue);

    IProductFullView clickSave();

    IProductIndicationFullViewEdit clickSaveAndNew();

    IProductIndicationFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose();

    IProductIndicationFullViewEdit verifyMedDraEncodedFailureMessageAndClickClose();

    IProductIndicationFullViewEdit verifyIndicationAsReportedLabel();

    IProductIndicationFullViewEdit verifyIndicationAsReportedMaxLength(String length);

    IProductIndicationFullViewEdit verifyToolTip(String label, String toolTip);

    IProductIndicationFullViewEdit verifyIndicationMedDRALLTLabel();

    IProductIndicationFullViewEdit verifyIndicationMedDRAPTLabel();

    IProductIndicationFullViewEdit verifyIndicationAsReportedValue(String value);

    IProductIndicationFullViewEdit verifyIndicationAsReportedNFValue(List<String> value);

    IProductIndicationFullViewEdit selectNFIndicationAsReportedValue(String value);

    IProductIndicationFullViewEdit verifyIndicationMedDRAPTValue(String value);

    IProductIndicationFullViewEdit verifyIndicationMedDRALLTValue(String value);
}
