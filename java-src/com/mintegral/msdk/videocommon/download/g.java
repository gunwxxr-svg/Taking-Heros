package com.mintegral.msdk.videocommon.download;

import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: H5DownLoadManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class g {
    private static g d;
    private CopyOnWriteArrayList<String> a;
    private ConcurrentMap<String, com.mintegral.msdk.videocommon.download.b> b;
    private boolean c = false;
    private j e;
    private h f;

    /* JADX INFO: compiled from: H5DownLoadManager.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void a(String str);

        void a(String str, String str2);
    }

    /* JADX INFO: compiled from: H5DownLoadManager.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface b {
        void a(String str);

        void a(byte[] bArr, String str);
    }

    /* JADX INFO: compiled from: H5DownLoadManager.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface c {
        void a(String str);

        void a(String str, String str2);
    }

    private g() {
        try {
            this.e = j.a();
            this.f = h.a.a;
            this.a = new CopyOnWriteArrayList<>();
            this.b = new ConcurrentHashMap();
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("H5DownLoadManager", th.getMessage(), th);
        }
    }

    public static g a() {
        if (d == null) {
            synchronized (g.class) {
                if (d == null) {
                    d = new g();
                }
            }
        }
        return d;
    }

    public final String a(String str) {
        if (this.e != null) {
            return this.e.a(str);
        }
        return null;
    }

    public final void a(String str, c cVar) {
        try {
            if (TextUtils.isEmpty(this.e.a(str))) {
                if (this.b.containsKey(str)) {
                    com.mintegral.msdk.videocommon.download.b bVar = this.b.get(str);
                    if (bVar != null) {
                        bVar.a(cVar);
                    }
                } else {
                    com.mintegral.msdk.videocommon.download.b bVar2 = new com.mintegral.msdk.videocommon.download.b(this.b, this.e, cVar, str);
                    this.b.put(str, bVar2);
                    e.a(str, bVar2);
                }
            } else {
                cVar.a(str);
            }
        } catch (Exception e) {
            cVar.a("downloadzip failed", str);
            if (MIntegralConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public final void b(String str) {
        a(str, (a) null);
    }

    public final void a(final String str, final a aVar) {
        try {
            com.mintegral.msdk.base.utils.h.d("H5DownLoadManager", "download url:" + str);
            if (!this.a.contains(str)) {
                this.a.add(str);
                f.a.a.a(new com.mintegral.msdk.base.common.e.a() { // from class: com.mintegral.msdk.videocommon.download.g.1
                    @Override // com.mintegral.msdk.base.common.e.a
                    public final void a() {
                        if (TextUtils.isEmpty(g.this.f.a(str))) {
                            e.a(str, new b() { // from class: com.mintegral.msdk.videocommon.download.g.1.1
                                @Override // com.mintegral.msdk.videocommon.download.g.b
                                public final void a(byte[] bArr, String str2) {
                                    try {
                                        g.this.a.remove(str2);
                                        if (bArr != null && bArr.length > 0) {
                                            if (g.this.f.a(str2, bArr)) {
                                                if (aVar != null) {
                                                    aVar.a(str2);
                                                }
                                            } else if (aVar != null) {
                                                aVar.a(str2, "save file failed");
                                            }
                                        }
                                    } catch (Exception e) {
                                        if (MIntegralConstans.DEBUG) {
                                            e.printStackTrace();
                                        }
                                        if (aVar != null) {
                                            aVar.a(str2, e.getMessage());
                                        }
                                    }
                                }

                                @Override // com.mintegral.msdk.videocommon.download.g.b
                                public final void a(String str2) {
                                    try {
                                        g.this.a.remove(str);
                                        if (aVar != null) {
                                            aVar.a(str, str2);
                                        }
                                    } catch (Exception e) {
                                        if (MIntegralConstans.DEBUG) {
                                            e.printStackTrace();
                                        }
                                        if (aVar != null) {
                                            aVar.a(str, str2);
                                        }
                                    }
                                }
                            });
                        } else if (aVar != null) {
                            aVar.a(str);
                        }
                    }

                    @Override // com.mintegral.msdk.base.common.e.a
                    public final void b() {
                    }
                });
            }
        } catch (Throwable th) {
            if (MIntegralConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }
}
