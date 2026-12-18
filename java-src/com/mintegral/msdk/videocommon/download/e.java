package com.mintegral.msdk.videocommon.download;

import android.webkit.URLUtil;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.utils.t;
import com.outfit7.talkingtom.food.buy.FoodBuyState;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: DownLoadUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static void a(final String str, final g.b bVar) {
        try {
            if (t.a(str) || !URLUtil.isNetworkUrl(str)) {
                bVar.a("url is error");
            } else {
                f.a.a.a(new com.mintegral.msdk.base.common.e.a() { // from class: com.mintegral.msdk.videocommon.download.e.1
                    final /* synthetic */ boolean c = true;

                    /* JADX WARN: Code duplicated, block: B:102:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:106:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:111:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:115:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:21:0x007f A[Catch: Exception -> 0x00c0, TRY_LEAVE, TryCatch #11 {Exception -> 0x00c0, blocks: (B:19:0x007a, B:21:0x007f), top: B:115:0x007a }] */
                    /* JADX WARN: Code duplicated, block: B:52:0x00ce A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:53:0x00d0 A[Catch: Exception -> 0x00d4, TRY_LEAVE, TryCatch #9 {Exception -> 0x00d4, blocks: (B:51:0x00cb, B:53:0x00d0), top: B:111:0x00cb }] */
                    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
                    /* JADX WARN: Code duplicated, block: B:58:0x00db A[Catch: Throwable -> 0x00fb, TRY_ENTER, TryCatch #0 {Throwable -> 0x00fb, blocks: (B:24:0x0085, B:27:0x008b, B:29:0x008e, B:58:0x00db, B:60:0x00e1, B:62:0x00e7, B:64:0x00ef, B:66:0x00f3, B:78:0x0116, B:80:0x011a), top: B:102:0x0085 }] */
                    /* JADX WARN: Code duplicated, block: B:78:0x0116 A[Catch: Throwable -> 0x00fb, TRY_ENTER, TryCatch #0 {Throwable -> 0x00fb, blocks: (B:24:0x0085, B:27:0x008b, B:29:0x008e, B:58:0x00db, B:60:0x00e1, B:62:0x00e7, B:64:0x00ef, B:66:0x00f3, B:78:0x0116, B:80:0x011a), top: B:102:0x0085 }] */
                    /* JADX WARN: Code duplicated, block: B:80:0x011a A[Catch: Throwable -> 0x00fb, TRY_LEAVE, TryCatch #0 {Throwable -> 0x00fb, blocks: (B:24:0x0085, B:27:0x008b, B:29:0x008e, B:58:0x00db, B:60:0x00e1, B:62:0x00e7, B:64:0x00ef, B:66:0x00f3, B:78:0x0116, B:80:0x011a), top: B:102:0x0085 }] */
                    @Override // com.mintegral.msdk.base.common.e.a
                    public final void a() throws Throwable {
                        ByteArrayOutputStream byteArrayOutputStream;
                        InputStream inputStreamUrlConnectionGetInputStream;
                        byte[] byteArray;
                        String str2;
                        boolean z;
                        ByteArrayOutputStream byteArrayOutputStream2;
                        boolean z2;
                        String str3;
                        try {
                            HttpURLConnection httpURLConnection = (HttpURLConnection) MintegralNetworkBridge.urlOpenConnection(new URL(str));
                            httpURLConnection.setReadTimeout(30000);
                            httpURLConnection.setConnectTimeout(FoodBuyState.LOADING_CLIP_TIMEOUT);
                            int iHttpUrlConnectionGetResponseCode = MintegralNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                            com.mintegral.msdk.base.utils.h.a("DownLoadUtils", "response code " + iHttpUrlConnectionGetResponseCode);
                            try {
                                if (iHttpUrlConnectionGetResponseCode == 200) {
                                    inputStreamUrlConnectionGetInputStream = MintegralNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                                    try {
                                        byte[] bArr = new byte[6144];
                                        byteArrayOutputStream2 = new ByteArrayOutputStream();
                                        while (true) {
                                            try {
                                                try {
                                                    int i = inputStreamUrlConnectionGetInputStream.read(bArr);
                                                    if (i == -1) {
                                                        break;
                                                    } else {
                                                        byteArrayOutputStream2.write(bArr, 0, i);
                                                    }
                                                } catch (Exception e) {
                                                    e = e;
                                                    byteArray = null;
                                                    byteArrayOutputStream = byteArrayOutputStream2;
                                                    str2 = null;
                                                }
                                                try {
                                                    if (bVar != null) {
                                                        try {
                                                            bVar.a(e.getMessage());
                                                        } catch (Exception e2) {
                                                        }
                                                    }
                                                    com.mintegral.msdk.base.utils.h.d("DownLoadUtils", "getStringFromUrl failed " + e.getLocalizedMessage());
                                                    if (inputStreamUrlConnectionGetInputStream != null) {
                                                        try {
                                                            inputStreamUrlConnectionGetInputStream.close();
                                                        } catch (Exception e3) {
                                                            e3.printStackTrace();
                                                            z = false;
                                                        }
                                                    }
                                                    if (byteArrayOutputStream != null) {
                                                        byteArrayOutputStream.close();
                                                    }
                                                    z = false;
                                                    if (z) {
                                                        if (!z) {
                                                            if (bVar != null) {
                                                                bVar.a("content write failed");
                                                            }
                                                        } else if (bVar != null) {
                                                            bVar.a("content write failed");
                                                        }
                                                    } else {
                                                        try {
                                                            if (!this.c && byteArray != null && byteArray.length > 0) {
                                                                bVar.a(byteArray, str);
                                                            } else if (!z && t.b(str2) && str2.length() > 0 && str2.contains("<mintegralloadend></mintegralloadend>")) {
                                                                if (bVar != null) {
                                                                    bVar.a(byteArray, str);
                                                                }
                                                            } else if (bVar != null) {
                                                                bVar.a("content write failed");
                                                            }
                                                        } catch (Throwable th) {
                                                            if (MIntegralConstans.DEBUG) {
                                                                th.printStackTrace();
                                                            }
                                                            if (bVar != null) {
                                                                try {
                                                                    bVar.a(th.getMessage());
                                                                    return;
                                                                } catch (Exception e4) {
                                                                    e4.printStackTrace();
                                                                    return;
                                                                }
                                                            }
                                                            return;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    if (inputStreamUrlConnectionGetInputStream != null) {
                                                        try {
                                                            inputStreamUrlConnectionGetInputStream.close();
                                                            if (byteArrayOutputStream != null) {
                                                                byteArrayOutputStream.close();
                                                            }
                                                        } catch (Exception e5) {
                                                            e5.printStackTrace();
                                                            throw th;
                                                        }
                                                    } else if (byteArrayOutputStream != null) {
                                                        byteArrayOutputStream.close();
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                byteArrayOutputStream = byteArrayOutputStream2;
                                                if (inputStreamUrlConnectionGetInputStream != null) {
                                                    inputStreamUrlConnectionGetInputStream.close();
                                                    if (byteArrayOutputStream != null) {
                                                        byteArrayOutputStream.close();
                                                    }
                                                } else if (byteArrayOutputStream != null) {
                                                    byteArrayOutputStream.close();
                                                }
                                                throw th;
                                            }
                                        }
                                        if (byteArrayOutputStream2.toByteArray() != null) {
                                            byteArray = byteArrayOutputStream2.toByteArray();
                                            try {
                                                str3 = !this.c ? new String(byteArray) : null;
                                            } catch (Exception e6) {
                                                e = e6;
                                                byteArrayOutputStream = byteArrayOutputStream2;
                                                str2 = null;
                                            }
                                        } else {
                                            byteArray = null;
                                            str3 = null;
                                        }
                                        z2 = true;
                                        str2 = str3;
                                    } catch (Exception e7) {
                                        e = e7;
                                        byteArray = null;
                                        byteArrayOutputStream = null;
                                        str2 = null;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        byteArrayOutputStream = null;
                                        if (inputStreamUrlConnectionGetInputStream != null) {
                                            inputStreamUrlConnectionGetInputStream.close();
                                            if (byteArrayOutputStream != null) {
                                                byteArrayOutputStream.close();
                                            }
                                        } else if (byteArrayOutputStream != null) {
                                            byteArrayOutputStream.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    byteArray = null;
                                    byteArrayOutputStream2 = null;
                                    z2 = false;
                                    inputStreamUrlConnectionGetInputStream = null;
                                    str2 = null;
                                }
                                MintegralNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                if (inputStreamUrlConnectionGetInputStream != null) {
                                    try {
                                        inputStreamUrlConnectionGetInputStream.close();
                                    } catch (Exception e8) {
                                        e8.printStackTrace();
                                        z = false;
                                    }
                                }
                                if (byteArrayOutputStream2 != null) {
                                    byteArrayOutputStream2.close();
                                }
                                z = z2;
                            } catch (Exception e9) {
                                e = e9;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                if (bVar != null) {
                                    bVar.a(e.getMessage());
                                }
                                com.mintegral.msdk.base.utils.h.d("DownLoadUtils", "getStringFromUrl failed " + e.getLocalizedMessage());
                                if (inputStreamUrlConnectionGetInputStream != null) {
                                    inputStreamUrlConnectionGetInputStream.close();
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                z = false;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            byteArray = null;
                            byteArrayOutputStream = null;
                            inputStreamUrlConnectionGetInputStream = null;
                            str2 = null;
                        } catch (Throwable th5) {
                            th = th5;
                            byteArrayOutputStream = null;
                            inputStreamUrlConnectionGetInputStream = null;
                        }
                        if (z) {
                            if (!z) {
                                if (bVar != null) {
                                    bVar.a("content write failed");
                                }
                            } else if (bVar != null) {
                                bVar.a("content write failed");
                            }
                        } else if (!this.c) {
                            if (!z) {
                                if (bVar != null) {
                                    bVar.a("content write failed");
                                }
                            } else if (bVar != null) {
                                bVar.a("content write failed");
                            }
                        } else if (!z) {
                            if (bVar != null) {
                                bVar.a("content write failed");
                            }
                        } else if (bVar != null) {
                            bVar.a("content write failed");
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
