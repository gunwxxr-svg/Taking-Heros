package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class zzxx {
    static String zzd(zzud zzudVar) {
        zzxy zzxyVar = new zzxy(zzudVar);
        StringBuilder sb = new StringBuilder(zzxyVar.size());
        for (int i = 0; i < zzxyVar.size(); i++) {
            byte bZzal = zzxyVar.zzal(i);
            switch (bZzal) {
                case 7:
                    sb.append("\\a");
                    break;
                case 8:
                    sb.append("\\b");
                    break;
                case 9:
                    sb.append("\\t");
                    break;
                case 10:
                    sb.append("\\n");
                    break;
                case 11:
                    sb.append("\\v");
                    break;
                case 12:
                    sb.append("\\f");
                    break;
                case 13:
                    sb.append("\\r");
                    break;
                case 34:
                    sb.append("\\\"");
                    break;
                case 39:
                    sb.append("\\'");
                    break;
                case 92:
                    sb.append("\\\\");
                    break;
                default:
                    if (bZzal < 32 || bZzal > 126) {
                        sb.append('\\');
                        sb.append((char) (((bZzal >>> 6) & 3) + 48));
                        sb.append((char) (((bZzal >>> 3) & 7) + 48));
                        sb.append((char) ((bZzal & 7) + 48));
                    } else {
                        sb.append((char) bZzal);
                    }
                    break;
            }
        }
        return sb.toString();
    }
}
