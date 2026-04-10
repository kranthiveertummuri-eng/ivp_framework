package domain.web.pageobjects.overlays.caseintake.literatureconfirmationoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LiteratureConfirmationOverlay extends AbstractOverlay implements ILiteratureConfirmationOverlay {

    private final SelenideElement parent = $("div.slds-modal__content.slds-p-around_medium"),
            parent1 = $("footer.slds-modal__footer"),
            confirmationText = parent.$("p").shouldHave(Condition.text("Literature Details will be removed. Are you sure you want to proceed?")),
            yesBtn = parent1.$$("button").findBy(exactText("Yes")),
            cancelBtn = parent1.$$("button").findBy(exactText("Cancel"));

    @Override
    public ILiteratureConfirmationOverlay verifyConfirmationDisplayed() {
        parent.shouldBe(visible);
        confirmationText.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedLiteratureConfirmationOverlay();
    }

    @Override
    public ICaseOverviewComponent yes() {
        yesBtn.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent, this);
    }

    @Override
    public ICaseOverviewComponent cancel() {
        cancelBtn.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent, this);
    }
}
