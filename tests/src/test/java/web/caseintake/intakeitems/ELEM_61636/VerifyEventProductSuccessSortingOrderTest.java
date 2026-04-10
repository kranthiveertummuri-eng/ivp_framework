package web.caseintake.intakeitems.ELEM_61636;

import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.FillEventsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillProductUsingManualBrowserFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventCodingValueFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductCodingValueFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.EventEncodingTerms.FEVER;
import static data.enums.caseintake.ProductEncodingTerms.*;

public class VerifyEventProductSuccessSortingOrderTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-66006"), @TmsLink("ELEM-66115")})
    @Description("Events and Product tab-Verification of sorting order when encoding success")
    @Test(groups = {"ELEM-66006", "ELEM-66115", "Sanity", "SanityV7"})
    public void verifyEventProductSuccessSortingOrderTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillEventsComponentFeature(intake, getCodedEventModel()))
//                .add(new ChangeOwnerFromIntakeRecordFeature(intake, UserHelper.UserClient.createUsGlobalIntakeUser_2().getUserFullName()))
//                .add(new LoginAsUser(UserHelper.UserClient.createUsGlobalIntakeUser_2()))
                .add(new FillProductUsingManualBrowserFeature(intake, getCodedProductModel(), true))
                .add(new VerifyEventCodingValueFeature(intake, getCodedEventModel(), getEventColumnList()))
                .add(new VerifyProductCodingValueFeature(intake, getCodedProductModel(), getProductColumnList()))
                .trigger();
    }

    private ProductComponentModel getCodedProductModel() {
        return ProductComponentModel.builder()
                .productNameAsReported(WONDER_DRUG_US)
                .isCoded(true)
                .build();
    }

    private EventComponentModel getCodedEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(FEVER)
                .isCoded(true)
                .build();
    }


    private List<String> getEventColumnList() {
        return List.of("Event As Reported", "Coded", "Seriousness", "Start Date", "End Date", "Outcome");
    }

    private List<String> getProductColumnList() {
        return List.of("Product Name As Reported", "Coded", "Product Identifier", "Generic Name", "Product Type");
    }
}