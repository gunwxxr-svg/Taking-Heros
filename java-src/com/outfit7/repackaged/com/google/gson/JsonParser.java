package com.outfit7.repackaged.com.google.gson;

import com.outfit7.repackaged.com.google.gson.stream.JsonReader;
import com.outfit7.repackaged.com.google.gson.stream.JsonToken;
import com.outfit7.repackaged.com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: loaded from: classes4.dex */
public final class JsonParser {
    public JsonElement parse(String json) throws JsonSyntaxException {
        return parse(new StringReader(json));
    }

    public JsonElement parse(Reader json) throws JsonSyntaxException, JsonIOException {
        try {
            JsonReader jsonReader = new JsonReader(json);
            JsonElement element = parse(jsonReader);
            if (!element.isJsonNull() && jsonReader.peek() != JsonToken.END_DOCUMENT) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
            return element;
        } catch (MalformedJsonException e) {
            throw new JsonSyntaxException(e);
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        } catch (NumberFormatException e3) {
            throw new JsonSyntaxException(e3);
        }
    }

    public JsonElement parse(JsonReader json) throws JsonSyntaxException, JsonIOException {
        JsonElement jsonElementCreateJsonNull;
        boolean lenient = json.isLenient();
        json.setLenient(true);
        try {
            try {
                try {
                    jsonElementCreateJsonNull = Streams.parse(json);
                    json.setLenient(lenient);
                } catch (OutOfMemoryError e) {
                    throw new JsonParseException("Failed parsing JSON source: " + json + " to Json", e);
                }
            } catch (JsonParseException e2) {
                if (e2.getCause() instanceof EOFException) {
                    jsonElementCreateJsonNull = JsonNull.createJsonNull();
                    json.setLenient(lenient);
                } else {
                    throw e2;
                }
            } catch (StackOverflowError e3) {
                throw new JsonParseException("Failed parsing JSON source: " + json + " to Json", e3);
            }
            return jsonElementCreateJsonNull;
        } catch (Throwable th) {
            json.setLenient(lenient);
            throw th;
        }
    }
}
