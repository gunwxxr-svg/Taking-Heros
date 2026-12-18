package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.Frame;
import com.mintegral.msdk.out.MtgNativeHandler;
import com.mintegral.msdk.out.NativeListener;
import com.my.target.v;
import com.outfit7.ads.R;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MobvistaNativeBannerAdapter extends BannerAdapter<GridParams> implements NativeListener.NativeAdListener {
    private static final String TAG = Logger.createTag(MobvistaNativeBannerAdapter.class);
    private ImageView mIvIcon;
    private RelativeLayout mRl_Root;
    private TextView mTvAppDesc;
    private TextView mTvAppName;
    private TextView mTvCta;
    private MtgNativeHandler nativeHandle;

    public static String safedk_Campaign_getAdCall_3510f7c7211d815fc81b6dc2fa229862(Campaign p0) {
        com.safedk.android.utils.Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/Campaign;->getAdCall()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/Campaign;->getAdCall()Ljava/lang/String;");
        String adCall = p0.getAdCall();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/Campaign;->getAdCall()Ljava/lang/String;");
        return adCall;
    }

    public static String safedk_Campaign_getAppDesc_273ddb1d46e457bc43fa682cd4f7ec2b(Campaign p0) {
        com.safedk.android.utils.Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/Campaign;->getAppDesc()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/Campaign;->getAppDesc()Ljava/lang/String;");
        String appDesc = p0.getAppDesc();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/Campaign;->getAppDesc()Ljava/lang/String;");
        return appDesc;
    }

    public static String safedk_Campaign_getAppName_07b153443b884660e1123f4615e8c21a(Campaign p0) {
        com.safedk.android.utils.Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/Campaign;->getAppName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/Campaign;->getAppName()Ljava/lang/String;");
        String appName = p0.getAppName();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/Campaign;->getAppName()Ljava/lang/String;");
        return appName;
    }

    public static String safedk_Campaign_getIconUrl_89fada2eea5170eb8014719bbc23c1d4(Campaign p0) {
        com.safedk.android.utils.Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/Campaign;->getIconUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/Campaign;->getIconUrl()Ljava/lang/String;");
        String iconUrl = p0.getIconUrl();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/Campaign;->getIconUrl()Ljava/lang/String;");
        return iconUrl;
    }

    public static void safedk_MtgNativeHandler_addTemplate_33e40e8103be0f49471e4792c7ccde56(MtgNativeHandler p0, NativeListener.Template p1) {
        com.safedk.android.utils.Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/MtgNativeHandler;->addTemplate(Lcom/mintegral/msdk/out/NativeListener$Template;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/MtgNativeHandler;->addTemplate(Lcom/mintegral/msdk/out/NativeListener$Template;)V");
            p0.addTemplate(p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/MtgNativeHandler;->addTemplate(Lcom/mintegral/msdk/out/NativeListener$Template;)V");
        }
    }

    public static Map safedk_MtgNativeHandler_getNativeProperties_1e6d4c8f8e606d26101100790febd6cd(String p0) {
        com.safedk.android.utils.Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/MtgNativeHandler;->getNativeProperties(Ljava/lang/String;)Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/MtgNativeHandler;->getNativeProperties(Ljava/lang/String;)Ljava/util/Map;");
        Map<String, Object> nativeProperties = MtgNativeHandler.getNativeProperties(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/MtgNativeHandler;->getNativeProperties(Ljava/lang/String;)Ljava/util/Map;");
        return nativeProperties;
    }

    public static MtgNativeHandler safedk_MtgNativeHandler_init_86b9e56c942438e107c70fae2d6b6d66(Map p0, Context p1) {
        com.safedk.android.utils.Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/MtgNativeHandler;-><init>(Ljava/util/Map;Landroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/MtgNativeHandler;-><init>(Ljava/util/Map;Landroid/content/Context;)V");
        MtgNativeHandler mtgNativeHandler = new MtgNativeHandler(p0, p1);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/MtgNativeHandler;-><init>(Ljava/util/Map;Landroid/content/Context;)V");
        return mtgNativeHandler;
    }

    public static boolean safedk_MtgNativeHandler_load_47dd200cbafe2a4d2e01a5495d589bf8(MtgNativeHandler p0) {
        com.safedk.android.utils.Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/MtgNativeHandler;->load()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/MtgNativeHandler;->load()Z");
        boolean zLoad = p0.load();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/MtgNativeHandler;->load()Z");
        return zLoad;
    }

    public static void safedk_MtgNativeHandler_registerView_3d4916c74fc65ca50cd7a941d397868e(MtgNativeHandler p0, View p1, Campaign p2) {
        com.safedk.android.utils.Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/MtgNativeHandler;->registerView(Landroid/view/View;Lcom/mintegral/msdk/out/Campaign;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/MtgNativeHandler;->registerView(Landroid/view/View;Lcom/mintegral/msdk/out/Campaign;)V");
            p0.registerView(p1, p2);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/MtgNativeHandler;->registerView(Landroid/view/View;Lcom/mintegral/msdk/out/Campaign;)V");
        }
    }

    public static void safedk_MtgNativeHandler_setAdListener_f26830d77eb21821d3279349bd8ec009(MtgNativeHandler p0, NativeListener.NativeAdListener p1) {
        com.safedk.android.utils.Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/MtgNativeHandler;->setAdListener(Lcom/mintegral/msdk/out/NativeListener$NativeAdListener;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/MtgNativeHandler;->setAdListener(Lcom/mintegral/msdk/out/NativeListener$NativeAdListener;)V");
            p0.setAdListener(p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/MtgNativeHandler;->setAdListener(Lcom/mintegral/msdk/out/NativeListener$NativeAdListener;)V");
        }
    }

    public static NativeListener.Template safedk_NativeListener$Template_init_ed9bc08490b869bac1254c2584a0e222(int p0, int p1) {
        com.safedk.android.utils.Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/NativeListener$Template;-><init>(II)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/NativeListener$Template;-><init>(II)V");
        NativeListener.Template template = new NativeListener.Template(p0, p1);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/NativeListener$Template;-><init>(II)V");
        return template;
    }

    public MobvistaNativeBannerAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void setup(Activity activity) {
        super.setup(activity);
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService("layout_inflater");
        View rootLayout = inflater.inflate(R.layout.mobvista_native_banner_activity, (ViewGroup) null);
        this.mRl_Root = (RelativeLayout) rootLayout.findViewById(R.id.mobvista_banner_rl_root);
        this.mIvIcon = (ImageView) rootLayout.findViewById(R.id.mobvista_banner_iv_icon);
        this.mTvAppName = (TextView) rootLayout.findViewById(R.id.mobvista_banner_tv_title);
        this.mTvAppDesc = (TextView) rootLayout.findViewById(R.id.mobvista_banner_tv_app_desc);
        this.mTvCta = (TextView) rootLayout.findViewById(R.id.mobvista_banner_tv_cta);
    }

    @Override // com.outfit7.ads.adapters.BannerAdapter
    public View getView() {
        return this.mRl_Root;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [com.outfit7.ads.adapters.MobvistaNativeBannerAdapter$1] */
    private void fillBannerLayout(List<Campaign> campaigns) {
        if (campaigns != null && campaigns.size() > 0) {
            Campaign campaign = campaigns.get(0);
            if (!TextUtils.isEmpty(safedk_Campaign_getIconUrl_89fada2eea5170eb8014719bbc23c1d4(campaign))) {
                new ImageLoadTask(safedk_Campaign_getIconUrl_89fada2eea5170eb8014719bbc23c1d4(campaign)) { // from class: com.outfit7.ads.adapters.MobvistaNativeBannerAdapter.1
                    @Override // com.outfit7.ads.adapters.MobvistaNativeBannerAdapter.ImageLoadTask
                    public void onRecived(Drawable result) {
                        MobvistaNativeBannerAdapter.this.mIvIcon.setImageDrawable(result);
                    }
                }.execute(new Void[0]);
            }
            this.mTvAppName.setText(safedk_Campaign_getAppName_07b153443b884660e1123f4615e8c21a(campaign) + "");
            this.mTvAppDesc.setText(safedk_Campaign_getAppDesc_273ddb1d46e457bc43fa682cd4f7ec2b(campaign) + "");
            this.mTvCta.setText(safedk_Campaign_getAdCall_3510f7c7211d815fc81b6dc2fa229862(campaign));
            safedk_MtgNativeHandler_registerView_3d4916c74fc65ca50cd7a941d397868e(this.nativeHandle, this.mRl_Root, campaign);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        Map<String, Object> properties = safedk_MtgNativeHandler_getNativeProperties_1e6d4c8f8e606d26101100790febd6cd(((GridParams) getGridParams()).unitId);
        this.nativeHandle = safedk_MtgNativeHandler_init_86b9e56c942438e107c70fae2d6b6d66(properties, activity.getApplicationContext());
        safedk_MtgNativeHandler_addTemplate_33e40e8103be0f49471e4792c7ccde56(this.nativeHandle, safedk_NativeListener$Template_init_ed9bc08490b869bac1254c2584a0e222(3, 1));
        safedk_MtgNativeHandler_setAdListener_f26830d77eb21821d3279349bd8ec009(this.nativeHandle, this);
        safedk_MtgNativeHandler_load_47dd200cbafe2a4d2e01a5495d589bf8(this.nativeHandle);
    }

    @Override // com.mintegral.msdk.out.NativeListener.NativeAdListener
    public void onAdLoaded(List<Campaign> campaigns, int template) {
        Logger.debug(TAG, "onAdLoaded");
        fillBannerLayout(campaigns);
        super.onAdLoadSuccess();
    }

    @Override // com.mintegral.msdk.out.NativeListener.NativeAdListener
    public void onAdLoadError(String message) {
        Logger.debug(TAG, "onAdLoadError: %s", (Object) message);
        super.onAdLoadFailed(O7LoadStatus.OTHER);
    }

    @Override // com.mintegral.msdk.out.NativeListener.NativeAdListener
    public void onAdFramesLoaded(List<Frame> list) {
    }

    @Override // com.mintegral.msdk.out.NativeListener.NativeAdListener
    public void onLoggingImpression(int i) {
    }

    @Override // com.mintegral.msdk.out.NativeListener.NativeAdListener
    public void onAdClick(Campaign campaign) {
        Logger.debug(TAG, v.aQ);
        super.onAdClicked();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return ((GridParams) getGridParams()).unitId;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public String appId;
        public String sign;
        public String unitId;

        public GridParams() {
        }

        public GridParams(String unitId, String appId, String sign) {
            this.unitId = unitId;
            this.appId = appId;
            this.sign = sign;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "unitId=" + this.unitId + ", appId=" + this.appId + ", sign=" + this.sign;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private abstract class ImageLoadTask extends AsyncTask<Void, Void, Drawable> {
        private String url;

        public abstract void onRecived(Drawable drawable);

        public ImageLoadTask(String url) {
            this.url = url;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Drawable doInBackground(Void... params) {
            Drawable drawable = null;
            try {
                InputStream in = (InputStream) new URL(this.url).openConnection().getContent();
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                byte[] buf = new byte[4096];
                while (true) {
                    int bytesRead = in.read(buf);
                    if (bytesRead != -1) {
                        bos.write(buf, 0, bytesRead);
                    } else {
                        byte[] byteArray = bos.toByteArray();
                        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                        Drawable drawable2 = new BitmapDrawable(decodeByteArray);
                        try {
                            in.close();
                            bos.close();
                            return drawable2;
                        } catch (MalformedURLException e) {
                            e = e;
                            drawable = drawable2;
                        } catch (IOException e2) {
                            e = e2;
                            drawable = drawable2;
                            e.printStackTrace();
                            return drawable;
                        }
                    }
                    e.printStackTrace();
                    return drawable;
                }
            } catch (MalformedURLException e3) {
                e = e3;
            } catch (IOException e4) {
                e = e4;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Drawable result) {
            super.onPostExecute(result);
            onRecived(result);
        }
    }
}
