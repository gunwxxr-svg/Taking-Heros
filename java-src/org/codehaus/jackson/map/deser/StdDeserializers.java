package org.codehaus.jackson.map.deser;

import java.util.GregorianCalendar;
import java.util.HashMap;
import org.codehaus.jackson.map.JsonDeserializer;
import org.codehaus.jackson.map.deser.std.AtomicBooleanDeserializer;
import org.codehaus.jackson.map.deser.std.CalendarDeserializer;
import org.codehaus.jackson.map.deser.std.ClassDeserializer;
import org.codehaus.jackson.map.deser.std.JavaTypeDeserializer;
import org.codehaus.jackson.map.deser.std.StringDeserializer;
import org.codehaus.jackson.map.deser.std.TimestampDeserializer;
import org.codehaus.jackson.map.deser.std.TokenBufferDeserializer;
import org.codehaus.jackson.map.type.ClassKey;

/* JADX INFO: loaded from: classes.dex */
class StdDeserializers {
    final HashMap<ClassKey, JsonDeserializer<Object>> _deserializers = new HashMap<>();

    private StdDeserializers() {
        add(new org.codehaus.jackson.map.deser.std.UntypedObjectDeserializer());
        org.codehaus.jackson.map.deser.std.StdDeserializer<?> strDeser = new StringDeserializer();
        add(strDeser, String.class);
        add(strDeser, CharSequence.class);
        add(new ClassDeserializer());
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.BooleanDeserializer(Boolean.class, null));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.ByteDeserializer(Byte.class, null));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.ShortDeserializer(Short.class, null));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.CharacterDeserializer(Character.class, null));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.IntegerDeserializer(Integer.class, null));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.LongDeserializer(Long.class, null));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.FloatDeserializer(Float.class, null));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.DoubleDeserializer(Double.class, null));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.BooleanDeserializer(Boolean.TYPE, Boolean.FALSE));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.ByteDeserializer(Byte.TYPE, (byte) 0));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.ShortDeserializer(Short.TYPE, (short) 0));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.CharacterDeserializer(Character.TYPE, (char) 0));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.IntegerDeserializer(Integer.TYPE, 0));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.LongDeserializer(Long.TYPE, 0L));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.FloatDeserializer(Float.TYPE, Float.valueOf(0.0f)));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.DoubleDeserializer(Double.TYPE, Double.valueOf(0.0d)));
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.NumberDeserializer());
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.BigDecimalDeserializer());
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.BigIntegerDeserializer());
        add(new CalendarDeserializer());
        add(new org.codehaus.jackson.map.deser.std.DateDeserializer());
        add(new CalendarDeserializer(GregorianCalendar.class), GregorianCalendar.class);
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.SqlDateDeserializer());
        add(new TimestampDeserializer());
        for (org.codehaus.jackson.map.deser.std.StdDeserializer<?> deser : org.codehaus.jackson.map.deser.std.FromStringDeserializer.all()) {
            add(deser);
        }
        add(new org.codehaus.jackson.map.deser.std.StdDeserializer.StackTraceElementDeserializer());
        add(new AtomicBooleanDeserializer());
        add(new TokenBufferDeserializer());
        add(new JavaTypeDeserializer());
    }

    public static HashMap<ClassKey, JsonDeserializer<Object>> constructAll() {
        return new StdDeserializers()._deserializers;
    }

    private void add(org.codehaus.jackson.map.deser.std.StdDeserializer<?> stdDeser) {
        add(stdDeser, stdDeser.getValueClass());
    }

    private void add(org.codehaus.jackson.map.deser.std.StdDeserializer<?> stdDeser, Class<?> valueClass) {
        this._deserializers.put(new ClassKey(valueClass), stdDeser);
    }
}
