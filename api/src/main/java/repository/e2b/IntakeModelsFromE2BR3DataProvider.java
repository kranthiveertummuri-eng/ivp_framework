package repository.e2b;

import data.models.caseintake.*;
import data.picklists.CountrySnowflake;
import data.enums.caseintake.EventsAsReported;
import org.apache.commons.lang3.NotImplementedException;
import utils.DateUtil;
import utils.LocalizationUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class IntakeModelsFromE2BR3DataProvider {

    public static ReportersComponentModel getReporterFromE2BR3(final E2BR3 obj) {
        int totalOutboundRelationshipNodes = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent().getOutboundRelationships().size();
        E2BR3.OutboundRelationship outboundRelationship = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent().getOutboundRelationships().get(totalOutboundRelationshipNodes-1);
        E2BR3.AssignedEntity author = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent().getOutboundRelationships().get(totalOutboundRelationshipNodes-1).getRelatedInvestigation().getSubjectOf2().getControlActEvent().getAuthor().getAssignedEntity();
        return ReportersComponentModel.builder()
                .firstName(author.getAssignedPerson().getName().getGiven().get(0).getValue()!=null ? author.getAssignedPerson().getName().getGiven().get(0).getValue() : author.getAssignedPerson().getName().getGiven().get(0).getText())
                .lastName(author.getAssignedPerson().getName().getFamily().getValue()!=null ? author.getAssignedPerson().getName().getFamily().getValue() : author.getAssignedPerson().getName().getFamily().getText())
                .middleName(author.getAssignedPerson().getName().getGiven().get(1).getValue()!=null ? author.getAssignedPerson().getName().getGiven().get(1).getValue() : author.getAssignedPerson().getName().getGiven().get(1).getText())
                .title(author.getAssignedPerson().getName().getPrefix().getValue()!=null ? author.getAssignedPerson().getName().getPrefix().getValue() : author.getAssignedPerson().getName().getPrefix().getText())
                .organisation(author.getRepresentedOrganization().getName().getValue())
                .postalCode(author.getAddr().getPostalCode().getValue()!= null ? author.getAddr().getPostalCode().getValue() : author.getAddr().getPostalCode().getText())
                .city(author.getAddr().getCity().getValue() != null ? author.getAddr().getCity().getValue() : author.getAddr().getCity().getText())
                .street(author.getAddr().getStreetAddressLine().getValue() != null ? author.getAddr().getStreetAddressLine().getValue() : author.getAddr().getStreetAddressLine().getText())
                .stateOrProvince1(author.getAddr().getState().getValue())
                .stateOrProvince2(author.getAddr().getState().getValue() != null ? author.getAddr().getState().getValue() : author.getAddr().getState().getText())
                .qualification(author.getAssignedPerson().getAsQualificationEntity().getCode().getDisplayName())
                .department(author.getRepresentedOrganization().getAssignedEntity().getRepresentedOrganization().getName().getValue())
                .country(CountrySnowflake.valueOf(author.getAssignedPerson().getAsLocatedEntity().getLocation().getCode().getDisplayName()!= null ?
                        author.getAssignedPerson().getAsLocatedEntity().getLocation().getCode().getDisplayName().toUpperCase().replaceAll(" ", "_") :
                        author.getAssignedPerson().getAsLocatedEntity().getLocation().getCode().getCode().toUpperCase()))
                .primaryReporter(outboundRelationship.getPriorityNumber().getValue().equals("1"))
                .phoneNumber(author.getTelecoms().get(0).getValue().substring(author.getTelecoms().get(0).getValue().indexOf(":")+1))
                .build();
    }

    public static StudyComponentModel getStudyFromE2BR3(final E2BR3 obj) {
        E2BR3.ResearchStudy researchStudy = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent().getComponents().get(0).getAdverseEventAssessment().getSubject1().getPrimaryRole().getSubjectOf1().getResearchStudy();

        return StudyComponentModel.builder()
                .protocolId(researchStudy.getId().getExtension())
                .studyType(researchStudy.getCode().getDisplayName()!=null ? researchStudy.getCode().getDisplayName() : getStudyType(researchStudy.getCode()))
                .studyName(researchStudy.getTitle())
                .build();
    }

    public static PatientComponentModel getPatientFromE2BR3(final E2BR3 obj) {
        E2BR3.PrimaryRole primaryRole = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent().getComponents().get(0).getAdverseEventAssessment().getSubject1().getPrimaryRole();
        String comment=null;
        if(primaryRole.getSubjectOf2s().stream().filter(el -> el.getOrganizer() != null).findFirst().get().getOrganizer().getComponents().size()>1) {
            comment = primaryRole.getSubjectOf2s().stream().filter(el -> el.getOrganizer() != null).findFirst().get().getOrganizer().getComponents().get(1).getObservation().getValue().get(0).getValue();
        }

        E2BR3.Player1 patient = primaryRole.getPlayer1();
        E2BR3.SubjectOf2 weight = primaryRole.getSubjectOf2s().stream().filter(el -> el.getObservation() != null).filter(el -> el.getObservation().getCode().getCode().equals("7")).findFirst().orElse(null);
        E2BR3.SubjectOf2 height = primaryRole.getSubjectOf2s().stream().filter(el -> el.getObservation() != null).filter(el -> el.getObservation().getCode().getCode().equals("17")).findFirst().orElse(null);
        E2BR3.SubjectOf2 lastMenstrualPeriod = primaryRole.getSubjectOf2s().stream().filter(el -> el.getObservation() != null).filter(el -> el.getObservation().getCode().getCode().equals("22")).findFirst().orElse(null);
        E2BR3.SubjectOf2 gestationPeriod = primaryRole.getSubjectOf2s().stream().filter(el -> el.getObservation() != null).filter(el -> el.getObservation().getCode().getCode().equals("16")).findFirst().orElse(null);

        return PatientComponentModel.builder()
                .initials(patient.getName().getValue())
                .dateOfBirth(DateUtil.getFormattedDateFromXML(patient.getBirthTime().getValue()))
                .weight(parseToDouble(weight != null ? weight.getObservation().getValue().get(0).getValue() : null))
                .weightUnit(weight != null ? weight.getObservation().getValue().get(0).getUnit() : null)
                .height(parseToDouble(height != null ? height.getObservation().getValue().get(0).getValue() : null))
                .heightUnit(height != null ? height.getObservation().getValue().get(0).getUnit() : null)
                .gender(getGender(patient.getAdministrativeGenderCode()))
                .lastMenstrualPeriod(DateUtil.getFormattedDateFromXML(lastMenstrualPeriod.getObservation().getValue().get(0).getValue()))
                .patientComment(comment)
                .gestation(gestationPeriod!=null ? (Integer.parseInt(gestationPeriod != null ? gestationPeriod.getObservation().getValue().get(0).getValue() : null)):null)
                .gestationUnit(gestationPeriod != null ? gestationPeriod.getObservation().getValue().get(0).getUnit() : null)
                .build();
    }

    public static ParentComponentModel getParentFromE2BR3(final E2BR3 obj) {
        E2BR3.Role role = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent().getComponents().get(0).getAdverseEventAssessment().getSubject1().getPrimaryRole().getPlayer1().getRole();

        E2BR3.SubjectOf2 lastMenstrualPeriod = role.getSubjectOf2().stream().filter(el -> el.getObservation() != null).filter(el -> el.getObservation().getCode().getCode().equals("22")).findFirst().orElse(null);
        E2BR3.SubjectOf2 weight = role.getSubjectOf2().stream().filter(el -> el.getObservation() != null).filter(el -> el.getObservation().getCode().getCode().equals("7")).findFirst().orElse(null);
        E2BR3.SubjectOf2 height = role.getSubjectOf2().stream().filter(el -> el.getObservation() != null).filter(el -> el.getObservation().getCode().getCode().equals("17")).findFirst().orElse(null);
        E2BR3.SubjectOf2 age = role.getSubjectOf2().stream().filter(el -> el.getObservation() != null).filter(el -> el.getObservation().getCode().getCode().equals("3")).findFirst().orElse(null);

        return ParentComponentModel.builder()
                .initials(role.getAssociatedPerson().getName().getValue())
                .dateOfBirth(DateUtil.getFormattedDateFromXML(role.getAssociatedPerson().getBirthTime().getValue()))
                .age(parseToInt(age != null ? age.getObservation().getValue().get(0).getValue() : null))
                .ageUnit(age != null ? age.getObservation().getValue().get(0).getUnit() : null)
                .weight(parseToDouble(weight != null ? weight.getObservation().getValue().get(0).getValue() : null))
                .weightUnit(weight != null ? weight.getObservation().getValue().get(0).getUnit() : null)
                .height(parseToDouble(height != null ? height.getObservation().getValue().get(0).getValue() : null))
                .heightUnit(height != null ? height.getObservation().getValue().get(0).getUnit() : null)
                .lastMenstrualPeriod(DateUtil.getFormattedDateFromXML(lastMenstrualPeriod.getObservation().getValue().get(0).getValue()))
                .gender(getGender(role.getAssociatedPerson().getAdministrativeGenderCode()))
                .build();
    }

    public static MedicalHistoryComponentModel getPatientMedicalHistoryListFromE2BR3(final E2BR3 obj) {
        E2BR3.PrimaryRole role = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent()
                .getComponents().get(0).getAdverseEventAssessment().getSubject1().getPrimaryRole();
        E2BR3.Observation observation = role.getSubjectOf2s().stream()
                .filter(el -> el.getOrganizer() != null && el.getOrganizer().getCode().getDisplayName()
                        .equals("relevantPatientMedicalHistoryAndConcurrentConditions")).findFirst().get()
                .getOrganizer().getComponents().get(0).getObservation();
        E2BR3.High endDate = observation.getEffectiveTime().getHigh();
        E2BR3.Low startDate = observation.getEffectiveTime().getLow();
        return MedicalHistoryComponentModel.builder()
                .conditionAsReported(EventsAsReported.getEventByCode(observation.getCode().getCode()).getEventValue())
                .startDate(DateUtil.getFormattedDateFromXML(Objects.isNull(startDate) ? null : startDate.getValue()))
                .endDate(DateUtil.getFormattedDateFromXML(Objects.isNull(endDate) ? null : endDate.getValue()))
                .continuing(observation.getInboundRelationship().get(0).getObservation().getValue().get(0).getValue())
                .build();
    }

    public static ProductHistoryComponentModel getPatientProductHistoryListFromE2BR3(final E2BR3 obj) {
        E2BR3.PrimaryRole role = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent()
                .getComponents().get(0).getAdverseEventAssessment().getSubject1().getPrimaryRole();
        E2BR3.SubstanceAdministration substanceAdministration = role.getSubjectOf2s().stream()
                .filter(el -> el.getOrganizer() != null && el.getOrganizer().getCode().getDisplayName().equals("drugHistoryPatient"))
                .findFirst().get().getOrganizer().getComponents().get(0).getSubstanceAdministration();

        E2BR3.High endDate = substanceAdministration.getEffectiveTime().getHigh();
        E2BR3.Low startDate = substanceAdministration.getEffectiveTime().getLow();
        E2BR3.OutboundRelationship2 indication = substanceAdministration.getOutboundRelationships2().stream().filter(getPredicateByCode("19")).findFirst().orElse(null);
        E2BR3.OutboundRelationship2 reaction = substanceAdministration.getOutboundRelationships2().stream().filter(getPredicateByCode("29")).findFirst().orElse(null);

        return ProductHistoryComponentModel.builder()
                .indicationAsReported(EventsAsReported.getEventByCode(Objects.isNull(indication) ? null : indication.getObservation().getValue().get(0).getCode()).getEventValue())
                .reactionAsReported(EventsAsReported.getEventByCode(Objects.isNull(reaction) ? null : reaction.getObservation().getValue().get(0).getCode()).getEventValue())
                .startDate(DateUtil.getFormattedDateFromXML(Objects.isNull(startDate) ? null : startDate.getValue()))
                .endDate(DateUtil.getFormattedDateFromXML(Objects.isNull(endDate) ? null : endDate.getValue()))
                .productNameAsReported(substanceAdministration.getConsumable().getInstanceOfKind().getKindOfProduct().getName())
                .build();
    }

    public static ProductHistoryComponentModel getParentProductHistoryListFromE2BR3(final E2BR3 obj) {
        E2BR3.Role role = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent()
                .getComponents().get(0).getAdverseEventAssessment().getSubject1().getPrimaryRole().getPlayer1().getRole();
        E2BR3.SubstanceAdministration substanceAdministration = role.getSubjectOf2().stream()
                .filter(el -> el.getOrganizer() != null && el.getOrganizer().getCode().getDisplayName().equals("drugHistoryParent"))
                .findFirst().get().getOrganizer().getComponents().get(0).getSubstanceAdministration();

        E2BR3.High endDate = substanceAdministration.getEffectiveTime().getHigh();
        E2BR3.Low startDate = substanceAdministration.getEffectiveTime().getLow();
        E2BR3.OutboundRelationship2 indication = substanceAdministration.getOutboundRelationships2().stream().filter(getPredicateByCode("19")).findFirst().orElse(null);
        E2BR3.OutboundRelationship2 reaction = substanceAdministration.getOutboundRelationships2().stream().filter(getPredicateByCode("29")).findFirst().orElse(null);
        return ProductHistoryComponentModel.builder()
                .indicationAsReported(EventsAsReported.getEventByCode(Objects.isNull(indication) ? null : indication.getObservation().getValue().get(0).getCode()).getEventValue())
                .reactionAsReported(EventsAsReported.getEventByCode(Objects.isNull(reaction) ? null : reaction.getObservation().getValue().get(0).getCode()).getEventValue())
                .startDate(DateUtil.getFormattedDateFromXML(Objects.isNull(startDate) ? null : startDate.getValue()))
                .endDate(DateUtil.getFormattedDateFromXML(Objects.isNull(endDate) ? null : endDate.getValue()))
                .productNameAsReported(substanceAdministration.getConsumable().getInstanceOfKind().getKindOfProduct().getName())
                .build();
    }

    public static MedicalHistoryComponentModel getParentMedicalHistoryFromE2BR3(final E2BR3 obj) {
        E2BR3.Role role = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent().getComponents().get(0).getAdverseEventAssessment().getSubject1().getPrimaryRole().getPlayer1().getRole();
        E2BR3.Observation observation = role.getSubjectOf2().stream().filter(el -> el.getOrganizer() != null && el.getOrganizer().getCode().getDisplayName().equals("relevantParentMedicalHistoryAndConcurrentConditions")).findFirst().get().getOrganizer().getComponents().get(0).getObservation();

        E2BR3.High endDate = observation.getEffectiveTime().getHigh();
        E2BR3.Low startDate = observation.getEffectiveTime().getLow();
        return MedicalHistoryComponentModel.builder()
                .conditionAsReported(EventsAsReported.getEventByCode(observation.getCode().getCode()).getEventValue())
                .startDate(DateUtil.getFormattedDateFromXML(Objects.isNull(startDate) ? null : startDate.getValue()))
                .endDate(DateUtil.getFormattedDateFromXML(Objects.isNull(endDate) ? null : endDate.getValue()))
                .continuing(observation.getInboundRelationship().get(0).getObservation().getValue().get(0).getValue())
                .build();
    }

    public static PatientLabTestComponentModel getLabTestsFromE2BR3(final E2BR3 obj) {
        E2BR3.PrimaryRole role = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent()
                .getComponents().get(0).getAdverseEventAssessment().getSubject1().getPrimaryRole();
        E2BR3.Observation observation = role.getSubjectOf2s().stream()
                .filter(el -> el.getOrganizer() != null && el.getOrganizer().getCode().getCode().equals("3"))
                .findFirst().get().getOrganizer().getComponents().get(0).getObservation();
        E2BR3.Center result = observation.getValue().get(0).getCenter();
        E2BR3.Value normalRange = observation.getReferenceRanges().get(0).getObservationRange().getValue();

        return PatientLabTestComponentModel.builder()
                .labTestAsReported(observation.getCode().getOriginalText())
                .labTestDate(DateUtil.getFormattedDateFromXML(observation.getEffectiveTime().getValue()))
                .normalRangeLow(normalRange.getValue())
                .normalRangeHigh(normalRange.getUnit())
                .result(result.getValue())
                .labTestUnit(result.getUnit())
                .build();
    }

    public static SendersInformationComponentModel getSenderInformationFromE2BR3(final E2BR3 obj) {
        E2BR3.Code code = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent()
                .getSubjectOf1().get(0).getControlActEvent().getAuthor().getAssignedEntity().getCode();

        E2BR3.AssignedEntity assignedEntity= obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent()
                .getSubjectOf1().get(0).getControlActEvent().getAuthor().getAssignedEntity();

        E2BR3.Address addr = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent()
                .getSubjectOf1().get(0).getControlActEvent().getAuthor().getAssignedEntity().getAddr();

        E2BR3.Name name = assignedEntity.getAssignedPerson().getName();

        return SendersInformationComponentModel.builder()
                .senderType(code.code)
                .senderStreetAddress(addr.streetAddressLine.getText())
                .senderCity(addr.city.getText())
                .senderState(addr.state.getText())
                .senderPostCode(addr.postalCode.getText())
                .senderTelephone(assignedEntity.getTelecoms().get(0).value)
                .senderFax(assignedEntity.getTelecoms().get(1).value)
                .senderEmailAddress(assignedEntity.getTelecoms().get(2).value)
                .senderTitle(name.prefix.getText())
                .senderGivenName(name.getGiven().get(0).getText())
                .senderMiddleName(name.getGiven().get(1).getText())
                .senderFamilyName(name.getFamily().getText())
                .build();
    }

    public static List<ProductComponentModel> getProductsListFromE2BR3(final E2BR3 obj) {

        E2BR3.PrimaryRole role = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent()
                .getComponents().get(0).getAdverseEventAssessment().getSubject1().getPrimaryRole();
        List<E2BR3.SubstanceAdministration> substanceAdministrations = role.getSubjectOf2s().stream()
                .filter(el -> el.getOrganizer() != null && el.getOrganizer().getCode().getCode().equals("4"))
                .findFirst().get().getOrganizer().getComponents().stream().map(E2BR3.Component::getSubstanceAdministration).collect(Collectors.toList());

        List<ProductComponentModel> productComponentModels = new ArrayList<>();
        substanceAdministrations.forEach(item -> {
            E2BR3.InstanceOfKind instanceOfKind = item.getConsumable().getInstanceOfKind();
            E2BR3.KindOfProduct kindOfProduct = instanceOfKind.getKindOfProduct();
            E2BR3.SubjectOf subjectOf = instanceOfKind.getSubjectOf();
            E2BR3.Approval approval = kindOfProduct.getAsManufacturedProduct().getSubjectOf().get(0).getApproval();
            List<E2BR3.OutboundRelationship2> outboundRelationships2 = item.getOutboundRelationships2();
            List<E2BR3.InboundRelationship> inboundRelationships = item.getInboundRelationships();
            E2BR3.OutboundRelationship2 gestationPeriod = outboundRelationships2.stream().filter(getPredicateByCode("16")).findFirst().orElse(null);
            E2BR3.OutboundRelationship2 cumulativeDose = outboundRelationships2.stream().filter(getPredicateByCode("14")).findFirst().orElse(null);
            E2BR3.SubstanceAdministration duration = outboundRelationships2.stream().filter(el -> el.getSubstanceAdministration() != null).findFirst().get().getSubstanceAdministration();
            DosageComponentModel dosageModel = null;
            E2BR3.EffectiveTime effectiveTime = duration.getEffectiveTime();
            if (Objects.nonNull(duration.getText())) {
                dosageModel = DosageComponentModel.builder()
                        .dosageText(duration.getText())
                        .dose(duration.getDoseQuantity().getValue())
                        .doseUnit(duration.getDoseQuantity().getUnit())
                        .frequency(convertFrequencyField(effectiveTime))
                        .routeOfAdministration(getRoute(duration.getRouteCode().getCode()))
                        .parentRouteOfAdministration(duration.getInboundRelationships().get(0).getObservation().getValue().get(0).getOriginalText().getNullFlavor())
                        .durationOfAdministration(effectiveTime.getComp().get(2).getWidth().getValue())
                        .durationOfAdministrationUnit(getUnit(effectiveTime.getComp().get(2).getWidth().getUnit()))
                        .batchNumber(duration.getConsumable().getInstanceOfKind().getProductInstanceInstance().getLotNumberText())
                        .startDate(DateUtil.getFormattedDateFromXML(effectiveTime.getComp().get(1).getLow().getValue()))
                        .endDate(DateUtil.getFormattedDateFromXML(effectiveTime.getComp().get(1).getHigh().getValue()))
                        .build();
            }

            String drugIndicator = Objects.isNull(inboundRelationships) ? null : inboundRelationships.get(0).getObservation().getValue().get(0).getCode();
            String displayName = Objects.isNull(inboundRelationships) ? null : inboundRelationships.get(1).getAct().getCode().getDisplayName();
            final ProductComponentModel product = ProductComponentModel.builder()
                    .drugIndicator(getIndication(drugIndicator))
                    .productNameAsReported(kindOfProduct.getName())
                    .country(Objects.isNull(approval.getAuthor()) ? null : CountrySnowflake.valueOf(approval.getAuthor().getTerritorialAuthority().getTerritory().getCode().getDisplayName().toUpperCase().replaceAll(" ", "_")))
                    .actionTaken(displayName)
                    .marketAuthorizationHolder(approval.getHolder().getRole().getPlayingOrganization().getName())
                    .countryWhereDrugWasObtained(Objects.isNull(subjectOf) ? null : subjectOf.getProductEvent().getPerformer().getAssignedEntity().getRepresentedOrganization().getAddr().getCountry())
                    .licenseNumber(approval.getId().getExtension())
                    .firstDose(DateUtil.getFormattedDateFromXML(Objects.isNull(effectiveTime) ? null : effectiveTime.getComp().get(1).getLow().getValue()))
                    .lastDose(DateUtil.getFormattedDateFromXML(Objects.isNull(effectiveTime) ? null : effectiveTime.getComp().get(1).getHigh().getValue()))
                    .cumulativeDose(Objects.isNull(cumulativeDose) ? null : cumulativeDose.getObservation().getValue().get(0).getValue())
                    .cumulativeDoseUnit(Objects.isNull(cumulativeDose) ? null : cumulativeDose.getObservation().getValue().get(0).getUnit())
                    .gestationPeriod(Objects.isNull(gestationPeriod) ? null : gestationPeriod.getObservation().getValue().get(0).getValue())
                    .gestationPeriodUnit(getUnit(Objects.isNull(gestationPeriod) ? null : gestationPeriod.getObservation().getValue().get(0).getUnit()))
                    .dosageModel(dosageModel)
                    .substances(Objects.isNull(kindOfProduct.getIngredient()) ? null : Collections.singletonList(kindOfProduct.getIngredient().get(0).getIngredientSubstance().getName()))
                    .build();
            productComponentModels.add(product);
        });
        return productComponentModels;
    }

    public static EventComponentModel getEventsFromE2BR3(final E2BR3 obj) {
        E2BR3.PrimaryRole role = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent()
                .getComponents().get(0).getAdverseEventAssessment().getSubject1().getPrimaryRole();
        E2BR3.Observation observation = role.getSubjectOf2s().stream()
                .filter(getPredicateByCodeFromSubjectOf2("29"))
                .findFirst().get().getObservation();
        E2BR3.High endDate = observation.getEffectiveTime().getComp().get(0).getHigh();
        E2BR3.Low startDate = observation.getEffectiveTime().getComp().get(0).getLow();
        E2BR3.Width duration = observation.getEffectiveTime().getComp().get(1).getWidth();

        List<E2BR3.OutboundRelationship2> outboundRelationships = observation.getOutboundRelationship();
        E2BR3.OutboundRelationship2 outcome = outboundRelationships.stream().filter(getPredicateByCode("27")).findFirst().orElse(null);
        E2BR3.OutboundRelationship2 highlightedTerm = outboundRelationships.stream().filter(getPredicateByCode("37")).findFirst().orElse(null);
        E2BR3.OutboundRelationship2 resultsInDeath = outboundRelationships.stream().filter(getPredicateByCode("34")).findFirst().orElse(null);
        E2BR3.OutboundRelationship2 medicallySignificant = outboundRelationships.stream().filter(getPredicateByCode("26")).findFirst().orElse(null);
        E2BR3.OutboundRelationship2 lifeThreatening = outboundRelationships.stream().filter(getPredicateByCode("21")).findFirst().orElse(null);
        E2BR3.OutboundRelationship2 disablingIncapacitating = outboundRelationships.stream().filter(getPredicateByCode("35")).findFirst().orElse(null);
        E2BR3.OutboundRelationship2 causedProlongedHospitalization = outboundRelationships.stream().filter(getPredicateByCode("33")).findFirst().orElse(null);
        E2BR3.OutboundRelationship2 congenitalAnomalyBirthDefect = outboundRelationships.stream().filter(getPredicateByCode("12")).findFirst().orElse(null);

        return EventComponentModel.builder()
                .eventAsReported(observation.getValue().get(0).getOriginalText().getText())
                .nativeLanguage(observation.getValue().get(0).getOriginalText().getLanguage())
                .startDate(DateUtil.getFormattedDateFromXML(Objects.isNull(startDate) ? null : startDate.getValue()))
                .endDate(DateUtil.getFormattedDateFromXML(Objects.isNull(endDate) ? null : endDate.getValue()))
//                .outcome(OutcomePatient.byLabel(Objects.isNull(outcome) ? null : outcome.getObservation().getValue().get(0).getDisplayName()))
                .duration(parseToDouble(Objects.isNull(duration) ? null : duration.getValue()))
                .durationUnit(Objects.isNull(duration) ? null : duration.getValue())
                .isTermHighlighted(getHighlightedTerm(Objects.isNull(highlightedTerm) ? null : highlightedTerm.getObservation().getValue().get(0).getCode()))
                .resultsInDeath(Objects.isNull(resultsInDeath) ? null : Boolean.valueOf(resultsInDeath.getObservation().getValue().get(0).getValue()))
                .medicallySignificantBoolean(Objects.isNull(medicallySignificant) ? null : Boolean.valueOf(medicallySignificant.getObservation().getValue().get(0).getValue()))
                .lifeThreatening(Objects.isNull(lifeThreatening) ? null : Boolean.valueOf(lifeThreatening.getObservation().getValue().get(0).getValue()))
                .disablingIncapacitating(Objects.isNull(disablingIncapacitating) ? null : Boolean.valueOf(disablingIncapacitating.getObservation().getValue().get(0).getValue()))
                .causedProlongedHospitalizationBoolean(Objects.isNull(causedProlongedHospitalization) ? null : Boolean.valueOf(causedProlongedHospitalization.getObservation().getValue().get(0).getValue()))
                .congenitalAnomalyBirthDefect(Objects.isNull(congenitalAnomalyBirthDefect) ? null : Boolean.valueOf(congenitalAnomalyBirthDefect.getObservation().getValue().get(0).getValue()))
                .build();
    }

    public static EventComponentModel getEventSection_E_i_FromE2BR3(final E2BR3 obj) {
        E2BR3.PrimaryRole role = obj.getPorrIn049016UV().get(0).getControlActProcess().getSubject().getInvestigationEvent()
                .getComponents().get(0).getAdverseEventAssessment().getSubject1().getPrimaryRole();

        E2BR3.Observation observation = role.getSubjectOf2s().stream()
                .filter(getPredicateByCodeFromSubjectOf2("29"))
                .findFirst().get().getObservation();

        List<E2BR3.OutboundRelationship2> outboundRelationships = observation.getOutboundRelationship();
        E2BR3.OutboundRelationship2 eventAsReportedForTranslation = outboundRelationships.stream().filter(getPredicateByCode("30")).findFirst().orElse(null);

        return EventComponentModel.builder()
                .eventAsReported(observation.getValue().get(0).getOriginalText().getText())
                .eventAsReportedJa(observation.getValue().get(0).getOriginalText().getText())
                .eventAsReportedInNativeLanguage(observation.getValue().get(0).getOriginalText().getText())
                .nativeLanguage(observation.getValue().get(0).getOriginalText().getLanguage())
                .meddraCodeValue(getMeddraTerm(observation.getValue().get(0).getCode()))
                .build();
    }

    private static Double parseToDouble(String item) {
        return item != null ? Double.valueOf(item) : null;
    }

    private static Integer parseToInt(String item) {
        return item != null ? Integer.valueOf(item) : null;
    }

    private static String convertFrequencyField(final E2BR3.EffectiveTime obj) {
        if (obj == null) {
            return null;
        }
        String period = obj.getComp().get(0).getPeriod().getValue();
        String width = obj.getComp().get(2).getWidth().getValue();
        String unit = obj.getComp().get(0).getPeriod().getUnit();
        if (period.equals("12") && width.equals("1") && unit.equalsIgnoreCase("h"))
            return "BID";
        else throw new NotImplementedException("Matching frequency not found");
    }

    private static Predicate<E2BR3.OutboundRelationship2> getPredicateByCode(String code) {
        return el -> el.getObservation() != null && el.getObservation().getCode().getCode().equals(code);
    }

    private static Predicate<E2BR3.SubjectOf2> getPredicateByCodeFromSubjectOf2(String code) {
        return el -> el.getObservation() != null && el.getObservation().getCode().getCode().equals(code);
    }

    private static String getGender(E2BR3.AdministrativeGenderCode gender) {
        String code = gender.getCode();
        if (Objects.nonNull(code)) {
            switch (code) {
                case "1":
                    return "Male";
                case "2":
                    return "Female";
            }
        }
        return null;
    }

    private static String getPrimaryReporter(E2BR3.PriorityNumber priorityNumber) {
        String value = priorityNumber.getValue();
        if (Objects.nonNull(value)) {
            switch (value) {
                case "1":
                    return LocalizationUtils.translate("True");
                default:
                    return LocalizationUtils.translate("false");
            }
        }
        return null;
    }

    private static String getStudyType(E2BR3.Code code) {
        String codeValue = code.getCode();
        if (Objects.nonNull(codeValue)) {
            switch (codeValue) {
                case "1":
                    return LocalizationUtils.translate("Company Sponsored Interventional Study");
                case "2":
                    return LocalizationUtils.translate("Market Research Program");
            }
        }
        return null;
    }

    private static String getHighlightedTerm(String value) {
        if (Objects.nonNull(value)) {
            switch (value) {
                case "2":
                    return "Yes";
                case "4":
                    return "No";
            }
        }
        return null;
    }

    private static String getIndication(String value) {
        if (Objects.nonNull(value)) {
            switch (value) {
                case "10019211":
                    return "Headache";
            }
        }
        return null;
    }

    private static String getMeddraTerm(String code) {
        if (Objects.nonNull(code)) {
            switch (code) {
                case "10022116":
                    return "Injury";
            }
        }
        return null;
    }

    private static String getRoute(String value) {
        if (Objects.nonNull(value)) {
            switch (value) {
                case "ROA-20002500":
                    return "Buccal";
            }
        }
        return null;
    }

    private static String getUnit(String unit) {
        if (Objects.nonNull(unit)) {
            switch (unit) {
                case "d":
                    return "Days";
                case "wk":
                    return "Weeks";
                case "h":
                    return "Hour";
            }
        }
        return null;
    }
}
