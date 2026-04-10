package repository.dvr;

import data.models.dvr.DVRRequestModel;

import java.util.List;

public interface IDVRDataRepo {
    List<DVRRequestModel> getDVRResults(String documentName);
}
