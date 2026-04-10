package web.caseintake.intakeitems.ELEM_142941;


import data.enums.caseintake.Button;
import data.picklists.CountrySnowflake;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.models.caseintake.StudyComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.Button.DUPLICATE_SEARCH;
import static data.enums.caseintake.Button.EDIT;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG;

public class ManualValidAndInvalidIntakeUserPermissionsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-144420")})
    @Description("[U] Case Intake | Full IVP - True | Manual intake | Verify valid and invalid intake User permissions into Case intake app")
    @Test(groups = {"ELEM-144420","Formal", "Regression", "V7.2"})
    public void manualValidAndInvalidIntakeUserPermissionsTest() {
        InboxComponentModel inboxItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyIntakeButtonsEnabledFeature(inboxItemModel, getEnabledButtons(), true))
                .add(new MarkIntakeInvalidFeature(InboxInvalidReason.PATIENT_INFORMATION_MISSING, false))
                .add(new MarkIntakeValidFeature(inboxItemModel))
                .add(new VerifyIntakeButtonsEnabledFeature(inboxItemModel, getEnabledButtons(), true))
                .add(new FillStudyComponentUsingBrowserFeature(inboxItemModel,getStudyModel(),1))
                .add(new FillProductUsingManualBrowserFeature(inboxItemModel, getProductCPDCoded(), true))
               .trigger();
    }

    private List<Button> getEnabledButtons() {
        return List.of(DUPLICATE_SEARCH, EDIT);
    }

    private StudyComponentModel getStudyModel() {
        return StudyComponentModel.builder()
                .protocolId("WNDG002")
                .build();
    }

    private ProductComponentModel getProductCPDCoded() {
        return ProductComponentModel.builder()
                .productNameAsReported(WONDER_DRUG)
                .country(CountrySnowflake.US)
                .build();
    }
}