package box;

import lombok.Getter;
import lombok.Setter;
import org.simpleframework.xml.*;
import lombok.ToString;

import java.util.List;

@Setter
@Getter
@Default(required = false)
@Root(name = "ichicsrack", strict = false)
@ToString
public class Ichicsrack {
    @Element(name = "ichicsrmessageheader", required = false)
    Ichicsrmessageheader ichicsrmessageheader;

    @Attribute(name = "lang", required = false)
    String lang;

    @Element(name = "acknowledgment", required = false)
    Acknowledgment acknowledgment;

    @Setter
    @Getter
    @Default(required = false)
    public static class Ichicsrmessageheader {
        @Element(name = "messagenumb", required = false)
        String messagenumb;

        @Element(name = "messageformatversion", required = false)
        String messageformatversion;

        @Element(name = "messagereceiveridentifier", required = false)
        String messagereceiveridentifier;

        @Element(name = "messagetype", required = false)
        String messagetype;

        @Element(name = "messagedate", required = false)
        String messagedate;

        @Element(name = "messagedateformat", required = false)
        String messagedateformat;

        @Element(name = "messageformatrelease", required = false)
        String messageformatrelease;

        @Element(name = "messagesenderidentifier", required = false)
        String messagesenderidentifier;
    }

    @Setter
    @Getter
    @Default(required = false)
    public static class Reportacknowledgment {
        @Element(name = "receiptdateformat", required = false)
        String receiptdateformat;

        @Element(name = "safetyreportid", required = false)
        String safetyreportid;

        @Element(name = "localreportnumb", required = false)
        String localreportnumb;

        @Element(name = "companynumb", required = false)
        String companynumb;

        @Element(name = "receiptdate", required = false)
        String receiptdate;

        @Element(name = "errormessagecomment", required = false)
        String errormessagecomment;

        @Element(name = "reportacknowledgmentcode", required = false)
        String reportacknowledgmentcode;

        @Element(name = "safetyreportversion", required = false)
        String safetyreportversion;

        @Element(name = "authoritynumb", required = false)
        String authoritynumb;
    }

    @Setter
    @Getter
    @Default(required = false)
    public static class Messageacknowledgment {
        @Element(name = "parsingerrormessage", required = false)
        String parsingerrormessage;

        @Element(name = "localmessagenumb", required = false)
        String localmessagenumb;

        @Element(name = "icsrmessagesenderidentifier", required = false)
        String icsrmessagesenderidentifier;

        @Element(name = "icsrmessagenumb", required = false)
        String icsrmessagenumb;

        @Element(name = "icsrmessagedateformat", required = false)
        String icsrmessagedateformat;

        @Element(name = "transmissionacknowledgmentcode", required = false)
        String transmissionacknowledgmentcode;

        @Element(name = "icsrmessagedate", required = false)
        String icsrmessagedate;

        @Element(name = "icsrmessagereceiveridentifier", required = false)
        String icsrmessagereceiveridentifier;
    }

    @Setter
    @Getter
    @Default(required = false)
    public static class Acknowledgment {

        @ElementList(
                entry = "reportacknowledgment",
                type = Reportacknowledgment.class,
                inline = true,
                required = false)
        List<Reportacknowledgment> reportacknowledgments;

        @Element(name = "messageacknowledgment", required = false)
        Messageacknowledgment messageacknowledgment;
    }
}