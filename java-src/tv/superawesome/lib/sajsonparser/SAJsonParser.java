package tv.superawesome.lib.sajsonparser;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class SAJsonParser {
    public static void put(JSONObject jsonObject, String key, Object object) {
        if (jsonObject != null && key != null) {
            if (object == null) {
                try {
                    jsonObject.put(key, JSONObject.NULL);
                } catch (JSONException e) {
                }
            } else if (object instanceof SABaseObject) {
                try {
                    jsonObject.put(key, ((SABaseObject) object).writeToJson());
                } catch (JSONException e2) {
                }
            } else {
                try {
                    jsonObject.put(key, object);
                } catch (JSONException e3) {
                }
            }
        }
    }

    public static JSONObject newObject(Object... args) {
        JSONObject jsonObject = new JSONObject();
        if (args != null && args.length != 0) {
            for (int i = 0; i < args.length; i += 2) {
                Object key = null;
                Object val = null;
                try {
                    key = args[i];
                } catch (IndexOutOfBoundsException e) {
                }
                try {
                    val = args[i + 1];
                } catch (IndexOutOfBoundsException e2) {
                }
                if (key != null && (key instanceof String) && val != null) {
                    put(jsonObject, (String) key, val);
                }
            }
        }
        return jsonObject;
    }

    public static JSONObject newObject(String json) {
        if (json == null) {
            return new JSONObject();
        }
        try {
            return new JSONObject(json);
        } catch (JSONException e) {
            return new JSONObject();
        }
    }

    public static JSONArray newArray(String json) {
        if (json == null) {
            return new JSONArray();
        }
        try {
            return new JSONArray(json);
        } catch (JSONException e) {
            return new JSONArray();
        }
    }

    public static JSONArray newArray(Object... args) {
        JSONArray jsonArray = new JSONArray();
        if (args != null) {
            for (Object arg : args) {
                jsonArray.put(arg);
            }
        }
        return jsonArray;
    }

    public static Object get(JSONObject jsonObject, String key) {
        if (jsonObject == null || jsonObject.isNull(key)) {
            return null;
        }
        try {
            return jsonObject.get(key);
        } catch (JSONException e) {
            return null;
        }
    }

    public static Object get(JSONObject jsonObject, String key, Object def) {
        if (jsonObject != null && !jsonObject.isNull(key)) {
            try {
                return jsonObject.get(key);
            } catch (JSONException e) {
                return def;
            }
        }
        return def;
    }

    public static String getString(JSONObject jsonObject, String key) {
        Object object = get(jsonObject, key);
        if (object == null || !(object instanceof String)) {
            return null;
        }
        return (String) object;
    }

    public static String getString(JSONObject jsonObject, String key, String def) {
        Object object = get(jsonObject, key);
        return (object == null || !(object instanceof String)) ? def : (String) object;
    }

    public static boolean getBoolean(JSONObject jsonObject, String key) {
        try {
            return jsonObject.getBoolean(key);
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean getBoolean(JSONObject jsonObject, String key, boolean def) {
        try {
            boolean def2 = jsonObject.getBoolean(key);
            return def2;
        } catch (Exception e) {
            return def;
        }
    }

    public static int getInt(JSONObject jsonObject, String key) {
        try {
            return jsonObject.getInt(key);
        } catch (Exception e) {
            return 0;
        }
    }

    public static int getInt(JSONObject jsonObject, String key, int def) {
        try {
            int def2 = jsonObject.getInt(key);
            return def2;
        } catch (Exception e) {
            return def;
        }
    }

    public static double getDouble(JSONObject jsonObject, String key) {
        try {
            return jsonObject.getDouble(key);
        } catch (Exception e) {
            return 0.0d;
        }
    }

    public static double getDouble(JSONObject jsonObject, String key, double def) {
        try {
            double def2 = jsonObject.getDouble(key);
            return def2;
        } catch (Exception e) {
            return def;
        }
    }

    public static long getLong(JSONObject jsonObject, String key) {
        try {
            return jsonObject.getLong(key);
        } catch (Exception e) {
            return 0L;
        }
    }

    public static long getLong(JSONObject jsonObject, String key, long def) {
        try {
            long def2 = jsonObject.getLong(key);
            return def2;
        } catch (Exception e) {
            return def;
        }
    }

    public static JSONObject getJsonObject(JSONObject jsonObject, String key) {
        Object object = get(jsonObject, key);
        return (object == null || !(object instanceof JSONObject)) ? new JSONObject() : (JSONObject) object;
    }

    public static JSONObject getJsonObject(JSONObject jsonObject, String key, JSONObject def) {
        Object object = get(jsonObject, key);
        return (object == null || !(object instanceof JSONObject)) ? def : (JSONObject) object;
    }

    public static JSONArray getJsonArray(JSONObject jsonObject, String key) {
        Object object = get(jsonObject, key);
        return (object == null || !(object instanceof JSONArray)) ? new JSONArray() : (JSONArray) object;
    }

    public static JSONArray getJsonArray(JSONObject jsonObject, String key, JSONArray def) {
        Object object = get(jsonObject, key);
        return (object == null || !(object instanceof JSONArray)) ? def : (JSONArray) object;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <A, B> List<A> getListFromJsonArray(JSONArray jsonArray, SAJsonToList<A, B> sAJsonToList) {
        ArrayList arrayList = new ArrayList();
        if (jsonArray != null) {
            for (int i = 0; i < jsonArray.length(); i++) {
                if (sAJsonToList != 0) {
                    try {
                        Object obj = jsonArray.get(i);
                        if (obj != null) {
                            Object objTraverseItem = sAJsonToList.traverseItem(obj);
                            if (objTraverseItem != null) {
                                arrayList.add(objTraverseItem);
                            } else {
                                throw new JSONException("");
                            }
                        } else {
                            throw new JSONException("");
                        }
                    } catch (ClassCastException e) {
                    } catch (JSONException e2) {
                    }
                } else {
                    throw new JSONException("");
                }
            }
        }
        return arrayList;
    }

    public static <A, B> List<A> getListFromJsonArray(JSONObject jsonObject, String key, SAJsonToList<A, B> listener) {
        JSONArray jsonArray = getJsonArray(jsonObject, key, new JSONArray());
        return getListFromJsonArray(jsonArray, listener);
    }

    public static <A, B> JSONArray getJsonArrayFromList(List<B> arrayList, SAListToJson<A, B> listener) {
        JSONArray jsonArray = new JSONArray();
        if (listener != null) {
            for (B object : arrayList) {
                A item = listener.traverseItem(object);
                if (item != null) {
                    jsonArray.put(item);
                }
            }
        }
        return jsonArray;
    }
}
