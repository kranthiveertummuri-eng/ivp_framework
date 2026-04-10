package web.caseintake.intakeitems.ELEM_68633;

import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyReporterSectionContactForCorrespondenceFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyContactForCorrespondenceNoValueTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-68886")})
    @Description("Intake page layout -> Intake form -> \"Reporters\" section -> \"Contact for Correspondence\" = \"No\" " +
            "-> Create New Case -> Case should be successfully created")
    @Test
    public void verifyContactForCorrespondenceNoValueTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillReportersFeature(intake, getNoReporterModel()))
                .add(new VerifyReporterSectionContactForCorrespondenceFeature(intake, getNoReporterModel()))
                .add(new FillCaseOverviewComponentFeature(intake, CaseComponentModel.builder().countryOfIncidence(CountrySnowflake.US).build()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .trigger();
    }

    private ReportersComponentModel getNoReporterModel() {
        return ReportersComponentModel.builder()
                .contactCorrespondence("No")
                .firstName("Test")
                .phoneNumberNFValue("123")
                .build();
    }
}