package org.codehaus.jackson.map.annotate;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.codehaus.jackson.annotate.JacksonAnnotation;
import org.codehaus.jackson.map.JsonSerializer;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@JacksonAnnotation
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonSerialize {
    Class<?> as() default NoClass.class;

    Class<?> contentAs() default NoClass.class;

    Class<? extends JsonSerializer<?>> contentUsing() default JsonSerializer.None.class;

    Inclusion include() default Inclusion.ALWAYS;

    Class<?> keyAs() default NoClass.class;

    Class<? extends JsonSerializer<?>> keyUsing() default JsonSerializer.None.class;

    Typing typing() default Typing.DYNAMIC;

    Class<? extends JsonSerializer<?>> using() default JsonSerializer.None.class;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Inclusion {
        private static final /* synthetic */ Inclusion[] $VALUES = null;
        public static final Inclusion ALWAYS = null;
        public static final Inclusion NON_DEFAULT = null;
        public static final Inclusion NON_EMPTY = null;
        public static final Inclusion NON_NULL = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/annotate/JsonSerialize$Inclusion;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/annotate/JsonSerialize$Inclusion;-><clinit>()V");
            safedk_JsonSerialize$Inclusion_clinit_62cfb494bf68fec1719cf1160a0a3cbd();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/annotate/JsonSerialize$Inclusion;-><clinit>()V");
        }

        private Inclusion(String str, int i) {
            super(str, i);
        }

        public static Inclusion valueOf(String name) {
            return (Inclusion) Enum.valueOf(Inclusion.class, name);
        }

        public static Inclusion[] values() {
            return (Inclusion[]) $VALUES.clone();
        }

        static void safedk_JsonSerialize$Inclusion_clinit_62cfb494bf68fec1719cf1160a0a3cbd() {
            ALWAYS = new Inclusion("ALWAYS", 0);
            NON_NULL = new Inclusion("NON_NULL", 1);
            NON_DEFAULT = new Inclusion("NON_DEFAULT", 2);
            NON_EMPTY = new Inclusion("NON_EMPTY", 3);
            $VALUES = new Inclusion[]{ALWAYS, NON_NULL, NON_DEFAULT, NON_EMPTY};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Typing {
        private static final /* synthetic */ Typing[] $VALUES = null;
        public static final Typing DYNAMIC = null;
        public static final Typing STATIC = null;

        static {
            Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/annotate/JsonSerialize$Typing;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/annotate/JsonSerialize$Typing;-><clinit>()V");
            safedk_JsonSerialize$Typing_clinit_58e62bf8319b0e8483ea037ffe87b84c();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/annotate/JsonSerialize$Typing;-><clinit>()V");
        }

        private Typing(String str, int i) {
            super(str, i);
        }

        public static Typing valueOf(String name) {
            return (Typing) Enum.valueOf(Typing.class, name);
        }

        public static Typing[] values() {
            return (Typing[]) $VALUES.clone();
        }

        static void safedk_JsonSerialize$Typing_clinit_58e62bf8319b0e8483ea037ffe87b84c() {
            DYNAMIC = new Typing("DYNAMIC", 0);
            STATIC = new Typing("STATIC", 1);
            $VALUES = new Typing[]{DYNAMIC, STATIC};
        }
    }
}
