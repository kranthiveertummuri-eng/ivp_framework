package repository.e2b;

import data.models.caseintake.*;
import data.picklists.CountrySnowflake;
import data.picklists.EventOutcomeSnowflake;
import utils.DateUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class IntakeModelsFromIchicsrDataProvider {

    public static List<ReportersComponentModel> getReportersFromIchicsr(final Ichicsr obj) {
        List<ReportersComponentModel> reporters = new ArrayList<>();
        final List<Ichicsr.PrimarySource> primarySources = obj.getSafetyReport().get(0).getPrimarysource();
        primarySources.forEach(item -> {
            final ReportersComponentModel reporter = ReportersComponentModel.builder()
                    .firstName(item.getReportergivename())
                    .lastName(item.getReporterfamilyname())
                    .middleName(item.getReportermiddlename())
                    .title(item.getReportertitle())
                    .organisation(item.getReporterorganization())
                    .postalCode(item.getReporterpostcode())
                    .city(item.getReportercity())
                    .street(item.getReporterstreet())
                    .stateOrProvince1(item.getReporterstate())
                    .qualification(item.getQualification())
                    .department(item.getReporterdepartment())
                    .country(CountrySnowflake.valueOf(item.getReportercountry().toUpperCase().replaceAll(" ", "_")))
                    .build();
            reporters.add(reporter);
        });
        return reporters;
    }

    public static List<StudyComponentModel> getStudiesFromIchicsr(final Ichicsr obj) {
        List<StudyComponentModel> studies = new ArrayList<>();
        final List<Ichicsr.PrimarySource> primarySources = obj.getSafetyReport().get(0).getPrimarysource();
        primarySources.forEach(item -> {
            final StudyComponentModel study = StudyComponentModel.builder()
                    .protocolId(item.getSponsorstudynumb())
                    .studyType(item.getObservestudytype())
                    .studyName(item.getStudyname())
                    .build();
            studies.add(study);
        });
        return studies;
    }

    public static List<ReferenceComponentModel> getReferencesFromIchicsr(final Ichicsr obj) {
        List<ReferenceComponentModel> references = new ArrayList<>();
        Ichicsr.SafetyReport safetyReport = obj.getSafetyReport().get(0);
        final List<Ichicsr.LinkedReport> linkedReports = safetyReport.getLinkedreports();
        linkedReports.forEach(item -> {
            final ReferenceComponentModel reference = ReferenceComponentModel.builder()
                    .referenceId(item.getLinkreportnumb())
                    .type("E2B Linked Report")
                    .build();
            references.add(reference);
        });
        final List<Ichicsr.ReportDuplicate> reportDuplicate = safetyReport.getReportDuplicate();
        reportDuplicate.forEach(item -> {
            final ReferenceComponentModel reference = ReferenceComponentModel.builder()
                    .referenceId(item.getDuplicatenumb())
                    .type("E2B Report Duplicate")
                    .note(item.getDuplicatesource())
                    .build();
            references.add(reference);
        });
        if (safetyReport.getSafetyreportid() != null) {
            final ReferenceComponentModel safetyReportIdNumber = ReferenceComponentModel.builder()
                    .referenceId(safetyReport.getSafetyreportid())
                    .type("E2B Safety Report ID Number")
                    .build();
            references.add(safetyReportIdNumber);
        }
        if (safetyReport.getCompanynumb() != null) {
            final ReferenceComponentModel companyNumb = ReferenceComponentModel.builder()
                    .referenceId(safetyReport.getCompanynumb())
                    .type("E2B Company Number")
                    .build();
            references.add(companyNumb);
        }
        return references;
    }

    public static List<LiteratureComponentModel> getLiteratureFromIchicsr(final Ichicsr obj) {
        List<LiteratureComponentModel> studies = new ArrayList<>();
        final List<Ichicsr.PrimarySource> primarySources = obj.getSafetyReport().get(0).getPrimarysource();
        primarySources.forEach(item -> {
            String[] literature = item.getLiteraturereference().split("\\. ");
            String[] yearAndPages = literature[3].split(";");
            final LiteratureComponentModel study = LiteratureComponentModel.builder()
                    .author(literature[0])
                    .title(literature[1])
                    .journal(literature[2])
                    .year(yearAndPages[0])
                    .volume(yearAndPages[1].split(":")[0])
                    .pages(yearAndPages[1].split(":")[1])
                    .build();
            studies.add(study);
        });
        return studies;
    }

    public static PatientComponentModel getPatientFromIchicsr(final Ichicsr obj) {

        final Ichicsr.Patient patient = obj.getSafetyReport().get(0).getPatient();
        return PatientComponentModel.builder()
                .initials(patient.getPatientinitial())
                .dateOfBirth(DateUtil.getFormattedDateFromXML(patient.getPatientbirthdate()))
                .age(Integer.parseInt(patient.getPatientonsetage()))
                .unit(patient.getPatientonsetageunit())
                .weight(parseToDouble(patient.getPatientweight()))
                .height(parseToDouble(patient.getPatientheight()))
                .gender(patient.getPatientsex())
                .lastMenstrualPeriod(DateUtil.getFormattedDateFromXML(patient.getLastmenstrualdate()))
                .patientComment(patient.getPatientmedicalhistorytext())
                .patientSubjectId(patient.getPatientinvestigationnumb())
                .gestation(Integer.parseInt(patient.getGestationperiod()))
                .gestationUnit(patient.getGestationperiodunit())
                .build();
    }

    public static ParentComponentModel getParentFromIchicsr(final Ichicsr obj) {

        final Ichicsr.Parent parent = obj.getSafetyReport().get(0).getPatient().getParent();
        return ParentComponentModel.builder()
                .initials(parent.getParentidentification())
                .dateOfBirth(DateUtil.getFormattedDateFromXML(parent.getParentbirthdate()))
                .age(Integer.parseInt(parent.getParentage()))
                .ageUnit(parent.getParentageunit())
                .weight(parseToDouble(parent.getParentweight()))
                .height(parseToDouble(parent.getParentheight()))
                .lastMenstrualPeriod(parent.parentlastmenstrualdate)
                .gender(parent.getParentsex())
                .comment(parent.parentmedicalrelevanttext)
                .build();
    }

    public static List<MedicalHistoryComponentModel> getPatientMedicalHistoryListFromIchicsr(final Ichicsr obj) {
        List<MedicalHistoryComponentModel> medicalHistoryComponentModels = new ArrayList<>();
        List<Ichicsr.MedicalHistory> medicalHistoryEpisodes = obj.getSafetyReport().get(0).getPatient().getMedicalhistoryepisode();
        medicalHistoryEpisodes.forEach(item -> {
            final MedicalHistoryComponentModel study = MedicalHistoryComponentModel.builder()
                    .conditionAsReported(item.getPatientepisodename())
                    .startDate(DateUtil.getFormattedDateFromXML(item.getPatientmedicalstartdate()))
                    .endDate(DateUtil.getFormattedDateFromXML(item.getPatientmedicalenddate()))
                    .comments(item.getPatientmedicalcomment())
                    .continuing(item.getPatientmedicalcontinue())
                    .build();
            medicalHistoryComponentModels.add(study);
        });
        return medicalHistoryComponentModels;
    }

    public static List<ProductHistoryComponentModel> getPatientProductHistoryListFromIchicsr(final Ichicsr obj) {
        List<ProductHistoryComponentModel> productHistoryComponentModels = new ArrayList<>();
        List<Ichicsr.PastDrugTherapy> pastDrugTherapies = obj.getSafetyReport().get(0).getPatient().getPatientpastdrugtherapy();
        pastDrugTherapies.forEach(item -> {
            final ProductHistoryComponentModel study = ProductHistoryComponentModel.builder()
                    .indicationAsReported(item.getPatientdrugindication())
                    .reactionAsReported(item.getPatientdrugreaction())
                    .startDate(DateUtil.getFormattedDateFromXML(item.getPatientdrugstartdate()))
                    .endDate(DateUtil.getFormattedDateFromXML(item.getPatientdrugenddate()))
                    .productNameAsReported(item.getPatientdrugname())
                    .build();
            productHistoryComponentModels.add(study);
        });
        return productHistoryComponentModels;
    }

    public static List<ProductHistoryComponentModel> getParentProductHistoryListFromIchicsr(final Ichicsr obj) {
        List<ProductHistoryComponentModel> productHistoryComponentModels = new ArrayList<>();
        List<Ichicsr.ParentPastDrugTherapy> pastDrugTherapies = obj.getSafetyReport().get(0).getPatient().getParent().getParentpastdrugtherapy();
        pastDrugTherapies.forEach(item -> {
            final ProductHistoryComponentModel study = ProductHistoryComponentModel.builder()
                    .indicationAsReported(item.getParentdrugindication())
                    .reactionAsReported(item.getParentdrugreaction())
                    .startDate(DateUtil.getFormattedDateFromXML(item.getParentdrugstartdate()))
                    .endDate(DateUtil.getFormattedDateFromXML(item.getParentdrugenddate()))
                    .productNameAsReported(item.getParentdrugname())
                    .build();
            productHistoryComponentModels.add(study);
        });
        return productHistoryComponentModels;
    }

    public static List<MedicalHistoryComponentModel> getParentMedicalHistoryListFromIchicsr(final Ichicsr obj) {
        List<MedicalHistoryComponentModel> medicalHistoryComponentModels = new ArrayList<>();
        List<Ichicsr.ParentMedicalHistory> medicalHistoryEpisodes = obj.getSafetyReport().get(0).getPatient().getParent().getParentMedicalHistory();
        medicalHistoryEpisodes.forEach(item -> {
            final MedicalHistoryComponentModel study = MedicalHistoryComponentModel.builder()
                    .conditionAsReported(item.getParentmedicalepisodename())
                    .startDate(DateUtil.getFormattedDateFromXML(item.getParentmedicalstartdate()))
                    .endDate(DateUtil.getFormattedDateFromXML(item.getParentmedicalenddate()))
                    .comments(item.getParentmedicalcomment())
                    .continuing(item.getParentmedicalcontinue())
                    .build();
            medicalHistoryComponentModels.add(study);
        });
        return medicalHistoryComponentModels;
    }

    public static List<ProductComponentModel> getProductsListFromIchicsr(final Ichicsr obj) {
        List<ProductComponentModel> productComponentModels = new ArrayList<>();
        List<Ichicsr.Drug> drugList = obj.getSafetyReport().get(0).getPatient().getDrug();
        drugList.forEach(item -> {
            final DosageComponentModel dosageModel = DosageComponentModel.builder()
                    .dosageText(item.getDrugdosagetext())
                    .dose(item.getDrugstructuredosagenumb())
                    .doseUnit(item.getDrugstructuredosageunit())
                    .frequency(convertFrequencyField(item))
                    .routeOfAdministration(item.getDrugadministrationroute())
                    .parentRouteOfAdministration(item.getDrugparadministration())
                    .durationOfAdministration(item.getDrugtreatmentduration())
                    .durationOfAdministrationUnit(item.getDrugtreatmentdurationunit())
                    .batchNumber(item.getDrugbatchnumb())
                    .startDate(DateUtil.getFormattedDateFromXML(item.getDrugstartdate()))
                    .endDate(DateUtil.getFormattedDateFromXML(item.getDrugenddate()))
                    .build();

            final ProductComponentModel product = ProductComponentModel.builder()
                    .drugIndicator(item.getDrugindication())
                    .productNameAsReported(item.getMedicinalproduct())
                    .country(item.getDrugauthorizationcountry() != null ? CountrySnowflake.valueOf(item.getDrugauthorizationcountry().toUpperCase().replaceAll(" ", "_")) : null)
                    .actionTaken(item.getActiondrug())
                    .marketAuthorizationHolder(item.getDrugauthorizationholder())
                    .comments(item.getDrugadditional())
                    .licenseNumber(item.getDrugauthorizationnumb())
                    .firstDose(DateUtil.getFormattedDateFromXML(item.getDrugstartdate()))
                    .lastDose(DateUtil.getFormattedDateFromXML(item.getDrugenddate()))
                    .cumulativeDose(item.getDrugcumulativedosagenumb())
                    .cumulativeDoseUnit(item.getDrugcumulativedosageunit())
                    .timeBetweenFirstDose(item.getDrugstartperiod())
                    .timeBetweenFirstDoseUnit(item.getDrugstartperiodunit())
                    .timeBetweenLastDose(item.getDruglastperiod())
                    .timeBetweenLastDoseUnit(item.getDruglastperiodunit())
                    .gestationPeriod(item.getReactiongestationperiod())
                    .gestationPeriodUnit(item.getReactiongestationperiodunit())
                    .dosageModel(dosageModel)
                    .substances(getSubstances(item))
                    .build();
            productComponentModels.add(product);
        });
        return productComponentModels;
    }

    private static Double parseToDouble(String item) {
        return item != null ? Double.valueOf(item) : null;
    }

    private static List<String> getSubstances(Ichicsr.Drug item) {
        List<Ichicsr.Drug.ActiveSubstance> activeSubstances = item.getActiveSubstances();
        return activeSubstances != null ? activeSubstances.stream().map(Ichicsr.Drug.ActiveSubstance::getActivesubstancename).collect(Collectors.toList()) : null;
    }

    public static List<EventComponentModel> getEventsFromIchicsr(final Ichicsr obj) {
        List<Ichicsr.Reaction> drugList = obj.getSafetyReport().get(0).getPatient().getReaction();
        List<EventComponentModel> eventComponentModels = new ArrayList<>();
        drugList.forEach(item -> {
            final EventComponentModel product = EventComponentModel.builder()
                    .eventAsReported(item.getPrimarysourcereaction())
                    .startDate(DateUtil.getFormattedDateFromXML(item.getReactionstartdate()))
                    .endDate(DateUtil.getFormattedDateFromXML(item.getReactionenddate()))
                    .outcome(EventOutcomeSnowflake.getByLabel(item.getReactionoutcome()))
                    .duration(Double.valueOf(item.getReactionduration()))
                    .durationUnit(item.getReactiondurationunit())
                    .isTermHighlighted(item.getTermhighlighted())
                    .build();
            eventComponentModels.add(product);
        });
        return eventComponentModels;

    }

    public static List<PatientLabTestComponentModel> getLabTestsFromIchicsr(final Ichicsr obj) {
        List<Ichicsr.LabTest> drugList = obj.getSafetyReport().get(0).getPatient().getTest();
        List<PatientLabTestComponentModel> labTestModels = new ArrayList<>();
        drugList.forEach(item -> {
            final PatientLabTestComponentModel test = PatientLabTestComponentModel.builder()
                    .labTestAsReported(item.getTestname())
                    .labTestDate(DateUtil.getFormattedDateFromXML(item.getTestdate()))
                    .normalRangeLow(item.getLowtestrange())
                    .normalRangeHigh(item.getHightestrange())
                    .result(item.getTestresult())
                    .labTestUnit(item.getTestunit())
                    .build();
            labTestModels.add(test);
        });
        return labTestModels;
    }

    public static NarrativeCaseCommentsModel getNarrativeCaseCommentsFromIchicsr(final Ichicsr obj) {
        Ichicsr.Summary summary = obj.getSafetyReport().get(0).getPatient().getSummary();

        return NarrativeCaseCommentsModel.builder()
                .caseNarrative(summary.getNarrativeincludeclinical())
                .senderComment(summary.getSendercomment())
                .reporterComment(summary.getReportercomment())
                .build();
    }

    private static String convertFrequencyField(final Ichicsr.Drug obj) {
        String separateDoseNumb = obj.getDrugseparatedosagenumb();
        String unitInIntervalNumb = obj.getDrugintervaldosageunitnumb();
        String intervalDefinition = obj.getDrugintervaldosagedefinition();
        if (separateDoseNumb == null) {
            return null;
        }
        if (separateDoseNumb.equals("4") && unitInIntervalNumb.equals("4") && intervalDefinition.equals("804"))
            return "QD4";
        if (separateDoseNumb.equals("1") && unitInIntervalNumb.equals("1") && intervalDefinition.equals("804"))
            return "QD";
        if (separateDoseNumb.equals("1") && unitInIntervalNumb.equals("12") && intervalDefinition.equals("805"))
            return "BID";
        else return intervalDefinition;
    }
}
