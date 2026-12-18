package com.avocarrot.sdk.nativead.json2view;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.avocarrot.sdk.logger.Logger;
import com.outfit7.talkingtom.R;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class DynamicView {
    private static final int INTERNAL_TAG_ID = 2130837504;

    private DynamicView() {
    }

    @Nullable
    public static View createView(@NonNull Context context, @NonNull JSONObject jsonObject, @NonNull Class<?> holderClass) {
        return createView(context, jsonObject, null, holderClass);
    }

    @Nullable
    public static View createView(@NonNull Context context, @NonNull JSONObject jsonObject, @NonNull ViewGroup parent) {
        return createView(context, jsonObject, parent, null);
    }

    @Nullable
    public static View createView(@NonNull Context context, @NonNull JSONObject jsonObject) {
        return createView(context, jsonObject, null, null);
    }

    @Nullable
    public static View createView(@NonNull Context context, @NonNull JSONObject jsonObject, @Nullable ViewGroup parent, @Nullable Class<?> holderClass) {
        HashMap<String, Integer> ids = new HashMap<>();
        View container = createViewInternal(context, jsonObject, parent, ids);
        if (container == null) {
            return null;
        }
        List<DynamicProperty> properties = (List) container.getTag(R.drawable.abc_ab_share_pack_mtrl_alpha);
        if (properties != null && parent != null) {
            DynamicHelper.applyLayoutProperties(container, properties, ids, parent);
        }
        container.setTag(R.drawable.abc_ab_share_pack_mtrl_alpha, null);
        Object holder = newInstance(holderClass);
        if (holder != null) {
            DynamicHelper.parseDynamicView(holder, container, ids);
            container.setTag(holder);
            return container;
        }
        return container;
    }

    @Nullable
    private static Object newInstance(@Nullable Class<?> clazz) {
        if (clazz == null) {
            return null;
        }
        try {
            Constructor<?> constructor = clazz.getConstructor(new Class[0]);
            constructor.setAccessible(true);
            Object result = constructor.newInstance(new Object[0]);
            return result;
        } catch (IllegalAccessException e) {
            handleReflectionException(e);
            return null;
        } catch (InstantiationException e2) {
            handleReflectionException(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            handleReflectionException(e3);
            return null;
        } catch (InvocationTargetException e4) {
            handleReflectionException(e4);
            return null;
        }
    }

    @Nullable
    private static View createViewInternal(@NonNull Context context, @NonNull JSONObject jsonObject, @Nullable ViewGroup parent, @NonNull HashMap<String, Integer> ids) {
        View view = createViewInstance(context, jsonObject);
        if (view == null) {
            return null;
        }
        try {
            ViewGroup.LayoutParams params = DynamicHelper.createLayoutParams(parent);
            view.setLayoutParams(params);
            ArrayList<DynamicProperty> properties = new ArrayList<>();
            JSONArray jArray = jsonObject.getJSONArray("properties");
            if (jArray != null) {
                for (int i = 0; i < jArray.length(); i++) {
                    DynamicProperty p = new DynamicProperty(jArray.getJSONObject(i));
                    if (p.isValid()) {
                        properties.add(p);
                    }
                }
            }
            view.setTag(R.drawable.abc_ab_share_pack_mtrl_alpha, properties);
            String id = DynamicHelper.applyStyleProperties(view, properties);
            if (!TextUtils.isEmpty(id)) {
                int generateViewId = ViewIdGeneratorCompat.generateViewId();
                ids.put(id, Integer.valueOf(generateViewId));
                view.setId(generateViewId);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                List<View> views = new ArrayList<>();
                JSONArray jViews = jsonObject.optJSONArray("views");
                if (jViews != null) {
                    int count = jViews.length();
                    for (int i2 = 0; i2 < count; i2++) {
                        View dynamicChildView = createViewInternal(context, jViews.getJSONObject(i2), parent, ids);
                        if (dynamicChildView != null) {
                            views.add(dynamicChildView);
                            if (dynamicChildView != null) {
                                viewGroup.addView(dynamicChildView);
                            }
                        }
                    }
                }
                for (View v : views) {
                    DynamicHelper.applyLayoutProperties(v, (List) v.getTag(R.drawable.abc_ab_share_pack_mtrl_alpha), ids, viewGroup);
                    v.setTag(R.drawable.abc_ab_share_pack_mtrl_alpha, null);
                }
                return view;
            }
            return view;
        } catch (JSONException e) {
            Logger.error("Error parsing json", e, new String[0]);
            return view;
        }
    }

    @Nullable
    private static View createViewInstance(@NonNull Context context, @NonNull JSONObject jsonObject) {
        try {
            String widget = jsonObject.getString("widget");
            if (!widget.contains(".")) {
                widget = "android.widget." + widget;
            }
            Class<?> viewClass = Class.forName(widget);
            View result = (View) viewClass.getConstructor(Context.class).newInstance(context);
            return result;
        } catch (ClassNotFoundException e) {
            handleReflectionException(e);
            return null;
        } catch (IllegalAccessException e2) {
            handleReflectionException(e2);
            return null;
        } catch (InstantiationException e3) {
            handleReflectionException(e3);
            return null;
        } catch (NoSuchMethodException e4) {
            handleReflectionException(e4);
            return null;
        } catch (InvocationTargetException e5) {
            handleReflectionException(e5);
            return null;
        } catch (JSONException e6) {
            Logger.error("Error getting value from json", e6, new String[0]);
            return null;
        }
    }

    private static void handleReflectionException(@NonNull Exception exception) {
        Logger.error("Reflection error", exception, new String[0]);
    }
}
