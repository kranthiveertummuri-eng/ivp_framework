package domain.web.pageobjects.overlays.caseintake.studyconfirmationoverlay;


import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static utils.JavaScriptFunction.waitForHTML;

public class StudyConfirmationOverlay extends AbstractOverlay implements IStudyConfirmationOverlay {

    private final SelenideElement parent = $("div.slds-modal__content.slds-p-around_medium"),
            parent1 = $("footer.slds-modal__footer"),
            confirmationText = parent.$("p").shouldHave(Condition.text("Study Details will be removed. Are you sure you want to proceed?")),
            yesBtn = parent1.$$("button").findBy(exactText("Yes")),
            cancelBtn = parent1.$$("button").findBy(exactText("Cancel"));

    @Override
    public IStudyConfirmationOverlay verifyConfirmationDisplayed() {
        parent.shouldBe(visible);
        confirmationText.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedStudyConfirmationOverlay();
    }

    @Override
    public ICaseOverviewComponent yes() {
        yesBtn.shouldBe(enabled).execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent, this);
    }

    @Override
    public ICaseOverviewComponent cancel() {
        cancelBtn.execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent, this);
    }
}
