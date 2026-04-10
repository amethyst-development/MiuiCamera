package com.xiaomi.onetrack.util;

import A.S;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20426a = "DataConvertUtil";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            try {
                return new JSONObject(map).toString();
            } catch (Exception e) {
                S.m(e, new StringBuilder("map to json error:"), f20426a);
            }
        }
        return "";
    }

    public static Map<String, String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
        } catch (Exception e) {
            S.m(e, new StringBuilder("json to map error:"), f20426a);
        }
        return map;
    }

    public static byte[] a(Object obj) throws Throwable {
        OutputStream outputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream.writeObject(obj);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    o.a((OutputStream) byteArrayOutputStream);
                    o.a((OutputStream) objectOutputStream);
                    return byteArray;
                } catch (IOException e) {
                    e = e;
                    r.b(f20426a, "serialize error:" + e.getMessage());
                    o.a((OutputStream) byteArrayOutputStream);
                    o.a((OutputStream) objectOutputStream);
                    return null;
                }
            } catch (IOException e2) {
                e = e2;
                objectOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
                byteArrayOutputStream2 = byteArrayOutputStream;
                o.a((OutputStream) byteArrayOutputStream2);
                o.a(outputStream);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            byteArrayOutputStream = null;
            objectOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            outputStream = null;
            o.a((OutputStream) byteArrayOutputStream2);
            o.a(outputStream);
            throw th;
        }
    }

    public static Object a(byte[] bArr) throws Throwable {
        ObjectInputStream objectInputStream;
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    try {
                        Object object = objectInputStream.readObject();
                        o.a((InputStream) byteArrayInputStream);
                        o.a((InputStream) objectInputStream);
                        return object;
                    } catch (Exception e) {
                        e = e;
                        r.b(f20426a, "deserialize error:" + e.getMessage());
                        o.a((InputStream) byteArrayInputStream);
                        o.a((InputStream) objectInputStream);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayInputStream2 = byteArrayInputStream;
                    o.a((InputStream) byteArrayInputStream2);
                    o.a((InputStream) objectInputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                objectInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
                byteArrayInputStream2 = byteArrayInputStream;
                o.a((InputStream) byteArrayInputStream2);
                o.a((InputStream) objectInputStream);
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            objectInputStream = null;
            byteArrayInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            objectInputStream = null;
            o.a((InputStream) byteArrayInputStream2);
            o.a((InputStream) objectInputStream);
            throw th;
        }
    }
}
