package com.safedk.android.a;

import com.outfit7.talkingfriends.animations.DefaultSpeechAnimation;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final String a = "AwsS3UploadImage";
    private static final String b = "s3.amazonaws.com";
    private String c;
    private int d;
    private String e;
    private String f;
    private String g;
    private String h;
    private final String i;
    private String j;

    public a(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.c = str;
        this.d = i;
        this.e = str2;
        this.f = str3;
        this.i = str4;
        this.g = str5;
        this.h = str6;
        this.j = str7;
    }

    public C0188a a() {
        try {
            String str = "https://s3.amazonaws.com/" + this.c + "/";
            Logger.d(a, "About to upload image to " + str);
            Logger.d(a, "Image path: " + this.e);
            c cVar = new c(Values.POST, str, "UTF-8", this.d, new HashMap());
            File file = new File(this.e);
            cVar.a("key", this.j + "/" + this.f + DefaultSpeechAnimation.DOT_JPG);
            cVar.a("AWSAccessKeyId", this.i);
            cVar.a("acl", "public-read");
            cVar.a("Content-Type", "image/jpeg");
            cVar.a("policy", this.g);
            cVar.a("signature", this.h);
            cVar.a("x-amz-server-side-encryption", "AES256");
            cVar.a("X-Amz-Credential", this.i + "/20160620/us-east-1/s3/aws4_request");
            cVar.a("X-Amz-Algorithm", "AWS4-HMAC-SHA256");
            cVar.a("X-Amz-Date", "20160620T000000Z");
            cVar.a("file", file);
            cVar.a();
            Logger.d(a, "Image uploaded successfully");
            return new C0188a("https://" + this.c + "/" + this.j + "/" + this.f + DefaultSpeechAnimation.DOT_JPG, cVar.b());
        } catch (Throwable th) {
            Logger.e(a, "Failed to upload image file " + this.e, th);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.safedk.android.a.a$a, reason: collision with other inner class name */
    public class C0188a {
        private String b;
        private int c;

        C0188a(String str, int i) {
            this.b = str;
            this.c = i;
        }

        public String a() {
            return this.b;
        }

        public int b() {
            return this.c;
        }
    }
}
