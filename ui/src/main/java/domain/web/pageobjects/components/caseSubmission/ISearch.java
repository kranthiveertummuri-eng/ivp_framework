package domain.web.pageobjects.components.caseSubmission;

import domain.web.pageobjects.components.caseintake.ILightingCombobox;
import domain.web.pageobjects.overlays.submissions.reportsubmission.ISearchOverlay;
import domain.web.pageobjects.pages.caseprocessing.regulatoryReports.IReportListPage;

import java.time.LocalDate;
import java.util.Map;


public interface ISearch<T> {

    ISearch<T> setCaseId(String caseID);

    ISearch<T> clearCaseId();

    ISearch<T> setStartDateDate(LocalDate startDate);

    ISearch<T> setEndDateDate(LocalDate endDate);

    ILightingCombobox<Search> dateCombobox();

    T clear();

    T search();

    ISearchOverlay<ISearch> openStatusOverlay();

    ISearchOverlay<ISearch> openPrimaryCountryOverlay();

    ISearchOverlay<ISearch> openCountryOfIncidenceOverlaySMWorklist();

    ISearchOverlay<ISearch> openDestinationOverlay();

    ISearchOverlay<ISearch> openProductOverlay();

    ISearchOverlay<ISearch> openProductOverlaySMWorkList();

    ISearchOverlay<ISearch> openReportFormOverlay();

    ISearchOverlay<ISearch> openReportFormOverlayWorklist();

    ISearchOverlay<ISearch> openLicenseTypeOverlayWorklist();

    ISearchOverlay<ISearch> openReportDestinationOverlayWorklist();

    ISearchOverlay<ISearch> openSeriousnessOverlayWorklist();

    ISearchOverlay<ISearch> openReportVersionOverlayWorklist();

    ISearchOverlay<ISearch> openComplianceStatusOverlayWorklist();

    ISearchOverlay<ISearch> openCaseStatusOverlay();

    IDateTypeOverlay openDataTypeOverlayWorklist();

    ISearch<T> verifyCaseIdValue(String caseId);

    ISearch<T> verifySelectDate(String selectDateValue);

    ISearch<T> verifyStartDate(LocalDate startDate);

    ISearch<T> verifyStartDateEmpty();

    ISearch<T> verifyEndDate(LocalDate endDate);

    ISearch<T> verifyEndDateEmpty();

    ISearch<T> verifyStatusValue(String status);

    ISearch<T> verifyComplianceStatusValue(String status);

    ISearch<T> verifyDateTypeValue(String dateType);

    ISearch<T> verifyCountryValue(String country);

    ISearch<T> verifyReportTypeValue(String reportType);

    ISearch<T> verifyDestinationValue(String destination);

    ISearch<T> verifyReportStatusValue(String reportStatus);

    ISearch<T> verifyProductValue(String product);

    ISearch<T> verifyLicenseTypeValue(String licenseType);

    ISearch<T> verifyReportFormValue(String reportForm);

    ISearch<T> verifyStatusFieldDisabled();

    ISearch<T> expandSearchArea();

    ISearch<T> collapseSearchArea();

    ISearch<T> verifySearchAreaExpandCollapse(Boolean state);

    ISearch<T> verifyExpandButtonExist();

    ISearch<T> verifyCaseStatusSearchSelectedValue(String caseStatus);

    ISearch<T> verifyComplianceStatusSearchFieldExist();

    ISearch<T> verifyReportStatusSearchFieldExist();

    ISearch<T> verifydateTypeSearchFieldExist();

    ISearch<T> verifyProductSearchFieldExist();

    ISearch<T> verifyCaseStatusSearchFieldExist();

    ISearch<T> verifyLicenseTypeSearchFieldExist();

    ISearch<T> verifyReportFormSearchFieldExist();

    ISearch<T> verifyCountryOfInciedenceSearchFieldExist();

    ISearch<T> verifyReportingDestinationSearchFieldExist();

    ISearch<T> verifyReportingDestinationValue(String reportingDestination);

    ISearch<T> verifyReportingVersionValue(String reportVersion);

    ISearch<T> verifySeriousnessValue(String seriousness);

    ISearch<T> verifyShowAllReportsToggleSelected(boolean isSelected);

    ISearch<T> turnOnShowAllReportsToggle();

    ISearch<T> turnOFFShowAllReportsToggle();

    ISearch<T> clickShowAllReportsToggle();

    ISearch selectReportTypeFilter(Map<String, Boolean> items);

    INewPicklist openReportTypeSearchBox();
}
