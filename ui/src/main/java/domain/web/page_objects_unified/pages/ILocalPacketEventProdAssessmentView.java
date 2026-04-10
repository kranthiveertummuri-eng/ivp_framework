package domain.web.page_objects_unified.pages;


public interface ILocalPacketEventProdAssessmentView {

    ILocalPacketEventProdAssessmentView clickOnEditButtonFullView();

    ILocalPacketEventProdAssessmentView verifyEvent(String value);

    ILocalPacketEventProdAssessmentView verifyProductName(String value);

    ILocalPacketEventProdAssessmentView verifyDataSheet(String value);

    ILocalPacketEventProdAssessmentView verifyListedness(String value);

    ILocalPacketEventProdAssessmentView verifyJustification(String value);

    ILocalPacketEventProdAssessmentView verifyJustificationText(String justificationText);

    ILocalPacketEventProdAssessmentView verifyJustificationOther(String value);
}
