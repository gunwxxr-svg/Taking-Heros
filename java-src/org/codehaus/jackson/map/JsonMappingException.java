package org.codehaus.jackson.map;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.codehaus.jackson.JsonLocation;
import org.codehaus.jackson.JsonParser;
import org.codehaus.jackson.JsonProcessingException;

/* JADX INFO: loaded from: classes.dex */
public class JsonMappingException extends JsonProcessingException {
    static final int MAX_REFS_TO_LIST = 1000;
    private static final long serialVersionUID = 1;
    protected LinkedList<Reference> _path;

    /* JADX WARN: Illegal instructions before constructor call */
    public JsonMappingException(String msg) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JsonMappingException(String msg, Throwable rootCause) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, rootCause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JsonMappingException(String msg, JsonLocation loc) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, loc, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JsonMappingException(String msg, JsonLocation loc, Throwable rootCause) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, loc, rootCause, startTimeStats);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Throwable;)V");
    }

    public static JsonMappingException from(JsonParser jp, String msg) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;->from(Lorg/codehaus/jackson/JsonParser;Ljava/lang/String;)Lorg/codehaus/jackson/map/JsonMappingException;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (JsonMappingException) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/JsonMappingException;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/JsonMappingException;->from(Lorg/codehaus/jackson/JsonParser;Ljava/lang/String;)Lorg/codehaus/jackson/map/JsonMappingException;");
        JsonMappingException jsonMappingExceptionSafedk_JsonMappingException_from_32806e15a833cd666f17720b783cb758 = safedk_JsonMappingException_from_32806e15a833cd666f17720b783cb758(jp, msg);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;->from(Lorg/codehaus/jackson/JsonParser;Ljava/lang/String;)Lorg/codehaus/jackson/map/JsonMappingException;");
        return jsonMappingExceptionSafedk_JsonMappingException_from_32806e15a833cd666f17720b783cb758;
    }

    public static JsonMappingException from(JsonParser jp, String msg, Throwable problem) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;->from(Lorg/codehaus/jackson/JsonParser;Ljava/lang/String;Ljava/lang/Throwable;)Lorg/codehaus/jackson/map/JsonMappingException;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (JsonMappingException) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/JsonMappingException;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/JsonMappingException;->from(Lorg/codehaus/jackson/JsonParser;Ljava/lang/String;Ljava/lang/Throwable;)Lorg/codehaus/jackson/map/JsonMappingException;");
        JsonMappingException jsonMappingExceptionSafedk_JsonMappingException_from_eac2c80c5101c566c48d8eceef02a20b = safedk_JsonMappingException_from_eac2c80c5101c566c48d8eceef02a20b(jp, msg, problem);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;->from(Lorg/codehaus/jackson/JsonParser;Ljava/lang/String;Ljava/lang/Throwable;)Lorg/codehaus/jackson/map/JsonMappingException;");
        return jsonMappingExceptionSafedk_JsonMappingException_from_eac2c80c5101c566c48d8eceef02a20b;
    }

    public static JsonMappingException wrapWithPath(Throwable src, Object refFrom, int index) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;->wrapWithPath(Ljava/lang/Throwable;Ljava/lang/Object;I)Lorg/codehaus/jackson/map/JsonMappingException;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (JsonMappingException) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/JsonMappingException;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/JsonMappingException;->wrapWithPath(Ljava/lang/Throwable;Ljava/lang/Object;I)Lorg/codehaus/jackson/map/JsonMappingException;");
        JsonMappingException jsonMappingExceptionSafedk_JsonMappingException_wrapWithPath_4d74e61fe5746d99aee5f722dd4a581a = safedk_JsonMappingException_wrapWithPath_4d74e61fe5746d99aee5f722dd4a581a(src, refFrom, index);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;->wrapWithPath(Ljava/lang/Throwable;Ljava/lang/Object;I)Lorg/codehaus/jackson/map/JsonMappingException;");
        return jsonMappingExceptionSafedk_JsonMappingException_wrapWithPath_4d74e61fe5746d99aee5f722dd4a581a;
    }

    public static JsonMappingException wrapWithPath(Throwable src, Object refFrom, String refFieldName) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;->wrapWithPath(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;)Lorg/codehaus/jackson/map/JsonMappingException;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (JsonMappingException) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/JsonMappingException;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/JsonMappingException;->wrapWithPath(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;)Lorg/codehaus/jackson/map/JsonMappingException;");
        JsonMappingException jsonMappingExceptionSafedk_JsonMappingException_wrapWithPath_c8ba22e191918467704589f484d08351 = safedk_JsonMappingException_wrapWithPath_c8ba22e191918467704589f484d08351(src, refFrom, refFieldName);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;->wrapWithPath(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;)Lorg/codehaus/jackson/map/JsonMappingException;");
        return jsonMappingExceptionSafedk_JsonMappingException_wrapWithPath_c8ba22e191918467704589f484d08351;
    }

    public static JsonMappingException wrapWithPath(Throwable src, Reference ref) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;->wrapWithPath(Ljava/lang/Throwable;Lorg/codehaus/jackson/map/JsonMappingException$Reference;)Lorg/codehaus/jackson/map/JsonMappingException;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (JsonMappingException) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/JsonMappingException;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/JsonMappingException;->wrapWithPath(Ljava/lang/Throwable;Lorg/codehaus/jackson/map/JsonMappingException$Reference;)Lorg/codehaus/jackson/map/JsonMappingException;");
        JsonMappingException jsonMappingExceptionSafedk_JsonMappingException_wrapWithPath_a1b2ca048e21cc81eb17bb0bca103266 = safedk_JsonMappingException_wrapWithPath_a1b2ca048e21cc81eb17bb0bca103266(src, ref);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;->wrapWithPath(Ljava/lang/Throwable;Lorg/codehaus/jackson/map/JsonMappingException$Reference;)Lorg/codehaus/jackson/map/JsonMappingException;");
        return jsonMappingExceptionSafedk_JsonMappingException_wrapWithPath_a1b2ca048e21cc81eb17bb0bca103266;
    }

    protected void _appendPathDesc(StringBuilder sb) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;->_appendPathDesc(Ljava/lang/StringBuilder;)V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/JsonMappingException;->_appendPathDesc(Ljava/lang/StringBuilder;)V");
            safedk_JsonMappingException__appendPathDesc_ef567425e09385ec67cfce58669e749a(sb);
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;->_appendPathDesc(Ljava/lang/StringBuilder;)V");
        }
    }

    @Override // org.codehaus.jackson.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;->getMessage()Ljava/lang/String;");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/JsonMappingException;->getMessage()Ljava/lang/String;");
        String strSafedk_JsonMappingException_getMessage_b9d1436355ce1c7c497dbbf7967d4c39 = safedk_JsonMappingException_getMessage_b9d1436355ce1c7c497dbbf7967d4c39();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;->getMessage()Ljava/lang/String;");
        return strSafedk_JsonMappingException_getMessage_b9d1436355ce1c7c497dbbf7967d4c39;
    }

    public List<Reference> getPath() {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;->getPath()Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/JsonMappingException;->getPath()Ljava/util/List;");
        List<Reference> listSafedk_JsonMappingException_getPath_f870b3e4474e31770db2ad332a3789e0 = safedk_JsonMappingException_getPath_f870b3e4474e31770db2ad332a3789e0();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;->getPath()Ljava/util/List;");
        return listSafedk_JsonMappingException_getPath_f870b3e4474e31770db2ad332a3789e0;
    }

    public void prependPath(Object referrer, int index) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;->prependPath(Ljava/lang/Object;I)V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/JsonMappingException;->prependPath(Ljava/lang/Object;I)V");
            safedk_JsonMappingException_prependPath_a22abe72f6a25d80c209511672acc4ad(referrer, index);
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;->prependPath(Ljava/lang/Object;I)V");
        }
    }

    public void prependPath(Object referrer, String fieldName) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;->prependPath(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/JsonMappingException;->prependPath(Ljava/lang/Object;Ljava/lang/String;)V");
            safedk_JsonMappingException_prependPath_b1625b6d3ed84b521a59e1e99e0657b4(referrer, fieldName);
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;->prependPath(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    public void prependPath(Reference r) {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;->prependPath(Lorg/codehaus/jackson/map/JsonMappingException$Reference;)V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/JsonMappingException;->prependPath(Lorg/codehaus/jackson/map/JsonMappingException$Reference;)V");
            safedk_JsonMappingException_prependPath_3d60dd8b4c78589d0e11bc6dde4911b2(r);
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;->prependPath(Lorg/codehaus/jackson/map/JsonMappingException$Reference;)V");
        }
    }

    @Override // org.codehaus.jackson.JsonProcessingException, java.lang.Throwable
    public String toString() {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;->toString()Ljava/lang/String;");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/JsonMappingException;->toString()Ljava/lang/String;");
        String strSafedk_JsonMappingException_toString_d88d98bea372b99bd024f5df7f69d589 = safedk_JsonMappingException_toString_d88d98bea372b99bd024f5df7f69d589();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/JsonMappingException;->toString()Ljava/lang/String;");
        return strSafedk_JsonMappingException_toString_d88d98bea372b99bd024f5df7f69d589;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class Reference implements Serializable {
        private static final long serialVersionUID = 1;
        protected String _fieldName;
        protected Object _from;
        protected int _index;

        protected Reference() {
            this._index = -1;
        }

        public Reference(Object from) {
            this._index = -1;
            this._from = from;
        }

        public Reference(Object from, String fieldName) {
            this._index = -1;
            this._from = from;
            if (fieldName == null) {
                throw new NullPointerException("Can not pass null fieldName");
            }
            this._fieldName = fieldName;
        }

        public Reference(Object from, int index) {
            this._index = -1;
            this._from = from;
            this._index = index;
        }

        public void setFrom(Object o) {
            this._from = o;
        }

        public void setFieldName(String n) {
            this._fieldName = n;
        }

        public void setIndex(int ix) {
            this._index = ix;
        }

        public Object getFrom() {
            return this._from;
        }

        public String getFieldName() {
            return this._fieldName;
        }

        public int getIndex() {
            return this._index;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            Class<?> cls = this._from instanceof Class ? (Class) this._from : this._from.getClass();
            Package pkg = cls.getPackage();
            if (pkg != null) {
                sb.append(pkg.getName());
                sb.append('.');
            }
            sb.append(cls.getSimpleName());
            sb.append('[');
            if (this._fieldName != null) {
                sb.append('\"');
                sb.append(this._fieldName);
                sb.append('\"');
            } else if (this._index >= 0) {
                sb.append(this._index);
            } else {
                sb.append('?');
            }
            sb.append(']');
            return sb.toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonMappingException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonMappingException(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonMappingException(String p1, JsonLocation p2, StartTimeStats p3) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private JsonMappingException(String p1, JsonLocation p2, Throwable p3, StartTimeStats p4) {
        super("SafeDK: SDK com.fasterxml.jackson has been disabled");
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.fasterxml.jackson|Lorg/codehaus/jackson/map/JsonMappingException;-><init>(Ljava/lang/String;Lorg/codehaus/jackson/JsonLocation;Ljava/lang/Throwable;)V")) {
            super(p1, p2, p3);
        }
    }

    public static JsonMappingException safedk_JsonMappingException_from_32806e15a833cd666f17720b783cb758(JsonParser p0, String p1) {
        return new JsonMappingException(p1, p0.getTokenLocation());
    }

    public static JsonMappingException safedk_JsonMappingException_from_eac2c80c5101c566c48d8eceef02a20b(JsonParser p0, String p1, Throwable p2) {
        return new JsonMappingException(p1, p0.getTokenLocation(), p2);
    }

    public static JsonMappingException safedk_JsonMappingException_wrapWithPath_c8ba22e191918467704589f484d08351(Throwable p0, Object p1, String p2) {
        return wrapWithPath(p0, new Reference(p1, p2));
    }

    public static JsonMappingException safedk_JsonMappingException_wrapWithPath_4d74e61fe5746d99aee5f722dd4a581a(Throwable p0, Object p1, int p2) {
        return wrapWithPath(p0, new Reference(p1, p2));
    }

    public static JsonMappingException safedk_JsonMappingException_wrapWithPath_a1b2ca048e21cc81eb17bb0bca103266(Throwable p0, Reference p1) {
        JsonMappingException jme;
        if (p0 instanceof JsonMappingException) {
            jme = (JsonMappingException) p0;
        } else {
            String msg = p0.getMessage();
            if (msg == null || msg.length() == 0) {
                msg = "(was " + p0.getClass().getName() + ")";
            }
            jme = new JsonMappingException(msg, (JsonLocation) null, p0);
        }
        jme.prependPath(p1);
        return jme;
    }

    public List<Reference> safedk_JsonMappingException_getPath_f870b3e4474e31770db2ad332a3789e0() {
        return this._path == null ? Collections.emptyList() : Collections.unmodifiableList(this._path);
    }

    public void safedk_JsonMappingException_prependPath_b1625b6d3ed84b521a59e1e99e0657b4(Object p0, String p1) {
        Reference ref = new Reference(p0, p1);
        prependPath(ref);
    }

    public void safedk_JsonMappingException_prependPath_a22abe72f6a25d80c209511672acc4ad(Object p0, int p1) {
        Reference ref = new Reference(p0, p1);
        prependPath(ref);
    }

    public void safedk_JsonMappingException_prependPath_3d60dd8b4c78589d0e11bc6dde4911b2(Reference p0) {
        if (this._path == null) {
            this._path = new LinkedList<>();
        }
        if (this._path.size() < 1000) {
            this._path.addFirst(p0);
        }
    }

    public String safedk_JsonMappingException_getMessage_b9d1436355ce1c7c497dbbf7967d4c39() {
        String msg = super.getMessage();
        if (this._path != null) {
            StringBuilder sb = msg == null ? new StringBuilder() : new StringBuilder(msg);
            sb.append(" (through reference chain: ");
            _appendPathDesc(sb);
            sb.append(')');
            return sb.toString();
        }
        return msg;
    }

    public String safedk_JsonMappingException_toString_d88d98bea372b99bd024f5df7f69d589() {
        return getClass().getName() + ": " + getMessage();
    }

    protected void safedk_JsonMappingException__appendPathDesc_ef567425e09385ec67cfce58669e749a(StringBuilder p0) {
        Iterator<Reference> it = this._path.iterator();
        while (it.hasNext()) {
            p0.append(it.next().toString());
            if (it.hasNext()) {
                p0.append("->");
            }
        }
    }
}
