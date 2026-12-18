package com.soomla.keeva;

import android.text.TextUtils;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.KeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class AESObfuscator {
    private static final String CIPHER_ALGORITHM = "AES/CBC/PKCS5Padding";
    private static final byte[] IV = null;
    private static final String KEYGEN_ALGORITHM = "PBEWITHSHAAND256BITAES-CBC-BC";
    private static final String TAG = "KEEVA AESObfuscator";
    private static final String UTF8 = "UTF-8";
    private static final String header = "com.soomla.billing.util.AESObfuscator-1|";
    private Cipher mDecryptor;
    private Cipher mEncryptor;
    private SecretKey mSecret;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/keeva/AESObfuscator;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/keeva/AESObfuscator;-><clinit>()V");
            safedk_AESObfuscator_clinit_5d17d1fd471c3599eb15e9bbca325b74();
            startTimeStats.stopMeasure("Lcom/soomla/keeva/AESObfuscator;-><clinit>()V");
        }
    }

    static void safedk_AESObfuscator_clinit_5d17d1fd471c3599eb15e9bbca325b74() {
        IV = new byte[]{16, 74, 71, -80, 32, 101, -47, 72, 117, -14, 0, -29, 70, 65, -12, 74};
    }

    public AESObfuscator(byte[] salt, String applicationId, String deviceId, String sec) {
        byte[] passwordData;
        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance(KEYGEN_ALGORITHM);
            KeySpec keySpec = new PBEKeySpec((applicationId + deviceId + sec).toCharArray(), salt, 1024, 256);
            passwordData = factory.generateSecret(keySpec).getEncoded();
        } catch (GeneralSecurityException e) {
            KeevaUtils.LogDebug(TAG, "Probably an incompatible device. Trying different approach.");
            try {
                MessageDigest digester = MessageDigest.getInstance(CommonMD5.TAG);
                char[] password = (applicationId + deviceId + sec).toCharArray();
                for (char c : password) {
                    digester.update((byte) c);
                }
                passwordData = digester.digest();
            } catch (NoSuchAlgorithmException e1) {
                throw new RuntimeException("Invalid environment", e1);
            }
        }
        this.mSecret = new SecretKeySpec(passwordData, "AES");
        initCiphers();
    }

    private void initCiphers() {
        try {
            this.mEncryptor = Cipher.getInstance(CIPHER_ALGORITHM);
            this.mEncryptor.init(1, this.mSecret, new IvParameterSpec(IV));
            this.mDecryptor = Cipher.getInstance(CIPHER_ALGORITHM);
            this.mDecryptor.init(2, this.mSecret, new IvParameterSpec(IV));
        } catch (GeneralSecurityException e) {
            throw new RuntimeException("Invalid environment 2", e);
        }
    }

    public String obfuscateInt(int original) {
        return obfuscateString("" + original);
    }

    public synchronized String obfuscateString(String original) {
        if (!TextUtils.isEmpty(original)) {
            try {
                try {
                    original = Base64.encode(this.mEncryptor.doFinal((header + original).getBytes("UTF-8")));
                } catch (GeneralSecurityException e) {
                    initCiphers();
                    throw new RuntimeException("Invalid environment", e);
                }
            } catch (UnsupportedEncodingException e2) {
                initCiphers();
                throw new RuntimeException("Invalid environment", e2);
            }
        }
        return original;
    }

    public int unobfuscateToInt(String obfuscated) throws ValidationException {
        return Integer.parseInt(unobfuscateToString(obfuscated));
    }

    public synchronized String unobfuscateToString(String obfuscated) throws ValidationException {
        String strSubstring;
        if (TextUtils.isEmpty(obfuscated)) {
            strSubstring = null;
        } else {
            try {
                try {
                    try {
                        try {
                            String result = new String(this.mDecryptor.doFinal(Base64.decode(obfuscated)), "UTF-8");
                            int headerIndex = result.indexOf(header);
                            if (headerIndex != 0) {
                                throw new ValidationException(this, "Header not found (invalid data or key):" + obfuscated);
                            }
                            strSubstring = result.substring(header.length(), result.length());
                        } catch (IllegalBlockSizeException e) {
                            initCiphers();
                            throw new ValidationException(this, e.getMessage() + ":" + obfuscated);
                        }
                    } catch (BadPaddingException e2) {
                        initCiphers();
                        throw new ValidationException(this, e2.getMessage() + ":" + obfuscated);
                    }
                } catch (UnsupportedEncodingException e3) {
                    throw new RuntimeException("Invalid environment", e3);
                }
            } catch (Base64DecoderException e4) {
                initCiphers();
                throw new ValidationException(this, e4.getMessage() + ":" + obfuscated);
            }
        }
        return strSubstring;
    }

    /* JADX INFO: loaded from: classes.dex */
    public class ValidationException extends Exception {
        private static final long serialVersionUID = 1;
        final /* synthetic */ AESObfuscator this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ValidationException(AESObfuscator this$0) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/keeva/AESObfuscator$ValidationException;-><init>(Lcom/soomla/keeva/AESObfuscator;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, startTimeStats);
            startTimeStats.stopMeasure("Lcom/soomla/keeva/AESObfuscator$ValidationException;-><init>(Lcom/soomla/keeva/AESObfuscator;)V");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public ValidationException(AESObfuscator this$0, String s) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/keeva/AESObfuscator$ValidationException;-><init>(Lcom/soomla/keeva/AESObfuscator;Ljava/lang/String;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, s, startTimeStats);
            startTimeStats.stopMeasure("Lcom/soomla/keeva/AESObfuscator$ValidationException;-><init>(Lcom/soomla/keeva/AESObfuscator;Ljava/lang/String;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private ValidationException(AESObfuscator p1, StartTimeStats p2) {
            super("SafeDK: SDK com.soomla has been disabled");
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/keeva/AESObfuscator$ValidationException;-><init>(Lcom/soomla/keeva/AESObfuscator;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.soomla|Lcom/soomla/keeva/AESObfuscator$ValidationException;-><init>(Lcom/soomla/keeva/AESObfuscator;)V")) {
                this.this$0 = p1;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private ValidationException(AESObfuscator p1, String p2, StartTimeStats p3) {
            super("SafeDK: SDK com.soomla has been disabled");
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/keeva/AESObfuscator$ValidationException;-><init>(Lcom/soomla/keeva/AESObfuscator;Ljava/lang/String;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.soomla|Lcom/soomla/keeva/AESObfuscator$ValidationException;-><init>(Lcom/soomla/keeva/AESObfuscator;Ljava/lang/String;)V")) {
            } else {
                this.this$0 = p1;
                super(p2);
            }
        }
    }
}
