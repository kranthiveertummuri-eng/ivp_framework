package domain.web.pageobjects.overlays.caseintake.recordinformation.patient;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.sobjectfields.ProductFields;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IProductHistoryFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import static com.codeborne.selenide.Selenide.$x;

public class PatientProductHistoryFullView implements IProductHistoryFullView {
    private final SelenideElement parent = $x("//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')]");
    private final SelenideElement closeSection = $x(".//button[@type='button' and (@title =\"Close Patient's Product History\" or contains(@title , 'Close DH'))]");

    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);

    @Override
    public IProductHistoryFullView verifyProductNameAsReported(String expectedProductNameAsReported) {
        Assert.assertEquals(fullViewComponent.getFieldText(ProductFields.PRODUCT_NAME_AS_REPORTED_EN
                .getLabel()), expectedProductNameAsReported);
     return CaseIntakePageFactory.getPatientProductHistoryFullView();
    }

    @Override
    public IProductHistoryFullView verifyStartDate(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Start Date"), value.toUpperCase());
        return CaseIntakePageFactory.getPatientProductHistoryFullView();
    }

    @Override
    public IProductHistoryFullView verifyEndDate(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("End Date"), value.toUpperCase());
        return CaseIntakePageFactory.getPatientProductHistoryFullView();
    }

    @Override
    public void closeRecordTab() {
        closeSection.shouldHave(Condition.visible).execute(JavaScriptFunction.jsClick());
    }

    @Override
    public IProductHistoryFullView verifyIndicationAsReported(String indicationAsReported) {
        TimeUtils.tryWaitUntil(() -> indicationAsReported.equals(fullViewComponent.getFieldText("Indication As Reported")));
        Assert.assertEquals(fullViewComponent.getFieldText("Indication As Reported"), indicationAsReported);
        return CaseIntakePageFactory.getPatientProductHistoryFullView();
    }

    @Override
    public IProductHistoryFullView verifyReactionAsReported(String reactionAsReported) {
        TimeUtils.tryWaitUntil(() -> reactionAsReported.equals(fullViewComponent.getFieldText("Reaction As Reported")));
        Assert.assertEquals(fullViewComponent.getFieldText("Reaction As Reported"), reactionAsReported);
        return CaseIntakePageFactory.getPatientProductHistoryFullView();
    }
}
