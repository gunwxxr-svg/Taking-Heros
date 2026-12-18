package com.outfit7.talkingfriends.gui.view.sharinglist;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Pair;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.repackaged.com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SharingListObject {
    private String groupID;
    private LinkedList<String> packageNames = new LinkedList<>();
    private LinkedList<String> parameters = new LinkedList<>();
    private static final String TAG = SharingListObject.class.getSimpleName();
    public static final String HARDCODED_GALLERY = "GALLERY";
    public static final String HARDCODED_MMS = "MMS";
    public static final String[] IMAGE_SHARING_PACKAGES = {HARDCODED_GALLERY, "GMAIL:com.google.android.gm", "MAIL:com.android.email", "MAIL:com.htc.android.mail", "MAIL:com.amazon.email", "MAIL:com.motorola.blur.email", "FB:com.facebook.katana", "TW:com.twitter.android", "GPLUS:com.google.android.apps.plus", "WA:com.whatsapp", "KT:com.kakao.talk", "CYW:com.btb.minihompy", "SW:com.sina.weibo", "TC:com.tencent.WBlog", "VR:com.viber.voip", "QZ:com.qzone", "MMS:com.android.mms", "MMS:com.sonyericsson.conversations", "MMS:com.motorola.blur.conversations", "MMS:com.motorola.messaging", "MMS:com.sec.android.mms.kor", "MMS:com.sec.mms", HARDCODED_MMS};
    public static final String[] IMAGE_SHARING_ICONS_PACKAGES = {"FB:com.facebook.katana", "TW:com.twitter.android", "GPLUS:com.google.android.apps.plus", "WA:com.whatsapp", "KT:com.kakao.talk", "CYW:com.btb.minihompy", "SW:com.sina.weibo", "TC:com.tencent.WBlog", "QZ:com.qzone", "GMAIL:com.google.android.gm", "MAIL:com.android.email", "MAIL:com.htc.android.mail", "MAIL:com.amazon.email", "MAIL:com.motorola.blur.email", "VR:com.viber.voip", HARDCODED_GALLERY};
    public static final String HARDCODED_RINGTONE = "RINGTONE";
    private static final String[] VIDEO_SHARING_PACKAGES = {HARDCODED_GALLERY, "GMAIL:com.google.android.gm", "MAIL:com.android.email", "MAIL:com.htc.android.mail", "MAIL:com.amazon.email", "MAIL:com.motorola.blur.email", "MMS:com.android.mms", "MMS:com.sonyericsson.conversations", "MMS:com.motorola.blur.conversations", "MMS:com.motorola.messaging", "MMS:com.sec.android.mms.kor", HARDCODED_MMS, HARDCODED_RINGTONE, "FBMSGR:com.facebook.orca", "WA:com.whatsapp", "KT:com.kakao.talk", "YK:com.youku.phone", "YK:com.youku.phone.samsung.market", "TW:com.seesmic.pro", "TW:com.seesmic", "TW:com.twidroid", "TW:jp.r246.twicca", "TW:com.twitvid.android", "VR:com.viber.voip", "FB:com.facebook.katana", "YT:com.google.android.youtube", "GPLUS:com.google.android.apps.plus"};
    private static final String[] LINK_SHARING_PACKAGES = {"GMAIL:com.google.android.gm", "MAIL:com.android.email", "MAIL:com.htc.android.mail", "MAIL:com.amazon.email", "MAIL:com.motorola.blur.email", "FB:com.facebook.katana", "TW:com.twitter.android", "TW:com.seesmic.pro", "TW:com.seesmic", "TW:com.twidroid", "TW:jp.r246.twicca", "TW:com.twitvid.android", "GPLUS:com.google.android.apps.plus", "KT:com.kakao.talk", "CYW:com.btb.minihompy", "RR:com.renren.mobile.android", "WA:com.whatsapp"};
    private static final String[] INVITE_SHARING_PACKAGES = {"MMS:com.android.mms", "MMS:com.sonyericsson.conversations", "MMS:com.motorola.blur.conversations", "MMS:com.motorola.messaging", "MMS:com.sec.android.mms.kor", "FB:com.facebook.katana", "TW:com.twitter.android", "TW:com.seesmic.pro", "TW:com.seesmic", "TW:com.twidroid", "TW:jp.r246.twicca", "TW:com.twitvid.android", "GPLUS:com.google.android.apps.plus", "KT:com.kakao.talk", "SW:com.sina.weibo", "WC:com.tencent.mm", "TC:com.tencent.WBlog", "QZ:com.qzone", "RR:com.renren.mobile.android", "CYW:com.btb.minihompy", "WA:com.whatsapp", "GMAIL:com.google.android.gm", "MAIL:com.android.email", "MAIL:com.htc.android.mail", "MAIL:com.amazon.email", "MAIL:com.motorola.blur.email"};

    public SharingListObject(String groupID) {
        this.groupID = groupID;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003d  */
    public static LinkedList<SharingListObject> parseInput(String[] lines) {
        String groupID;
        LinkedList<SharingListObject> returnList = new LinkedList<>();
        for (String line : lines) {
            String[] split = line.split(":");
            String packageName = null;
            String parameter = null;
            switch (split.length) {
                case 1:
                    groupID = split[0];
                    break;
                case 2:
                    groupID = split[0];
                    packageName = split[1];
                    break;
                case 3:
                    parameter = split[2];
                    groupID = split[0];
                    if (split[1] != null && !split[1].equals("")) {
                        packageName = split[1];
                    }
                    break;
                default:
                    continue;
                    break;
            }
            SharingListObject tempSharingListObject = null;
            for (SharingListObject sharingListObject : returnList) {
                if (sharingListObject.getGroupID().equalsIgnoreCase(groupID)) {
                    tempSharingListObject = sharingListObject;
                    if (tempSharingListObject == null) {
                        tempSharingListObject = new SharingListObject(groupID);
                    }
                    tempSharingListObject.addPackageName(packageName);
                    tempSharingListObject.addParameter(parameter);
                    returnList.add(tempSharingListObject);
                }
            }
            if (tempSharingListObject == null) {
                tempSharingListObject = new SharingListObject(groupID);
            }
            tempSharingListObject.addPackageName(packageName);
            tempSharingListObject.addParameter(parameter);
            returnList.add(tempSharingListObject);
        }
        return returnList;
    }

    public static LinkedList<SharingListObject> getImageListFromGridDataOrUseFallback(SharedPreferences preferences) {
        return getListFromGridDataOrUseFallback(preferences, GridManager.JSON_IMAGE_SHARING_LIST, IMAGE_SHARING_PACKAGES);
    }

    public static LinkedList<SharingListObject> getImageIconsListFromGridDataOrUseFallback(SharedPreferences preferences) {
        return getListFromGridDataOrUseFallback(preferences, GridManager.JSON_IMAGE_SHARING_LIST, IMAGE_SHARING_ICONS_PACKAGES);
    }

    public static LinkedList<SharingListObject> getVideoListFromGridDataOrUseFallback(SharedPreferences preferences) {
        return getListFromGridDataOrUseFallback(preferences, GridManager.JSON_VIDEO_SHARING_LIST, VIDEO_SHARING_PACKAGES);
    }

    public static LinkedList<SharingListObject> getLinksListFromGridDataOrUseFallback(SharedPreferences preferences) {
        return getListFromGridDataOrUseFallback(preferences, GridManager.JSON_LINK_SHARING_LIST, LINK_SHARING_PACKAGES);
    }

    public static LinkedList<SharingListObject> getInviteListFromGridDataOrUseFallback(SharedPreferences preferences) {
        return getListFromGridDataOrUseFallback(preferences, GridManager.JSON_INVITE_SHARING_LIST, INVITE_SHARING_PACKAGES);
    }

    public static LinkedList<SharingListObject> getListFromGridDataOrUseFallback(SharedPreferences preferences, String jsonListID, String[] fallbackList) {
        LinkedList<SharingListObject> input;
        try {
            Gson gson = new Gson();
            String[] strings = (String[]) gson.fromJson(preferences.getString(jsonListID, null), String[].class);
            if (strings == null) {
                input = parseInput(fallbackList);
            } else {
                input = parseInput(strings);
            }
            return input;
        } catch (Exception e) {
            Logger.error(TAG, "", (Throwable) e);
            return parseInput(fallbackList);
        }
    }

    public static LinkedHashMap<Pair<String, String>, ResolveInfo> filterByIntent(LinkedList<SharingListObject> sharingListObjects, Intent sendIntent, PackageManager packageManager) {
        List<ResolveInfo> intentsList = packageManager.queryIntentActivities(sendIntent, 0);
        return filterByIntentsList(sharingListObjects, intentsList);
    }

    public static LinkedHashMap<Pair<String, String>, ResolveInfo> filterByIntentsList(LinkedList<SharingListObject> sharingListObjects, List<ResolveInfo> intentsList) {
        LinkedHashMap<Pair<String, String>, ResolveInfo> linkedHashMap = new LinkedHashMap<>();
        LinkedList<String> skipGroupIDs = new LinkedList<>();
        for (SharingListObject sharingListObject : sharingListObjects) {
            if (!skipGroupIDs.contains(sharingListObject.getGroupID()) && (sharingListObject.getGroupID() != null || !sharingListObject.getGroupID().equals(""))) {
                for (int i = 0; i < sharingListObject.getPackageNames().size(); i++) {
                    String packageName = sharingListObject.getPackageNames().get(i);
                    String params = sharingListObject.getParameters().get(i);
                    if (params == null) {
                        params = "";
                    }
                    for (ResolveInfo info : intentsList) {
                        if (packageName == null) {
                            Pair<String, String> pair = new Pair<>(sharingListObject.getGroupID(), params);
                            linkedHashMap.put(pair, null);
                            skipGroupIDs.add(sharingListObject.getGroupID());
                            break;
                        }
                        if (packageName.equalsIgnoreCase(info.activityInfo.packageName)) {
                            Pair<String, String> pair2 = new Pair<>(sharingListObject.getGroupID(), params);
                            linkedHashMap.put(pair2, info);
                            skipGroupIDs.add(sharingListObject.getGroupID());
                            break;
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static boolean isHardcodedID(String line) {
        return line.split(":").length == 1;
    }

    public static LinkedList<SharingListObject> getTestList() {
        return parseInput(VIDEO_SHARING_PACKAGES);
    }

    public void addPackageName(String packageName) {
        this.packageNames.add(packageName);
    }

    public void addParameter(String parameter) {
        this.parameters.add(parameter);
    }

    public String getGroupID() {
        return this.groupID;
    }

    public void setGroupID(String groupID) {
        this.groupID = groupID;
    }

    public LinkedList<String> getPackageNames() {
        return this.packageNames;
    }

    public void setPackageNames(LinkedList<String> packageNames) {
        this.packageNames = packageNames;
    }

    public LinkedList<String> getParameters() {
        return this.parameters;
    }

    public void setParameters(LinkedList<String> parameters) {
        this.parameters = parameters;
    }
}
