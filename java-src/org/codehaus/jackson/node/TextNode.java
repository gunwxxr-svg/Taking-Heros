package org.codehaus.jackson.node;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import org.codehaus.jackson.Base64Variant;
import org.codehaus.jackson.Base64Variants;
import org.codehaus.jackson.JsonGenerator;
import org.codehaus.jackson.JsonLocation;
import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.JsonToken;
import org.codehaus.jackson.io.NumberInput;
import org.codehaus.jackson.map.SerializerProvider;
import org.codehaus.jackson.util.ByteArrayBuilder;
import org.codehaus.jackson.util.CharTypes;

/* JADX INFO: loaded from: classes.dex */
public final class TextNode extends ValueNode {
    static final TextNode EMPTY_STRING_NODE = null;
    static final int INT_SPACE = 32;
    final String _value;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/node/TextNode;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/node/TextNode;-><clinit>()V");
            safedk_TextNode_clinit_5e888f86c98cd25b20c5473ed4274e55();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/node/TextNode;-><clinit>()V");
        }
    }

    static void safedk_TextNode_clinit_5e888f86c98cd25b20c5473ed4274e55() {
        EMPTY_STRING_NODE = new TextNode("");
    }

    public TextNode(String v) {
        this._value = v;
    }

    public static TextNode valueOf(String v) {
        if (v == null) {
            return null;
        }
        if (v.length() == 0) {
            return EMPTY_STRING_NODE;
        }
        return new TextNode(v);
    }

    @Override // org.codehaus.jackson.node.ValueNode, org.codehaus.jackson.node.BaseJsonNode, org.codehaus.jackson.JsonNode
    public JsonToken asToken() {
        return JsonToken.VALUE_STRING;
    }

    @Override // org.codehaus.jackson.JsonNode
    public boolean isTextual() {
        return true;
    }

    @Override // org.codehaus.jackson.JsonNode
    public String getTextValue() {
        return this._value;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00c6 A[SYNTHETIC] */
    public byte[] getBinaryValue(Base64Variant b64variant) throws IOException {
        int ptr;
        char ch;
        int ptr2;
        char ch2;
        int bits;
        char ch3;
        int decodedData;
        char ch4;
        int bits2;
        ByteArrayBuilder builder = new ByteArrayBuilder(100);
        String str = this._value;
        int ptr3 = 0;
        int len = str.length();
        loop0: while (ptr3 < len) {
            while (true) {
                ptr = ptr3 + 1;
                ch = str.charAt(ptr3);
                if (ptr >= len) {
                    break loop0;
                }
                if (ch > ' ') {
                    break;
                }
                ptr3 = ptr;
            }
            int bits3 = b64variant.decodeBase64Char(ch);
            if (bits3 < 0) {
                _reportInvalidBase64(b64variant, ch, 0);
            }
            if (ptr >= len) {
                _reportBase64EOF();
            }
            int ptr4 = ptr + 1;
            char ch5 = str.charAt(ptr);
            int bits4 = b64variant.decodeBase64Char(ch5);
            if (bits4 < 0) {
                _reportInvalidBase64(b64variant, ch5, 1);
            }
            int decodedData2 = (bits3 << 6) | bits4;
            if (ptr4 >= len) {
                if (!b64variant.usesPadding()) {
                    builder.append(decodedData2 >> 4);
                    break;
                }
                _reportBase64EOF();
                ptr2 = ptr4 + 1;
                ch2 = str.charAt(ptr4);
                bits = b64variant.decodeBase64Char(ch2);
                if (bits < 0) {
                    if (bits != -2) {
                        _reportInvalidBase64(b64variant, ch2, 2);
                    }
                    if (ptr2 >= len) {
                        _reportBase64EOF();
                    }
                    ptr3 = ptr2 + 1;
                    ch3 = str.charAt(ptr2);
                    if (!b64variant.usesPaddingChar(ch3)) {
                        _reportInvalidBase64(b64variant, ch3, 3, "expected padding character '" + b64variant.getPaddingChar() + "'");
                    }
                    builder.append(decodedData2 >> 4);
                } else {
                    decodedData = (decodedData2 << 6) | bits;
                    if (ptr2 >= len) {
                        if (!b64variant.usesPadding()) {
                            builder.appendTwoBytes(decodedData >> 2);
                            break;
                        }
                        _reportBase64EOF();
                    }
                    ptr3 = ptr2 + 1;
                    ch4 = str.charAt(ptr2);
                    bits2 = b64variant.decodeBase64Char(ch4);
                    if (bits2 < 0) {
                        if (bits2 != -2) {
                            _reportInvalidBase64(b64variant, ch4, 3);
                        }
                        builder.appendTwoBytes(decodedData >> 2);
                    } else {
                        builder.appendThreeBytes((decodedData << 6) | bits2);
                    }
                }
            } else {
                ptr2 = ptr4 + 1;
                ch2 = str.charAt(ptr4);
                bits = b64variant.decodeBase64Char(ch2);
                if (bits < 0) {
                    if (bits != -2) {
                        _reportInvalidBase64(b64variant, ch2, 2);
                    }
                    if (ptr2 >= len) {
                        _reportBase64EOF();
                    }
                    ptr3 = ptr2 + 1;
                    ch3 = str.charAt(ptr2);
                    if (!b64variant.usesPaddingChar(ch3)) {
                        _reportInvalidBase64(b64variant, ch3, 3, "expected padding character '" + b64variant.getPaddingChar() + "'");
                    }
                    builder.append(decodedData2 >> 4);
                } else {
                    decodedData = (decodedData2 << 6) | bits;
                    if (ptr2 >= len) {
                        if (!b64variant.usesPadding()) {
                            builder.appendTwoBytes(decodedData >> 2);
                            break;
                        }
                        _reportBase64EOF();
                    }
                    ptr3 = ptr2 + 1;
                    ch4 = str.charAt(ptr2);
                    bits2 = b64variant.decodeBase64Char(ch4);
                    if (bits2 < 0) {
                        if (bits2 != -2) {
                            _reportInvalidBase64(b64variant, ch4, 3);
                        }
                        builder.appendTwoBytes(decodedData >> 2);
                    } else {
                        builder.appendThreeBytes((decodedData << 6) | bits2);
                    }
                }
            }
        }
        return builder.toByteArray();
    }

    @Override // org.codehaus.jackson.JsonNode
    public byte[] getBinaryValue() throws IOException {
        return getBinaryValue(Base64Variants.getDefaultVariant());
    }

    @Override // org.codehaus.jackson.JsonNode
    public String asText() {
        return this._value;
    }

    @Override // org.codehaus.jackson.JsonNode
    public boolean asBoolean(boolean defaultValue) {
        if (this._value != null && "true".equals(this._value.trim())) {
            return true;
        }
        return defaultValue;
    }

    @Override // org.codehaus.jackson.JsonNode
    public int asInt(int defaultValue) {
        return NumberInput.parseAsInt(this._value, defaultValue);
    }

    @Override // org.codehaus.jackson.JsonNode
    public long asLong(long defaultValue) {
        return NumberInput.parseAsLong(this._value, defaultValue);
    }

    @Override // org.codehaus.jackson.JsonNode
    public double asDouble(double defaultValue) {
        return NumberInput.parseAsDouble(this._value, defaultValue);
    }

    @Override // org.codehaus.jackson.node.BaseJsonNode, org.codehaus.jackson.map.JsonSerializable
    public final void serialize(JsonGenerator jg, SerializerProvider provider) throws IOException {
        if (this._value == null) {
            jg.writeNull();
        } else {
            jg.writeString(this._value);
        }
    }

    @Override // org.codehaus.jackson.JsonNode
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o == null || o.getClass() != getClass()) {
            return false;
        }
        return ((TextNode) o)._value.equals(this._value);
    }

    public int hashCode() {
        return this._value.hashCode();
    }

    @Override // org.codehaus.jackson.node.ValueNode, org.codehaus.jackson.JsonNode
    public String toString() {
        int len = this._value.length();
        StringBuilder sb = new StringBuilder(len + 2 + (len >> 4));
        appendQuoted(sb, this._value);
        return sb.toString();
    }

    protected static void appendQuoted(StringBuilder sb, String content) {
        sb.append('\"');
        CharTypes.appendQuoted(sb, content);
        sb.append('\"');
    }

    protected void _reportInvalidBase64(Base64Variant b64variant, char ch, int bindex) throws JsonParseException {
        _reportInvalidBase64(b64variant, ch, bindex, null);
    }

    protected void _reportInvalidBase64(Base64Variant b64variant, char ch, int bindex, String msg) throws JsonParseException {
        String base;
        if (ch <= ' ') {
            base = "Illegal white space character (code 0x" + Integer.toHexString(ch) + ") as character #" + (bindex + 1) + " of 4-char base64 unit: can only used between units";
        } else if (b64variant.usesPaddingChar(ch)) {
            base = "Unexpected padding character ('" + b64variant.getPaddingChar() + "') as character #" + (bindex + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (!Character.isDefined(ch) || Character.isISOControl(ch)) {
            base = "Illegal character (code 0x" + Integer.toHexString(ch) + ") in base64 content";
        } else {
            base = "Illegal character '" + ch + "' (code 0x" + Integer.toHexString(ch) + ") in base64 content";
        }
        if (msg != null) {
            base = base + ": " + msg;
        }
        throw new JsonParseException(base, JsonLocation.NA);
    }

    protected void _reportBase64EOF() throws JsonParseException {
        throw new JsonParseException("Unexpected end-of-String when base64 content", JsonLocation.NA);
    }
}
