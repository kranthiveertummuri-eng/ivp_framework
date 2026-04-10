package web.caseintake.intakeitems.ELEM_94339;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.csrinfo.EssExpBody;
import data.models.csrinfo.EssExpData;
import data.models.csrinfo.EssExpRequestModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Random;

import static data.enums.caseintake.ItemStatus.NEW_CASE_CREATED;
import static data.enums.caseintake.ItemStatus.PENDING_AS_INITIAL;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.US;
import static data.picklists.DocumentExtractionStatusCIIB.NOT_STARTED;

public class VerifyPendingAsInitialForEmailIntakeTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-103541")})
    @Description("Intake Only Mode || Pending As Initial Status || Email Intake")
    @Test(groups = {"Formal", "Regression", "CIOnlyMode"})
    public void verifyPendingAsInitialForEmailIntakeTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(StorageFileName.CIOMS, "application/pdf");
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new SwitchDocumentToProtectedFeature(inbox, getSDModel()))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, getSDModel().getFileName()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inbox);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new FillCaseOverviewComponentFeature(intake, getModel()))
                .add(new CreateCaseManuallyFromIntakeInCIOnlyModeFeature(intake))
                .add(new VerifyIntakeStatusIconFeature(intake, PENDING_AS_INITIAL))
                .add(new CreateAndUpdateCaseStatusFeature(intake, NEW_CASE_CREATED, getcsrInfoRequestModel(intake)))
                .add(new VerifyIntakeStatusIconFeature(intake, NEW_CASE_CREATED))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.CIOMS.getName())
                .documentStatus(NOT_STARTED.getName())
                .build();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseCategory(UNSOLICITED_LITERATURE)
                .isOverrideSeriousnessChecked(true)
                .isMedicallySignificant(true)
                .countryOfIncidence(US)
                .build();
    }

    private EssExpRequestModel getcsrInfoRequestModel(InboxComponentModel intake) {
        return EssExpRequestModel.builder()
                .body(EssExpBody.builder()
                        .actionTaken("New Case")
                        .safetySystemCaseId(Calendar.getInstance().get(Calendar.YEAR) + "IVP" + String.format("%07d", new Random().nextInt(10000000)))
                        .status(NEW_CASE_CREATED.getApiName())
                        .build())
                .data(EssExpData.builder()
                        .createdDate(LocalDate.now() + "T17:00:00.716+05:30")
                        .application("intake")
                        .identifierType("Intake Number")
                        .identifierValue(intake.getIntakeItem())
                        .payloadType("caseData")
                        .originalTransactionId(RandomString.make(32))
                        .source("ESS")
                        .build())
                .build();
    }
}
