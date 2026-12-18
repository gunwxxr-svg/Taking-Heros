package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: InstreamAdResponseParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class fo extends d<fq> {
    @Override // com.my.target.d
    @Nullable
    public final /* synthetic */ ak a(@NonNull String str, @NonNull ae aeVar, @Nullable ak akVar, @NonNull b bVar, @NonNull Context context) {
        JSONObject jSONObjectOptJSONObject;
        fq fqVarH = (fq) akVar;
        if (isVast(str)) {
            bi biVarA = bi.a(bVar, aeVar, context);
            biVarA.F(str);
            String strH = aeVar.H();
            if (strH == null) {
                strH = al.a.cY;
            }
            if (fqVarH == null) {
                fqVarH = fq.h();
            }
            al<VideoData> alVarA = fqVarH.a(strH);
            if (alVarA != null) {
                if (biVarA.as().isEmpty()) {
                    ae aeVarAt = biVarA.at();
                    if (aeVarAt != null) {
                        aeVarAt.o(alVarA.getName());
                        int position = aeVar.getPosition();
                        if (position >= 0) {
                            aeVarAt.b(position);
                        } else {
                            aeVarAt.b(alVarA.getBannersCount());
                        }
                        alVarA.c(aeVarAt);
                    }
                } else {
                    alVarA.e(biVarA.F());
                    int position2 = aeVar.getPosition();
                    int i = position2;
                    for (aj<T> ajVar : biVarA.as()) {
                        Boolean boolJ = aeVar.J();
                        if (boolJ != null) {
                            ajVar.setAllowClose(boolJ.booleanValue());
                        } else {
                            ajVar.setAllowClose(alVarA.isAllowClose());
                        }
                        float allowCloseDelay = aeVar.getAllowCloseDelay();
                        if (allowCloseDelay > 0.0f) {
                            ajVar.setAllowCloseDelay(allowCloseDelay);
                        } else {
                            ajVar.setAllowCloseDelay(alVarA.getAllowCloseDelay());
                        }
                        Boolean boolK = aeVar.K();
                        if (boolK != null) {
                            ajVar.setAllowPause(boolK.booleanValue());
                        }
                        ajVar.setCloseActionText("Close");
                        ajVar.setPoint(aeVar.getPoint());
                        ajVar.setPointP(aeVar.getPointP());
                        if (i >= 0) {
                            alVarA.a(ajVar, i);
                            i++;
                        } else {
                            alVarA.a(ajVar);
                        }
                    }
                }
            }
        } else {
            JSONObject jSONObjectA = a(str, context);
            if (jSONObjectA != null && (jSONObjectOptJSONObject = jSONObjectA.optJSONObject(bVar.getFormat())) != null) {
                if (fqVarH == null) {
                    fqVarH = fq.h();
                }
                com.my.target.core.parsers.l.a(aeVar, bVar, context).a(jSONObjectOptJSONObject, fqVarH);
                bd bdVarA = bd.a(aeVar, bVar, context);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sections");
                if (jSONObjectOptJSONObject2 != null) {
                    String strH2 = aeVar.H();
                    if (strH2 != null) {
                        al<VideoData> alVarA2 = fqVarH.a(strH2);
                        if (alVarA2 != null) {
                            a(jSONObjectOptJSONObject2, bdVarA, alVarA2, bg.b(alVarA2, aeVar, bVar, context), aeVar);
                        }
                    } else {
                        for (al<VideoData> alVar : fqVarH.i()) {
                            a(jSONObjectOptJSONObject2, bdVarA, alVar, bg.b(alVar, aeVar, bVar, context), aeVar);
                        }
                    }
                }
            }
        }
        return fqVarH;
    }

    @NonNull
    public static d<fq> newParser() {
        return new fo();
    }

    private fo() {
    }

    private static void a(@NonNull JSONObject jSONObject, @NonNull bd bdVar, @NonNull al<VideoData> alVar, @NonNull bg bgVar, @NonNull ae aeVar) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(alVar.getName());
        if (jSONArrayOptJSONArray != null) {
            int position = aeVar.getPosition();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (!ah.a.cO.equals(jSONObjectOptJSONObject.optString("type"))) {
                        aj<VideoData> ajVarNewVideoBanner = aj.newVideoBanner();
                        if (bgVar.a(jSONObjectOptJSONObject, ajVarNewVideoBanner, null)) {
                            float point = aeVar.getPoint();
                            if (point >= 0.0f) {
                                ajVarNewVideoBanner.setPoint(point);
                            }
                            float pointP = aeVar.getPointP();
                            if (pointP >= 0.0f) {
                                ajVarNewVideoBanner.setPointP(pointP);
                            }
                            if (position >= 0) {
                                alVar.a(ajVarNewVideoBanner, position);
                                position++;
                            } else {
                                alVar.a(ajVarNewVideoBanner);
                            }
                        }
                    } else {
                        ae aeVarC = bdVar.c(jSONObjectOptJSONObject);
                        if (aeVarC != null) {
                            aeVarC.o(alVar.getName());
                            if (aeVarC.z() != -1) {
                                arrayList.add(aeVarC);
                            } else {
                                arrayList2.add(aeVarC);
                                if (!aeVarC.A() && !aeVarC.y()) {
                                    aeVar.b(aeVarC);
                                    int position2 = aeVar.getPosition();
                                    if (position2 >= 0) {
                                        aeVarC.b(position2);
                                    } else {
                                        aeVarC.b(alVar.getBannersCount());
                                    }
                                }
                                alVar.c(aeVarC);
                            }
                        }
                    }
                }
            }
            a((ArrayList<ae>) arrayList2, (ArrayList<ae>) arrayList);
        }
    }

    private static void a(@NonNull ArrayList<ae> arrayList, @NonNull ArrayList<ae> arrayList2) {
        for (ae aeVar : arrayList2) {
            for (ae aeVar2 : arrayList) {
                if (aeVar.z() == aeVar2.getId()) {
                    aeVar2.a(aeVar);
                    break;
                }
            }
        }
    }
}
