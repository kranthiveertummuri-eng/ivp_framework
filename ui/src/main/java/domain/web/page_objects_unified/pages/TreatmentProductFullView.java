package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class TreatmentProductFullView implements ITreatmentProductFullView {
    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");

    @Override
    public ITreatmentProductFullView verifyDiagnosisValue(String TreatmentProd) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Treatment Products", TreatmentProd);
        return UnifiedPageFactory.getTreatmentProductFullView();
    }
}
