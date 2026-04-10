package domain.web.pageobjects.overlays.caseintake.recordinformation.parent;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.overlays.caseintake.recordinformation.parent.IParentFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;

import static com.codeborne.selenide.Selenide.$x;

public class ParentFullView implements IParentFullView {

    private final SelenideElement parent=$x(".//section[contains(@class,'tabContent active')]");
    private final SelenideElement pageParent = $x("//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')][.//h3//text()='Parent Details']");
    private final String fieldFormat = ".//div//*[text()='%s']/..//lightning-formatted-text";
    private final FullViewComponent fullViewComponent = new FullViewComponent(pageParent);
    

    @Override
    public IParentFullView verifyInitial(String initial) {
        Assert.assertEquals(getFieldText("Initials"), initial);
        return CaseIntakePageFactory.getParentFullView();
    }

    @Override
    public IParentFullView verifyDateOfBirth(String dateOfBirth) {
        Assert.assertEquals(getFieldText("Date of Birth"), dateOfBirth.toUpperCase());
        return CaseIntakePageFactory.getParentFullView();
    }

    @Override
    public IParentFullView verifyAge(Integer age, String ageUnit) {
        Assert.assertEquals(fullViewComponent.getNumberFieldText("Age"), age.toString());
        Assert.assertEquals(getFieldText("Age [Unit]"), ageUnit);
        return CaseIntakePageFactory.getParentFullView();
    }

    @Override
    public IParentFullView verifyGender(String gender) {
        Assert.assertEquals(getFieldText("Gender"), gender);
        return CaseIntakePageFactory.getParentFullView();
    }

    @Override
    public IParentFullView verifyWeight(Double weight) {
        Assert.assertTrue(fullViewComponent.getNumberFieldText( "Weight").contains(String.valueOf(weight)));
        return CaseIntakePageFactory.getParentFullView();
    }

    @Override
    public IParentFullView verifyHeight(Double height) {
        Assert.assertTrue(fullViewComponent.getNumberFieldText( "Height").contains(String.valueOf(height)));
        return CaseIntakePageFactory.getParentFullView();
    }

    @Override
    public IParentFullView verifyComments(String comments) {
        Assert.assertEquals(getFieldText("Comments"), comments.replaceAll(" {2}", " "));
        return CaseIntakePageFactory.getParentFullView();
    }
    private String getFieldText(final String fieldName) {
       return parent.$x(String.format(fieldFormat, fieldName)).getText();
    }
}
