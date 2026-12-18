package com.applovin.impl.sdk;

import android.net.Uri;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.internal.partials.AppLovinFilesBridge;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
abstract class en extends eb {
    private final ar a;
    private AppLovinAdLoadListener b;
    private final az h;
    private final Collection<Character> i;
    private final ac j;

    en(String str, ar arVar, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinSdkImpl appLovinSdkImpl) {
        super(str, appLovinSdkImpl);
        if (arVar == null) {
            throw new IllegalArgumentException("No ad specified.");
        }
        this.a = arVar;
        this.b = appLovinAdLoadListener;
        this.h = appLovinSdkImpl.getFileManager();
        this.i = d();
        this.j = new ac();
    }

    private Uri a(Uri uri, String str) {
        if (uri != null) {
            String string = uri.toString();
            if (AppLovinSdkUtils.isValidString(string)) {
                this.e.d(this.c, "Caching " + str + " image...");
                return b(string);
            }
            this.e.d(this.c, "Failed to cache " + str + " image");
        } else {
            this.e.d(this.c, "No " + str + " image to cache");
        }
        return null;
    }

    private String a(String str, String str2) {
        String strReplace = str2.replace("/", "_");
        String strQ = this.a.Q();
        if (gh.isValidString(strQ)) {
            strReplace = strQ + strReplace;
        }
        File fileA = this.h.a(strReplace, this.d.getApplicationContext(), true);
        if (fileA == null) {
            return null;
        }
        if (AppLovinFilesBridge.fileExists(fileA)) {
            this.j.b(AppLovinFilesBridge.fileLength(fileA));
            return "file://" + fileA.getAbsolutePath();
        }
        if (this.h.a(fileA, str + str2, Arrays.asList(str), this.j)) {
            return "file://" + fileA.getAbsolutePath();
        }
        return null;
    }

    private Collection<Character> d() {
        HashSet hashSet = new HashSet();
        for (char c : ((String) this.d.get(ee.aQ)).toCharArray()) {
            hashSet.add(Character.valueOf(c));
        }
        hashSet.add('\"');
        return hashSet;
    }

    Uri a(String str) {
        return a(str, this.a.P(), true);
    }

    Uri a(String str, List<String> list, boolean z) {
        try {
            if (AppLovinSdkUtils.isValidString(str)) {
                this.e.d(this.c, "Caching video " + str + "...");
                String strA = this.h.a(this.f, str, this.a.Q(), list, z, this.j);
                if (AppLovinSdkUtils.isValidString(strA)) {
                    File fileA = this.d.getFileManager().a(strA, this.f, false);
                    if (fileA != null) {
                        Uri uriFromFile = Uri.fromFile(fileA);
                        if (uriFromFile != null) {
                            this.e.d(this.c, "Finish caching video for ad #" + this.a.getAdIdNumber() + ". Updating ad with cachedVideoFilename = " + strA);
                            return uriFromFile;
                        }
                        this.e.e(this.c, "Unable to create URI from cached video file = " + fileA);
                    } else {
                        this.e.e(this.c, "Unable to cache video = " + str + "Video file was missing or null - please make sure your app has the WRITE_EXTERNAL_STORAGE permission!");
                    }
                } else if (((Boolean) this.d.get(ee.L)).booleanValue()) {
                    this.e.e(this.c, "Failed to cache video");
                    gh.a(this.b, this.a.t(), -202, this.d);
                    this.b = null;
                } else {
                    this.e.e(this.c, "Failed to cache video, but not failing ad load");
                }
            }
        } catch (Exception e) {
            this.e.e(this.c, "Encountered exception while attempting to cache video.", e);
        }
        return null;
    }

    String a(String str, List<String> list) {
        return c(str, list, true);
    }

    protected void a(s sVar) {
        f.a(this.j, sVar, this.d);
    }

    Uri b(String str) {
        return b(str, this.a.P(), true);
    }

    Uri b(String str, List<String> list, boolean z) {
        try {
            String strA = this.h.a(this.f, str, this.a.Q(), list, z, this.j);
            if (AppLovinSdkUtils.isValidString(strA)) {
                File fileA = this.d.getFileManager().a(strA, this.f, false);
                if (fileA != null) {
                    Uri uriFromFile = Uri.fromFile(fileA);
                    if (uriFromFile != null) {
                        return uriFromFile;
                    }
                    this.e.e(this.c, "Unable to extract Uri from image file");
                } else {
                    this.e.e(this.c, "Unable to retrieve File from cached image filename = " + strA);
                }
            }
        } catch (MalformedURLException e) {
            this.e.e(this.c, "Failed to cache image at url = " + str, e);
        }
        return null;
    }

    protected String b(String str, List<String> list) {
        if (!gh.isValidString(str)) {
            return str;
        }
        if (!((Boolean) this.d.get(ee.K)).booleanValue()) {
            this.e.d(this.c, "Resource caching is disabled, skipping cache...");
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        for (String str2 : list) {
            int i = 0;
            int iIndexOf = 0;
            while (iIndexOf < sb.length() && (iIndexOf = sb.indexOf(str2, i)) != -1) {
                int length = sb.length();
                i = iIndexOf;
                while (!this.i.contains(Character.valueOf(sb.charAt(i))) && i < length) {
                    i++;
                }
                if (i <= iIndexOf || i == length) {
                    this.e.e(this.c, "Unable to cache resource; ad HTML is invalid.");
                    return str;
                }
                String strSubstring = sb.substring(str2.length() + iIndexOf, i);
                if (gh.isValidString(strSubstring)) {
                    String strA = a(str2, strSubstring);
                    if (strA != null) {
                        sb.replace(iIndexOf, i, strA);
                        this.j.c();
                    } else {
                        this.j.d();
                    }
                } else {
                    this.e.d(this.c, "Skip caching of non-resource " + strSubstring);
                }
            }
        }
        return sb.toString();
    }

    void b() {
        this.e.d(this.c, "Caching mute images...");
        Uri uriA = a(this.a.ap(), "mute");
        if (uriA != null) {
            this.a.b(uriA);
        }
        Uri uriA2 = a(this.a.aq(), "unmute");
        if (uriA2 != null) {
            this.a.c(uriA2);
        }
        this.e.d(this.c, "Ad updated with muteImageFilename = " + this.a.ap() + ", unmuteImageFilename = " + this.a.aq());
    }

    String c(String str) {
        String str2 = null;
        if (gh.isValidString(str)) {
            AtomicReference atomicReference = new AtomicReference(null);
            this.d.getConnectionManager().a(str, new eo(this, atomicReference, str));
            str2 = (String) atomicReference.get();
            if (str2 != null) {
                this.j.b(str2.length());
            }
        }
        return str2;
    }

    String c(String str, List<String> list, boolean z) throws Throwable {
        if (!gh.isValidString(str)) {
            return null;
        }
        Uri uri = Uri.parse(str);
        if (uri == null) {
            this.e.d(this.c, "Nothing to cache, skipping...");
            return null;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (gh.isValidString(this.a.Q())) {
            lastPathSegment = this.a.Q() + lastPathSegment;
        }
        File fileA = this.h.a(lastPathSegment, this.f, true);
        ByteArrayOutputStream byteArrayOutputStreamA = (fileA == null || !AppLovinFilesBridge.fileExists(fileA)) ? null : this.h.a(fileA);
        if (byteArrayOutputStreamA == null) {
            byteArrayOutputStreamA = this.h.a(str, list, z);
            if (byteArrayOutputStreamA != null) {
                this.h.a(byteArrayOutputStreamA, fileA);
                this.j.a(byteArrayOutputStreamA.size());
            }
        } else {
            this.j.b(byteArrayOutputStreamA.size());
        }
        try {
            return byteArrayOutputStreamA.toString("UTF-8");
        } catch (UnsupportedEncodingException e) {
            this.e.e(this.c, "UTF-8 encoding not supported.", e);
            return null;
        } catch (Throwable th) {
            this.e.e(this.c, "String resource at " + str + " failed to load.", th);
            return null;
        }
    }

    void c() {
        if (this.b != null) {
            this.d.getLogger().d(a(), "Rendered new ad:" + this.a);
            this.b.adReceived(this.a);
            this.b = null;
        }
    }
}
