package web.caseintake.intakeitems.ELEM_106797;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReportersComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyReporterSectionFieldsAndDVCFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.StorageFileName.R2_REPORTER_SECTION;
import static data.picklists.CountrySnowflake.ES;
import static utils.E2bFormUtil.getUniqueE2bR2EmaNewForm;

public class VerifyR2EMAReporterSectionMappingsTest extends CIBaseWebTest {
    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-112709")})
    @Description("CI | E2B V6 | R2 EMA | Verifying UI mapping logic changes in Reporter Section when Reporter_Country is Spain , Reporter State contains invalid value.")
    @Test(groups = "Regression")
    public void verifyR2EMAReporterSectionMappingsTest() {
        File inputFile = getUniqueE2bR2EmaNewForm(R2_REPORTER_SECTION);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel intakeModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intakeModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new VerifyReporterSectionFieldsAndDVCFeature(intakeModel, getReporterModel()))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .country(ES)
                .stateOrProvince1("Other")
                .stateOrProvince2("12345")
                .build();
    }
}
