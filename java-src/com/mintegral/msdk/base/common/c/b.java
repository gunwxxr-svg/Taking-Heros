package com.mintegral.msdk.base.common.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.k;
import com.mintegral.msdk.base.utils.l;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: CommonImageLoader.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static b a;
    private com.mintegral.msdk.base.common.e.b b;
    private LinkedHashMap<String, List<c>> d = new LinkedHashMap<>();
    private Handler e = new Handler(Looper.getMainLooper()) { // from class: com.mintegral.msdk.base.common.c.b.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                if (message.what == 1) {
                    String string = message.getData().getString("message_key");
                    Bitmap bitmapA = a.a(message.getData().getString("message_bitmap"));
                    b.this.a(string, bitmapA);
                    LinkedList<c> linkedList = (LinkedList) b.this.d.get(string);
                    if (linkedList != null) {
                        for (c cVar : linkedList) {
                            if (cVar != null) {
                                cVar.onSuccessLoad(bitmapA, string);
                            }
                        }
                    }
                    b.this.d.remove(string);
                    return;
                }
                if (message.what == 2) {
                    String string2 = message.getData().getString("message_key");
                    String string3 = message.getData().getString("message_message");
                    LinkedList<c> linkedList2 = (LinkedList) b.this.d.get(string2);
                    if (linkedList2 != null) {
                        for (c cVar2 : linkedList2) {
                            if (cVar2 != null) {
                                cVar2.onFailedLoad(string3, string2);
                            }
                        }
                    }
                    b.this.d.remove(string2);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };
    private com.mintegral.msdk.base.common.a.b<String, Bitmap> c = new com.mintegral.msdk.base.common.a.a(((int) Runtime.getRuntime().maxMemory()) / 5);

    public final void a(String str, Bitmap bitmap) {
        if (c(str) == null && bitmap != null) {
            this.c.a(str, bitmap);
        }
    }

    private Bitmap c(String str) {
        return this.c.a(str);
    }

    private b(Context context) {
        this.b = new com.mintegral.msdk.base.common.e.b(context);
    }

    public static b a(Context context) {
        if (a == null) {
            a = new b(context);
        }
        return a;
    }

    public final void a() {
        this.c.a();
        if (this.d != null) {
            this.d.clear();
        }
    }

    public static void b() {
        a.c();
    }

    public final void a(String str, c cVar) {
        String strA = k.a(str);
        if (!l.a(str) && !l.a(str) && !l.a(strA)) {
            File file = new File(strA);
            Bitmap bitmapC = c(str);
            if (bitmapC != null && !bitmapC.isRecycled()) {
                cVar.onSuccessLoad(bitmapC, str);
                return;
            }
            if (MintegralFilesBridge.fileExists(file)) {
                Bitmap bitmapA = a.a(strA);
                if (bitmapA != null && !bitmapA.isRecycled()) {
                    h.a("ImageLoader", "url image [" + str + "] is downloaded, save by file [" + strA + Constants.RequestParameters.RIGHT_BRACKETS);
                    a(str, bitmapA);
                    cVar.onSuccessLoad(bitmapA, str);
                    return;
                }
                a(str, str, strA, true, cVar);
                return;
            }
            a(str, str, strA, false, cVar);
        }
    }

    public final Bitmap a(String str) {
        Bitmap bitmapA;
        if (l.a(str)) {
            return null;
        }
        String strA = k.a(str);
        File file = new File(strA);
        if (c(str) != null) {
            return c(str);
        }
        if (!MintegralFilesBridge.fileExists(file) || (bitmapA = a.a(strA)) == null) {
            return null;
        }
        a(str, bitmapA);
        return bitmapA;
    }

    public final boolean b(String str) {
        if (l.a(str)) {
            return false;
        }
        return c(str) != null || MintegralFilesBridge.fileExists(new File(k.a(str)));
    }

    private void a(String str, String str2, String str3, boolean z, c cVar) {
        if (!this.d.containsKey(str2)) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(cVar);
            this.d.put(str2, linkedList);
            d.a aVar = new d.a() { // from class: com.mintegral.msdk.base.common.c.b.2
                @Override // com.mintegral.msdk.base.common.c.d.a
                public final void a(String str4, String str5) {
                    Message messageObtainMessage = b.this.e.obtainMessage();
                    messageObtainMessage.what = 1;
                    Bundle bundle = new Bundle();
                    bundle.putString("message_key", str4);
                    bundle.putString("message_bitmap", str5);
                    messageObtainMessage.setData(bundle);
                    b.this.e.sendMessage(messageObtainMessage);
                }

                @Override // com.mintegral.msdk.base.common.c.d.a
                public final void b(String str4, String str5) {
                    Message messageObtainMessage = b.this.e.obtainMessage();
                    messageObtainMessage.what = 2;
                    Bundle bundle = new Bundle();
                    bundle.putString("message_key", str4);
                    bundle.putString("message_message", str5);
                    messageObtainMessage.setData(bundle);
                    b.this.e.sendMessage(messageObtainMessage);
                }
            };
            d dVar = new d(str, str2, str3);
            dVar.a(z);
            dVar.a(aVar);
            this.b.b(dVar);
            return;
        }
        LinkedList linkedList2 = (LinkedList) this.d.get(str2);
        if (linkedList2 != null && !linkedList2.contains(cVar)) {
            linkedList2.add(cVar);
        }
        h.a("ImageLoader", "loading:" + str2);
    }

    public final void c() {
        if (this.c != null) {
            this.c.a();
        }
    }
}
