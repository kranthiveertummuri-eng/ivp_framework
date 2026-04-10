package domain.web.featuresimpl.whole_test.actinium;
import data.constans.UIStrings;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.DateUtil;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
public class ELEM_167305_CP_Verify_dependent_codelist_when_user_selects_value_in_parent_list_Impl implements Feature {
    List<String> solicitedCaseCatValues = Stream.of(SolicitedCaseCausalityValues.values()).map(e->e.getValue()).sorted().collect(Collectors.toList());
    List<String> unSolicitedCaseCatValues = Stream.of(UnSolicitedCaseCausalityValues.values()).map(e->e.getValue()).sorted().collect(Collectors.toList());
    List<String> consumerQualificationDetailValues = Stream.of(ConsumerQualificationDetailValues.values()).map(e->e.getValue()).sorted().collect(Collectors.toList());
    List<String> hcpOtherQualificationDetailValues = Stream.of(HCPOtherQualificationDetailValues.values()).map(e->e.getValue()).sorted().collect(Collectors.toList());
    List<String> lawyerQualificationDetailValues = Stream.of(LawyerQualificationDetailValues.values()).map(e->e.getValue()).sorted().collect(Collectors.toList());
    List<String> nurseQualificationDetailValues = Stream.of(NurseQualificationDetailValues.values()).map(e->e.getValue()).sorted().collect(Collectors.toList());
    List<String> pharmacistQualificationDetailValues = Stream.of(PharmacistQualificationDetailValues.values()).map(e->e.getValue()).sorted().collect(Collectors.toList());
    List<String> physicianQualificationDetailValues = Stream.of(PhysicianQualificationDetailValues.values()).map(e->e.getValue()).sorted().collect(Collectors.toList());
    List<String> unknownQualificationDetailValues = Stream.of(UnknownQualificationDetailValues.values()).map(e->e.getValue()).sorted().collect(Collectors.toList());
    List<String> amendment_AmendmentReasonValues = Stream.of(Amendment_AmendmentReasonValues.values()).map(e->e.getValue()).collect(Collectors.toList());
    List<String> nullification_AmendmentReasonValues = Stream.of(Nullification_AmendmentReasonValues.values()).map(e->e.getValue()).collect(Collectors.toList());
    @Override
    public void init() {
    }
    @Override
    public void execute() {
        UnifiedPageFactory.getCaseOverviewFullView()
                .clickOnEditButtonFullView();
        UnifiedPageFactory.getCaseOverviewFullViewEdit()
                .clearCaseType()
                .selectCaseType(UIStrings.SOLICITED)
                .verifyCaseCategoryPickListValues(solicitedCaseCatValues)
                .selectCaseType(UIStrings.UNSOLICITED)
                .verifyCaseCategoryPickListValues(unSolicitedCaseCatValues)
                .clickOnSaveButtonFullView();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewReporter()
                .enterQualification("Consumer")
                .verifyQualificationPickListValues(consumerQualificationDetailValues)
                .enterQualification("HCP Other")
                .verifyQualificationPickListValues(hcpOtherQualificationDetailValues)
                .enterQualification("Lawyer")
                .verifyQualificationPickListValues(lawyerQualificationDetailValues)
                .enterQualification("Nurse")
                .verifyQualificationPickListValues(nurseQualificationDetailValues)
                .enterQualification("Pharmacist")
                .verifyQualificationPickListValues(pharmacistQualificationDetailValues)
                .enterQualification("Physician")
                .verifyQualificationPickListValues(physicianQualificationDetailValues)
                .enterQualification("Unknown")
                .verifyQualificationPickListValues(unknownQualificationDetailValues)
                .clickSave();
        UnifiedPageFactory.getCaseDetailsPage().expandInitialFollowUpGrid()
                .clickInitialFollowUpEditIcon(UIStrings.INITIAL)
                .selectVersionTypePickList("Amendment")
                .verifyAmendmentPickListValues(amendment_AmendmentReasonValues)
                .selectVersionTypePickList("Nullification")
                .verifyAmendmentPickListValues(nullification_AmendmentReasonValues);
    }
}
