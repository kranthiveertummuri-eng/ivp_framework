package updatecsr;

import data.models.csrinfo.EssExpRequestModel;
import data.models.csrinfo.EssExpResponse;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface EssExpApi {
    @POST("/1.0/{ENV}/ess-exp/v1.0/api/1.0/ess/inbound/case-info")
    Call<EssExpResponse> essExpInbound(@Path("ENV") String env,
                                       @Body EssExpRequestModel csr);

}