package com.vungle.warren.network;

import com.google.gson.JsonObject;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.Map;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes.dex */
public interface VungleApi {
    @Headers({"Content-Type: application/json", "Vungle-Version: 5.2.0"})
    @POST("{ads}")
    Call<JsonObject> ads(@Header(Values.USER_AGENT) String str, @Path(encoded = true, value = CampaignUnit.JSON_KEY_ADS) String str2, @Body JsonObject jsonObject);

    @Headers({"Content-Type: application/json", "Vungle-Version: 5.2.0"})
    @POST("config")
    Call<JsonObject> config(@Header(Values.USER_AGENT) String str, @Body JsonObject jsonObject);

    @GET
    Call<ResponseBody> pingTPAT(@Header(Values.USER_AGENT) String str, @Url String str2);

    @Headers({"Content-Type: application/json", "Vungle-Version: 5.2.0"})
    @POST("{report_ad}")
    Call<JsonObject> reportAd(@Header(Values.USER_AGENT) String str, @Path(encoded = true, value = "report_ad") String str2, @Body JsonObject jsonObject);

    @Headers({"Content-Type: application/json", "Vungle-Version: 5.2.0"})
    @GET("{new}")
    Call<JsonObject> reportNew(@Header(Values.USER_AGENT) String str, @Path(encoded = true, value = "new") String str2, @QueryMap Map<String, String> map);

    @Headers({"Content-Type: application/json", "Vungle-Version: 5.2.0"})
    @POST("{ri}")
    Call<JsonObject> ri(@Header(Values.USER_AGENT) String str, @Path(encoded = true, value = "ri") String str2, @Body JsonObject jsonObject);

    @Headers({"Content-Type: application/json", "Vungle-Version: 5.2.0"})
    @POST("{will_play_ad}")
    Call<JsonObject> willPlayAd(@Header(Values.USER_AGENT) String str, @Path(encoded = true, value = "will_play_ad") String str2, @Body JsonObject jsonObject);
}
