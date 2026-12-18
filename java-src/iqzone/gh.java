package iqzone;

import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: EngineFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class gh {
    public static gg<? extends fy> a(fj context, fy engineType, gt renderEngineProvider, Map<String, String> globalProperties, ExecutorService bulkThreads) {
        switch (engineType.a()) {
            case 1:
                gg<? extends fy> returnVal = new gf<>(context, globalProperties, renderEngineProvider, (gb) engineType, bulkThreads);
                return returnVal;
            case 2:
                gg<? extends fy> returnVal2 = new gm(context, globalProperties, renderEngineProvider, (fw) engineType, bulkThreads);
                return returnVal2;
            case 3:
                gg<? extends fy> returnVal3 = new gl(context, globalProperties, renderEngineProvider, (gb) engineType, bulkThreads);
                return returnVal3;
            case 4:
                gg<? extends fy> returnVal4 = new gn(context, globalProperties, renderEngineProvider, (gb) engineType, bulkThreads);
                return returnVal4;
            default:
                throw new IllegalArgumentException("Invalid engine type");
        }
    }
}
