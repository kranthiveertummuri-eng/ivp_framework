package repository.e2b;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.simpleframework.xml.*;

import java.util.List;

@Setter
@Getter
@Root(name = "MCCI_IN200101UV01", strict = false)
public class E2BR3 implements Extractable{

    @Element(name = "id", required = false)
    Id id;

    @Element(name = "creationTime", required = false)
    CreationTime creationTime;

    @Element(name = "responseModeCode", required = false)
    ResponseModeCode responseModeCode;

    @Element(name = "interactionId", required = false)
    InteractionId interactionId;

    @Element(name = "name", required = false)
    Name name;

    @ElementList(entry = "PORR_IN049016UV", required = false, inline = true, type = PORR_IN049016UV.class)
    List<PORR_IN049016UV> porrIn049016UV;

    @Element(name = "receiver", required = false)
    Receiver receiver;

    @Element(name = "sender", required = false)
    Sender sender;

    @Attribute(name = "ITSVersion", required = false)
    String iTSVersion;

    @Attribute(name = "schemaLocation", required = false)
    String schemaLocation;

    @ElementList(required = false, entry = "attentionLine", inline = true, type = AttentionLine.class)
    List<AttentionLine> attentionLine;

    @Setter
    @Getter
    public static class InteractionId {
        @Attribute(name = "extension", required = false)
        String extension;

        @Attribute(name = "root", required = false)
        String root;
    }

    @Setter
    @Getter
    @ToString
    public static class Name {

        @Attribute(name = "code", required = false)
        String code;

        @Attribute(name = "codeSystem", required = false)
        String codeSystem;

        @Attribute(name = "codeSystemVersion", required = false)
        String codeSystemVersion;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        @Attribute(name = "value", required = false)
        String value;

        @Element(name = "prefix", required = false)
        Prefix prefix;

        @Element(name = "family", required = false)
        Family family;

        @ElementList(required = false, inline = true, entry = "given", type = Given.class)
        private List<Given> given;

        @ElementList(required = false, inline = true, entry = "delimiter", type = Delimiter.class)
        private List<Delimiter> delimiters;

        @Attribute(name = "displayName", required = false)
        private String displayName;

        public String getValue() {
            return value != null ? value : nullFlavor;
        }
    }

    @Setter
    @Getter
    public static class Delimiter {
        @Attribute(name = "qualifier", required = false)
        String qualifier;

        @Text(required = false)
        private String text;
    }

    @Setter
    @Getter
    public static class ProcessingModeCode {
        @Attribute(name = "code", required = false)
        String code;
    }

    @Setter
    @Getter
    public static class KeyWordText {

        @Attribute(name = "code", required = false)
        String code;

        @Attribute(name = "codeSystem", required = false)
        String codeSystem;

        @Attribute(name = "codeSystemVersion", required = false)
        String codeSystemVersion;

        @Attribute(name = "displayName", required = false)
        String displayName;

    }

    @Setter
    @Getter
    public static class CreationTime {

        @Attribute(name = "value", required = false)
        String value;
    }

    @Setter
    @Getter
    public static class Receiver {

        @Element(name = "device", required = false)
        Device device;

        @Attribute(name = "typeCode", required = false)
        String typeCode;

    }

    @Setter
    @Getter
    public static class ProcessingCode {

        @Attribute(name = "code", required = false)
        String code;

    }

    @Setter
    @Getter
    public static class TargetMessage {

        @Element(name = "id", required = false)
        Id id;

    }

    @Setter
    @Getter
    public static class AcknowledgementDetail {

        @Element(name = "text", required = false)
        String text;

    }

    @Setter
    @Getter
    public static class AcceptAckCode {

        @Attribute(name = "code", required = false)
        String code;

    }

    @Setter
    @Getter
    public static class AttentionLine {

        @Element(name = "keyWordText", required = false)
        KeyWordText keyWordText;

        @Element(name = "value", required = false)
        Value value;

    }

    @Setter
    @Getter
    public static class ResponseModeCode {

        @Attribute(name = "code", required = false)
        String code;

    }

    @Setter
    @Getter
    public static class Sender {

        @Element(name = "device", required = false)
        Device device;

        @Attribute(name = "typeCode", required = false)
        String typeCode;
    }

    @Setter
    @Getter
    public static class Id {

        @Attribute(name = "extension", required = false)
        String extension;

        @Attribute(name = "assigningAuthorityName", required = false)
        String assigningAuthorityName;

        @Attribute(name = "root", required = false)
        String root;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

    }

    @Setter
    @Getter
    public static class Device {

        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "id", required = false)
        Id id;

    }

    @Setter
    @Getter
    public static class Value {

        @Attribute(name = "displayName", required = false)
        String displayName;

        @Attribute(name = "extension", required = false)
        String extension;

        @Attribute(name = "root", required = false)
        String root;

        @Attribute(name = "type", required = false)
        String type;

        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "language", required = false)
        String language;

        @Element(name = "originalText", required = false)
        OriginalText originalText;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        @Attribute(name = "codeSystem", required = false)
        String codeSystem;

        @Attribute(name = "mediaType", required = false)
        String mediaType;

        @Attribute(name = "code", required = false)
        String code;

        @Attribute(name = "codeSystemVersion", required = false)
        String codeSystemVersion;

        @Element(name = "center", required = false)
        Center center;

        @Attribute(name = "unit", required = false)
        String unit;
    }

    @Setter
    @Getter
    public static class PORR_IN049016UV {

        @Element(name = "id", required = false)
        Id id;

        @Element(name = "creationTime", required = false)
        CreationTime creationTime;

        @Element(name = "interactionId", required = false)
        InteractionId interactionId;

        @Element(name = "processingCode", required = false)
        ProcessingCode processingCode;

        @Element(name = "processingModeCode", required = false)
        ProcessingModeCode processingModeCode;

        @Element(name = "acceptAckCode", required = false)
        AcceptAckCode acceptAckCode;

        @Element(name = "receiver", required = false)
        Receiver receiver;

        @Element(name = "sender", required = false)
        Sender sender;

        @Element(name = "controlActProcess", required = false)
        ControlActProcess controlActProcess;
    }

    @Setter
    @Getter
    @ToString
    public static class ControlActProcess {

        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "effectiveTime", required = false)
        EffectiveTime effectiveTime;

        @Element(name = "subject", required = false)
        Subject subject;
    }

    @Getter
    @Setter
    @ToString
    public static class Code {

        @Attribute(name = "code", required = false)
        String code;

        @Attribute(name = "codeSystem", required = false)
        String codeSystem;

        @Attribute(name = "codeSystemVersion", required = false)
        String codeSystemVersion;

        @Attribute(name = "displayName", required = false)
        String displayName;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        @Element(name = "originalText", required = false)
        String originalText;

        @Attribute(name = "type", required = false)
        String type;
    }

    @Getter
    @Setter
    @ToString
    public static class EffectiveTime {
        @Attribute(name = "value", required = false)
        String value;

        @Element(name = "low", required = false)
        Low low;

        @Element(name = "high", required = false)
        High high;

        @Attribute(name = "type", required = false)
        String type;

        @ElementList(entry = "comp", required = false, inline = true, type = Comp.class)
        List<Comp> comp;
    }

    @Getter
    @Setter
    @ToString
    public static class Comp {
        @Attribute(name = "type", required = false)
        String type;

        @Element(name = "low", required = false)
        Low low;

        @Element(name = "high", required = false)
        High high;

        @Attribute(name = "operator", required = false)
        String operator;

        @Element(name = "width", required = false)
        Width width;

        @Element(name = "period", required = false)
        Period period;
    }

    @Getter
    @Setter
    @ToString
    public static class Period {

        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "unit", required = false)
        String unit;
    }

    @Getter
    @Setter
    @ToString
    public static class Width {
        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "unit", required = false)
        String unit;
    }


    @Getter
    @Setter
    @ToString
    public static class Subject {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "investigationEvent", required = false)
        InvestigationEvent investigationEvent;

        @Element(name = "primaryRole", required = false)
        PrimaryRole primaryRole;
    }

    @Getter
    @Setter
    @ToString
    public static class InvestigationEvent {

        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @ElementList(entry = "id", type = Id.class, inline = true)
        List<Id> ids;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "text", required = false)
        String text;

        @Element(name = "statusCode", required = false)
        StatusCode statusCode;

        @Element(name = "effectiveTime", required = false)
        EffectiveTime effectiveTime;

        @Element(name = "availabilityTime", required = false)
        AvailabilityTime availabilityTime;

        @ElementList(entry = "component", required = false, type = Component.class, inline = true)
        List<Component> components;

        @ElementList(entry = "outboundRelationship", required = false, type = OutboundRelationship.class, inline = true)
        List<OutboundRelationship> outboundRelationships;

        @ElementList(entry = "reference", required = false, type = Reference.class, inline = true)
        List<Reference> reference;

        @ElementList(entry = "subjectOf1", required = false, inline = true, type = SubjectOf1.class)
        List<SubjectOf1> subjectOf1;

        @ElementList(entry = "subjectOf2", required = false, inline = true, type = SubjectOf2.class)
        List<SubjectOf2> subjectOf2s;
    }

    @Getter
    @Setter
    @ToString
    public static class StatusCode {
        @Attribute(name = "code", required = false)
        String code;
    }

    @Getter
    @Setter
    @ToString
    public static class Low {
        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        public String getValue() {
            return value != null ? value : nullFlavor;
        }
    }

    @Getter
    @Setter
    @ToString
    public static class High {
        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        public String getValue() {
            return value != null ? value : nullFlavor;
        }
    }

    @Getter
    @Setter
    @ToString
    public static class AvailabilityTime {
        @Attribute(name = "value", required = false)
        String value;
    }

    @Getter
    @Setter
    @ToString
    public static class Component {

        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "adverseEventAssessment", required = false)
        AdverseEventAssessment adverseEventAssessment;

        @Element(name = "observationEvent", required = false)
        ObservationEvent observationEvent;

        @Element(name = "observation", required = false)
        Observation observation;

        @Element(name = "substanceAdministration", required = false)
        SubstanceAdministration substanceAdministration;

        @Element(name = "causalityAssessment", required = false)
        CausalityAssessment causalityAssessment;
    }

    @Getter
    @Setter
    @ToString
    public static class Component1 {

        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "observationEvent", required = false)
        ObservationEvent observationEvent;
    }

    @Getter
    @Setter
    @ToString
    public static class AdverseEventAssessment {

        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "subject1", required = false)
        Subject1 subject1;

        @ElementList(entry = "component", required = false, type = Component.class, inline = true)
        List<Component> components;

        @ElementList(entry = "component1", required = false, type = Component1.class, inline = true)
        List<Component1> component1s;
    }

    @Setter
    @Getter
    @ToString
    public static class PrimaryRole {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Element(name = "player1", required = false)
        Player1 player1;

        @Element(name = "subjectOf1", required = false)
        SubjectOf1 subjectOf1;

        @ElementList(entry = "subjectOf2", required = false, type = SubjectOf2.class, inline = true)
        List<SubjectOf2> subjectOf2s;
    }

    @Setter
    @Getter
    @ToString
    public static class ObservationEvent {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "value", required = false)
        Value value;

        @Element(name = "author", required = false)
        Author author;
    }

    @Getter
    @Setter
    @ToString
    public static class OutboundRelationship {

        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "relatedInvestigation", required = false)
        RelatedInvestigation relatedInvestigation;

        @Element(name = "priorityNumber", required = false)
        PriorityNumber priorityNumber;

    }

    @Getter
    @Setter
    @ToString
    public static class Reference {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "document", required = false)
        Document document;
    }

    @Getter
    @Setter
    @ToString
    public static class Document {

        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "bibliographicDesignationText", required = false)
        String bibliographicDesignationText;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "title", required = false)
        String title;

        @Element(name = "text", required = false)
        String text;
    }

    @Getter
    @Setter
    @ToString
    public static class RelatedInvestigation {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "subjectOf2", required = false)
        SubjectOf2 subjectOf2;
    }

    @Getter
    @Setter
    @ToString
    public static class SubjectOf1 {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "researchStudy", required = false)
        ResearchStudy researchStudy;

        @Element(name = "controlActEvent", required = false)
        ControlActEvent controlActEvent;
    }

    @Getter
    @Setter
    @ToString
    public static class SubjectOf2 {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "controlActEvent", required = false)
        ControlActEvent controlActEvent;

        @Element(name = "organizer", required = false)
        Organizer organizer;

        @Element(name = "observation", required = false)
        Observation observation;

        @Element(name = "investigationCharacteristic", required = false)
        InvestigationCharacteristic investigationCharacteristic;
    }

    @Getter
    @Setter
    @ToString
    public static class ControlActEvent {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "author", required = false)
        Author author;

        @Element(name = "primaryInformationRecipient", required = false)
        PrimaryInformationRecipient primaryInformationRecipient;

        @Element(name = "id", required = false)
        Id id;
    }

    @Getter
    @Setter
    @ToString
    public static class Author {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "assignedEntity", required = false)
        AssignedEntity assignedEntity;

        @Element(name = "territorialAuthority", required = false)
        TerritorialAuthority territorialAuthority;
    }

    @Getter
    @Setter
    @ToString
    public static class AssignedEntity {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "assignedPerson", required = false)
        AssignedPerson assignedPerson;

        @Element(name = "representedOrganization", required = false)
        RepresentedOrganization representedOrganization;

        @Element(name = "addr", required = false)
        Address addr;

        @ElementList(entry = "telecom", required = false, type = Telecom.class, inline = true)
        List<Telecom> telecoms;
    }

    @Getter
    @Setter
    @ToString
    public static class AssignedPerson {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "asQualifiedEntity", required = false)
        AsQualificationEntity asQualificationEntity;

        @Element(name = "asLocatedEntity", required = false)
        AsLocatedEntity asLocatedEntity;

        @Element(name = "name", required = false)
        Name name;
    }

    @Getter
    @Setter
    @ToString
    public static class PriorityNumber {
        @Attribute(name = "value", required = false)
        String value;
    }

    @Getter
    @Setter
    @ToString
    public static class AsQualificationEntity {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Element(name = "code", required = false)
        Code code;
    }

    @Getter
    @Setter
    @ToString
    public static class AsLocatedEntity {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Element(name = "location", required = false)
        Location location;
    }

    @Getter
    @Setter
    @ToString
    public static class Location {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "locatedEntity", required = false)
        LocatedEntity locatedEntity;
    }

    @Setter
    @Getter
    @ToString
    public static class LocatedEntity {

        @Attribute(name = "classCode", required = false)
        String classCode;

        @Element(name = "locatedPlace", required = false)
        LocatedPlace locatedPlace;
    }

    @Setter
    @Getter
    @ToString
    public static class LocatedPlace {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "code", required = false)
        Code code;
    }

    @Setter
    @Getter
    @ToString
    public static class Subject1 {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "primaryRole", required = false)
        PrimaryRole primaryRole;

        @Element(name = "adverseEffectReference", required = false)
        AdverseEventReference adverseEffectReference;
    }

    @Setter
    @Getter
    @ToString
    public static class Player1 {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "name", required = false)
        Name name;

        @Element(name = "administrativeGenderCode", required = false)
        AdministrativeGenderCode administrativeGenderCode;

        @Element(name = "birthTime", required = false)
        BirthTime birthTime;

        @Element(name = "deceasedTime", required = false)
        DeceasedTime deceasedTime;

        @ElementList(entry = "asIdentifiedEntity", type = AsIdentifiedEntity.class, required = false, inline = true)
        List<AsIdentifiedEntity> asIdentifiedEntity;

        @Element(name = "role", required = false)
        Role role;

    }

    @Setter
    @Getter
    @ToString
    public static class AsIdentifiedEntity {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "id", required = false)
        Id id;
    }

    @Setter
    @Getter
    @ToString
    public static class AssociatedPerson {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "administrativeGenderCode", required = false)
        AdministrativeGenderCode administrativeGenderCode;

        @Element(name = "name", required = false)
        Name name;

        @Element(name = "birthTime", required = false)
        BirthTime birthTime;
    }

    @Setter
    @Getter
    @ToString
    public static class DeceasedTime {
        @Attribute(name = "value", required = false)
        String value;
    }

    @Setter
    @Getter
    @ToString
    public static class AdministrativeGenderCode {
        @Attribute(name = "code", required = false)
        String code;

        @Attribute(name = "codeSystem", required = false)
        String codeSystem;
    }

    @Getter
    @Setter
    @ToString
    public static class ResearchStudy {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "id", required = false)
        Id id;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "title", required = false)
        String title;

        @Element(name = "authorization", required = false)
        Authorization authorization;
    }

    @Getter
    @Setter
    @ToString
    public static class Authorization {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "studyRegistration", required = false)
        StudyRegistration studyRegistration;
    }

    @Getter
    @Setter
    @ToString
    public static class StudyRegistration {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "id", required = false)
        Id id;

        @Element(name = "author", required = false)
        Author author;
    }

    @Getter
    @Setter
    @ToString
    public static class Organizer {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "code", required = false)
        Code code;

        @ElementList(entry = "component", required = false, type = Component.class, inline = true)
        List<Component> components;
    }

    @Setter
    @Getter
    @ToString
    public static class Observation {
        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Attribute(name = "classCode", required = false)
        String classCode;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "id", required = false)
        Id id;

        @ElementList(entry = "value", required = false, type = Value.class, inline = true)
        List<Value> value;

        @ElementList(entry = "outboundRelationship2", required = false, type = OutboundRelationship2.class, inline = true)
        List<OutboundRelationship2> outboundRelationship;

        @ElementList(entry = "inboundRelationship", required = false, type = InboundRelationship.class, inline = true)
        List<InboundRelationship> inboundRelationship;

        @Element(name = "effectiveTime", required = false)
        EffectiveTime effectiveTime;

        @ElementList(entry = "referenceRange", required = false, type = ReferenceRange.class, inline = true)
        List<ReferenceRange> referenceRanges;

        @Element(name = "performer", required = false)
        Performer performer;

        @ElementList(entry = "outboundRelationship1", required = false, type = OutboundRelationship1.class, inline = true)
        List<OutboundRelationship1> outboundRelationships1;

        @Element(name = "location", required = false)
        Location location;
    }

    @Getter
    @Setter
    @ToString
    public static class OutboundRelationship2 {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "observation", required = false)
        Observation observation;

        @Element(name = "substanceAdministration", required = false)
        SubstanceAdministration substanceAdministration;
    }

    @Getter
    @Setter
    @ToString
    public static class OutboundRelationship1 {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "pauseQuantity", required = false)
        PauseQuantity pauseQuantity;

        @Element(name = "actReference", required = false)
        ActReference actReference;
    }

    @Getter
    @Setter
    @ToString
    public static class PauseQuantity {
        @Attribute(name = "unit", required = false)
        String unit;

        @Attribute(name = "value", required = false)
        String value;
    }

    @Getter
    @Setter
    @ToString
    public static class ActReference {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "id", required = false)
        Id id;
    }

    @Getter
    @Setter
    @ToString
    public static class Center {

        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "unit", required = false)
        String unit;
    }

    @Setter
    @Getter
    @ToString
    public static class ReferenceRange {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "observationRange", required = false)
        ObservationRange observationRange;
    }

    @Setter
    @Getter
    @ToString
    public static class ObservationRange {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "value", required = false)
        Value value;

        @Element(name = "interpretationCode", required = false)
        InterpretationCode interpretationCode;
    }

    @Setter
    @Getter
    @ToString
    public static class InterpretationCode {
        @Attribute(name = "code", required = false)
        String code;

        @Attribute(name = "codeSystem", required = false)
        String codeSystem;
    }

    @Setter
    @Getter
    @ToString
    public static class SubstanceAdministration {
        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Attribute(name = "classCode", required = false)
        String classCode;

        @Element(name = "id", required = false)
        Id id;

        @Element(name = "consumable", required = false)
        Consumable consumable;

        @ElementList(entry = "outboundRelationship1", required = false, type = OutboundRelationship1.class, inline = true)
        List<OutboundRelationship1> outboundRelationships1;

        @ElementList(entry = "outboundRelationship2", required = false, type = OutboundRelationship2.class, inline = true)
        List<OutboundRelationship2> outboundRelationships2;

        @Element(name = "effectiveTime", required = false)
        EffectiveTime effectiveTime;

        @Element(name = "routeCode", required = false)
        RouteCode routeCode;

        @ElementList(entry = "inboundRelationship", required = false, type = InboundRelationship.class, inline = true)
        List<InboundRelationship> inboundRelationships;

        @Element(name = "doseQuantity", required = false)
        DoseQuantity doseQuantity;

        @Element(name = "text", required = false)
        String text;
    }

    @Getter
    @Setter
    @ToString
    public static class DoseQuantity {
        @Attribute(name = "unit", required = false)
        String unit;

        @Attribute(name = "value", required = false)
        String value;
    }

    @Getter
    @Setter
    @ToString
    public static class InboundRelationship {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "act", required = false)
        Act act;

        @Element(name = "observation", required = false)
        Observation observation;
    }

    @Getter
    @Setter
    @ToString
    public static class Act {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "code", required = false)
        Code code;
    }


    @Getter
    @Setter
    @ToString
    public static class RouteCode {
        @Attribute(name = "code", required = false)
        String code;

        @Attribute(name = "codeSystem", required = false)
        String codeSystem;

        @Attribute(name = "displayName", required = false)
        String displayName;

        @Attribute(name = "codeSystemVersion", required = false)
        String codeSystemVersion;
    }

    @Getter
    @Setter
    @ToString
    public static class Consumable {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "instanceOfKind", required = false)
        InstanceOfKind instanceOfKind;
    }

    @Getter
    @Setter
    @ToString
    public static class InstanceOfKind {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Element(name = "kindOfProduct", required = false)
        KindOfProduct kindOfProduct;

        @Element(name = "subjectOf", required = false)
        SubjectOf subjectOf;

        @Element(name = "productInstanceInstance", required = false)
        ProductInstanceInstance productInstanceInstance;

    }

    @Getter
    @Setter
    @ToString
    public static class KindOfProduct {
        @ElementList(required = false, inline = true, entry = "delimiter", type = Delimiter.class)
        private List<Delimiter> delimiters;

        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "name", required = false)
        String name;

        @Element(name = "asManufacturedProduct", required = false)
        AsManufacturedProduct asManufacturedProduct;

        @Element(name = "asSpecializedKind", required = false)
        AsSpecializedKind asSpecializedKind;

        @ElementList(required = false, inline = true,name = "ingredient", type = Ingredient.class)
        List<Ingredient> ingredient;

        @Element(name = "formCode", required = false)
        FormCode formCode;

        @Element(name = "code", required = false)
        String code;
    }

    @Getter
    @Setter
    @ToString
    public static class AsManufacturedProduct {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @ElementList(entry = "subjectOf", required = false, type = SubjectOf.class, inline = true)
        List<SubjectOf> subjectOf;
    }

    @Getter
    @Setter
    @ToString
    public static class SubjectOf {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "approval", required = false)
        Approval approval;

        @Element(name = "characteristic", required = false)
        Characteristic characteristic;

        @Element(name = "productEvent", required = false)
        ProductEvent productEvent;
    }

    @Getter
    @Setter
    @ToString
    public static class Approval {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "id", required = false)
        Id id;

        @Element(name = "holder", required = false)
        Holder holder;

        @Element(name = "author", required = false)
        Author author;
    }

    @Getter
    @Setter
    @ToString
    public static class Holder {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "role", required = false)
        Role role;
    }

    @Getter
    @Setter
    @ToString
    public static class Role {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Element(name = "playingOrganization", required = false)
        PlayingOrganization playingOrganization;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "associatedPerson", required = false)
        AssociatedPerson associatedPerson;

        @ElementList(entry = "subjectOf2", type = SubjectOf2.class, required = false, inline = true)
        List<SubjectOf2> subjectOf2;
    }

    @Getter
    @Setter
    @ToString
    public static class PlayingOrganization {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "name", required = false)
        String name;
    }

    @Getter
    @Setter
    @ToString
    public static class TerritorialAuthority {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Element(name = "territory", required = false)
        Territory territory;

        @Element(name = "governingPlace", required = false)
        GoverningPlace governingPlace;
    }

    @Getter
    @Setter
    @ToString
    public static class GoverningPlace {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "code", required = false)
        Code code;
    }

    @Getter
    @Setter
    @ToString
    public static class Territory {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "code", required = false)
        Code code;
    }

    @Getter
    @Setter
    @ToString
    public static class Characteristic {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "value", required = false)
        Value value;
    }

    @Getter
    @Setter
    @ToString
    public static class AsSpecializedKind {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "generalizedMaterialKind", required = false)
        GeneralizedMaterialKind generalizedMaterialKind;
    }

    @Getter
    @Setter
    @ToString
    public static class GeneralizedMaterialKind {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "code", required = false)
        Code code;
    }

    @Getter
    @Setter
    @ToString
    public static class Ingredient {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Element(name = "quantity", required = false)
        Quantity code;

        @Element(name = "ingredientSubstance", required = false)
        IngredientSubstance ingredientSubstance;
    }

    @Getter
    @Setter
    @ToString
    public static class Quantity {
        @Element(name = "numerator", required = false)
        Numerator numerator;

        @Element(name = "denominator", required = false)
        Denominator denominator;
    }

    @Getter
    @Setter
    @ToString
    public static class Numerator {
        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "unit", required = false)
        String unit;
    }

    @Getter
    @Setter
    @ToString
    public static class Denominator {
        @Attribute(name = "value", required = false)
        String value;
    }

    @Getter
    @Setter
    @ToString
    public static class IngredientSubstance {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "name", required = false)
        String name;

        @Element(name = "code", required = false)
        Code code;
    }

    @Getter
    @Setter
    @ToString
    public static class ProductEvent {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "performer", required = false)
        Performer performer;
    }

    @Getter
    @Setter
    @ToString
    public static class Performer {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "assignedEntity", required = false)
        AssignedEntity assignedEntity;
    }

    @Getter
    @Setter
    @ToString
    public static class RepresentedOrganization {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "addr", required = false)
        Address addr;

        @Element(name = "assignedEntity", required = false)
        AssignedEntity assignedEntity;

        @Element(name = "name", required = false)
        Name name;
    }

    @Getter
    @Setter
    @ToString
    public static class Address {
        @Element(name = "country", required = false)
        String country;

        @Element(name = "streetAddressLine", required = false)
        StreetAddressLine streetAddressLine;

        @Element(name = "city", required = false)
        City city;

        @Element(name = "state", required = false)
        State state;

        @Element(name = "postalCode", required = false)
        PostalCode postalCode;
    }

    @Getter
    @Setter
    @ToString
    public static class FormCode {
        @Attribute(name = "code", required = false)
        String code;

        @Attribute(name = "codeSystem", required = false)
        String codeSystem;

        @Attribute(name = "codeSystemVersion", required = false)
        String codeSystemVersion;

        @Element(name = "originalText", required = false)
        String originalText;
    }

    @Getter
    @Setter
    @ToString
    public static class CausalityAssessment {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "value", required = false)
        String value;

        @Element(name = "subject2", required = false)
        Subject2 subject2;

        @Element(name = "methodCode", required = false)
        MethodCode methodCode;

        @Element(name = "author", required = false)
        Author author;

        @Element(name = "subject1", required = false)
        Subject1 subject1;
    }

    @Getter
    @Setter
    @ToString
    public static class ProductInstanceInstance {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "determinerCode", required = false)
        String determinerCode;

        @Element(name = "id", required = false)
        Id id;

        @Element(name = "lotNumberText", required = false)
        String lotNumberText;
    }

    @Getter
    @Setter
    @ToString
    public static class Subject2 {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "productUseReference", required = false)
        ProductUseReference productUseReference;
    }

    @Getter
    @Setter
    @ToString
    public static class ProductUseReference {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "id", required = false)
        Id id;
    }

    @Getter
    @Setter
    @ToString
    public static class MethodCode {
        @Element(name = "originalText", required = false)
        String originalText;

        @Attribute(name = "code", required = false)
        String code;

        @Attribute(name = "codeSystem", required = false)
        String codeSystem;

        @Attribute(name = "codeSystemVersion", required = false)
        String codeSystemVersion;

        @Attribute(name = "displayName", required = false)
        String displayName;
    }

    @Getter
    @Setter
    @ToString
    public static class AdverseEventReference {

        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "id", required = false)
        Id id;
    }

    @Getter
    @Setter
    @ToString
    public static class Telecom {
        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        public String getValue() {
            return value != null ? value : nullFlavor;
        }
    }

    @Getter
    @Setter
    @ToString
    public static class Given {
        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        @Text(required = false)
        private String text;

        public String getValue() {
            return value != null ? value : nullFlavor;
        }
    }

    @Getter
    @Setter
    @ToString
    public static class Family {
        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        @Text(required = false)
        private String text;

        public String getValue() {
            return value != null ? value : nullFlavor;
        }
    }

    @Getter
    @Setter
    @ToString
    public static class Prefix {
        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        @Text(required = false)
        private String text;

        public String getValue() {
            return value != null ? value : nullFlavor;
        }
    }

    @Getter
    @Setter
    @ToString
    public static class PostalCode {
        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        @Text(required = false)
        private String text;

        public String getValue() {
            return value != null ? value : nullFlavor;
        }
    }

    @Getter
    @Setter
    @ToString
    public static class City {
        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        @Text(required = false)
        private String text;

        public String getValue() {
            return value != null ? value : nullFlavor;
        }
    }

    @Getter
    @Setter
    @ToString
    public static class State {
        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        @Text(required = false)
        private String text;

        public String getValue() {
            return value != null ? value : nullFlavor;
        }
    }

    @Getter
    @Setter
    @ToString
    public static class StreetAddressLine {
        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        @Text(required = false)
        private String text;

        public String getValue() {
            return value != null ? value : nullFlavor;
        }
    }

    @Getter
    @Setter
    @ToString
    public static class BirthTime {
        @Attribute(name = "value", required = false)
        String value;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        public String getValue() {
            return value != null ? value : nullFlavor;
        }
    }

    @Getter
    @Setter
    @ToString
    public static class OriginalText {
        @Attribute(name = "language", required = false)
        String language;

        @Attribute(name = "nullFlavor", required = false)
        String nullFlavor;

        @Text(required = false)
        String text;
    }

    @Getter
    @Setter
    @ToString
    public static class PrimaryInformationRecipient {
        @Attribute(name = "typeCode", required = false)
        String typeCode;

        @Element(name = "assignedEntity", required = false)
        AssignedEntity assignedEntity;
    }

    @Getter
    @Setter
    @ToString
    public static class InvestigationCharacteristic {
        @Attribute(name = "classCode", required = false)
        String classCode;

        @Attribute(name = "moodCode", required = false)
        String moodCode;

        @Element(name = "code", required = false)
        Code code;

        @Element(name = "value", required = false)
        Value value;
    }
}