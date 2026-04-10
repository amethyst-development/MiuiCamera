package A;

import android.text.TextUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: renamed from: A.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0555e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Gson f292a = new GsonBuilder().setPrettyPrinting().create();

    @JacocoForceIgnore
    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            new JsonParser().parse(str);
            return true;
        } catch (JsonParseException unused) {
            return false;
        }
    }

    public static Object b(Class cls, String str) {
        Gson gson = f292a;
        if (gson == null) {
            return null;
        }
        try {
            return gson.fromJson(str, cls);
        } catch (JsonParseException e) {
            Log.w("JsonUtils", "parse: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    public static <T> T c(String str, Type type) {
        Gson gson = f292a;
        if (gson == null) {
            return null;
        }
        try {
            return (T) gson.fromJson(str, type);
        } catch (JsonParseException e) {
            Log.w("JsonUtils", "parse: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    public static void d(Object obj, File file) throws IOException {
        FileWriter fileWriter = new FileWriter(file);
        f292a.toJson(obj, fileWriter);
        fileWriter.flush();
        fileWriter.close();
    }
}
