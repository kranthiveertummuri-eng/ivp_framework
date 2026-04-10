package box;

import lombok.Getter;
import lombok.Setter;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

import java.util.List;

@Setter
@Getter
@Root(name = "MCCI_IN200101UV01", strict = false)
public class MCCIIN200101UV01 {

    @Element(name = "interactionId", required = false)
    InteractionId interactionId;

    @Element(name = "acknowledgement", required = false)
    Acknowledgement acknowledgement;

    @Attribute(name = "ITSVersion", required = false)
    String iTSVersion;

    @Element(name = "creationTime", required = false)
    CreationTime creationTime;

    @Element(name = "responseModeCode", required = false)
    ResponseModeCode responseModeCode;

    @Element(name = "receiver", required = false)
    Receiver receiver;

    @Element(name = "sender", required = false)
    Sender sender;

    @Attribute(name = "schemaLocation", required = false)
    String schemaLocation;

    @ElementList(name = "MCCI_IN000002UV01", required = false, entry = "MCCI_IN000002UV01", inline = true)
    List<MCCIIN000002UV01> mCCIIN000002UV01;

    @Element(name = "id", required = false)
    Id id;

    @ElementList(name = "attentionLine", required = false, entry = "attentionLine", inline = true)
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
    public static class Acknowledgement {

        @Element(name = "targetBatch", required = false)
        TargetBatch targetBatch;

        @Element(name = "targetMessage", required = false)
        TargetMessage targetMessage;

        @Element(name = "acknowledgementDetail", required = false)
        AcknowledgementDetail acknowledgementDetail;

        @Attribute(name = "typeCode", required = false)
        String typeCode;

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
    public static class TargetBatch {

        @Element(name = "id", required = false)
        Id id;
    }

    @Setter
    @Getter
    public static class MCCIIN000002UV01 {

        @Element(name = "interactionId", required = false)
        InteractionId interactionId;

        @Element(name = "processingModeCode", required = false)
        ProcessingModeCode processingModeCode;

        @Element(name = "acknowledgement", required = false)
        Acknowledgement acknowledgement;

        @Element(name = "creationTime", required = false)
        CreationTime creationTime;

        @Element(name = "receiver", required = false)
        Receiver receiver;

        @Element(name = "sender", required = false)
        Sender sender;

        @Element(name = "processingCode", required = false)
        ProcessingCode processingCode;

        @Element(name = "acceptAckCode", required = false)
        AcceptAckCode acceptAckCode;

        @Element(name = "id", required = false)
        Id id;

        @Element(name = "attentionLine", required = false)
        AttentionLine attentionLine;
    }

    @Setter
    @Getter
    public static class Id {

        @Attribute(name = "extension", required = false)
        String extension;

        @Attribute(name = "root", required = false)
        String root;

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

        @Attribute(name = "extension", required = false)
        String extension;

        @Attribute(name = "root", required = false)
        String root;

        @Attribute(name = "type", required = false)
        String type;

        @Attribute(name = "value", required = false)
        String value;

    }
}