package web.caseintake.IntakeDashboard;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import domain.web.featuresimpl.caseintake.IntakeDashboard.VerifyIntakeDashboardFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.util.ArrayList;
import java.util.List;

public class IntakeDashboardJPTextVerificationTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-117336")})
    @Description("JP Intake Dashboard || Verify Translations")
    @Test(groups = {"ELEM-117336","Formal", "Japan","Regression", "Smoke"})
    public void intakeDashboardJPTextVerificationTest() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        add(new VerifyIntakeDashboardFeature(fieldsToVerify()))
                .trigger(AppUser.GLOBAL_INTAKE_JAPAN_USER_1);
    }
    private List<String> fieldsToVerify(){
        List<String> fields= new ArrayList<>();
        fields.add("Dashboard");
        fields.add("Intake Status Review");
        fields.add("Intake Items by Status");
        fields.add("Intake Item received more than 1 Day ago");
        fields.add("View report (intake items acquired more than 1 day ago)");
        fields.add("Intake Items by Channel");
        fields.add("Intake Item list");
        fields.add("View report (intake items by status)");
        fields.add("View report (intake items by acquisition method)");
        return fields;
    }
}
