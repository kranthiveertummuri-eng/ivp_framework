package domain.web.page_objects_unified.pages;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.Constants;
import reporting.ExtentReports.ExtentTestManager;
import utils.JavaScriptFunction;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.LinkedList;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class RoutingForLocalCases implements IRoutingForLocalCases {

    //private final SelenideElement parent = $("div.slds-card-wrapper.activityPanel");
    private final SelenideElement parent = $x("(//div[@class='slds-card-wrapper activityPanel'])[2]");
    private final SelenideElement wrh_selectTaskCB_xpath = $x(".//div[@id='upcoming-activities-section']//span[text()='TOKEN1']/parent::label/input[@type='checkbox']");
    private final ElementsCollection wrh_selectAllTaskCB_xpath = $$x(".//div[contains(@class, 'openActivities')]//span/parent::label/input[@type='checkbox']");
    private final SelenideElement wrh_commentHeader_xpath = $x(".//div[contains(@class, 'modal-header')]//h2[text()='Routing Comment']");
    private final SelenideElement wrh_commentText_xpath = $x(".//div[contains(@class, 'modal-body')]//textarea[@name='routingComments']");

    private final SelenideElement wrh_cancelBtn_xpath = $x(".//div[contains(@class, 'RoutingModal')]//button[@name='cancel']");
    private final SelenideElement wrh_saveBtn_xpath = $x(".//div[contains(@class, 'RoutingModal')]//button[@name='save']");

    private final SelenideElement wrh_headerCompStageText_xpath = $x(".//*[contains(@class, 'CSRPathComponent')]//span[text()='Review']");
    private final SelenideElement closeWindow_xpath = $x(".//button[@title='Close this window']");
    private final SelenideElement wrh_widgetSection_xpath = $x(".//span[contains(@id, 'CSR_Routing') and not(contains(@id, 'ctab'))]//header//lightning-icon//span[contains(text(), 'Routing History')]");
    private final SelenideElement wrh_widgetAllColHeaders_xpath = $x(".//span[contains(@id, 'CSR_Routing') and not(contains(@id, 'ctab'))]//thead//span[text()='Initial/FollowUp']/ancestor::tr//span[text()='Workflow State']/ancestor::tr//span[text()='Routed In']/ancestor::tr//span[text()='Routed In By']/ancestor::tr//span[text()='Routed Out']/ancestor::tr//span[text()='Routed Out By']/ancestor::tr//span[text()='Comments']/ancestor::tr//span[text()='Duration']/ancestor::tr//span[text()='Next Workflow State']");

    private final ElementsCollection wrh_widgetNoOfRows_xpath = $$x(".//span[contains(@id, 'CSR_Routing') and not(contains(@id, 'ctab'))]//table//tbody//tr");
    private final SelenideElement wrh_confirmSuccessMsg_xpath = $x(".//div[contains(@class, 'toastTitle') and text()='Confirmation']/parent::div//span[text()='Case has been successfully routed to the next stage.']");
    private final SelenideElement wrh_errorMsg_xpath = $x(".//div[contains(@class, 'toastTitle') and text()='Error']/parent::div//span[text()='This case has outstanding business errors. Please rectify the errors before moving to the next stage.']");
    private final SelenideElement localCaseStatus = $x(".//section[@class='tabContent active oneConsoleTab']//*[text()='Workflow Status']/parent::*//lightning-formatted-text");
    ICaseDetails caseDetails = new CaseDetails();

    /**
     * This method is used to change workflow stage & also validate success/error message
     *
     * @param data : routFromStage@@routToStage@@routCmnt@@routBtn@@routSuccessOrError
     * @return
     */
    @Override
    public void changeRoutingLocalCasesAndValidateSuccessOrErrorMsg(String[] data) {
        ExtentTest extentTest = ExtentTestManager.getTest().createNode("Changing Routing History Stage...");
        System.out.println("Changing Routing History Stage...");
        //caseDetails.navigateToFolder("Case Overview");
        localCaseStatus.shouldBe(visible, Duration.ofSeconds(10)).getText();

        LinkedList<Boolean> results = new LinkedList<Boolean>();

        String routFromStage = data[0];
        String routToStage = data[1];
        String routCmnt = data[2];
        String routBtn = data[3];
        String routSuccessOrError = data[4];
        extentTest.log(Status.INFO, "Change Local Case Status from:" + routFromStage + " to:" + routToStage);
        System.out.println("Change Local Case Status from:" + routFromStage + " to:" + routToStage);
        try {
            SelenideElement wrh_fromAndToStage_xpath = $x(".//div[contains(@class, 'RoutingModal')]/div[text()='" + routFromStage + "' and position()='1']/parent::div/div[text()='" + routToStage + "' and position()='3']");
            SelenideElement cfn_FV_text_xpath = $x(".//section[@class='tabContent active oneConsoleTab']//*[text()='Workflow Status']/parent::*//lightning-formatted-text");
            //SelenideElement refresh_temp = $x("(//a[@class='testonly-refreshTimeline slds-button'])[2]"); //Adding this locator temporarily- Will remove this later


            while (!wrh_commentHeader_xpath.isDisplayed()) {
                boolean flag = false;
                ElementsCollection tasks = wrh_selectAllTaskCB_xpath;
                for (int i = (tasks.size() - 1); i >= 0; i--) {
                    tasks.get(i).scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
                    //tasks.get(i).shouldBe(visible, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
                    Selenide.sleep(5000);
                    if (wrh_errorMsg_xpath.isDisplayed()) {
                        extentTest.log(Status.INFO, "Verified the error message is displayed");
                        flag = true;
                        break;
                    }
                    Selenide.sleep(2000);
                }
                if (!routSuccessOrError.equalsIgnoreCase("Success")) {
                    for (int p = 0; p < 5; p++) {
                        if (wrh_errorMsg_xpath.isDisplayed()) {
                            extentTest.log(Status.INFO, "Verified the error message is displayed");
                            flag = true;
                            break;
                        } else {
                            Selenide.sleep(1000);
                        }
                    }
                }
                if (flag == true) {
                    break;
                }

                Selenide.sleep(8000);
            }


            if (routSuccessOrError.equalsIgnoreCase("Success")) {
                wrh_commentHeader_xpath.isDisplayed();
                wrh_fromAndToStage_xpath.isDisplayed();
                wrh_commentText_xpath.setValue(routCmnt + " " + routToStage);
                if (routBtn.equalsIgnoreCase("Save")) {
                    wrh_saveBtn_xpath.shouldBe(visible, Duration.ofSeconds(3)).click();
                    Selenide.sleep(2000);
                    for (int p = 0; p < 5; p++) {
                        if (wrh_confirmSuccessMsg_xpath.isDisplayed()) {
                            extentTest.log(Status.PASS, "Verified the confirmation success message");
                            break;
                        } else {
                            Selenide.sleep(1000);
                        }
                    }

                    Selenide.sleep(8000);
                    Selenide.refresh();
                    Selenide.sleep(12000);
                    String actWFState = cfn_FV_text_xpath.getText();
                    if (routToStage.equals(actWFState)) {
                        extentTest.log(Status.PASS, "Validating Expected:" + routToStage + ", Actual:" + actWFState);
                    } else {
                        extentTest.log(Status.FAIL, "Validating Expected:" + routToStage + ", Actual:" + actWFState);
                    }
                    //Need to add code to validate stage color chagned from blue to green once it complete stage in header

                } else {
                    wrh_cancelBtn_xpath.shouldBe(visible, Duration.ofSeconds(3)).click();
                    String actWFState = cfn_FV_text_xpath.getText();
                    if (routFromStage.equals(actWFState)) {
                        extentTest.log(Status.PASS, "Validating Expected:" + routFromStage + ", Actual:" + actWFState);
                    } else {
                        extentTest.log(Status.FAIL, "Validating Expected:" + routFromStage + ", Actual:" + actWFState);
                    }

                }


            }

        } catch (Exception e) {
            System.out.println("Error Message:" + e.getMessage());
            extentTest.log(Status.FAIL, "Error Message:" + e.getMessage());
        }


    }


    /**
     * This method is used to validate Routing History Details on Widget/Modal/Popup
     *
     * @param data : routRecordOrRowsCnt@@routIniOrFolwUp@@routCurWFStage@@routNxtWFStage@@routCmnt@@routInAndOutUser
     * @return
     */
    @Override
    public void validateRoutingHistoryWidgetLocalCases(String data) {
        ExtentTest extentTest = ExtentTestManager.getTest().createNode("Validating Routing History Widget...");
        extentTest.log(Status.INFO, "Executing keyword: validateRoutingHistoryWidget");
        LinkedList<Boolean> results = new LinkedList<Boolean>();

        String[] val = data.split("@@");
        String routRecordOrRowsCnt = val[0];
        String routIniOrFolwUp = val[1];
        String routCurWFStage = val[2];
        String routNxtWFStage = val[3];
        String routCmnt = val[4];
        String routInAndOutUser = val[5];

        try {


            JavaScriptFunction.waitForElementGetLoad(wrh_headerCompStageText_xpath);
            wrh_headerCompStageText_xpath.shouldBe(visible, Duration.ofSeconds(4)).click(ClickOptions.usingJavaScript());
            JavaScriptFunction.waitForElementGetLoad(wrh_widgetSection_xpath);
            wrh_widgetAllColHeaders_xpath.shouldBe(visible, Duration.ofSeconds(4)).isDisplayed();

            ElementsCollection routRecordSized = wrh_widgetNoOfRows_xpath;
            if (wrh_widgetNoOfRows_xpath.size() == Integer.parseInt(routRecordOrRowsCnt)) {
                extentTest.log(Status.INFO, "Verified the count, Expected:" + routRecordOrRowsCnt + "And Actual:" + wrh_widgetNoOfRows_xpath.size());
            } else {
                extentTest.log(Status.INFO, "Verified the count, Expected:" + routRecordOrRowsCnt + "And Actual:" + wrh_widgetNoOfRows_xpath.size());
            }
            for (int i = 1; i <= routRecordSized.size(); i++) {
                SelenideElement wrh_widgetInitialOrFolw_xpath = $x(".//span[contains(@id, 'CSR_Routing') and not(contains(@id, 'ctab'))]//tbody//tr[" + i + "]//lightning-primitive-cell-factory[@data-label='Initial/FollowUp']//lightning-base-formatted-text");
                SelenideElement wrh_widgetCurrentWFName_xpath = $x(".//span[contains(@id, 'CSR_Routing') and not(contains(@id, 'ctab'))]//tbody//tr[" + i + "]//lightning-primitive-cell-factory[@data-label='Workflow State']//lightning-base-formatted-text");
                SelenideElement wrh_widgetDtRoutIn_xpath = $x(".//span[contains(@id, 'CSR_Routing') and not(contains(@id, 'ctab'))]//tbody//tr[" + i + "]//lightning-primitive-cell-factory[@data-label='Routed In']//lightning-formatted-date-time");
                SelenideElement wrh_widgetRoutInBy_xpath = $x(".//span[contains(@id, 'CSR_Routing') and not(contains(@id, 'ctab'))]//tbody//tr[" + i + "]//lightning-primitive-cell-factory[@data-label='Routed In By']//lightning-base-formatted-text");
                SelenideElement wrh_widgetDtRoutOut_xpath = $x(".//span[contains(@id, 'CSR_Routing') and not(contains(@id, 'ctab'))]//tbody//tr[" + i + "]//lightning-primitive-cell-factory[@data-label='Routed Out']//lightning-formatted-date-time");
                SelenideElement wrh_widgetRoutOutBy_xpath = $x(".//span[contains(@id, 'CSR_Routing') and not(contains(@id, 'ctab'))]//tbody//tr[" + i + "]//lightning-primitive-cell-factory[@data-label='Routed Out By']//lightning-base-formatted-text");
                SelenideElement wrh_widgetComment_xpath = $x(".//span[contains(@id, 'CSR_Routing') and not(contains(@id, 'ctab'))]//tbody//tr[" + i + "]//lightning-primitive-cell-factory[@data-label='Comments']//lightning-base-formatted-text");
                SelenideElement wrh_widgetDuration_xpath = $x(".//span[contains(@id, 'CSR_Routing') and not(contains(@id, 'ctab'))]//tbody//tr[" + i + "]//lightning-primitive-cell-factory[@data-label='Duration']//lightning-base-formatted-text");
                SelenideElement wrh_widgetNxtWFName_xpath = $x(".//span[contains(@id, 'CSR_Routing') and not(contains(@id, 'ctab'))]//tbody//tr[" + i + "]//lightning-primitive-cell-factory[@data-label='Next Workflow State']//lightning-base-formatted-text");

                if (i == 1) {//Verifying the 1st row details
                    String actIniFolwUp = wrh_widgetInitialOrFolw_xpath.getText();
                    //String actIniFolwUp=construnctXpathAndGetJsValue(wrh_widgetInitialOrFolw_xpath, String.valueOf(i));
                    if (routIniOrFolwUp.equals(actIniFolwUp)) {
                        extentTest.log(Status.PASS, "Validating Initial/Follow Up Expected:" + routIniOrFolwUp + ", Actual:" + actIniFolwUp);
                    } else {
                        extentTest.log(Status.FAIL, "Validating Initial/Follow Up Expected:" + routIniOrFolwUp + ", Actual:" + actIniFolwUp);
                    }

                    String actCurntWFName = wrh_widgetCurrentWFName_xpath.getText();
                    if (routCurWFStage.equals(actCurntWFName)) {
                        extentTest.log(Status.PASS, "Validating Current Workflow Stage Expected:" + routCurWFStage + ", Actual:" + actCurntWFName);
                    } else {
                        extentTest.log(Status.FAIL, "Validating Current Workflow Stage Expected:" + routCurWFStage + ", Actual:" + actCurntWFName);
                    }

                    String actDtRoutIn = wrh_widgetDtRoutIn_xpath.getText();
                    //				actDtRoutIn.matches("(.*),\\s(.*):(.*):(.*)\\s(.*)"));
                    if (!actDtRoutIn.isBlank() && !actDtRoutIn.isEmpty()) {
                        extentTest.log(Status.PASS, "Validating Date Route In Actual:" + actDtRoutIn);
                    } else {
                        extentTest.log(Status.FAIL, "Validating Date Route In Actual:" + actDtRoutIn);
                    }


                    String actRoutInBy = wrh_widgetRoutInBy_xpath.getText();
                    if (routInAndOutUser.equals(actRoutInBy)) {
                        extentTest.log(Status.PASS, "Validating Rout In By Expected:" + routInAndOutUser + ", Actual:" + actRoutInBy);
                    } else {
                        extentTest.log(Status.FAIL, "Validating Rout In By Expected:" + routInAndOutUser + ", Actual:" + actRoutInBy);
                    }

                    String actRoutNxtWFStage = wrh_widgetNxtWFName_xpath.getText();
                    if (routNxtWFStage.equals(actRoutNxtWFStage)) {
                        extentTest.log(Status.PASS, "Validating Next Workflow Stage Expected:" + routNxtWFStage + ", Actual:" + actRoutNxtWFStage);
                    } else {
                        extentTest.log(Status.FAIL, "Validating Next Workflow Stage Expected:" + routNxtWFStage + ", Actual:" + actRoutNxtWFStage);
                    }

                } else if (i == 2) {//Verifying the 2nd row details

                    String actDtRoutIn = wrh_widgetDtRoutIn_xpath.getText();
                    if (!actDtRoutIn.isBlank() && !actDtRoutIn.isEmpty()) {
                        extentTest.log(Status.PASS, "Validating Date Route In Actual:" + actDtRoutIn);
                    } else {
                        extentTest.log(Status.FAIL, "Validating Date Route In Actual:" + actDtRoutIn);
                    }

                    String actDtRoutOut = wrh_widgetDtRoutOut_xpath.getText();
                    if (!actDtRoutOut.isBlank() && !actDtRoutOut.isEmpty()) {
                        extentTest.log(Status.PASS, "Validating Date Route Out Actual:" + actDtRoutOut);
                    } else {
                        extentTest.log(Status.FAIL, "Validating Date Route Out Actual:" + actDtRoutOut);
                    }

                    String actRoutOutBy = wrh_widgetRoutOutBy_xpath.getText();
                    if (routInAndOutUser.equals(actRoutOutBy)) {
                        extentTest.log(Status.PASS, "Validating Rout Out By Expected:" + routInAndOutUser + ", Actual:" + actRoutOutBy);
                    } else {
                        extentTest.log(Status.FAIL, "Validating Rout Out By Expected:" + routInAndOutUser + ", Actual:" + actRoutOutBy);
                    }

                    routCmnt = routCmnt + " " + routCurWFStage;
                    String actRoutComment = wrh_widgetComment_xpath.getText();
                    if (routCmnt.equals(actRoutComment)) {
                        extentTest.log(Status.PASS, "Validating Routing Comment Expected:" + routCmnt + ", Actual:" + actRoutComment);
                    } else {
                        extentTest.log(Status.FAIL, "Validating Routing Comment Expected:" + routCmnt + ", Actual:" + actRoutComment);
                    }

                    //Duration calculation
                    String actDuration = wrh_widgetDuration_xpath.getText();
                    String[] durationVal = actDuration.split("\\s");
                    String durationType = durationVal[1];
                    String duration = durationBetweenTwoDates(actDtRoutOut, actDtRoutIn, durationType);
                    String expDuration = duration + " " + durationType;

                    if (expDuration.equals(actDuration)) {
                        extentTest.log(Status.PASS, "Validating Routing Duration Expected:" + expDuration + ", Actual:" + actDuration);
                    } else {
                        extentTest.log(Status.FAIL, "Validating Routing Duration Expected:" + expDuration + ", Actual:" + actDuration);
                    }

                } else {
                    break;
                }
            }

            closeWindow_xpath.shouldBe(visible, Duration.ofSeconds(3)).click(ClickOptions.usingJavaScript());

        } catch (Exception e) {
            System.out.println("Error Message:" + e.getMessage());
        }


    }

    @Override
    public String durationBetweenTwoDates(String dateTime2, String dateTime1, String durationType) {

        //String format = "d MMM YYYY, hh:mm:ss a";
        String format = "MMM d, yyyy, hh:mm:ss a";

        SimpleDateFormat sdf = new SimpleDateFormat(format);


        try {
            Date dateObj1 = sdf.parse(dateTime1);

            Date dateObj2 = sdf.parse(dateTime2);
            // getTime() returns the number of milliseconds since January 1, 1970, 00:00:00 GMT represented by this Date object
            long diff = dateObj2.getTime() - dateObj1.getTime();

            DecimalFormat crunchifyFormatter = new DecimalFormat("###,###");

            if (durationType.contains("Minute")) {
                int diffmin = (int) (diff / (60 * 1000));
                return crunchifyFormatter.format(diffmin);
            } else if (durationType.contains("Seconds")) {
                int diffsec = (int) (diff / (1000));
                return crunchifyFormatter.format(diffsec);
            } else if (durationType.contains("Hours")) {
                int diffhours = (int) (diff / (60 * 60 * 1000));
                return crunchifyFormatter.format(diffhours);
            } else {
                int diffDays = (int) (diff / (24 * 60 * 60 * 1000));
                return String.valueOf(diffDays);
                //System.out.println("difference between milliseconds: " + crunchifyFormatter.format(diff));
            }
        } catch (ParseException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return Constants.FAIL;
        }

    }

    @Override
    public String getCaseStatusFromLocalCase() {
        ExtentTest extentTest = ExtentTestManager.getTest().createNode("Fetching local case status..");

        String status = localCaseStatus.shouldBe(visible, Duration.ofSeconds(6)).text();
        extentTest.log(Status.INFO, "Local Case Status:" + status);
        return status;
    }

}
