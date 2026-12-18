package org.codehaus.jackson.annotate;

import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@JacksonAnnotation
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonTypeInfo {

    public static abstract class None {
    }

    Class<?> defaultImpl() default None.class;

    As include() default As.PROPERTY;

    String property() default "";

    Id use();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Id {
        private static final /* synthetic */ Id[] $VALUES = null;
        public static final Id CLASS = null;
        public static final Id CUSTOM = null;
        public static final Id MINIMAL_CLASS = null;
        public static final Id NAME = null;
        public static final Id NONE = null;
        private final String _defaultPropertyName;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/annotate/JsonTypeInfo$Id;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/annotate/JsonTypeInfo$Id;-><clinit>()V");
            safedk_JsonTypeInfo$Id_clinit_29bb285d2cf11cb4059421d793f198fc();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/annotate/JsonTypeInfo$Id;-><clinit>()V");
        }

        public static Id valueOf(String name) {
            return (Id) Enum.valueOf(Id.class, name);
        }

        public static Id[] values() {
            return (Id[]) $VALUES.clone();
        }

        static void safedk_JsonTypeInfo$Id_clinit_29bb285d2cf11cb4059421d793f198fc() {
            NONE = new Id(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0, null);
            CLASS = new Id("CLASS", 1, "@class");
            MINIMAL_CLASS = new Id("MINIMAL_CLASS", 2, "@c");
            NAME = new Id("NAME", 3, "@type");
            CUSTOM = new Id("CUSTOM", 4, null);
            $VALUES = new Id[]{NONE, CLASS, MINIMAL_CLASS, NAME, CUSTOM};
        }

        private Id(String str, int i, String defProp) {
            super(str, i);
            this._defaultPropertyName = defProp;
        }

        public String getDefaultPropertyName() {
            return this._defaultPropertyName;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class As {
        private static final /* synthetic */ As[] $VALUES = null;
        public static final As EXTERNAL_PROPERTY = null;
        public static final As PROPERTY = null;
        public static final As WRAPPER_ARRAY = null;
        public static final As WRAPPER_OBJECT = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/annotate/JsonTypeInfo$As;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/annotate/JsonTypeInfo$As;-><clinit>()V");
            safedk_JsonTypeInfo$As_clinit_5f09d5fec1e9eacb3a14dca20e7f171d();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/annotate/JsonTypeInfo$As;-><clinit>()V");
        }

        private As(String str, int i) {
            super(str, i);
        }

        public static As valueOf(String name) {
            return (As) Enum.valueOf(As.class, name);
        }

        public static As[] values() {
            return (As[]) $VALUES.clone();
        }

        static void safedk_JsonTypeInfo$As_clinit_5f09d5fec1e9eacb3a14dca20e7f171d() {
            PROPERTY = new As("PROPERTY", 0);
            WRAPPER_OBJECT = new As("WRAPPER_OBJECT", 1);
            WRAPPER_ARRAY = new As("WRAPPER_ARRAY", 2);
            EXTERNAL_PROPERTY = new As("EXTERNAL_PROPERTY", 3);
            $VALUES = new As[]{PROPERTY, WRAPPER_OBJECT, WRAPPER_ARRAY, EXTERNAL_PROPERTY};
        }
    }
}
