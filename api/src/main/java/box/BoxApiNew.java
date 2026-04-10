package box;

import data.models.box.FileUploadResponseRootNew;
import data.models.box.FolderCreateResponse;
import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;

import java.util.List;

public interface BoxApiNew {
    @Multipart
    @POST("/1.0/{ENV}/doc-manage-exp/v1.0/api/{PARAM}/doc-manage/box-handler")
    Call<FileUploadResponseRootNew> uploadFileNew(@Path(value = "ENV", encoded = true) String env,
                                                  @Path(value = "PARAM") String param,
                                                  @Part MultipartBody.Part handlerConfig,
                                                  @Part MultipartBody.Part attachment);


    @Multipart
    @POST("/1.0/{ENV}/doc-manage-exp/v1.0/api/{PARAM}/doc-manage/box-handler")
    Call<List<FolderCreateResponse>> createFolderNew(@Path("ENV") String env,
                                                     @Path(value = "PARAM") String param,
                                                     @Part MultipartBody.Part handlerConfig);
}