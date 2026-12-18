package com.mintegral.msdk.base.common.net;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import java.io.IOException;
import java.lang.ref.WeakReference;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.ParseException;
import org.apache.http.util.EntityUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CommonBaseResponseHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d<T> implements g {
    private boolean a;
    private a b;
    private long c;
    private String d;

    public abstract void a(int i);

    public abstract void a(T t);

    public d() {
        this("UTF-8");
    }

    private d(String str) {
        if (TextUtils.isEmpty(str)) {
            this.d = "UTF-8";
        } else {
            this.d = str;
        }
    }

    public void a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(Message message) {
        Object[] objArr = (Object[]) message.obj;
        switch (message.what) {
            case 100:
                a();
                break;
            case 101:
                a(objArr[1]);
                break;
            case 102:
                a(((Integer) objArr[0]).intValue());
                break;
            case 104:
                ((Integer) objArr[0]).intValue();
                break;
            case 106:
                ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).intValue();
                break;
            case 107:
                ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).intValue();
                break;
        }
    }

    private void b(Message message) {
        if (!this.a) {
            a(message);
        } else if (!Thread.currentThread().isInterrupted() && Thread.currentThread().isAlive()) {
            this.b.sendMessage(message);
        }
    }

    private Message a(int i, Object... objArr) {
        Message message;
        if (this.a) {
            message = Message.obtain(this.b);
        } else {
            message = new Message();
        }
        message.what = i;
        message.obj = objArr;
        return message;
    }

    @Override // com.mintegral.msdk.base.common.net.g
    public final void b() {
        b(a(100, new Object[0]));
    }

    @Override // com.mintegral.msdk.base.common.net.g
    public final void a(Header[] headerArr, Object obj) {
        b(a(101, headerArr, obj));
    }

    @Override // com.mintegral.msdk.base.common.net.g
    public final void b(int i) {
        b(a(102, Integer.valueOf(i)));
    }

    @Override // com.mintegral.msdk.base.common.net.g
    public final void c() {
        b(a(103, new Object[0]));
    }

    @Override // com.mintegral.msdk.base.common.net.g
    public final void a(int i, Exception exc) {
        b(a(104, Integer.valueOf(i), exc));
    }

    @Override // com.mintegral.msdk.base.common.net.g
    public final void d() {
        b(a(105, new Object[0]));
    }

    @Override // com.mintegral.msdk.base.common.net.g
    public final void a(int i, int i2) {
        if (i2 > 0 && i >= 0 && System.currentTimeMillis() - this.c >= 1000) {
            this.c = System.currentTimeMillis();
            b(a(106, Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    final void e() {
        this.b = new a(this);
        this.a = true;
    }

    protected final String c(HttpEntity httpEntity) throws ParseException, IOException {
        return EntityUtils.toString(httpEntity, this.d);
    }

    protected JSONObject a(HttpEntity httpEntity) throws ParseException, JSONException, IOException {
        String strC;
        String str = "";
        try {
            strC = c(httpEntity);
            try {
                return new JSONObject(strC);
            } catch (Exception e) {
                str = strC;
                com.mintegral.msdk.base.utils.h.d("BaseResponseHandler", "wrong json  : " + str);
                return null;
            } catch (Throwable th) {
                com.mintegral.msdk.base.utils.h.d("BaseResponseHandler", "wrong json : " + strC);
                return null;
            }
        } catch (Exception e2) {
        } catch (Throwable th2) {
            strC = "";
        }
    }

    protected final JSONArray d(HttpEntity httpEntity) throws ParseException, JSONException, IOException {
        return new JSONArray(c(httpEntity));
    }

    /* JADX INFO: compiled from: CommonBaseResponseHandler.java */
    /* JADX INFO: loaded from: classes4.dex */
    private static class a extends Handler {
        private WeakReference<d<?>> a;

        a(d<?> dVar) {
            this.a = new WeakReference<>(dVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            d<?> dVar = this.a.get();
            if (dVar != null) {
                dVar.a(message);
            }
        }
    }

    public static String c(int i) {
        if (i == 2) {
            return "Network error,I/O exception";
        }
        if (i == 3) {
            return "Network error,timeout exception";
        }
        if (i == 5) {
            return "Network unknown error";
        }
        if (i == 4) {
            return "Network error,please use 3gnet and retry";
        }
        if (i == -2) {
            return "Network is canceled";
        }
        if (i == 6) {
            return "Network error，https is not work,please check your phone time";
        }
        if (i == 7) {
            return "Network error,please check";
        }
        if (i != 8) {
            return "Network error,Load failed";
        }
        return "The server returns an exception";
    }
}
