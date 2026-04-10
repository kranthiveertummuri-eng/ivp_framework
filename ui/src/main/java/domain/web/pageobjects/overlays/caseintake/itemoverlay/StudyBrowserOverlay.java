package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static java.time.Duration.ofSeconds;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class StudyBrowserOverlay implements IStudyBrowserOverlay {

    private final SelenideElement parent = $$("h1").find(exactText("Study Browser")).closest(".modal-container"),
            closeButton = parent.$$x(".//button").findBy(attribute("title", "Close this window")),
            searchButton = parent.$$x(".//button").findBy(text("Search")),
            selectButton = parent.$$x(".//button").findBy(text("Select")),
            studyTypeDropdown = parent.$x(".//span[text() = 'Name Type']/../..//select");

    private final ElementsCollection radioButtonList = parent.$$x(".//input[@type = 'radio']");

    @Override
    public IStudyBrowserOverlay clickSearchBtn() {
        searchButton.shouldBe(enabled, ofSeconds(10)).click();
        waitForSpinnerToDisappear(60000);
        return CaseIntakePageFactory.getStudyBrowserOverlay();
    }

    @Override
    public IStudyOverlay selectRecordByIndex(int number) {
        waitForHTML();
        radioButtonList.get(number).shouldBe(enabled).execute(jsClick());
        selectButton.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getStudyOverlay();
    }
}