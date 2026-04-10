package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.DosageComponentModel;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IProductFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.overlays.caseintake.recordinformation.product.IProdDosageFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

import java.util.List;
import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyProductAllFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final List<ProductComponentModel> productModels;
    private IIntakeItemRecordPage page = CaseIntakePageFactory.getWrappedIntakeItemRecord();

    public VerifyProductAllFieldsFeature(List<ProductComponentModel> productModels) {
        this.productModels = productModels;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        productModels.forEach(model -> {
            UnifiedPageFactory.getCaseDetailsPage().clickOnProductInGrid(model.getProductNameAsReported());
            IProductFullView iProductFullView = UnifiedPageFactory.getProductFullView();
            if (Objects.nonNull(model.getProductIndicator()))
                iProductFullView.verifyProductIndication(model.getProductIndicator().getLabelLocalized());
            if (Objects.nonNull(model.getProductIdentifier()))
                iProductFullView.verifyProductIdentifier(model.getProductIdentifier().getLabelLocalized());
            if (Objects.nonNull(model.getProductType()))
                iProductFullView.verifyProductType(model.getProductType().getLabelLocalized());
            if (Objects.nonNull(model.getProductNameAsReported()))
                iProductFullView.verifyProductNameAsReported(model.getProductNameAsReported());
            if (Objects.nonNull(model.getProductName()))
                iProductFullView.verifyProductName(model.getProductName());
            if (Objects.nonNull(model.getFirstDose())) {
                iProductFullView.verifyFirstDose(model.getFirstDose());
            }
            if (Objects.nonNull(model.getLastDose())) {
                iProductFullView.verifyLastDose(model.getLastDose());
            }
            if (Objects.nonNull(model.getActionTaken())) {
                iProductFullView.verifyActionTaken(model.getActionTaken());
            }
            if (Objects.nonNull(model.getCumulativeDose())) {
                iProductFullView.verifyCumulativeDosageToFirstEvent(model.getCumulativeDose(), model.getCumulativeDoseUnit());
            }
            if (Objects.nonNull(model.getCumulativeDoseUnit())) {
                iProductFullView.verifyCumulativeDosageToFirstEvent(model.getCumulativeDose(), model.getCumulativeDoseUnit());
            }
            if (Objects.nonNull(model.getTimeBetweenFirstDose())) {
                iProductFullView.verifyTimeBetweenFirstDose(model.getTimeBetweenFirstDose(), model.getTimeBetweenFirstDoseUnit());
            }
            if (Objects.nonNull(model.getTimeBetweenLastDose())) {
                iProductFullView.verifyTimeBetweenLastDose(model.getTimeBetweenLastDose(), model.getTimeBetweenLastDoseUnit());
            }
            if (Objects.nonNull(model.getGestationPeriod())) {
                iProductFullView.verifyGestationPeriod(model.getGestationPeriod(), model.getGestationPeriodUnit());
            }
            if (Objects.nonNull(model.getCountry())) {
                iProductFullView.verifyCountryWhereDrugobtained(model.getCountry().getLabelLocalized());
                iProductFullView.verifyDrugAuthorizationCountry(model.getCountry().getLabelLocalized());
            }
            if (Objects.nonNull(model.getCountryWhereDrugWasObtained())) {
                iProductFullView.verifyCountryWhereDrugobtained(model.getCountryWhereDrugWasObtained());
            }
            if (Objects.nonNull(model.getDrugAuthorizationCountry())) {
                iProductFullView.verifyDrugAuthorizationCountry(model.getDrugAuthorizationCountry());
            }
            if (Objects.nonNull(model.getClinicalName())) {
                iProductFullView.verifyClinicalName(model.getClinicalName());
            }
            if (Objects.nonNull(model.getGenericName())) {
                iProductFullView.verifyGenericName(model.getGenericName());
            }
            if (Objects.nonNull(model.getOtherUsageOfDevice())) {
                iProductFullView.verifyOtherUsageOfDevice(model.getOtherUsageOfDevice());
            }
            if (Objects.nonNull(model.getInfusionDrug())) {
                iProductFullView.verifyInfusionDrug(model.getInfusionDrug());
            }
            iProductFullView.expandAdditionalInformationSection();
            if (Objects.nonNull(model.getWhoDrugCode())) {
                iProductFullView.verifyWHODrugCodeValue(model.getWhoDrugCode());
            }
            if (Objects.nonNull(model.getMarketAuthorizationHolder())) {
                iProductFullView.verifyMarketAuthorizationHolder(model.getMarketAuthorizationHolder());
            }
            if (Objects.nonNull(model.getLicenseNumber())) {
                iProductFullView.verifyLicenseNumber(model.getLicenseNumber());
            }
            if (Objects.nonNull(model.getLicenseName())) {
                iProductFullView.verifyLicenseName(model.getLicenseName());
            }
            if (Objects.nonNull(model.getLicenseCountryRegion())) {
                iProductFullView.verifyLicenseCountryRegion(model.getLicenseCountryRegion());
            }
            if (Objects.nonNull(model.getLicenseProductType())) {
                iProductFullView.verifyLicenseProductType(model.getLicenseProductType());
            }
            if (Objects.nonNull(model.getComments())) {
                iProductFullView.verifyComments(model.getComments());
            }
            if (Objects.nonNull(model.getMpid())) {
                iProductFullView.verifyMpId(model.getMpid());
            }
            if (null != model.getSubstances() && !model.getSubstances().isEmpty()) {
                iProductFullView.expandSubstanceInformation();
                if (model.getSubstances().size() <= 5) {
                    model.getSubstances().forEach(iProductFullView::verifyThatSubstanceInformationGridContainsItem);
                } else {
                    iProductFullView.clickOnViewAllSubstanceInformation();
                    model.getSubstances().forEach(iProductFullView::verifyThatSubstanceInformationGridContainsItem);
                    UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
                }
            }

            if (Objects.nonNull(model.getDosageModel())) {
                iProductFullView.expandDosageInformation();
                page.getDosageInformationComponent().clickOnRecord(1);
                verifyDosageModel(model.getDosageModel());
            }
            if (Objects.nonNull(model.getDosages()) && !model.getDosages().isEmpty()) {
                for (DosageComponentModel dosageModel : model.getDosages()) {
                    UnifiedPageFactory.getProductFullView().clickOnDosageInformationInGrid(dosageModel.getStartDate());
                    verifyDosageModel(dosageModel);
                }
            }
            if (Objects.nonNull(model.getCompoundedProduct())) {
                iProductFullView.verifyCompoundProduct(model.getCompoundedProduct());
            }
            if (Objects.nonNull(model.getOtcProduct())) {
                iProductFullView.verifyOTCProduct(model.getOtcProduct());
            }
            if (Objects.nonNull(model.getGenericProduct())) {
                iProductFullView.verifyGenericProduct(model.getGenericProduct());
            }
            if (Objects.nonNull(model.getBiosimilarProduct())) {
                iProductFullView.verifyBiosimilarProduct(model.getBiosimilarProduct());
            }
            if (Objects.nonNull(model.getInteraction())) {
                iProductFullView.verifyInteraction(model.getInteraction());
            }
            if (Objects.nonNull(model.getContraindicated())) {
                iProductFullView.verifyContraindicated(model.getContraindicated());
            }
            if (Objects.nonNull(model.getDrugNotAdministered())) {
                iProductFullView.verifyDrugNotAdministered(model.getDrugNotAdministered());
            }
            if (Objects.nonNull(model.getMedicationError())) {
                iProductFullView.verifyMedicationError(model.getMedicationError());
            }
            if (Objects.nonNull(model.getOffLabelUse())) {
                iProductFullView.verifyOffLabelUse(model.getMedicationError());
            }
            if (Objects.nonNull(model.getMisuse())) {
                iProductFullView.verifyMisuse(model.getMisuse());
            }
            if (Objects.nonNull(model.getAbuse())) {
                iProductFullView.verifyAbuse(model.getAbuse());
            }
            if (Objects.nonNull(model.getOverdose())) {
                iProductFullView.verifyOverdose(model.getOverdose());
            }
            if (Objects.nonNull(model.getOccupationalExposure())) {
                iProductFullView.verifyOccupationalExposure(model.getOccupationalExposure());
            }
            if (Objects.nonNull(model.getCounterfeit())) {
                iProductFullView.verifyCounterfeit(model.getCounterfeit());
            }
            if (Objects.nonNull(model.getExposureViaSemenDrugTakenByFather())) {
                iProductFullView.verifyExposureViaSemen(model.getExposureViaSemenDrugTakenByFather());
            }
            if (Objects.nonNull(model.getDrugTakenBeyondExpiryDate())) {
                iProductFullView.verifyDrugTakenBeyondExpiryDate(model.getDrugTakenBeyondExpiryDate());
            }
            if (Objects.nonNull(model.getFormulation())) {
                iProductFullView.verifyFormulation(model.getFormulation());
            }
            if (Objects.nonNull(model.getConcentration())) {
                iProductFullView.verifyConcentration(model.getConcentration());
            }
            if (Objects.nonNull(model.getConcentrationUnit())) {
                iProductFullView.verifyConcentrationUnit(model.getConcentrationUnit());
            }
            if (Objects.nonNull(model.getLicenseCountry())) {
                iProductFullView.verifyLicenseCountry(model.getLicenseCountry());
            }
            if (Objects.nonNull(model.getApprovalName())) {
                iProductFullView.verifyApprovalName(model.getApprovalName());
            }
            if (Objects.nonNull(model.getAdditionalManufacturerNarrative())) {
                iProductFullView.verifyAdditionalManufacturerNarrative(model.getAdditionalManufacturerNarrative());
            }
            if (Objects.nonNull(model.getCorrectedDataDetails())) {
                iProductFullView.verifyCorrectedDataDetails(model.getCorrectedDataDetails());
            }
            if (Objects.nonNull(model.getProcode())) {
                iProductFullView.verifyProcodeValue(model.getProcode());
            }
            if (Objects.nonNull(model.getDeviceReportType())) {
                iProductFullView.verifyDeviceReportTypeValue(model.getDeviceReportType());
            }
            if (Objects.nonNull(model.getClassificationOfIncident())) {
                iProductFullView.verifyClassificationOfIncidentValue(model.getClassificationOfIncident());
            }
            if (Objects.nonNull(model.getAvailabilityOfDeviceForEvaluation())) {
                iProductFullView.verifyAvailabilityDeviceForEvaluationValue(model.getAvailabilityOfDeviceForEvaluation());
            }
            if (Objects.nonNull(model.getNonEvalutationJustification())) {
                iProductFullView.verifyNonEvaluationJustification(model.getNonEvalutationJustification());
            }
            if (Objects.nonNull(model.getNonEvalutationJustification())) {
                iProductFullView.verifyNonEvaluationJustification(model.getNonEvalutationJustification());
            }
            iProductFullView.closeRecordTab();
        });
    }

    private void verifyDosageModel(final DosageComponentModel dosageModel) {
        IProdDosageFullView dosageFullViewTab = CaseIntakePageFactory.getDosageFullView();

        if (Objects.nonNull(dosageModel.getDosageText())) {
            dosageFullViewTab.verifyDosage(dosageModel.getDosageText());
        }
        if (Objects.nonNull(dosageModel.getDose())) {
            dosageFullViewTab.verifyDose(dosageModel.getDose());
        }
        if (Objects.nonNull(dosageModel.getDoseUnit())) {
            dosageFullViewTab.verifyDoseUnit(dosageModel.getDoseUnit());
        }
        if (Objects.nonNull(dosageModel.getFrequency())) {
            dosageFullViewTab.verifyFrequency(dosageModel.getFrequency());
        }
        if (Objects.nonNull(dosageModel.getRouteOfAdministration())) {
            dosageFullViewTab.verifyRouteAdministration(dosageModel.getRouteOfAdministration());
        }
        if (Objects.nonNull(dosageModel.getParentRouteOfAdministration())) {
            dosageFullViewTab.verifyParentRoute(dosageModel.getParentRouteOfAdministration());
        }
        if (Objects.nonNull(dosageModel.getDurationOfAdministration())) {
            dosageFullViewTab.verifyDurationDrugAdministration(dosageModel.getDurationOfAdministration());
        }
        if (Objects.nonNull(dosageModel.getDurationOfAdministrationUnit())) {
            dosageFullViewTab.verifyDurationDrugAdministrationUnit(dosageModel.getDurationOfAdministrationUnit());
        }
        if (Objects.nonNull(dosageModel.getStartDate())) {
            dosageFullViewTab.verifyStartDate(dosageModel.getStartDate());
        }
        if (Objects.nonNull(dosageModel.getEndDate())) {
            dosageFullViewTab.verifyEndDate(dosageModel.getEndDate());
        }
        if (Objects.nonNull(dosageModel.getBatchNumber())) {
            dosageFullViewTab.verifyBatchNumber(dosageModel.getBatchNumber());
        }
        if (Objects.nonNull(dosageModel.getHomeInfusion())) {
            dosageFullViewTab.verifyHomeInfusion(dosageModel.getHomeInfusion());
        }
        dosageFullViewTab.closeRecordTab();
        waitForHTML();
    }
}
