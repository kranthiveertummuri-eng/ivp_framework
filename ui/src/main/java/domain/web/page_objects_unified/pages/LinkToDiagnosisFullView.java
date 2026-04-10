package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class LinkToDiagnosisFullView implements ILinkToDiagnosisFullView {
    private final SelenideElement pageParentElement = $x("//div[contains(@class,'windowViewMode-maximized')]");

    @Override
    public ILinkToDiagnosisFullView verifyDiagnosisValue(String diagnosis) {
        getCaseProcessingComponents(pageParentElement, this).verifyTextInFullView(pageParentElement, "Diagnosis", diagnosis);
        return UnifiedPageFactory.getLinkToDiagnosisFullView();
    }
}
