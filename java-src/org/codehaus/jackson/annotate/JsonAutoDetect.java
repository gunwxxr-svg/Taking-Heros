package org.codehaus.jackson.annotate;

import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE})
@JacksonAnnotation
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonAutoDetect {
    Visibility creatorVisibility() default Visibility.DEFAULT;

    Visibility fieldVisibility() default Visibility.DEFAULT;

    Visibility getterVisibility() default Visibility.DEFAULT;

    Visibility isGetterVisibility() default Visibility.DEFAULT;

    Visibility setterVisibility() default Visibility.DEFAULT;

    JsonMethod[] value() default {JsonMethod.ALL};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Visibility {
        private static final /* synthetic */ Visibility[] $VALUES = null;
        public static final Visibility ANY = null;
        public static final Visibility DEFAULT = null;
        public static final Visibility NONE = null;
        public static final Visibility NON_PRIVATE = null;
        public static final Visibility PROTECTED_AND_PUBLIC = null;
        public static final Visibility PUBLIC_ONLY = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;-><clinit>()V");
            safedk_JsonAutoDetect$Visibility_clinit_6938502442ef45f50698e1298b67d29f();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;-><clinit>()V");
        }

        private Visibility(String str, int i) {
            super(str, i);
        }

        public static Visibility valueOf(String name) {
            return (Visibility) Enum.valueOf(Visibility.class, name);
        }

        public static Visibility[] values() {
            return (Visibility[]) $VALUES.clone();
        }

        static void safedk_JsonAutoDetect$Visibility_clinit_6938502442ef45f50698e1298b67d29f() {
            ANY = new Visibility("ANY", 0);
            NON_PRIVATE = new Visibility("NON_PRIVATE", 1);
            PROTECTED_AND_PUBLIC = new Visibility("PROTECTED_AND_PUBLIC", 2);
            PUBLIC_ONLY = new Visibility("PUBLIC_ONLY", 3);
            NONE = new Visibility(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 4);
            DEFAULT = new Visibility(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 5);
            $VALUES = new Visibility[]{ANY, NON_PRIVATE, PROTECTED_AND_PUBLIC, PUBLIC_ONLY, NONE, DEFAULT};
        }

        public boolean isVisible(Member m) {
            switch (AnonymousClass1.$SwitchMap$org$codehaus$jackson$annotate$JsonAutoDetect$Visibility[ordinal()]) {
                case 1:
                    return true;
                case 2:
                    return false;
                case 3:
                    return !Modifier.isPrivate(m.getModifiers());
                case 4:
                    if (Modifier.isProtected(m.getModifiers())) {
                        return true;
                    }
                    break;
                case 5:
                    break;
                default:
                    return false;
            }
            return Modifier.isPublic(m.getModifiers());
        }
    }

    /* JADX INFO: renamed from: org.codehaus.jackson.annotate.JsonAutoDetect$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$codehaus$jackson$annotate$JsonAutoDetect$Visibility = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/annotate/JsonAutoDetect$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/annotate/JsonAutoDetect$1;-><clinit>()V");
                safedk_JsonAutoDetect$1_clinit_98c9a7cd806c45ab11e583180e48e589();
                startTimeStats.stopMeasure("Lorg/codehaus/jackson/annotate/JsonAutoDetect$1;-><clinit>()V");
            }
        }

        static void safedk_JsonAutoDetect$1_clinit_98c9a7cd806c45ab11e583180e48e589() {
            $SwitchMap$org$codehaus$jackson$annotate$JsonAutoDetect$Visibility = new int[Visibility.values().length];
            try {
                $SwitchMap$org$codehaus$jackson$annotate$JsonAutoDetect$Visibility[Visibility.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$annotate$JsonAutoDetect$Visibility[Visibility.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$annotate$JsonAutoDetect$Visibility[Visibility.NON_PRIVATE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$annotate$JsonAutoDetect$Visibility[Visibility.PROTECTED_AND_PUBLIC.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$annotate$JsonAutoDetect$Visibility[Visibility.PUBLIC_ONLY.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }
}
