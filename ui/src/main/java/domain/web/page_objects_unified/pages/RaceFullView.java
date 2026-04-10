package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class RaceFullView implements IRaceFullView {
    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");

    @Override
    public IRaceFullView verifyRace(String race) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Race", race);
        return UnifiedPageFactory.getRaceFullViewPage();
    }
}
