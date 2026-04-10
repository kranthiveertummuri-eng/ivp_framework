package web.caseprocessing.print.ELEM_120143;

import com.codeborne.selenide.Selenide;
import data.dto.PrintDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.models.caseintake.ReportersComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static data.enums.caseintake.ProductEncodingTerms.WONDER_VACCINE_US;
import static data.picklists.CountrySnowflake.US;
import static data.picklists.ProductIndicatorSnowflake.VACCINE;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyE2BIntakeResponsiblePhysicianTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-122923")})
    @Description("E2B HCP PII | CI | Print | Reporting / Responsible Physician field should be 'PROTECTED HCP' when case has reporter information with HCP and involves Vaccine product.")
    @Test(groups = {"Regression"})
    public void verifyE2BIntakeResponsiblePhysicianTest() {
        File inputfile = getUniqueE2bR2Form();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger();
        Selenide.sleep(20000);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel);

        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new EditReporterSectionFeature(intake, getReporterModel()))
                .add(new FillProductsComponentFeature(intake, getProductModel()))
                .add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel()))
                .triggerWithoutLogin();
    }

    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .contactCorrespondence("Yes")
                .country(US)
                .middleName("K")
                .title("Mr")
                .qualification("HCP Other")
                .qualificationDetail("Other or unknown Health Care Professional")
                .build();
    }
    private ProductComponentModel getProductModel() {
        return ProductComponentModel.builder()
                .productIndicator(VACCINE)
                .productNameAsReported(WONDER_VACCINE_US)
                .responsiblePhysician("Mr V K Martins, HCP")
                .build();
    }

    private List<PrintDto> getVerifyPrintModel() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Vaccine > Physician Details - 6", "Physician",  "PROTECTED, HCP"));
        model.add(new PrintDto("Reporter - 1", "Primary Reporter",  "true"));
        model.add(new PrintDto("Reporter - 1", "Title / Salutation",  "PROTECTED"));
        model.add(new PrintDto("Reporter - 1", "First Name",  "PROTECTED"));
        model.add(new PrintDto("Reporter - 1", "Middle Name",  "PROTECTED"));
        model.add(new PrintDto("Reporter - 1", "Last Name",  "PROTECTED"));
        return model;
    }
}
