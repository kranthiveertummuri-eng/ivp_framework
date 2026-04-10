package web.caseprocessing.print.ELEM_120143;

import com.codeborne.selenide.Selenide;
import data.dto.PrintDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.models.caseintake.ReportersComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.ArrayList;
import java.util.List;

import static data.enums.caseintake.ProductEncodingTerms.WONDER_VACCINE_US;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static data.picklists.CountrySnowflake.US;
import static data.picklists.ProductIndicatorSnowflake.VACCINE;
import static utils.FileUtil.getSdModelByFileName;
import static web.caseintake.helpers.InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem;

public class VerifyEmailIntakeResponsiblePhysicianTest extends CIBaseWebTest {
    SDDto sdDto;
    @TmsLinks({@TmsLink("ELEM-122929")})
    @Description("Email HCP PII | CI | Print | Reporting / Responsible Physician field should be 'PROTECTED HCP' when case has reporter information with HCP and involves Vaccine product.")
    @Test(groups = {"ELEM-122929", "Regression"})
    public void verifyEmailIntakeResponsiblePhysicianTest() {
        InboxComponentModel inbox = createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedCIOMSModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .trigger();
        Selenide.sleep(20000);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inbox);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new EditReporterSectionFeature(intake, getReporterModel()))
                .add(new FillProductsComponentFeature(intake, getProductModel()))
                .add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel()))
                .triggerWithoutLogin();
    }

    private SDDto getExtractedCIOMSModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }
    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .contactCorrespondence("Yes")
                .country(US)
                .firstName("T")
                .lastName("K")
                .middleName("V")
                .title("Mr")
                .qualification("HCP Other")
                .qualificationDetail("Other or unknown Health Care Professional")
                .build();
    }
    private ProductComponentModel getProductModel() {
        return ProductComponentModel.builder()
                .productIndicator(VACCINE)
                .productNameAsReported(WONDER_VACCINE_US)
                .responsiblePhysician("Mr T V K, HCP")
                .build();
    }
    private List<PrintDto> getVerifyPrintModel() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Vaccine > Physician Details - 17", "Physician",  "PROTECTED, HCP"));
        model.add(new PrintDto("Reporter - 1", "Primary Reporter",  "true"));
        model.add(new PrintDto("Reporter - 1", "Title / Salutation",  "PROTECTED"));
        model.add(new PrintDto("Reporter - 1", "First Name",  "PROTECTED"));
        model.add(new PrintDto("Reporter - 1", "Middle Name",  "PROTECTED"));
        model.add(new PrintDto("Reporter - 1", "Last Name",  "PROTECTED"));
        return model;
    }
}
