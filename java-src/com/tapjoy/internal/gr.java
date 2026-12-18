package com.tapjoy.internal;

import com.applovin.sdk.AppLovinEventParameters;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.mopub.common.AdType;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import mf.org.apache.xerces.impl.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class gr {
    public static String a(ed edVar) {
        bm bmVarB = new bm().c().a("sdk").b(edVar.t).a("os_name").b(edVar.k).a("os_ver").b(edVar.l).a("device_id").b(edVar.h).a("device_maker").b(edVar.i).a(ApiHelperImpl.PARAM_DEVICE_MODEL).b(edVar.j).a(TapjoyConstants.TJC_PACKAGE_ID).b(edVar.r).a(TapjoyConstants.TJC_PACKAGE_SIGN).b(edVar.s).a(Constants.LOCALE_PROPERTY).b(edVar.p).a("timezone").b(edVar.q);
        if (edVar.m != null) {
            bmVarB.a(TapjoyConstants.TJC_DEVICE_DISPLAY_DENSITY).a((Number) edVar.m);
        }
        if (edVar.n != null) {
            bmVarB.a(TapjoyConstants.TJC_DEVICE_DISPLAY_WIDTH).a((Number) edVar.n);
        }
        if (edVar.o != null) {
            bmVarB.a(TapjoyConstants.TJC_DEVICE_DISPLAY_HEIGHT).a((Number) edVar.o);
        }
        if (edVar.g != null) {
            bmVarB.a("mac").b(edVar.g);
        }
        if (edVar.u != null) {
            bmVarB.a(TapjoyConstants.TJC_DEVICE_COUNTRY_SIM).b(edVar.u);
        }
        if (edVar.v != null) {
            bmVarB.a("country_net").b(edVar.v);
        }
        if (edVar.w != null) {
            bmVarB.a("imei").b(edVar.w);
        }
        return bmVarB.d().toString();
    }

    public static String a(dx dxVar) {
        bm bmVarC = new bm().c();
        if (dxVar.e != null) {
            bmVarC.a(TapjoyConstants.TJC_PACKAGE_VERSION).b(dxVar.e);
        }
        if (dxVar.f != null) {
            bmVarC.a(TapjoyConstants.TJC_PACKAGE_REVISION).a((Number) dxVar.f);
        }
        if (dxVar.g != null) {
            bmVarC.a("data_ver").b(dxVar.g);
        }
        if (dxVar.h != null) {
            bmVarC.a(TapjoyConstants.TJC_INSTALLER).b(dxVar.h);
        }
        if (dxVar.i != null) {
            bmVarC.a("store").b(dxVar.i);
        }
        return bmVarC.d().toString();
    }

    public static String a(ek ekVar) {
        return a(ekVar, null);
    }

    private static String a(ek ekVar, dy dyVar) {
        String strB;
        bm bmVarC = new bm().c();
        if (ekVar.s != null) {
            bmVarC.a(TapjoyConstants.TJC_INSTALLED).a((Number) ekVar.s);
        }
        if (ekVar.t != null) {
            bmVarC.a(TapjoyConstants.TJC_REFERRER).b(ekVar.t);
        }
        if (ekVar.G != null) {
            bmVarC.a("idfa").b(ekVar.G);
            if (ekVar.H != null && ekVar.H.booleanValue()) {
                bmVarC.a("idfa_optout").a(1L);
            }
        } else if (dyVar != null && dyVar.r != null && ge.a.equals(dyVar.r) && (strB = gp.b()) != null) {
            bmVarC.a("idfa").b(strB);
            if (gp.c()) {
                bmVarC.a("idfa_optout").a(1L);
            }
        }
        if (ekVar.u != null) {
            bmVarC.a(TapjoyConstants.TJC_USER_WEEKLY_FREQUENCY).a(Math.max(ekVar.u.intValue(), 1));
        }
        if (ekVar.v != null) {
            bmVarC.a(TapjoyConstants.TJC_USER_MONTHLY_FREQUENCY).a(Math.max(ekVar.v.intValue(), 1));
        }
        if (ekVar.w.size() > 0) {
            ArrayList arrayList = new ArrayList(ekVar.w.size());
            for (eh ehVar : ekVar.w) {
                if (ehVar.h != null) {
                    arrayList.add(ehVar.f);
                }
            }
            if (!arrayList.isEmpty()) {
                bmVarC.a("push").a();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bmVarC.b((String) it.next());
                }
                bmVarC.b();
            }
        }
        bmVarC.a(BigQueryCommonEventParams.GroupId.Session).c();
        if (ekVar.x != null) {
            bmVarC.a("total_count").a((Number) ekVar.x);
        }
        if (ekVar.y != null) {
            bmVarC.a("total_length").a((Number) ekVar.y);
        }
        if (ekVar.z != null) {
            bmVarC.a("last_at").a((Number) ekVar.z);
        }
        if (ekVar.A != null) {
            bmVarC.a("last_length").a((Number) ekVar.A);
        }
        bmVarC.d();
        bmVarC.a("purchase").c();
        if (ekVar.B != null) {
            bmVarC.a("currency").b(ekVar.B);
        }
        if (ekVar.C != null) {
            bmVarC.a("total_count").a((Number) ekVar.C);
        }
        if (ekVar.D != null) {
            bmVarC.a("total_price").a((Number) ekVar.D);
        }
        if (ekVar.E != null) {
            bmVarC.a("last_at").a((Number) ekVar.E);
        }
        if (ekVar.F != null) {
            bmVarC.a("last_price").a((Number) ekVar.F);
        }
        bmVarC.d();
        if (ekVar.I != null) {
            bmVarC.a("user_id").b(ekVar.I);
        }
        if (ekVar.J != null) {
            bmVarC.a(TapjoyConstants.TJC_USER_LEVEL).a((Number) ekVar.J);
        }
        if (ekVar.K != null) {
            bmVarC.a(TapjoyConstants.TJC_USER_FRIEND_COUNT).a((Number) ekVar.K);
        }
        if (ekVar.L != null) {
            bmVarC.a(TapjoyConstants.TJC_USER_VARIABLE_1).b(ekVar.L);
        }
        if (ekVar.M != null) {
            bmVarC.a(TapjoyConstants.TJC_USER_VARIABLE_2).b(ekVar.M);
        }
        if (ekVar.N != null) {
            bmVarC.a(TapjoyConstants.TJC_USER_VARIABLE_3).b(ekVar.N);
        }
        if (ekVar.O != null) {
            bmVarC.a(TapjoyConstants.TJC_USER_VARIABLE_4).b(ekVar.O);
        }
        if (ekVar.P != null) {
            bmVarC.a(TapjoyConstants.TJC_USER_VARIABLE_5).b(ekVar.P);
        }
        if (ekVar.Q.size() > 0) {
            bmVarC.a("tags").a((Collection) ekVar.Q);
        }
        if (Boolean.TRUE.equals(ekVar.R)) {
            bmVarC.a("push_optout").a(1L);
        }
        return bmVarC.d().toString();
    }

    private static String a(dy dyVar, boolean z, boolean z2, boolean z3) {
        bm bmVarB = new bm().c().a("type").b(a(dyVar.n)).a("name").b(dyVar.o);
        bmVarB.a("time");
        if (dyVar.q != null) {
            bmVarB.a((Number) dyVar.p);
            bmVarB.a("systime").a((Number) dyVar.q);
        } else if (y.c() && dyVar.r != null && dyVar.s != null && ge.a.equals(dyVar.r)) {
            bmVarB.a(y.a(dyVar.s.longValue()));
            bmVarB.a("systime").a((Number) dyVar.p);
        } else {
            bmVarB.a((Number) dyVar.p);
        }
        if (dyVar.t != null) {
            bmVarB.a("duration").a((Number) dyVar.t);
        }
        if (!z && dyVar.u != null) {
            bmVarB.a(TJAdUnitConstants.String.VIDEO_INFO).a((bq) new br(a(dyVar.u)));
        }
        if (!z2 && dyVar.v != null) {
            bmVarB.a("app").a((bq) new br(a(dyVar.v)));
        }
        if (!z3 && dyVar.w != null) {
            bmVarB.a("user").a((bq) new br(a(dyVar.w, dyVar)));
        }
        if (dyVar.y != null) {
            bmVarB.a("event_seq").a((Number) dyVar.y);
        }
        if (dyVar.z != null) {
            bm bmVarA = bmVarB.a("event_prev");
            ea eaVar = dyVar.z;
            bm bmVarB2 = new bm().c().a("type").b(a(eaVar.e)).a("name").b(eaVar.f);
            if (eaVar.g != null) {
                bmVarB2.a(com.my.target.be.a.CATEGORY).b(eaVar.g);
            }
            bmVarA.a((bq) new br(bmVarB2.d().toString()));
        }
        if (dyVar.A != null) {
            bm bmVarA2 = bmVarB.a("purchase");
            eg egVar = dyVar.A;
            bm bmVarB3 = new bm().c().a("product_id").b(egVar.h);
            if (egVar.i != null) {
                bmVarB3.a("product_quantity").a((Number) egVar.i);
            }
            if (egVar.j != null) {
                bmVarB3.a("product_price").a((Number) egVar.j);
            }
            if (egVar.k != null) {
                bmVarB3.a("product_price_currency").b(egVar.k);
            }
            if (egVar.s != null) {
                bmVarB3.a("currency_price").b(egVar.s);
            }
            if (egVar.l != null) {
                bmVarB3.a("product_type").b(egVar.l);
            }
            if (egVar.m != null) {
                bmVarB3.a("product_title").b(egVar.m);
            }
            if (egVar.n != null) {
                bmVarB3.a("product_description").b(egVar.n);
            }
            if (egVar.o != null) {
                bmVarB3.a(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER).b(egVar.o);
            }
            if (egVar.p != null) {
                bmVarB3.a("transaction_state").a((Number) egVar.p);
            }
            if (egVar.q != null) {
                bmVarB3.a("transaction_date").a((Number) egVar.q);
            }
            if (egVar.r != null) {
                bmVarB3.a("campaign_id").b(egVar.r);
            }
            if (egVar.t != null) {
                bmVarB3.a(BigQueryCommonEventParams.EventId.Receipt).b(egVar.t);
            }
            if (egVar.u != null) {
                bmVarB3.a("signature").b(egVar.u);
            }
            bmVarA2.a((bq) new br(bmVarB3.d().toString()));
        }
        if (dyVar.B != null) {
            bmVarB.a("exception").b(dyVar.B);
        }
        try {
            if (dyVar.D != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (dyVar.C != null) {
                    bs.b(dyVar.C).a(linkedHashMap);
                }
                ef efVar = dyVar.D;
                if (efVar.d != null) {
                    linkedHashMap.put("fq7_change", efVar.d);
                }
                if (efVar.e != null) {
                    linkedHashMap.put("fq30_change", efVar.e);
                }
                if (efVar.f != null) {
                    linkedHashMap.put(TJAdUnitConstants.PARAM_PUSH_ID, efVar.f);
                }
                bmVarB.a("meta").a((Map) linkedHashMap);
            } else if (dyVar.C != null) {
                bmVarB.a("meta").a((bq) new br(dyVar.C));
            }
        } catch (IOException e) {
        }
        if (dyVar.I != null) {
            bmVarB.a(TJAdUnitConstants.String.USAGE_TRACKER_DIMENSIONS).a((bq) new br(dyVar.I));
        }
        if (dyVar.J != null) {
            bmVarB.a("count").a((Number) dyVar.J);
        }
        if (dyVar.K != null) {
            bmVarB.a("first_time").a((Number) dyVar.K);
        }
        if (dyVar.L != null) {
            bmVarB.a("last_time").a((Number) dyVar.L);
        }
        if (dyVar.E != null) {
            bmVarB.a(com.my.target.be.a.CATEGORY).b(dyVar.E);
        }
        if (dyVar.F != null) {
            bmVarB.a("p1").b(dyVar.F);
        }
        if (dyVar.G != null) {
            bmVarB.a("p2").b(dyVar.G);
        }
        if (dyVar.H.size() > 0) {
            bmVarB.a(TJAdUnitConstants.String.USAGE_TRACKER_VALUES).c();
            for (ec ecVar : dyVar.H) {
                bmVarB.a(ecVar.e).a((Number) ecVar.f);
            }
            bmVarB.d();
        }
        return bmVarB.d().toString();
    }

    public static String a(dz dzVar) {
        boolean z;
        dx dxVar;
        boolean z2;
        boolean z3;
        bm bmVarA = new bm().a();
        ek ekVar = null;
        dx dxVar2 = null;
        ed edVar = null;
        for (dy dyVar : dzVar.d) {
            if (edVar == null || !edVar.equals(dyVar.u)) {
                edVar = dyVar.u;
                z = false;
            } else {
                z = true;
            }
            if (dxVar2 == null || !dxVar2.equals(dyVar.v)) {
                dxVar = dyVar.v;
                z2 = false;
            } else {
                z2 = true;
                dxVar = dxVar2;
            }
            if (ekVar == null || !ekVar.equals(dyVar.w)) {
                ekVar = dyVar.w;
                z3 = false;
            } else {
                z3 = true;
            }
            bmVarA.a((bq) new br(a(dyVar, z, z2, z3)));
            dxVar2 = dxVar;
        }
        return bmVarA.b().toString();
    }

    /* JADX INFO: renamed from: com.tapjoy.internal.gr$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/gr$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/gr$1;-><clinit>()V");
                safedk_gr$1_clinit_5119fe64e2f91033decb5f29eae0ce6a();
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/gr$1;-><clinit>()V");
            }
        }

        static void safedk_gr$1_clinit_5119fe64e2f91033decb5f29eae0ce6a() {
            a = new int[eb.values().length];
            try {
                a[eb.APP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[eb.CAMPAIGN.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[eb.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[eb.USAGES.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    private static String a(eb ebVar) {
        switch (AnonymousClass1.a[ebVar.ordinal()]) {
            case 1:
                return "app";
            case 2:
                return MTGInterstitialActivity.INTENT_CAMAPIGN;
            case 3:
                return AdType.CUSTOM;
            case 4:
                return "usages";
            default:
                throw new RuntimeException();
        }
    }
}
