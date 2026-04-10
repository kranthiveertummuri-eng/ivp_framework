package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class RaceFullViewEdit implements IRaceFullViewEdit {
    private String labelName;
    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");


    @Override
    public IRaceFullViewEdit selectRace(String race) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Race", race);
        return UnifiedPageFactory.getRaceFullViewEditPage();
    }


}
