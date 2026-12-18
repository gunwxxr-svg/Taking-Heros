package com.outfit7.engine.animation;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AddOnCoordinateBuffer {
    public static Map<String, float[]> defaultAddOnCoordBuffer = new HashMap();
    public static Map<String, float[]> fullDefaultAddOnCoordBuffer = new HashMap();

    public static float[] getDefaultCoordinates(String addOnId) {
        return defaultAddOnCoordBuffer.get(addOnId);
    }

    public static void addDefaultCoordinates(String addOnId, float[] coords) {
        defaultAddOnCoordBuffer.put(addOnId, coords);
    }

    public static float[] getFullDefaultCoordinates(String addOnId) {
        return fullDefaultAddOnCoordBuffer.get(addOnId);
    }

    public static void addFullDefaultCoordinates(String addOnId, float[] coords) {
        fullDefaultAddOnCoordBuffer.put(addOnId, coords);
    }
}
