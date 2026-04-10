package repository.reportrepo.ack;

import data.models.sfobjects.AckResponseDetailsModel;
import retrofit2.Response;
import util.AckJsonUtil;

import java.io.IOException;
import java.util.Objects;


public class ConsumerAckRecordRepo {

    public AckResponseDetailsModel getResponseModel(Response responseBody) {
        AckResponseDetailsModel ackResponseDetailsModel = new AckResponseDetailsModel();
        try {
            ackResponseDetailsModel = new AckJsonUtil(Objects.requireNonNull(responseBody.errorBody()).string()).getResponse();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return ackResponseDetailsModel;
    }
}
