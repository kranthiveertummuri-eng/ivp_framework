package domain.web.pageobjects.pages.caseprocessing.caserecordpage;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.dto.RecordPageHeaderDto;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.TimeUtils;

import java.util.List;
import java.util.Objects;

import static utils.SeleniumUtils.INLINE_CENTER;

public class CPRecordPageHeader implements ICPRecordPageHeader {

    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final SelenideElement caseNumber = parent.$("div.slds-tile__detail p");
    private final SelenideElement businessUnit = parent.$x(".//p[./*[contains(text(), '" + UIStrings.BUSINESS_UNIT + "')]]");
    private final SelenideElement owner = parent.$x(".//p[./*[contains(text(), '" + UIStrings.OWNER + "')]]");
    private final ElementsCollection pathComponentTexts = parent.$$x(".//div[@role='application']//div[contains(@class, 'slds-path__link')]");
    @Override
    public ICPRecordPageHeader verifyCaseNumber(String expectedCaseNumber) {
        TimeUtils.tryWaitUntil(()-> caseNumber.getText().contains(expectedCaseNumber));
        Assert.assertTrue(caseNumber.getText().contains(expectedCaseNumber), "Case Number does not match");
        return UnifiedPageFactory.getCPRecordPageHeader();
    }

    @Override
    public ICPRecordPageHeader verifyBusinessUnit(String expectedBusinessUnit) {
        TimeUtils.tryWaitUntil(()-> businessUnit.getText().contains(expectedBusinessUnit));
        Assert.assertTrue(businessUnit.getText().contains(expectedBusinessUnit), "Business Unit does not match");
        return UnifiedPageFactory.getCPRecordPageHeader();
    }

    @Override
    public ICPRecordPageHeader verifyOwner(String expectedOwner) {
        TimeUtils.tryWaitUntil(()-> owner.getText().contains(expectedOwner));
        Assert.assertTrue(owner.getText().contains(expectedOwner), "Owner does not match");
        return UnifiedPageFactory.getCPRecordPageHeader();
    }

    @Override
    public ICPRecordPageHeader verifyPathComponentTexts(List<String> expectedTexts) {
        TimeUtils.tryWaitUntil(() -> !pathComponentTexts.texts().isEmpty());
        pathComponentTexts.last().scrollIntoView(INLINE_CENTER);
        Assert.assertEquals(pathComponentTexts.texts(), expectedTexts, "Path component texts are not as expected");
        return UnifiedPageFactory.getCPRecordPageHeader();
    }

    @Override
    public ICPRecordPageHeader verifyCPRecordPageHeaderFields(RecordPageHeaderDto recordPageHeaderDto) {
        if(Objects.nonNull(recordPageHeaderDto.getCaseNumber())) {
            verifyCaseNumber(recordPageHeaderDto.getCaseNumber());
        }
        if(Objects.nonNull(recordPageHeaderDto.getBusinessUnit())) {
            verifyBusinessUnit(recordPageHeaderDto.getBusinessUnit());
        }
        if(Objects.nonNull(recordPageHeaderDto.getOwner())) {
            verifyOwner(recordPageHeaderDto.getOwner());
        }
        return UnifiedPageFactory.getCPRecordPageHeader();
    }
}
