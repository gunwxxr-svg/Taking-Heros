package com.outfit7.funnetworks.game;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.games.GamesActivityResultCodes;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.util.Logger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: loaded from: classes4.dex */
class GameHelperUtils {
    private static final String[] FALLBACK_STRINGS = {"*Unknown error.", "*Failed to sign in. Please check your network connection and try again.", "*The application is incorrectly configured. Check that the package name and signing certificate match the client ID created in Developer Console. Also, if the application is not yet published, check that the account you are trying to sign in with is listed as a tester account. See logs for more information.", "*License check failed."};
    private static final int[] RES_IDS = {R.string.no_internet_connection, R.string.no_internet_connection, R.string.account_not_whitelisted, R.string.no_internet_connection};
    public static final int R_APP_MISCONFIGURED = 2;
    public static final int R_LICENSE_FAILED = 3;
    public static final int R_SIGN_IN_FAILED = 1;
    public static final int R_UNKNOWN_ERROR = 0;

    GameHelperUtils() {
    }

    static String activityResponseCodeToString(int respCode) {
        switch (respCode) {
            case -1:
                return "RESULT_OK";
            case 0:
                return "RESULT_CANCELED";
            case GamesActivityResultCodes.RESULT_RECONNECT_REQUIRED /* 10001 */:
                return "RESULT_RECONNECT_REQUIRED";
            case GamesActivityResultCodes.RESULT_SIGN_IN_FAILED /* 10002 */:
                return "SIGN_IN_FAILED";
            case GamesActivityResultCodes.RESULT_LICENSE_FAILED /* 10003 */:
                return "RESULT_LICENSE_FAILED";
            case GamesActivityResultCodes.RESULT_APP_MISCONFIGURED /* 10004 */:
                return "RESULT_APP_MISCONFIGURED";
            case GamesActivityResultCodes.RESULT_LEFT_ROOM /* 10005 */:
                return "RESULT_LEFT_ROOM";
            default:
                return String.valueOf(respCode);
        }
    }

    static String errorCodeToString(int errorCode) {
        switch (errorCode) {
            case 0:
                return "SUCCESS(" + errorCode + ")";
            case 1:
                return "SERVICE_MISSING(" + errorCode + ")";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED(" + errorCode + ")";
            case 3:
                return "SERVICE_DISABLED(" + errorCode + ")";
            case 4:
                return "SIGN_IN_REQUIRED(" + errorCode + ")";
            case 5:
                return "INVALID_ACCOUNT(" + errorCode + ")";
            case 6:
                return "RESOLUTION_REQUIRED(" + errorCode + ")";
            case 7:
                return "NETWORK_ERROR(" + errorCode + ")";
            case 8:
                return "INTERNAL_ERROR(" + errorCode + ")";
            case 9:
                return "SERVICE_INVALID(" + errorCode + ")";
            case 10:
                return "DEVELOPER_ERROR(" + errorCode + ")";
            case 11:
                return "LICENSE_CHECK_FAILED(" + errorCode + ")";
            default:
                return "Unknown error code " + errorCode;
        }
    }

    static void printMisconfiguredDebugInfo(Context ctx) {
        if (Logger.isWarningEnabled()) {
            Logger.warning("GameHelper", "****");
            Logger.warning("GameHelper", "****");
            Logger.warning("GameHelper", "**** APP NOT CORRECTLY CONFIGURED TO USE GOOGLE PLAY GAME SERVICES");
            Logger.warning("GameHelper", "**** This is usually caused by one of these reasons:");
            Logger.warning("GameHelper", "**** (1) Your package name and certificate fingerprint do not match");
            Logger.warning("GameHelper", "****     the client ID you registered in Developer Console");
            Logger.warning("GameHelper", "**** (2) Your App ID was incorrectly entered");
            Logger.warning("GameHelper", "**** (3) Your game settings have not been published and you are ");
            Logger.warning("GameHelper", "****     trying to log in with an account that is not listed as");
            Logger.warning("GameHelper", "****     a test account");
            Logger.warning("GameHelper", "****");
            if (ctx == null) {
                Logger.warning("GameHelper", "*** (no Context, so can't print more debug info)");
                return;
            }
            Logger.warning("GameHelper", "**** To help you debug, here is the information about this app");
            Logger.warning("GameHelper", "**** Package name         : %s", (Object) ctx.getPackageName());
            Logger.warning("GameHelper", "**** Cert SHA1 fingerprint: %s", (Object) getSHA1CertFingerprint(ctx));
            Logger.warning("GameHelper", "**** App ID from          : %s", (Object) getAppIdFromResource(ctx));
            Logger.warning("GameHelper", "****");
            Logger.warning("GameHelper", "**** Check that the above information matches your setup in ");
            Logger.warning("GameHelper", "**** Developer Console. Also, check that you're logging in with the");
            Logger.warning("GameHelper", "**** right account (it should be listed in the Testers section if");
            Logger.warning("GameHelper", "**** your project is not yet published)");
            Logger.warning("GameHelper", "****");
            Logger.warning("GameHelper", "**** For more information, refer to the troubleshooting guide:");
            Logger.warning("GameHelper", "****   http://developers.google.com/games/services/android/troubleshooting");
        }
    }

    static String getAppIdFromResource(Context ctx) {
        try {
            Resources res = ctx.getResources();
            String pkgName = ctx.getPackageName();
            int res_id = res.getIdentifier("app_id", SchemaSymbols.ATTVAL_STRING, pkgName);
            return res.getString(res_id);
        } catch (Exception ex) {
            ex.printStackTrace();
            return "??? (failed to retrieve APP ID)";
        }
    }

    static String getSHA1CertFingerprint(Context ctx) {
        try {
            Signature[] sigs = ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 64).signatures;
            if (sigs.length == 0) {
                return "ERROR: NO SIGNATURE.";
            }
            if (sigs.length > 1) {
                return "ERROR: MULTIPLE SIGNATURES";
            }
            byte[] digest = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1).digest(sigs[0].toByteArray());
            StringBuilder hexString = new StringBuilder();
            for (int i = 0; i < digest.length; i++) {
                if (i > 0) {
                    hexString.append(":");
                }
                byteToString(hexString, digest[i]);
            }
            return hexString.toString();
        } catch (PackageManager.NameNotFoundException ex) {
            ex.printStackTrace();
            return "(ERROR: package not found)";
        } catch (NoSuchAlgorithmException ex2) {
            ex2.printStackTrace();
            return "(ERROR: SHA1 algorithm not found)";
        }
    }

    static void byteToString(StringBuilder sb, byte b) {
        int unsigned_byte = b < 0 ? b + 256 : b;
        int hi = unsigned_byte / 16;
        int lo = unsigned_byte % 16;
        sb.append("0123456789ABCDEF".substring(hi, hi + 1));
        sb.append("0123456789ABCDEF".substring(lo, lo + 1));
    }

    static String getString(Context ctx, int whichString) {
        if (whichString < 0 || whichString >= RES_IDS.length) {
            whichString = 0;
        }
        int resId = RES_IDS[whichString];
        try {
            return ctx.getString(resId);
        } catch (Exception ex) {
            ex.printStackTrace();
            Logger.warning("GameHelper", "*** GameHelper could not found resource id #%s. This probably happened because you included it as a stand-alone JAR. BaseGameUtils should be compiled as a LIBRARY PROJECT, so that it can access its resources. Using a fallback string", (Object) Integer.valueOf(resId));
            return FALLBACK_STRINGS[whichString];
        }
    }
}
