package domain.web.pageobjects.pages.vigilanceAdminApp;


public interface IAdminConsolePage {

    IAdminConsolePage openDropdownList(String dropdownName);

    IAdminConsolePage clickOnDropdownOption(String optionName);

    IAdminConsolePage verifyThatProductConfigAllRecordsGridDisplayed();

    IAdminConsolePage verifyThatLicenseConfigAllRecordsGridDisplayed();

    IAdminConsolePage verifyThatCodelistConfigAllRecordsGridDisplayed();

    IAdminConsolePage verifyThatPartyConfigAllRecordsGridDisplayed();

    IAdminConsolePage verifyThatUserSecurityConfigurationPageDisplayed();

    IAdminConsolePage verifyThatCombinationConfigAllRecordsGridDisplayed();

    IAdminConsolePage verifyThatProjectConfigAllRecordsGridDisplayed();

    IAdminConsolePage verifyThatStudyConfigAllRecordsGridDisplayed();

    IAdminConsolePage openConfigRecord(String configName);

    IAdminConsolePage verifyGlobalSearchTextBoxPresence();

    IAdminConsolePage clickGlobalSearchTextBox();

    IAdminConsolePage verifyGlobalSearchComboBoxIsDisplayed();

    IAdminConsolePage searchSearchableFieldAndVerifyRecordVisibility(String type, String fieldValue);

    IAdminConsolePage searchNonSearchableFieldAndVerifyRecordNonVisiblity(String type, String fieldValue);

    IAdminConsolePage verifyOptionsInDropdown(String dropdownName, String... optionNames);

    IAdminConsolePage verifyAllColumnNamesForRecord(String recordName, String... columnNames);

    IAdminConsolePage verifyDescriptionColumnPresenceForStudyConfig();

    IAdminConsolePage verifyApprovalNameColumnPresenceForStudyLicenseConfig();

    IAdminConsolePage verifyAndClickGlobalSearchComboBox();

    String getRecordName(int row);

    IAdminConsolePage clickOnViewButton();

    int getTableCount();

    IAdminConsolePage searchForRecordInLocalSearchField(String Value);

    String selectProductAndClick(int row);

    IAdminConsolePage openRecordByName(String colName, String value);

    IAdminConsolePage selectListview(String listviewName);

    IAdminConsolePage selectLicenceRecordForClick(int row);

    String getNameOfLicenseConfigRecordWithType(String licenseConfigRecordType);

    String selectStudyAndClick(int row);

    IAdminConsolePage verifyStudyName(String studyName);

    IAdminConsolePage clickOnTheRecordProjectConfig(int row);

    IAdminConsolePage clickOnNewLicensePartnerButton();

    IAdminConsolePage verifyThatObjectConfigAllRecordsGridDisplayed();

    IAdminConsolePage clickOnRecordLink(String codelist);

    IAdminConsolePage clickOnAppLauncher();

    IAdminConsolePage enterSearchAppsAndItemsField(String value);
}