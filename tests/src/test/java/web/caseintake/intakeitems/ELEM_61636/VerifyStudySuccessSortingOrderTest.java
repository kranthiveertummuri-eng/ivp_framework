package web.caseintake.intakeitems.ELEM_61636;

import domain.web.featuresimpl.caseintake.intakeitems.FillStudyComponentUsingBrowserFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyStudyGroupsСodingValueFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyStudyСodingValueFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.StudyComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

public class VerifyStudySuccessSortingOrderTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-66130")})
    @Description("Case Overview->Study-Verification of sorting order when encoding success")
    @Test
    public void verifyStudySuccessSortingOrderTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillStudyComponentUsingBrowserFeature(intake, getCodedStudyModel(), 0))
                .add(new VerifyStudyСodingValueFeature(intake, getCodedStudyModel(), getStudyColumnList()))
                .add(new VerifyStudyGroupsСodingValueFeature(intake, getCodedStudyModel(), getStudyGroupsColumnList()))
                .trigger();
    }

    private StudyComponentModel getCodedStudyModel() {
        return StudyComponentModel.builder()
                .protocolId("IVP001")
                .isCoded(true)
                .build();
    }

    private List<String> getStudyColumnList() {
        return List.of("Protocol ID", "Coded", "Study Type");
    }

    private List<String> getStudyGroupsColumnList() {
        return List.of("Study Arm Name", "Coded", "Study Arm Phase", "Study Arm Stage", "Blinding Type");
    }

}