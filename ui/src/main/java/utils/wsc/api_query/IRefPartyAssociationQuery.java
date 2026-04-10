package utils.wsc.api_query;

import com.google.common.collect.ListMultimap;
import com.google.common.collect.Multimap;
import data.enums.AppUser;

import java.util.List;
import java.util.Map;

public interface IRefPartyAssociationQuery {
    String getSenderIdFromPartyAssociation(String receiverId, String formName, AppUser user);

    ListMultimap<String, String> getReceiverNameAndReportFormMapForSubmission(List<String> receiverNames, AppUser user);
}
