package com.inmobi.signals.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.inmobi.commons.core.utilities.e;
import com.inmobi.signals.p;
import com.inmobi.signals.q;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.FetchConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: compiled from: CellularInfoUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(17)
public class c {
    private static final String a = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/a/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/a/c;-><clinit>()V");
            safedk_c_clinit_4cd52f2522d34f0c0e95979fa13b8248();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/a/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_4cd52f2522d34f0c0e95979fa13b8248() {
        a = c.class.getSimpleName();
    }

    public static Map<String, String> a() {
        HashMap map = new HashMap();
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB == null) {
            return map;
        }
        q.b bVar = p.a().a.a;
        if (!(bVar.n && bVar.a)) {
            return map;
        }
        int i = p.a().a.a.m;
        boolean zA = a(i, 2);
        boolean zA2 = a(i, 1);
        a aVar = new a();
        TelephonyManager telephonyManager = (TelephonyManager) contextB.getSystemService("phone");
        if (!zA) {
            int[] iArrA = a(telephonyManager.getNetworkOperator());
            aVar.a = iArrA[0];
            aVar.b = iArrA[1];
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (networkCountryIso != null) {
                aVar.e = networkCountryIso.toLowerCase(Locale.ENGLISH);
            }
        }
        if (!zA2) {
            int[] iArrA2 = a(telephonyManager.getSimOperator());
            aVar.c = iArrA2[0];
            aVar.d = iArrA2[1];
        }
        map.put("s-ho", (aVar.c == -1 && aVar.d == -1) ? null : aVar.c + "_" + aVar.d);
        map.put("s-co", (aVar.a == -1 && aVar.b == -1) ? null : aVar.a + "_" + aVar.b);
        map.put("s-iso", aVar.e);
        return map;
    }

    private static boolean a(int i, int i2) {
        return (i & i2) == i2;
    }

    private static int[] a(String str) {
        int[] iArr = {-1, -1};
        if (str != null && !str.equals("")) {
            try {
                int i = Integer.parseInt(str.substring(0, 3));
                int i2 = Integer.parseInt(str.substring(3));
                iArr[0] = i;
                iArr[1] = i2;
            } catch (IndexOutOfBoundsException e) {
            } catch (NumberFormatException e2) {
            }
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dc  */
    public static Map<String, String> b() {
        boolean z;
        Context contextB;
        CellLocation cellLocation;
        List<CellInfo> allCellInfo;
        b bVar = null;
        q.b bVar2 = p.a().a.a;
        if (bVar2.p && bVar2.a) {
            Context contextB2 = com.inmobi.commons.a.a.b();
            if (contextB2 == null) {
                z = false;
            } else {
                boolean z2 = e.a(contextB2, "signals", "android.permission.ACCESS_COARSE_LOCATION");
                boolean z3 = e.a(contextB2, "signals", "android.permission.ACCESS_FINE_LOCATION");
                if (z2 || z3) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z && (contextB = com.inmobi.commons.a.a.b()) != null) {
                TelephonyManager telephonyManager = (TelephonyManager) contextB.getSystemService("phone");
                int[] iArrA = a(telephonyManager.getNetworkOperator());
                String strValueOf = String.valueOf(iArrA[0]);
                String strValueOf2 = String.valueOf(iArrA[1]);
                if (Build.VERSION.SDK_INT >= 17 && (allCellInfo = telephonyManager.getAllCellInfo()) != null) {
                    CellInfo cellInfo = null;
                    for (int i = 0; i < allCellInfo.size(); i++) {
                        cellInfo = allCellInfo.get(i);
                        if (cellInfo.isRegistered()) {
                            break;
                        }
                    }
                    if (cellInfo != null) {
                        bVar = new b(cellInfo, strValueOf, strValueOf2, telephonyManager.getNetworkType());
                    } else {
                        cellLocation = telephonyManager.getCellLocation();
                        if (cellLocation != null) {
                            bVar = new b();
                            if (cellLocation instanceof CdmaCellLocation) {
                                CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                                bVar.b = Integer.MAX_VALUE;
                                bVar.c = telephonyManager.getNetworkType();
                                bVar.a = b.a(strValueOf, cdmaCellLocation.getSystemId(), cdmaCellLocation.getNetworkId(), cdmaCellLocation.getBaseStationId());
                            } else {
                                GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                                bVar.b = Integer.MAX_VALUE;
                                bVar.c = telephonyManager.getNetworkType();
                                bVar.a = b.a(strValueOf, strValueOf2, gsmCellLocation.getLac(), gsmCellLocation.getCid(), gsmCellLocation.getPsc(), Integer.MAX_VALUE);
                            }
                        }
                    }
                } else {
                    cellLocation = telephonyManager.getCellLocation();
                    if (cellLocation != null && iArrA[0] != -1) {
                        bVar = new b();
                        if (cellLocation instanceof CdmaCellLocation) {
                            CdmaCellLocation cdmaCellLocation2 = (CdmaCellLocation) cellLocation;
                            bVar.b = Integer.MAX_VALUE;
                            bVar.c = telephonyManager.getNetworkType();
                            bVar.a = b.a(strValueOf, cdmaCellLocation2.getSystemId(), cdmaCellLocation2.getNetworkId(), cdmaCellLocation2.getBaseStationId());
                        } else {
                            GsmCellLocation gsmCellLocation2 = (GsmCellLocation) cellLocation;
                            bVar.b = Integer.MAX_VALUE;
                            bVar.c = telephonyManager.getNetworkType();
                            bVar.a = b.a(strValueOf, strValueOf2, gsmCellLocation2.getLac(), gsmCellLocation2.getCid(), gsmCellLocation2.getPsc(), Integer.MAX_VALUE);
                        }
                    }
                }
            }
        }
        HashMap map = new HashMap();
        if (bVar != null) {
            map.put("c-sc", bVar.a().toString());
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[ADDED_TO_REGION, REMOVE] */
    public static Map<String, String> c() {
        ArrayList arrayList;
        Context contextB;
        boolean z;
        List<CellInfo> allCellInfo;
        if (com.inmobi.commons.a.a.a()) {
            if (!(com.inmobi.commons.a.a.a() && e.a(com.inmobi.commons.a.a.b(), "signals", "android.permission.ACCESS_COARSE_LOCATION"))) {
                arrayList = new ArrayList();
            } else {
                q.b bVar = p.a().a.a;
                if ((bVar.o && bVar.a) && (contextB = com.inmobi.commons.a.a.b()) != null) {
                    TelephonyManager telephonyManager = (TelephonyManager) contextB.getSystemService("phone");
                    ArrayList arrayList2 = new ArrayList();
                    int[] iArrA = a(telephonyManager.getNetworkOperator());
                    String strValueOf = String.valueOf(iArrA[0]);
                    String strValueOf2 = String.valueOf(iArrA[1]);
                    if (Build.VERSION.SDK_INT >= 17 && (allCellInfo = telephonyManager.getAllCellInfo()) != null) {
                        for (CellInfo cellInfo : allCellInfo) {
                            if (!cellInfo.isRegistered()) {
                                arrayList2.add(new b(cellInfo, strValueOf, strValueOf2, telephonyManager.getNetworkType()));
                            }
                        }
                        arrayList = arrayList2;
                    } else {
                        List neighboringCellInfo = telephonyManager.getNeighboringCellInfo();
                        if (neighboringCellInfo == null || neighboringCellInfo.isEmpty()) {
                            arrayList = new ArrayList();
                        } else {
                            Iterator it = neighboringCellInfo.iterator();
                            if (it.hasNext()) {
                                NeighboringCellInfo neighboringCellInfo2 = (NeighboringCellInfo) it.next();
                                b bVar2 = new b();
                                int networkType = neighboringCellInfo2.getNetworkType();
                                bVar2.c = networkType;
                                if (neighboringCellInfo2.getRssi() != 99) {
                                    switch (networkType) {
                                        case 3:
                                        case 8:
                                        case 9:
                                        case 10:
                                        case 15:
                                            z = true;
                                            break;
                                        default:
                                            z = false;
                                            break;
                                    }
                                    if (z) {
                                        bVar2.b = neighboringCellInfo2.getRssi() + FetchConst.ERROR_BAD_REQUEST;
                                    } else {
                                        bVar2.b = (neighboringCellInfo2.getRssi() * 2) + FetchConst.ERROR_REQUEST_ALREADY_EXIST;
                                    }
                                } else {
                                    bVar2.b = Integer.MAX_VALUE;
                                }
                                bVar2.a = b.a(strValueOf, strValueOf2, neighboringCellInfo2.getLac(), neighboringCellInfo2.getCid(), -1, Integer.MAX_VALUE);
                                arrayList2.add(bVar2);
                                arrayList = arrayList2;
                            } else {
                                arrayList = new ArrayList();
                            }
                        }
                    }
                } else {
                    arrayList = new ArrayList();
                }
            }
        } else {
            arrayList = new ArrayList();
        }
        HashMap map = new HashMap();
        if (!arrayList.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(((b) arrayList.get(arrayList.size() - 1)).a());
            map.put("v-sc", jSONArray.toString());
        }
        return map;
    }
}
