package utils;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.salesforce.SfAppName;
import lombok.extern.java.Log;

import java.io.File;

@Log
public class TestContext {
    private static ThreadLocal<SfAppName> sfApp = new ThreadLocal<>();
    private static ThreadLocal<AppUser> appUser = new ThreadLocal<>();
    private static ThreadLocal<InterfaceLanguage> currentLocalization = new ThreadLocal<>();
    private static ThreadLocal<String> intakeId = new ThreadLocal<>();
    private static ThreadLocal<String> intakeNumber = new ThreadLocal<>();
    private static ThreadLocal<String> inboxNumber = new ThreadLocal<>();
    private static ThreadLocal<String> inboxId = new ThreadLocal<>();
    private static ThreadLocal<String> caseId = new ThreadLocal<>();
    private static ThreadLocal<String> caseNumber = new ThreadLocal<>();
    private static ThreadLocal<String> patientId = new ThreadLocal<>();
    private static ThreadLocal<String> eventId = new ThreadLocal<>();
    private static ThreadLocal<String> productId = new ThreadLocal<>();
    private static ThreadLocal<String> productSecondaryId = new ThreadLocal<>();

    private static ThreadLocal<String> parentInitials = new ThreadLocal<>();
    private static ThreadLocal<String> productNameAsReported = new ThreadLocal<>();
    private static ThreadLocal<Boolean> shouldBeEncoded = new ThreadLocal<>();
    private static ThreadLocal<String> lrd = new ThreadLocal<>();
    private static ThreadLocal<String> mrd = new ThreadLocal<>();
    private static ThreadLocal<String> crd = new ThreadLocal<>();
    private static ThreadLocal<String> productName = new ThreadLocal<>();
    private static ThreadLocal<String> genericName = new ThreadLocal<>();
    private static ThreadLocal<String> countryWhereDrugObtained = new ThreadLocal<>();
    private static ThreadLocal<String> drugAuthorizationCountry = new ThreadLocal<>();
    private static ThreadLocal<String> licenseCountryRegion = new ThreadLocal<>();
    private static ThreadLocal<String> marketAuthorizationHolder = new ThreadLocal<>();
    private static ThreadLocal<String> substanceName = new ThreadLocal<>();
    private static ThreadLocal<String> patientLabTestId = new ThreadLocal<>();
    private static ThreadLocal<String> queryLetterTimestamp = new ThreadLocal<>();
    private static ThreadLocal<File> downlaodedFile = new ThreadLocal<File>();

    public static AppUser getAppUser() {
        return appUser.get();
    }

    public static void setAppUser(AppUser appUserToSet) {
        appUser.set(appUserToSet);
        log.info("Remembered appUser:" + appUserToSet);
    }
    public static SfAppName getSfApp() {
        return sfApp.get();
    }

    public static void setSfApp(SfAppName cicpToSet) {
        sfApp.set(cicpToSet);
        log.info("Remembered cicp:" + cicpToSet);
    }
    public static String getInboxId() {
        return inboxId.get();
    }

    public static void setInboxId(String idToSet) {
        inboxId.set(idToSet);
        log.info("Remembered inboxId:" + idToSet);
    }
    public static String getInboxNumber() {
        return inboxNumber.get();
    }

    public static void setInboxNumber(String numberToSet) {
        inboxNumber.set(numberToSet);
        log.info("Remembered inboxNumber:" + numberToSet);
    }

    public static String getIntakeId() {
        return intakeId.get();
    }

    public static void setIntakeId(String idToSet) {
        intakeId.set(idToSet);
        log.info("Remembered intakeId:" + idToSet);
    }
    public static String getIntakeNumber() {
        return intakeNumber.get();
    }

    public static void setIntakeNumber(String numberToSet) {
        intakeNumber.set(numberToSet);
        log.info("Remembered intakeNumber:" + numberToSet);
    }

    public static String getCaseId() {
        return caseId.get();
    }

    public static void setCaseId(String idToSet) {
        caseId.set(idToSet);
        log.info("Remembered caseId:" + idToSet);
    }
    public static String getCaseNumber() {
        return caseNumber.get();
    }
    public static void setCaseNumber(String caseNumber) {
        TestContext.caseNumber.set(caseNumber);
        log.info("Remembered caseNumber:" + caseNumber);
    }

    public static String getPatientId() {
        return patientId.get();
    }

    public static void setPatientId(String patientId) {
        TestContext.patientId.set(patientId);
        log.info("Remembered patientId:" + patientId);
    }
    public static String getEventId() {
        return eventId.get();
    }

    public static void setEventId(String eventId) {
        TestContext.eventId.set(eventId);
        log.info("Remembered eventId:" + eventId);
    }
    public static String getProductId() {
        return productId.get();
    }

    public static void setProductId(String productId) {
        TestContext.productId.set(productId);
        log.info("Remembered productId:" + productId);
    }
    public static String getProductSecondaryId() {
        return productSecondaryId.get();
    }

    public static void setProductSecondaryId(String productSecondaryId) {
        TestContext.productSecondaryId.set(productSecondaryId);
        log.info("Remembered productSecondaryId:" + productSecondaryId);
    }
    public static String getLocalizationPrefix() {
        return TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? "_JA" : "_EN";
    }

    public static void resetValues() {
        setSfApp(null);
        setAppUser(null);
        setCurrentLocalization(null);
        setInboxId(null);
        setIntakeId(null);
        setCaseId(null);
        setCaseNumber(null);
        setPatientId(null);
        setPatientLabTestId(null);
        setQueryLetterTimestamp(null);
    }

    public static String getParentInitials() {
        return parentInitials.get();
    }

    public static void setParentInitials(String eventId) {
        TestContext.parentInitials.set(eventId);
        log.info("Remembered parentInitials:" + eventId);
    }
    @Deprecated
    public static String getLRD() {
        return lrd.get();
    }

    @Deprecated
    public static void setLRD(String lrd) {
        TestContext.lrd.set(lrd);
        log.info("Remembered lrd:" + lrd);
    }

    @Deprecated
    public static String getMRD() {
        return mrd.get();
    }

    @Deprecated
    public static void setMRD(String mrd) {
        TestContext.mrd.set(mrd);
        log.info("Remembered mrd:" + mrd);
    }

    @Deprecated
    public static String getCRD() {
        return crd.get();
    }

    @Deprecated
    public static void setCRD(String crd) {
        TestContext.crd.set(crd);
        log.info("Remembered crd:" + crd);
    }

    @Deprecated
    public static String getProductNameAsReported() {
        return productNameAsReported.get();
    }

    @Deprecated
    public static void setProductNameAsReported(String productNameAsReported) {
        TestContext.productNameAsReported.set(productNameAsReported);
        log.info("Remembered productNameAsReported:" + productNameAsReported);
    }

    @Deprecated
    public static boolean getShouldBeEncoded() {
        return shouldBeEncoded.get();
    }

    @Deprecated
    public static void setShouldBeEncoded(boolean shouldBeEncoded) {
        TestContext.shouldBeEncoded.set(shouldBeEncoded);
        log.info("Remembered shouldBeEncoded:" + shouldBeEncoded);
    }

    public static InterfaceLanguage getCurrentLocalization() {
        if (currentLocalization.get() == null) {
            return InterfaceLanguage.ENGLISH;
        } else {
            return currentLocalization.get();
        }
    }
    public static void setCurrentLocalization(InterfaceLanguage currentLocalization) {
        TestContext.currentLocalization.set(currentLocalization);
        log.info("Remembered currentLocalization:" + currentLocalization);
    }
    @Deprecated
    public static String getProductName() {
        return productName.get();
    }
    @Deprecated
    public static void setProductName(String productName) {
        TestContext.productName.set(productName);
        log.info("Remembered productName:" + productName);
    }
    @Deprecated
    public static String getGenericName() {
        return genericName.get();
    }
    @Deprecated
    public static void setGenericName(String genericName) {
        TestContext.genericName.set(genericName);
        log.info("Remembered genericName:" + genericName);
    }
    @Deprecated
    public static String getCountryWhereDrugObtained() {
        return countryWhereDrugObtained.get();
    }
    @Deprecated
    public static void setCountryWhereDrugObtained(String countryWhereDrugObtained) {
        TestContext.countryWhereDrugObtained.set(countryWhereDrugObtained);
        log.info("Remembered countryWhereDrugObtained:" + countryWhereDrugObtained);
    }
    @Deprecated
    public static String getDrugAuthorizationCountry() {
        return drugAuthorizationCountry.get();
    }
    @Deprecated
    public static void setDrugAuthorizationCountry(String drugAuthorizationCountry) {
        TestContext.drugAuthorizationCountry.set(drugAuthorizationCountry);
        log.info("Remembered drugAuthorizationCountry:" + drugAuthorizationCountry);
    }
    @Deprecated
    public static String getLicenseCountryRegion() {
        return licenseCountryRegion.get();
    }
    @Deprecated
    public static void setLicenseCountryRegion(String licenseCountryRegion) {
        TestContext.licenseCountryRegion.set(licenseCountryRegion);
        log.info("Remembered licenseCountryRegion:" + licenseCountryRegion);
    }
    @Deprecated
    public static String getMarketAuthorizationHolder() {
        return marketAuthorizationHolder.get();
    }
    @Deprecated
    public static void setMarketAuthorizationHolder(String marketAuthorizationHolder) {
        TestContext.marketAuthorizationHolder.set(marketAuthorizationHolder);
        log.info("Remembered marketAuthorizationHolder:" + marketAuthorizationHolder);
    }
    @Deprecated
    public static String getSubstanceName() {
        return substanceName.get();
    }
    @Deprecated
    public static void setSubstanceName(String substanceName) {
        TestContext.substanceName.set(substanceName);
        log.info("Remembered substanceName:" + substanceName);
    }
    public static String getPatientLabTestId() {
        return patientLabTestId.get();
    }

    public static void setPatientLabTestId(String idToSet) {
        patientLabTestId.set(idToSet);
        log.info("Remembered patientLabTestId:" + idToSet);
    }
    public static String getQueryLetterTimestamp() {
        return queryLetterTimestamp.get();
    }

    public static void setQueryLetterTimestamp(String queryLetterTimestamp) {
        TestContext.queryLetterTimestamp.set(queryLetterTimestamp);
        log.info("Remembered queryLetterTimestamp:" + queryLetterTimestamp);
    }

    public static File getDownloadedFile() {
        return downlaodedFile.get();
    }

    public static void setDownloadedFile(File file) {
        TestContext.downlaodedFile.set(file);
        log.info("Remembered Downloaded File :" + file);
    }
}
