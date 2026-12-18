package com.mintegral.msdk.out;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.appwall.service.HandlerProvider;
import com.mintegral.msdk.base.utils.h;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MtgWallHandler extends MtgCommonHandler {
    private ViewGroup c;
    private View d;
    private HandlerProvider e;
    private Context f;

    /* JADX INFO: loaded from: classes4.dex */
    public interface AppWallViewCampaignClickListener {
        void onEndJump();

        void onStartJump();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface AppWallViewLoadingEndListener {
        void onLoadEnd();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface AppWallViewNoMoreDateListener {
        void onNoMoreData();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface WallViewBackClickListener {
        void onBackClick();
    }

    public MtgWallHandler(Map<String, Object> map, Context context, ViewGroup viewGroup) {
        super(map, context);
        this.f = context;
        setHandlerContainer(viewGroup);
    }

    public MtgWallHandler(Map<String, Object> map, Context context) {
        super(map, context);
        this.f = context;
    }

    public void refreshUI(View view) {
        try {
            Class<?> cls = Class.forName("com.mintegral.msdk.appwallex.WallView");
            if (view != null && cls.isInstance(view)) {
                cls.getMethod("refresh", new Class[0]).invoke(cls.cast(view), new Object[0]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Map<String, Object> getWallProperties(String str) {
        HashMap map = new HashMap();
        map.put(MIntegralConstans.PROPERTIES_UNIT_ID, str);
        map.put(MIntegralConstans.PLUGIN_NAME, new String[]{MIntegralConstans.PLUGIN_WALL});
        map.put(MIntegralConstans.PROPERTIES_LAYOUT_TYPE, 3);
        return map;
    }

    @Override // com.mintegral.msdk.out.MtgCommonHandler
    public boolean load() {
        if (this.a != null && this.a.containsKey(MIntegralConstans.PROPERTIES_UNIT_ID)) {
            a();
            return true;
        }
        h.c("", "no unit id.");
        return true;
    }

    private boolean a() {
        try {
            if (this.d != null) {
                this.a.put(MIntegralConstans.PROPERTIES_WALL_ENTRY, this.d);
            }
            if (this.e == null) {
                this.e = new HandlerProvider();
                this.e.insetView(this.c, (Resources) null, this.a);
            }
            this.e.load();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    @Override // com.mintegral.msdk.out.MtgCommonHandler
    public void release() {
        if (this.e != null) {
            this.e.release();
        }
        if (this.c != null) {
            this.c = null;
        }
        if (this.d != null) {
            this.d = null;
        }
    }

    public void setWallViewBackClickListener(View view, WallViewBackClickListener wallViewBackClickListener) {
        try {
            Class<?> cls = Class.forName("com.mintegral.msdk.appwallex.WallView");
            if (view != null && cls.isInstance(view)) {
                cls.getMethod("setmWallViewClickListener", WallViewBackClickListener.class).invoke(cls.cast(view), wallViewBackClickListener);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public View getWallView(Context context, AppWallTrackingListener appWallTrackingListener) {
        Exception e;
        LoadListener loadListener;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        int iIntValue7;
        int iIntValue8;
        int iIntValue9;
        Object obj = null;
        if (this.a == null || this.a.size() <= 0) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("com.mintegral.msdk.appwallex.WallView");
            Object objNewInstance = cls.getConstructor(Context.class, AppWallTrackingListener.class).newInstance(context, appWallTrackingListener);
            try {
                Method method = cls.getMethod("setParamsIntent", Bundle.class);
                Object[] objArr = new Object[1];
                Map<String, Object> map = this.a;
                if (map != null && map.containsKey(MIntegralConstans.PROPERTIES_UNIT_ID)) {
                    Bundle bundle = new Bundle();
                    bundle.putString(MIntegralConstans.PROPERTIES_UNIT_ID, (String) map.get(MIntegralConstans.PROPERTIES_UNIT_ID));
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_ID)) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_ID, ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_ID)).intValue());
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_ID)) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_ID, ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_ID)).intValue());
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_MAIN_BACKGROUND_ID)) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_MAIN_BACKGROUND_ID, ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_MAIN_BACKGROUND_ID)).intValue());
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_TAB_BACKGROUND_ID)) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TAB_BACKGROUND_ID, ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_TAB_BACKGROUND_ID)).intValue());
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_TAB_INDICATE_LINE_BACKGROUND_ID)) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TAB_INDICATE_LINE_BACKGROUND_ID, ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_TAB_INDICATE_LINE_BACKGROUND_ID)).intValue());
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_BUTTON_BACKGROUND_ID)) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_BUTTON_BACKGROUND_ID, ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_BUTTON_BACKGROUND_ID)).intValue());
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_LOAD_ID)) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_LOAD_ID, ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_LOAD_ID)).intValue());
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_STATUS_COLOR) && (iIntValue9 = ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_STATUS_COLOR)).intValue()) > 0) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_STATUS_COLOR, iIntValue9);
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_NAVIGATION_COLOR) && (iIntValue8 = ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_NAVIGATION_COLOR)).intValue()) > 0) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_NAVIGATION_COLOR, iIntValue8);
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_COLOR) && (iIntValue7 = ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_COLOR)).intValue()) > 0) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_COLOR, iIntValue7);
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT)) {
                        String str = (String) map.get(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT);
                        if (!TextUtils.isEmpty(str)) {
                            bundle.putString(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT, str);
                        }
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_COLOR) && (iIntValue6 = ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_COLOR)).intValue()) > 0) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_COLOR, iIntValue6);
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_SIZE) && (iIntValue5 = ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_SIZE)).intValue()) > 0) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_SIZE, iIntValue5);
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_TYPEFACE) && (iIntValue4 = ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_TYPEFACE)).intValue()) > 0) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_TYPEFACE, iIntValue4);
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_CURRENT_TAB_ID) && (iIntValue3 = ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_CURRENT_TAB_ID)).intValue()) >= 0) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_CURRENT_TAB_ID, iIntValue3);
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_COLOR) && (iIntValue2 = ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_COLOR)).intValue()) >= 0) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_COLOR, iIntValue2);
                    }
                    if (map.containsKey(MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_HEIGHT) && (iIntValue = ((Integer) map.get(MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_HEIGHT)).intValue()) >= 0) {
                        bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_HEIGHT, iIntValue);
                    }
                    if (map.containsKey(MIntegralConstans.WALL_VIEW_VIEWPAGER_NOSCROLL)) {
                        Object obj2 = map.get(MIntegralConstans.WALL_VIEW_VIEWPAGER_NOSCROLL);
                        if (obj2 instanceof Boolean) {
                            bundle.putBoolean(MIntegralConstans.WALL_VIEW_VIEWPAGER_NOSCROLL, ((Boolean) obj2).booleanValue());
                        }
                    }
                    if (map.containsKey(MIntegralConstans.WALL_VIEW_VIEWPAGER_NOSCROLL)) {
                        Object obj3 = map.get(MIntegralConstans.WALL_VIEW_VIEWPAGER_NOSCROLL);
                        if (obj3 instanceof Boolean) {
                            bundle.putBoolean(MIntegralConstans.WALL_VIEW_VIEWPAGER_NOSCROLL, ((Boolean) obj3).booleanValue());
                        }
                    }
                    if (map.containsKey(MIntegralConstans.APPWALL_VIEW_LOAD_RESULT_LISTENER) && (loadListener = (LoadListener) map.get(MIntegralConstans.APPWALL_VIEW_LOAD_RESULT_LISTENER)) != null) {
                        bundle.putSerializable(MIntegralConstans.APPWALL_VIEW_LOAD_RESULT_LISTENER, loadListener);
                    }
                    obj = bundle;
                }
                objArr[0] = obj;
                method.invoke(objNewInstance, objArr);
                obj = objNewInstance;
            } catch (Exception e2) {
                e = e2;
                obj = objNewInstance;
                e.printStackTrace();
            }
        } catch (Exception e3) {
            e = e3;
        }
        return (View) obj;
    }

    public void releaseWallView(View view) {
        try {
            Class<?> cls = Class.forName("com.mintegral.msdk.appwallex.WallView");
            if (view != null && cls.isInstance(view)) {
                cls.getMethod("destory", new Class[0]).invoke(cls.cast(view), new Object[0]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.f != null) {
            this.f = null;
        }
    }

    public ViewGroup getHandlerContainer() {
        return this.c;
    }

    public void setHandlerContainer(ViewGroup viewGroup) {
        this.c = viewGroup;
    }

    public View getHandlerCustomerLayout() {
        return this.d;
    }

    public void setHandlerCustomerLayout(View view) {
        this.d = view;
    }

    public void setAppWallViewCampaignClickListener(View view, AppWallViewCampaignClickListener appWallViewCampaignClickListener) {
        try {
            Class<?> cls = Class.forName("com.mintegral.msdk.appwallex.WallView");
            if (view != null && cls.isInstance(view)) {
                cls.getMethod("setAppWallViewCampaignClickListener", AppWallViewCampaignClickListener.class).invoke(cls.cast(view), appWallViewCampaignClickListener);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setAppWallViewNoMoreDateListener(View view, AppWallViewNoMoreDateListener appWallViewNoMoreDateListener) {
        try {
            Class<?> cls = Class.forName("com.mintegral.msdk.appwallex.WallView");
            if (view != null && cls.isInstance(view)) {
                cls.getMethod("setAppWallViewNoMoreDateListener", AppWallViewNoMoreDateListener.class).invoke(cls.cast(view), appWallViewNoMoreDateListener);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setAppWallViewLoadingEnd(View view, AppWallViewLoadingEndListener appWallViewLoadingEndListener) {
        try {
            Class<?> cls = Class.forName("com.mintegral.msdk.appwallex.WallView");
            if (view != null && cls.isInstance(view)) {
                cls.getMethod("setAppWallViewLoadingEndListener", AppWallViewLoadingEndListener.class).invoke(cls.cast(view), appWallViewLoadingEndListener);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void startWall() {
        if (this.a == null || !this.a.containsKey(MIntegralConstans.PROPERTIES_UNIT_ID)) {
            h.c("", "no unit id.");
            return;
        }
        if (this.e == null) {
            this.e = new HandlerProvider();
        }
        this.e.startShuffleOrAppwall(this.f, this.a);
    }
}
