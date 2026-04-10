package web.caseprocessing.ELEM_67377;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import data.picklists.EventOutcomeSnowflake;
import domain.web.featuresimpl.caseprocessing.ArchiveCPUIFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCPArchiveErrorFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseintake.EventEncodingTerms.FEVER;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_CA;
import static data.enums.caseprocessing.ArchiveCPJustification.OTHER;
import static data.picklists.CaseCategorySnowflake.CLINICAL_TRIAL;
import static data.picklists.CountrySnowflake.CA;

public class VerifyCaseOtherArchiveTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-69179"), @TmsLink("ELEM-68469")})
    @Description("CP - Case with Workflow Status \"Closed\" + tasks and milestones are completed -> archive the Case " +
            "via 'Archive' option in multifunctional dropdown list with 'Other' value for 'Archive Justification' field")
    @Test
    public void verifyCaseCompleteArchiveTest() {
        /** Needs to create new Case from Intake
         *
         UserModel user = new ConsumerUserDataRepo().getAdminUser();
         InboxItemModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
         String comment = RandomString.make (5);
         add(new ChangeOwnerFromIntakeRecordFeature(intake, user.getUserFullName()))
         .add(new FillCaseOverviewComponentFeature(intake, getCaseModel()))
         .add(new FillReportersFeature(intake, getReporterModel()))
         .add(new FillEventsComponentFeature(intake, getEventModel()))
         .add(new FillProductsComponentFeature(intake, getProductModel()))
         .add(new FillNarrativeAndCaseCommentFeature(intake, RandomString.make(5)))
         .add(new CreateNewCaseFromIntakeFeature(intake))
         .add(new LoginAsUser(userDE))
         .trigger(user);

         InboxItemModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());
         add(new EditCPCaseComponentFeature(caseModel, getCaseCPModel()))
         .add(new PassDataEntryStageFeature(caseModel, comment))
         .add(new PassReviewStageFeature(caseModel, comment))
         .add(new PassFinalizationStageFeature(caseModel, comment))
         .add(new PassSubmissionStageFeature(caseModel, comment))
         .add(new ArchiveCPFeature(caseModel, getCaseArchiveModel()))
         .triggerCP(userDE);
         */

        InboxComponentModel caseModel = SOQLHelpers.getClosedCase();
        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_2, SfAppName.CASE_PROCESSING))
                .add(new VerifyCPArchiveErrorFeature(caseModel))
                .add(new ArchiveCPUIFeature(caseModel, getCaseArchiveModel()))
                .trigger();
    }

    private EventComponentModel getEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(FEVER)
                .outcome(EventOutcomeSnowflake.NOT_APPLICABLE)
                .build();
    }



    private ProductComponentModel getProductModel() {
        return ProductComponentModel.builder()
                .productNameAsReported(WONDER_DRUG_CA)
                .build();
    }

    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .country(CA)
                .primaryReporter(true)
                .build();
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseCategory(CLINICAL_TRIAL)
                .build();
    }

    private CaseComponentModel getCaseCPModel() {
        return CaseComponentModel.builder()
                .aggregateReportingCaseType("Clinical Trial - Sponsored")
                .build();
    }

    private CaseComponentModel getCaseArchiveModel() {
        return CaseComponentModel.builder()
                .caseArchive(OTHER)
                .caseArchiveJustificationOther(RandomString.make(5))
                .build();
    }
}
