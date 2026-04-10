package web.caseintake;

import com.codeborne.selenide.Selenide;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.FeatureExecutor;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.chromium.CreateCaseFromIntakeWithProceedAnywayFeature;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import helpers.SOQLHelpers;
import lombok.extern.java.Log;
import utils.LocalizationUtils;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.SFBaseWebTest;

import java.io.File;

import static com.codeborne.selenide.Selenide.open;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static helpers.EnvironmentHelper.ENV;
import static utils.E2bFormUtil.getUniqueE2bR2Form;
import static utils.JavaScriptFunction.waitForHTML;

@Log
public class CIBaseWebTest extends SFBaseWebTest {

    protected CIBaseWebTest() {
    }

    @Override
    public CIBaseWebTest add(Feature feature) {
        features.add(feature);
        return this;
    }

    @Override
    public void trigger() {
        openCaseIntake();
        new FeatureExecutor(features).execute();
        features.clear();
    }

    public void trigger(AppUser user) {
        openCaseIntake(user);
        new FeatureExecutor(features).execute();
        features.clear();
    }

    @Deprecated
    public void triggerCP(UserModel user) {
//        openSalesforce(testEnvironment.getEnvUrl());
        openSalesforce(Boolean.valueOf(ENV.getSandbox()) ? "https://test.salesforce.com": "https://login.salesforce.com");
        logInSalesforce(user);
        String language = SOQLHelpers.getUserLanguageByUsername(user.getUsername());
        String appName;
        if (language.contains("en")) {
            appName = SfAppName.CASE_PROCESSING.getValue();
        } else {
            appName = SfAppName.CASE_PROCESSING.getJpValue();
        }
        IGlobalHeader globalHeader = new GlobalHeader();
        if (!globalHeader.isCPOpen()) {
            waitForHTML();
            globalHeader
                    .openAppLauncher()
                    .openApplication(appName);
        }
        globalHeader.verifyAppName(appName);
        new FeatureExecutor(features).execute();
        features.clear();
    }

    public void triggerWithoutLogin() {
        new FeatureExecutor(features).execute();
        features.clear();
    }

    @Deprecated
    public void triggerCI(AppUser user) {
        openSalesforce(Boolean.valueOf(ENV.getSandbox()) ? "https://test.salesforce.com" : "https://login.salesforce.com");
        logInSalesforce(user);

        String appName = SfAppName.CASE_INTAKE.getValue();
        IGlobalHeader globalHeader = new GlobalHeader();
        if (!globalHeader.isCIOpen()) {
            waitForHTML();
            globalHeader
                    .openAppLauncher()
                    .openApplication(appName);
        }
        globalHeader.verifyAppName(appName);
        new FeatureExecutor(features).execute();
        features.clear();
    }

    protected void openCaseIntake() {
        openSalesforce();
        String appName = LocalizationUtils.translate(SfAppName.CASE_INTAKE.getValue());
        IGlobalHeader globalHeader = new GlobalHeader();
        globalHeader.closePopUpIfPresent()
                // Switch app and close tabs
                .openApp(LocalizationUtils.translate(SfAppName.CASE_INTAKE.getValue()));

        globalHeader.verifyAppName(appName);
    }

    public void openCaseIntake(AppUser userModel) {
        openSalesforce(userModel);
        String language = SOQLHelpers.getUserLanguageByUsername(userModel.getUsername());
        String appName;
        if (language.contains("en")) {
            appName = SfAppName.CASE_INTAKE.getValue();
        } else {
            appName = SfAppName.CASE_INTAKE.getJpValue();
        }
        IGlobalHeader globalHeader = new GlobalHeader();
        globalHeader.closePopUpIfPresent()
                // Switch app and close tabs
                .openApp(LocalizationUtils.translate(SfAppName.CASE_INTAKE.getValue()));

        globalHeader.verifyAppName(appName);
    }

    protected InboxComponentModel getUpdatedIntakeModel() {
        return getUpdatedIntakeModel(UserType.ADMIN);
    }

    protected InboxComponentModel getUpdatedIntakeModel(UserType userType) {
        String intakeNumber = new IntakeItemRecordPage().recordPageHeader().getInboxName();
        String intakeId = SOQLHelpers.getIntakeIdByName(intakeNumber, userType);
        InboxComponentModel inboxItemModel = InboxComponentModel.builder()
                .intakeItem(intakeNumber)
                .id(intakeId)
                .build();
        log.info(inboxItemModel.toString());
        Selenide.refresh();
        waitForHTML();
        return inboxItemModel;
    }
    public void logOut(){
        open(testEnvironment.getEnvUrl() + "secur/logout.jsp");
        Selenide.sleep(10000);
    }

    public void createE2BCase(StorageFileName e2bFile, AppUser user, SDDto sdDto) {
        File file = getUniqueE2bR2Form(e2bFile);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, user.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, sdDto))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, user.getName()))
                .add(new CreateCaseFromIntakeWithProceedAnywayFeature())
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        logOut();
    }

    public void createE2BIntake(StorageFileName e2bFile, AppUser user, SDDto sdDto) {
        File file = getUniqueE2bR2Form(e2bFile);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, user.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, sdDto))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, user.getName()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel);
        TestContext.setIntakeId(intake.getId());
        TestContext.setIntakeNumber(intake.getIntakeItem());
        logOut();
    }
}