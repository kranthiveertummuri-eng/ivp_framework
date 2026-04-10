package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class LocalPacketEventProdAssessmentView implements ILocalPacketEventProdAssessmentView {

    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");

    @Override
    public ILocalPacketEventProdAssessmentView clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentView();
    }

    @Override
    public ILocalPacketEventProdAssessmentView verifyEvent(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Event", value);
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentView();
    }

    @Override
    public ILocalPacketEventProdAssessmentView verifyProductName(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Name", value);
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentView();
    }

    @Override
    public ILocalPacketEventProdAssessmentView verifyDataSheet(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Data Sheet", value);
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentView();
    }

    @Override
    public ILocalPacketEventProdAssessmentView verifyListedness(String value) {
        getCaseProcessingComponents(parent, this).verifyTextFromInputTagInFullView("Listedness (as determined)", value);
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentView();
    }

    @Override
    public ILocalPacketEventProdAssessmentView verifyJustification(String value) {
        getCaseProcessingComponents(parent, this).verifyTextFromInputTagInFullView( "Listedness Assessment Justification", value);
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentView();
    }

    @Override
    public ILocalPacketEventProdAssessmentView verifyJustificationText(String justificationText) {
        getCaseProcessingComponents(parent, this).verifyTextFromInputTagInFullView( "Listedness Assessment Justification Text", justificationText);
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentView();
    }

    @Override
    public ILocalPacketEventProdAssessmentView verifyJustificationOther(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Justification (Other)", value);
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentView();
    }


}
