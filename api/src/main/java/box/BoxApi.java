package box;

import data.models.box.FileUploadResponseRoot;
import data.models.box.FolderCreateResponse;
import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;

import java.util.List;

public interface BoxApi {
    @Multipart
    @POST("/1.0/{ENV}/box-exp/v1.0/api/{PARAM}/config-handler")
    Call<FileUploadResponseRoot> uploadFile(@Path(value = "ENV", encoded = true) String env,
                                            @Path(value = "PARAM") String param,
                                            @Part MultipartBody.Part handlerConfig,
                                            @Part MultipartBody.Part attachment);

    @Multipart
    @POST("/1.0/{ENV}/box-exp/v1.0/api/{PARAM}/config-handler")
    Call<List<FolderCreateResponse>> createFolder(@Path("ENV") String env,
                                                  @Path(value = "PARAM") String param,
                                                  @Part MultipartBody.Part handlerConfig);

    @Multipart
    @POST("/1.0/{ENV}/doc-manage-exp/v1.0/api/{PARAM}/doc-manage/box-handler")
    Call<Ichicsrack> downloadXML(@Path(value = "ENV", encoded = true) String env,
                                 @Path(value = "PARAM") String param,
                                 @Part MultipartBody.Part handlerConfig);

    @Multipart
    @POST("/1.0/{ENV}/doc-manage-exp/v1.0/api/{PARAM}/doc-manage/box-handler")
    Call<MCCIIN200101UV01> downloadXMLR3(@Path(value = "ENV", encoded = true) String env,
                                         @Path(value = "PARAM") String param,
                                         @Part MultipartBody.Part handlerConfig);
}
