package com.outfit7.talkingfriends.addon;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.plus.PlusShare;
import com.ironsource.sdk.constants.Constants;
import com.my.target.aa;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AddOnUnmarshaller {
    private static final String TAG = AddOnUnmarshaller.class.getName();

    public static LinkedHashMap<String, AddOnCategory> unmarshallCategories(Context context) {
        try {
            LinkedHashMap<String, AddOnCategory> categoryMap = unmarshallCategoriesInternal(context);
            return categoryMap;
        } catch (Exception e) {
            Logger.error(TAG, "Cannot unmarshall categories", (Throwable) e);
            return null;
        }
    }

    public static LinkedHashMap<String, AddOn> unmarshallAddOns(Context context, Map<String, AddOnCategory> categories) {
        if (categories == null) {
            return null;
        }
        try {
            LinkedHashMap<String, AddOn> addOns = unmarshallAddOnsInternal(context, categories);
            return addOns;
        } catch (Exception e) {
            Logger.error(TAG, "Cannot unmarshall add-ons", (Throwable) e);
            return null;
        }
    }

    public static LinkedHashSet<String> unmarshallWithdrawns(Context context) {
        try {
            LinkedHashSet<String> wds = unmarshallWithdrawnsInternal(context);
            return wds;
        } catch (Exception e) {
            Logger.error(TAG, "Cannot unmarshall withdrawns", (Throwable) e);
            return null;
        }
    }

    private static LinkedHashMap<String, AddOnCategory> unmarshallCategoriesInternal(Context context) throws Exception {
        SharedPreferences prefs = context.getSharedPreferences("prefs", 0);
        String categoriesJson = prefs.getString(GridManager.JSON_ADDON_CATEGORY_LIST, null);
        if (categoriesJson == null) {
            return null;
        }
        JSONArray catsArr = new JSONArray(categoriesJson);
        LinkedHashMap<String, AddOnCategory> cats = new LinkedHashMap<>();
        for (int i = 0; i < catsArr.length(); i++) {
            try {
                JSONObject catObj = catsArr.getJSONObject(i);
                String id = catObj.getString("categoryId");
                String folder = catObj.getString("categoryFolder");
                String description = catObj.getString("description");
                boolean hidden = catObj.getBoolean(aa.e.bk);
                String iconUrl = catObj.getString("iconUrl");
                int position = catObj.getInt(Constants.ParametersKeys.POSITION);
                boolean showIndexList = catObj.getBoolean("showIndexList");
                AddOnCategory cat = new AddOnCategory(id, folder, description, hidden, iconUrl, position, showIndexList);
                AddOnCategory existCat = cats.put(id, cat);
                if (existCat != null) {
                    Logger.warning(TAG, "Overriding existing category " + existCat + " with " + cat);
                }
            } catch (Exception e) {
                Logger.error(TAG, "Cannot unmarshall category #" + i, (Throwable) e);
            }
        }
        return cats;
    }

    private static LinkedHashMap<String, AddOn> unmarshallAddOnsInternal(Context context, Map<String, AddOnCategory> cats) throws Exception {
        String addOnJson = null;
        try {
            addOnJson = Util.retrieveData(context, GridManager.JSON_ADDON_LIST);
        } catch (IOException e) {
        }
        if (addOnJson == null) {
            return null;
        }
        JSONArray addOnsArr = new JSONArray(addOnJson);
        LinkedHashMap<String, AddOn> addOns = new LinkedHashMap<>();
        for (int i = 0; i < addOnsArr.length(); i++) {
            try {
                JSONObject addOnObj = addOnsArr.getJSONObject(i);
                String id = addOnObj.getString("addOnId");
                String animationFolder = addOnObj.getString("animationFolder");
                String animationUrls = addOnObj.getJSONArray("animationUrls").get(0).toString();
                int buyAgainDiscount = addOnObj.getInt("buyAgainDiscount");
                String[] categoriesArr = RESTClient.JSONArrayOrStringToStringArray(addOnObj, "categories", false);
                Map<String, AddOnCategory> categories = new LinkedHashMap<>(categoriesArr.length);
                for (String catId : categoriesArr) {
                    AddOnCategory cat = cats.get(catId);
                    if (cat == null) {
                        Logger.warning(TAG, "Category " + catId + " does not exist");
                    } else {
                        categories.put(catId, cat);
                    }
                }
                if (categories.isEmpty()) {
                    Logger.warning(TAG, "Add-on '" + id + "' does not have a category");
                }
                String[] conflictClassesArr = RESTClient.JSONArrayOrStringToStringArray(addOnObj, "conflictClasses", false);
                Set<String> conflictClasses = new LinkedHashSet<>(Arrays.asList(conflictClassesArr));
                String description = addOnObj.getString("description");
                String iconFolder = addOnObj.getString("iconFolder");
                String iconUrl = addOnObj.getString("iconUrl");
                String onClickUrl = addOnObj.getString("onClickUrl");
                int position = addOnObj.getInt(Constants.ParametersKeys.POSITION);
                String previewFolder = addOnObj.getString("previewFolder");
                String previewOffUrl = addOnObj.getString("previewOffUrl");
                String previewOnUrl = addOnObj.getString("previewOnUrl");
                String thumbnailUrl = addOnObj.getString(PlusShare.KEY_CONTENT_DEEP_LINK_METADATA_THUMBNAIL_URL);
                int price = addOnObj.getInt("price");
                int returnDiscount = addOnObj.getInt("returnDiscount");
                int z = addOnObj.getInt("z");
                String backgrounds = null;
                if (addOnObj.has("backgrounds")) {
                    backgrounds = addOnObj.getString("backgrounds");
                }
                String compatibleCharacters = null;
                if (addOnObj.has("compatibleCharacters")) {
                    compatibleCharacters = addOnObj.getString("compatibleCharacters");
                }
                String vopt = null;
                if (addOnObj.has("vopt")) {
                    vopt = addOnObj.getString("vopt");
                }
                String iapId = null;
                if (addOnObj.has("iapId")) {
                    iapId = addOnObj.getString("iapId");
                }
                String iapPrice = null;
                if (addOnObj.has("iapPrice")) {
                    iapPrice = addOnObj.getString("iapPrice");
                }
                String onClickDialogTitle = null;
                if (addOnObj.has("onClickDialogTitle")) {
                    onClickDialogTitle = addOnObj.getString("onClickDialogTitle");
                }
                String onClickDialogText = null;
                if (addOnObj.has("onClickDialogText")) {
                    onClickDialogText = addOnObj.getString("onClickDialogText");
                }
                String onClickDialogIcon = null;
                if (addOnObj.has("onClickDialogIcon")) {
                    onClickDialogIcon = addOnObj.getString("onClickDialogIcon");
                }
                AddOn addOn = new AddOn(id, animationFolder, animationUrls, buyAgainDiscount, categories, conflictClasses, description, iconFolder, iconUrl, onClickUrl, onClickDialogTitle, onClickDialogText, onClickDialogIcon, position, previewFolder, previewOffUrl, previewOnUrl, thumbnailUrl, price, returnDiscount, z, backgrounds, compatibleCharacters, vopt, iapId, iapPrice);
                AddOn existAddOn = addOns.put(id, addOn);
                if (existAddOn != null) {
                    Logger.warning(TAG, "Overriding existing add-on " + existAddOn + " with " + addOn);
                }
            } catch (Exception e2) {
                Logger.error(TAG, "Cannot unmarshall add-on #" + i, (Throwable) e2);
            }
        }
        return addOns;
    }

    private static LinkedHashSet<String> unmarshallWithdrawnsInternal(Context context) throws Exception {
        LinkedHashSet<String> wds = null;
        SharedPreferences prefs = context.getSharedPreferences("prefs", 0);
        String withdrawnJson = prefs.getString(GridManager.JSON_ADDON_WITHDRAWN_LIST, null);
        if (withdrawnJson != null) {
            wds = new LinkedHashSet<>();
            JSONArray arr = new JSONArray(withdrawnJson);
            for (int i = 0; i < arr.length(); i++) {
                try {
                    String wd = arr.getString(i);
                    wds.add(wd);
                } catch (Exception e) {
                    Logger.error(TAG, "Cannot unmarshall withdrawn #" + i, (Throwable) e);
                }
            }
        }
        return wds;
    }
}
