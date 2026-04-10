package web.caseintake.intakeitems.ELEM_8446;

import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.dto.DuplicateSearchScreenDto;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;

public class PotentialDuplicatesNotFoundTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink(value = "ELEM-9330"), @TmsLink(value = "ELEM-9477")})
    @Description("Potential Duplicates component displays the message Potential duplicates are not found")
    @Test
    public void verifyNewCaseCreatedFromDuplicateScreenTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new FillReportersFeature(intakeItemModel, getReporterModel()))
                .add(new VerifyPotentialDuplicatesNotFoundFeature(intakeItemModel))
                .add(new FillDuplicateSearchFieldsFeature(intakeItemModel, getDuplicateScreenModel()))
                .add(new VerifyDuplicateSearchFieldsFeature(intakeItemModel, getDuplicateScreenModel()))
                .trigger();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseCategory(UNSOLICITED_LITERATURE)
                .isOverrideSeriousnessChecked(true)
                .isMedicallySignificant(true)
                .build();
    }

    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .firstName("kjn")
                .build();
    }

    private DuplicateSearchScreenDto getDuplicateScreenModel() {
        return DuplicateSearchScreenDto.builder()
                .reporterFirstName("Ira")
                .build();
    }

}
