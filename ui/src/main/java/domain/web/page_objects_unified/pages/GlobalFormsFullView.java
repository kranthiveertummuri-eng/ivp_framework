package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.TimeUtils;

import static com.codeborne.selenide.Selenide.$x;

public class GlobalFormsFullView implements IGlobalFormsFullView {
    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);
    private final SelenideElement globalFormParent = $x(".//div[contains(@class,'oneWorkspace active')]");
    private final SelenideElement formStatusValue = $x(".//span[text()='"+UIStrings.FORM_STATUS+"']/following-sibling::*//span");


    @Override
    public IAttachmentFullView verifyFormStatus(String formStatus) {
        TimeUtils.tryWaitUntil(() -> fullViewComponent.getFieldText(UIStrings.FORM_STATUS).equals(formStatus));
        Assert.assertEquals(formStatusValue.getText(), formStatus);
        return UnifiedPageFactory.getAttachmentFullView();
    }

}
