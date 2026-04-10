package com.xiaomi.camera.mivi.qcom;

import A.C0594m2;
import A.N;
import A.N2;
import A.O;
import A.P;
import A.X;
import A3.H2;
import P9.o;
import V1.A;
import Wb.f;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.params.MeteringRectangle;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Size;
import android.util.Xml;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.common.base.Ascii;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.qcom.ParallelTaskDataConverter;
import h.C2661c;
import h.C2663e;
import h.InterfaceC2662d;
import i.C2735l;
import i.C2740q;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Parameter;
import java.lang.reflect.Type;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import k6.C2839b;
import l0.C2862b;
import l4.C;
import m0.C2940b;
import o0.C3074b;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.impl.jam.xml.JamXmlElements;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes5.dex */
public class ParallelTaskDataConverter {
    private static final String ATTR_PARALLEL_DATA_LENGTH = "length";
    private static final String ATTR_PARALLEL_DATA_OFFSET = "offset";
    private static final boolean DEBUG = f.c("parallel.task.data.converter.debug", false);
    private static final String TAG = "ParallelTaskDataConverter";
    private static final String TAG_PARALLEL_DATA = "paralleldata";
    private static final String TYPE_NAME_START = "Type_";
    private static final String TYPE_NAME_START_ARRAYLIST = "TypeArrayList_";
    private static final String TYPE_NAME_START_MAP_KEY = "TypeMapKey_";
    private static final String TYPE_NAME_START_MAP_VALUE = "TypeMapValue_";
    private static final String TYPE_SEPARATOR = "_";
    private static final int XMP_DATA_SIZE = 10000;
    private static volatile ParallelTaskDataConverter sConverter;
    private ConcurrentHashMap<String, ParallelItem> mParallelItemCacheMap = new ConcurrentHashMap<>();
    private ReentrantLock mConvertLock = new ReentrantLock();

    public static class ParallelItem {
        private byte[] data;
        private InterfaceC2662d xmpMeta;
        private String xmpMetadata;

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.camera.mivi.qcom.ParallelTaskDataConverter.ParallelItem.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ ParallelItem(int i10) {
            this();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private ParallelItem() {
        }
    }

    private Object analysisConfusionTypeMemberValue(Context context, String str, String str2) {
        if (!str2.startsWith(TYPE_NAME_START)) {
            return null;
        }
        int iIndexOf = str2.indexOf(" ") + 1;
        int iIndexOf2 = str2.indexOf(TYPE_SEPARATOR, iIndexOf);
        String strSubstring = str2.substring(iIndexOf, iIndexOf2);
        String strSubstring2 = str2.substring(iIndexOf2 + 1);
        try {
            Object objCreateConfusionTypeInstance = createConfusionTypeInstance(strSubstring);
            if (objCreateConfusionTypeInstance == null) {
                Log.i(TAG, "analysis confusion type member, instance is null", new Object[0]);
                return null;
            }
            jsonToMemberVariable(context, objCreateConfusionTypeInstance, new JSONObject(strSubstring2));
            return objCreateConfusionTypeInstance;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: boolean */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean assignClassMemberVariable(Context context, Object obj, String str, String str2) {
        Field declaredField;
        String string;
        byte b;
        boolean z4;
        String str3 = "assign class member variable, value object is null, fieldType: ";
        try {
            declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            string = declaredField.getType().toString();
            if (DEBUG) {
                Log.d(TAG, "assignClassMemberVariable name: " + str + ", value: " + str2 + ", fieldType: " + string, new Object[0]);
            }
            switch (string.hashCode()) {
                case -1758293113:
                    b = !string.equals("class android.location.Location") ? (byte) -1 : (byte) 24;
                    break;
                case -1603904083:
                    if (string.equals("class java.lang.Character")) {
                        b = 13;
                        break;
                    }
                    break;
                case -1325958191:
                    if (string.equals(XmlErrorCodes.DOUBLE)) {
                        b = 7;
                        break;
                    }
                    break;
                case -1228850172:
                    if (string.equals("class java.lang.Byte")) {
                        b = 9;
                        break;
                    }
                    break;
                case -1228562056:
                    if (string.equals("class java.lang.Long")) {
                        b = 12;
                        break;
                    }
                    break;
                case -1066470206:
                    if (string.equals("class java.lang.Integer")) {
                        b = 11;
                        break;
                    }
                    break;
                case -189404693:
                    if (string.equals("class android.graphics.Bitmap")) {
                        b = 23;
                        break;
                    }
                    break;
                case 104431:
                    if (string.equals(XmlErrorCodes.INT)) {
                        b = 3;
                        break;
                    }
                    break;
                case 3039496:
                    if (string.equals("byte")) {
                        b = 1;
                        break;
                    }
                    break;
                case 3052374:
                    if (string.equals("char")) {
                        b = 5;
                        break;
                    }
                    break;
                case 3327612:
                    if (string.equals(XmlErrorCodes.LONG)) {
                        b = 4;
                        break;
                    }
                    break;
                case 64711720:
                    if (string.equals("boolean")) {
                        b = 0;
                        break;
                    }
                    break;
                case 97526364:
                    if (string.equals("float")) {
                        b = 6;
                        break;
                    }
                    break;
                case 109413500:
                    if (string.equals("short")) {
                        b = 2;
                        break;
                    }
                    break;
                case 216618354:
                    if (string.equals("class android.graphics.PointF")) {
                        b = 22;
                        break;
                    }
                    break;
                case 239044557:
                    if (string.equals("class java.lang.Double")) {
                        b = 15;
                        break;
                    }
                    break;
                case 474318382:
                    if (string.equals("class android.hardware.camera2.params.MeteringRectangle")) {
                        b = 25;
                        break;
                    }
                    break;
                case 563652320:
                    if (string.equals("class java.lang.Float")) {
                        b = 14;
                        break;
                    }
                    break;
                case 575539456:
                    if (string.equals("class java.lang.Short")) {
                        b = 10;
                        break;
                    }
                    break;
                case 673016845:
                    if (string.equals("class java.lang.String")) {
                        b = 16;
                        break;
                    }
                    break;
                case 692373231:
                    if (string.equals("class [B")) {
                        b = 18;
                        break;
                    }
                    break;
                case 692373238:
                    if (string.equals("class [I")) {
                        b = 19;
                        break;
                    }
                    break;
                case 1249401126:
                    if (string.equals("class android.util.Size")) {
                        b = 17;
                        break;
                    }
                    break;
                case 1335156652:
                    if (string.equals("class java.lang.Boolean")) {
                        b = 8;
                        break;
                    }
                    break;
                case 1421687343:
                    if (string.equals("class java.util.ArrayList")) {
                        b = Ascii.SUB;
                        break;
                    }
                    break;
                case 1532551846:
                    if (string.equals("class android.graphics.RectF")) {
                        b = 21;
                        break;
                    }
                    break;
                case 2001605736:
                    if (string.equals("class java.util.concurrent.ConcurrentHashMap")) {
                        b = Ascii.ESC;
                        break;
                    }
                    break;
                case 2127647136:
                    if (string.equals("class android.graphics.Rect")) {
                        b = 20;
                        break;
                    }
                    break;
            }
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e = e;
            str3 = null;
        }
        try {
            try {
                switch (b) {
                    case 0:
                        z4 = true;
                        str3 = null;
                        declaredField.set(obj, Boolean.valueOf(Boolean.parseBoolean(str2)));
                        return z4;
                    case 1:
                        z4 = true;
                        str3 = null;
                        declaredField.set(obj, Byte.valueOf(Byte.parseByte(str2)));
                        return z4;
                    case 2:
                        z4 = true;
                        str3 = null;
                        declaredField.set(obj, Short.valueOf(Short.parseShort(str2)));
                        return z4;
                    case 3:
                        z4 = true;
                        str3 = null;
                        declaredField.set(obj, Integer.valueOf(Integer.parseInt(str2)));
                        return z4;
                    case 4:
                        z4 = true;
                        str3 = null;
                        declaredField.set(obj, Long.valueOf(Long.parseLong(str2)));
                        return z4;
                    case 5:
                        z4 = true;
                        str3 = null;
                        declaredField.set(obj, Character.valueOf(str2.charAt(0)));
                        return z4;
                    case 6:
                        z4 = true;
                        declaredField.set(obj, Float.valueOf(Float.parseFloat(str2)));
                        return z4;
                    case 7:
                        z4 = true;
                        declaredField.set(obj, Double.valueOf(Double.parseDouble(str2)));
                        return z4;
                    case 8:
                        z4 = true;
                        declaredField.set(obj, Boolean.valueOf(str2));
                        return z4;
                    case 9:
                        z4 = true;
                        declaredField.set(obj, Byte.valueOf(str2));
                        return z4;
                    case 10:
                        z4 = true;
                        declaredField.set(obj, Short.valueOf(str2));
                        return z4;
                    case 11:
                        z4 = true;
                        declaredField.set(obj, Integer.valueOf(str2));
                        return z4;
                    case 12:
                        z4 = true;
                        declaredField.set(obj, Long.valueOf(str2));
                        return z4;
                    case 13:
                        z4 = true;
                        declaredField.set(obj, Character.valueOf(str2.charAt(0)));
                        return z4;
                    case 14:
                        z4 = true;
                        declaredField.set(obj, Float.valueOf(str2));
                        return z4;
                    case 15:
                        z4 = true;
                        declaredField.set(obj, Double.valueOf(str2));
                        return z4;
                    case 16:
                        z4 = true;
                        declaredField.set(obj, str2);
                        return z4;
                    case 17:
                        z4 = true;
                        declaredField.set(obj, Size.parseSize(str2));
                        return z4;
                    case 18:
                        z4 = true;
                        declaredField.set(obj, stringToByteArray(str2, true));
                        return z4;
                    case 19:
                        declaredField.set(obj, (int[]) stringToObjectViaGson(str2, new TypeToken<int[]>() { // from class: com.xiaomi.camera.mivi.qcom.ParallelTaskDataConverter.1
                        }.getType()));
                        z4 = true;
                        return z4;
                    case 20:
                        declaredField.set(obj, (Rect) unSerializeParcelableData(context.getClassLoader(), str2));
                        z4 = true;
                        return z4;
                    case 21:
                        declaredField.set(obj, (RectF) unSerializeParcelableData(context.getClassLoader(), str2));
                        z4 = true;
                        return z4;
                    case 22:
                        declaredField.set(obj, (PointF) unSerializeParcelableData(context.getClassLoader(), str2));
                        z4 = true;
                        return z4;
                    case 23:
                        byte[] bArrStringToByteArray = stringToByteArray(str2, true);
                        declaredField.set(obj, BitmapFactory.decodeByteArray(bArrStringToByteArray, 0, bArrStringToByteArray.length));
                        z4 = true;
                        return z4;
                    case 24:
                        declaredField.set(obj, (Location) unSerializeParcelableData(context.getClassLoader(), str2));
                        z4 = true;
                        return z4;
                    case 25:
                        try {
                            JSONObject jSONObject = new JSONObject(str2);
                            declaredField.set(obj, new MeteringRectangle((Rect) unSerializeParcelableData(context.getClassLoader(), (String) jSONObject.get("rect")), jSONObject.getInt("weight")));
                            z4 = true;
                            return z4;
                        } catch (JSONException e2) {
                            throw new RuntimeException(e2);
                        }
                    case 26:
                        int iIndexOf = str2.indexOf(TYPE_NAME_START_ARRAYLIST) + 14;
                        int iIndexOf2 = str2.indexOf(TYPE_SEPARATOR, iIndexOf);
                        String strSubstring = str2.substring(iIndexOf, iIndexOf2);
                        String strSubstring2 = str2.substring(iIndexOf2 + 1);
                        if ("class java.lang.String".equals(strSubstring)) {
                            declaredField.set(obj, (ArrayList) stringToObjectViaGson(strSubstring2, new TypeToken<ArrayList<String>>() { // from class: com.xiaomi.camera.mivi.qcom.ParallelTaskDataConverter.2
                            }.getType()));
                            z4 = true;
                            return z4;
                        }
                        Log.w(TAG, "assign class member variable, fieldType: " + string + ", valueType: " + strSubstring + ", value: " + str2, new Object[0]);
                        return false;
                    case 27:
                        int iIndexOf3 = str2.indexOf(TYPE_NAME_START_MAP_KEY) + 11;
                        String strSubstring3 = str2.substring(iIndexOf3, str2.indexOf(TYPE_SEPARATOR, iIndexOf3));
                        int iIndexOf4 = str2.indexOf(TYPE_NAME_START_MAP_VALUE) + 13;
                        int iIndexOf5 = str2.indexOf(TYPE_SEPARATOR, iIndexOf4);
                        String strSubstring4 = str2.substring(iIndexOf4, iIndexOf5);
                        String strSubstring5 = str2.substring(iIndexOf5 + 1);
                        if ("class java.lang.Long".equals(strSubstring3) && "class [I".equals(strSubstring4)) {
                            declaredField.set(obj, (ConcurrentHashMap) stringToObjectViaGson(strSubstring5, new TypeToken<ConcurrentHashMap<Long, int[]>>() { // from class: com.xiaomi.camera.mivi.qcom.ParallelTaskDataConverter.3
                            }.getType()));
                        } else {
                            if (!"class java.lang.Long".equals(strSubstring3) || !"class android.graphics.Rect".equals(strSubstring4)) {
                                Log.w(TAG, "assign class member variable, fieldType: " + string + ", keyType: " + strSubstring3 + ", valueType: " + strSubstring4 + ", value: " + str2, new Object[0]);
                                return false;
                            }
                            declaredField.set(obj, (ConcurrentHashMap) stringToObjectViaGson(strSubstring5, new TypeToken<ConcurrentHashMap<Long, Rect>>() { // from class: com.xiaomi.camera.mivi.qcom.ParallelTaskDataConverter.4
                            }.getType()));
                        }
                        z4 = true;
                        return z4;
                    default:
                        Object objAnalysisConfusionTypeMemberValue = analysisConfusionTypeMemberValue(context, str, str2);
                        if (objAnalysisConfusionTypeMemberValue != null) {
                            declaredField.set(obj, objAnalysisConfusionTypeMemberValue);
                            z4 = true;
                            return z4;
                        }
                        Log.w(TAG, "assign class member variable, value object is null, fieldType: " + string + ", name: " + str + ", value: " + str2, new Object[0]);
                        return false;
                }
            } catch (IllegalAccessException | NoSuchFieldException e4) {
                e = e4;
                str3 = null;
                Log.e(TAG, "assign class member variable, e: ", e);
                return str3;
            }
        } catch (IllegalAccessException | NoSuchFieldException e7) {
            e = e7;
            Log.e(TAG, "assign class member variable, e: ", e);
            return str3;
        }
    }

    private Object createConfusionTypeInstance(String str) {
        try {
            Constructor<?>[] declaredConstructors = Class.forName(str).getDeclaredConstructors();
            Object objNewInstance = null;
            for (int i10 = 0; i10 < declaredConstructors.length; i10++) {
                try {
                    Constructor<?> constructor = declaredConstructors[i10];
                    if (DEBUG) {
                        Log.d(TAG, "createConfusionTypeInstance, type " + str + ", constructor[" + i10 + "]: " + constructor, new Object[0]);
                    }
                    Parameter[] parameters = constructor.getParameters();
                    Object[] objArr = new Object[parameters.length];
                    for (int i11 = 0; i11 < parameters.length; i11++) {
                        String string = parameters[i11].getType().toString();
                        objArr[i11] = getSpecifiedTypeValue(string);
                        if (DEBUG) {
                            Log.d(TAG, "createConfusionTypeInstance, constructor's parameter[" + i11 + "]: " + string + ", initArgs[" + i11 + "]: " + objArr[i11], new Object[0]);
                        }
                    }
                    objNewInstance = constructor.newInstance(objArr);
                } catch (Throwable th2) {
                    Log.w(TAG, "create confusion type instance, type: " + str + ", index: " + i10 + ", t:", th2);
                }
                if (objNewInstance != null) {
                    break;
                }
            }
            return objNewInstance;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private o createParallelTaskData(Context context, JSONObject jSONObject) {
        try {
            Constructor declaredConstructor = o.class.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            o oVar = (o) declaredConstructor.newInstance(null);
            jsonToMemberVariable(context, oVar, jSONObject);
            return oVar;
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private boolean dataToJsonRecursiveCallCheck(ArrayList<String> arrayList, String str) {
        if (arrayList.size() == 0) {
            return false;
        }
        if (arrayList.size() > 9) {
            Log.w(TAG, "dataToJsonRecursiveCallCheck, recursion may cause exceptions: " + arrayList, new Object[0]);
            return true;
        }
        if (!isInnerClass((String) H2.f(1, arrayList), str)) {
            return false;
        }
        Log.w(TAG, "memberVariableDataToJSON, member stack: " + arrayList + ", class: " + str, new Object[0]);
        return true;
    }

    private byte[] generateJpegWithXmp(byte[] bArr, ParallelItem parallelItem) {
        ByteArrayInputStream byteArrayInputStream;
        int length = bArr.length + parallelItem.data.length + 10000;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        hb.b bVarC = hb.b.c();
        long j10 = length;
        synchronized (bVarC) {
            bVarC.f22406a.put(lValueOf + "_160", Long.valueOf(j10));
        }
        byte[] byteArray = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
        } catch (C2661c | IOException e) {
            Log.e(TAG, "generate jpeg with xmp e: ", e);
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
            try {
                InterfaceC2662d interfaceC2662d = parallelItem.xmpMeta;
                InterfaceC2662d interfaceC2662d2 = interfaceC2662d;
                if (interfaceC2662d == null) {
                    int i10 = C2839b.f23279a;
                    C2740q c2740q = C2663e.f22296a;
                    C2735l c2735l = new C2735l();
                    c2735l.o("http://ns.xiaomi.com/photos/1.0/camera/", "XMPMeta", parallelItem.xmpMetadata);
                    interfaceC2662d2 = c2735l;
                }
                C2839b.e(byteArrayInputStream, byteArrayOutputStream, interfaceC2662d2);
                byteArrayOutputStream.write(parallelItem.data);
                byteArrayOutputStream.flush();
                byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                byteArrayInputStream.close();
                hb.b bVarC2 = hb.b.c();
                synchronized (bVarC2) {
                    bVarC2.f22406a.remove(lValueOf + "_160");
                }
                return byteArray;
            } finally {
            }
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private String generateParallelXmpMetadata(byte[] bArr) {
        try {
            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
            StringWriter stringWriter = new StringWriter();
            xmlSerializerNewSerializer.setOutput(stringWriter);
            xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
            xmlSerializerNewSerializer.startTag(null, TAG_PARALLEL_DATA);
            xmlSerializerNewSerializer.attribute(null, "offset", String.valueOf(bArr.length));
            xmlSerializerNewSerializer.attribute(null, "length", String.valueOf(bArr.length));
            xmlSerializerNewSerializer.endTag(null, TAG_PARALLEL_DATA);
            xmlSerializerNewSerializer.endDocument();
            return stringWriter.toString();
        } catch (IOException e) {
            Log.e(TAG, "generate parallel xmp Metadata, Failed to generate parallel task data xmp metadata.", e);
            return null;
        }
    }

    private String getCacheMapKey(String str, long j10) {
        return str + "|" + j10;
    }

    private Path getThumbnailPath(Context context, String str) {
        String strC = q4.d.c(context, str);
        if (TextUtils.isEmpty(strC)) {
            C2862b.b().getClass();
            C2940b c2940bG = C3074b.G(str);
            Log.d(TAG, "get thumbnail file path, saveTask: " + c2940bG, new Object[0]);
            if (c2940bG != null) {
                strC = c2940bG.f24005j;
            }
        }
        if (TextUtils.isEmpty(strC)) {
            return null;
        }
        return Paths.get(strC, new String[0]);
    }

    public static ParallelTaskDataConverter instance() {
        if (sConverter == null) {
            synchronized (ParallelTaskDataConverter.class) {
                try {
                    if (sConverter == null) {
                        sConverter = new ParallelTaskDataConverter();
                    }
                } finally {
                }
            }
        }
        return sConverter;
    }

    private boolean isInnerClass(String str, String str2) {
        return !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str.length() < str2.length() && str2.startsWith(str) && str2.charAt(str.length()) == '$';
    }

    private boolean isMemberNeedToSkip(String str, String str2, int i10, Object obj) {
        int i11 = i10 & 8;
        if (((i11 == 0 || (i10 & 16) == 0) && (i10 & 128) == 0) || !isBasicTypeOrString(str2)) {
            return !(i11 == 0 || (i10 & 16) == 0 || !"class java.lang.Object".equals(str2)) || str2.contains(JamXmlElements.INTERFACE) || str2.equals(str) || isMemberUnassigned(str2, obj);
        }
        return true;
    }

    private boolean isNeedCovertType(String str) {
        str.getClass();
        switch (str) {
            case "class android.media.Image":
            case "class android.hardware.camera2.CaptureResult":
            case "class com.xiaomi.camera.core.ImageProcessor":
            case "class com.android.camera2.CameraCapabilities":
            case "class com.xiaomi.engine.BufferFormat":
            case "class com.xiaomi.camera.core.ExifData":
            case "class com.android.zxing.decoders.DocumentDecoder$DocumentBean":
            case "class com.xiaomi.protocol.ICustomCaptureResult":
                return false;
            default:
                return true;
        }
    }

    private boolean isNeedParallelTaskDataConvert(int i10) {
        return i10 == 163 || i10 == 167 || i10 == 171 || i10 == 173 || i10 == 175 || i10 == 188 || i10 == 205 || i10 == 225 || i10 == 229;
    }

    private void jsonToMemberVariable(Context context, Object obj, JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String jsonStringValue = getJsonStringValue(jSONObject, next);
            if (DEBUG) {
                Log.d(TAG, N.g("jsonToMemberVariable name: ", next, ", value: ", jsonStringValue), new Object[0]);
            }
            if (jsonStringValue != null) {
                assignClassMemberVariable(context, obj, next, jsonStringValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCacheSizeInfo$0(AtomicInteger atomicInteger, String str, ParallelItem parallelItem) {
        atomicInteger.addAndGet(parallelItem.data.length);
    }

    private String memberVariableDataToJSON(Object obj, ArrayList<String> arrayList) {
        Field[] fieldArr;
        int i10;
        JSONObject jSONObject = new JSONObject();
        Class<?> cls = obj.getClass();
        Field[] declaredFields = cls.getDeclaredFields();
        String name = cls.getName();
        if (dataToJsonRecursiveCallCheck(arrayList, name)) {
            return null;
        }
        arrayList.add(name);
        boolean z4 = true;
        try {
            try {
                int length = declaredFields.length;
                int i11 = 0;
                while (i11 < length) {
                    Field field = declaredFields[i11];
                    String name2 = field.getName();
                    field.setAccessible(z4);
                    Object obj2 = field.get(obj);
                    String string = field.getType().toString();
                    int modifiers = field.getModifiers();
                    boolean z7 = DEBUG;
                    if (z7) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("memberVariableDataToJSON name: ");
                        sb2.append(name2);
                        fieldArr = declaredFields;
                        sb2.append(", value: ");
                        sb2.append(obj2);
                        sb2.append(", type: ");
                        sb2.append(string);
                        sb2.append(", modifiers: 0x");
                        sb2.append(Integer.toHexString(modifiers));
                        i10 = length;
                        Log.d(TAG, sb2.toString(), new Object[0]);
                    } else {
                        fieldArr = declaredFields;
                        i10 = length;
                    }
                    if (!isMemberNeedToSkip(cls.toString(), string, modifiers, obj2)) {
                        String strValueToString = valueToString(string, name2, obj2, arrayList);
                        if (!TextUtils.isEmpty(strValueToString)) {
                            if (z7) {
                                Log.d(TAG, "memberVariableDataToJSON name: " + name2 + ", valueStr: " + strValueToString, new Object[0]);
                            }
                            jSONObject.put(name2, strValueToString);
                        }
                    }
                    i11++;
                    declaredFields = fieldArr;
                    length = i10;
                    z4 = true;
                }
                String string2 = jSONObject.toString();
                arrayList.remove(arrayList.size() - 1);
                return string2;
            } catch (IllegalAccessException | JSONException e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th2) {
            arrayList.remove(arrayList.size() - 1);
            throw th2;
        }
    }

    private byte[] parallelTaskDataToBytes(o oVar) {
        String strMemberVariableDataToJSON;
        Log.d(TAG, "parallel task data to bytes, data: " + oVar, new Object[0]);
        if (oVar == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            strMemberVariableDataToJSON = memberVariableDataToJSON(oVar, new ArrayList<>());
        } catch (Throwable th2) {
            Log.e(TAG, "parallel task data to bytes, e: ", th2);
            strMemberVariableDataToJSON = null;
        }
        if (strMemberVariableDataToJSON == null) {
            return null;
        }
        boolean z4 = DEBUG;
        if (z4) {
            Log.d(TAG, "parallelTaskDataToBytes string.len: " + strMemberVariableDataToJSON.length() + ", string: " + strMemberVariableDataToJSON, new Object[0]);
        }
        String strEncodeToString = Base64.getEncoder().encodeToString(strMemberVariableDataToJSON.getBytes());
        if (z4) {
            Log.d(TAG, "parallelTaskDataToBytes encode string.len: " + strEncodeToString.length() + ", string: " + strEncodeToString, new Object[0]);
        }
        byte[] bArrStringToByteArray = stringToByteArray(strEncodeToString, true);
        Log.d(TAG, "parallel task data to bytes, encodeStr.len: " + strEncodeToString.length() + ", len: " + bArrStringToByteArray.length + ", time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        return bArrStringToByteArray;
    }

    @JacocoIgnore(ignore = false, key = "supportInfinityQuickSnapshot", type = 0)
    public static void release() {
        synchronized (ParallelTaskDataConverter.class) {
            sConverter.mParallelItemCacheMap.clear();
            sConverter.mParallelItemCacheMap = null;
            sConverter.mConvertLock = null;
            sConverter = null;
        }
    }

    private o stringToParallelTaskData(Context context, String str) {
        boolean z4 = DEBUG;
        if (z4) {
            Log.d(TAG, "stringToParallelTaskData string.len: " + str.length() + ", string: " + str, new Object[0]);
        }
        o oVarCreateParallelTaskData = null;
        if (TextUtils.isEmpty(str)) {
            Log.i(TAG, "string to parallel task data, string is empty", new Object[0]);
            return null;
        }
        String str2 = new String(Base64.getDecoder().decode(str));
        if (z4) {
            Log.d(TAG, "stringToParallelTaskData decode string.len: " + str2.length() + ", string: " + str2, new Object[0]);
        }
        try {
            oVarCreateParallelTaskData = createParallelTaskData(context, new JSONObject(str2));
        } catch (Exception e) {
            Log.w(TAG, "string to parallel task data, e: " + e + ", len: " + str2.length() + ", data str: " + str2, new Object[0]);
        }
        Log.d(TAG, "string to parallel task data, parallel task data: " + oVarCreateParallelTaskData, new Object[0]);
        return oVarCreateParallelTaskData;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:160:0x029d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <K, V> String valueToString(String str, String str2, Object obj, ArrayList<String> arrayList) {
        String strObjectToStringViaGson;
        String strMemberVariableDataToJSON;
        str.getClass();
        String strSerializeParcelableObject = null;
        byte b = -1;
        switch (str.hashCode()) {
            case -1758293113:
                if (str.equals("class android.location.Location")) {
                    b = 0;
                }
                break;
            case -1603904083:
                if (str.equals("class java.lang.Character")) {
                    b = 1;
                }
                break;
            case -1325958191:
                if (str.equals(XmlErrorCodes.DOUBLE)) {
                    b = 2;
                }
                break;
            case -1228850172:
                if (str.equals("class java.lang.Byte")) {
                    b = 3;
                }
                break;
            case -1228562056:
                if (str.equals("class java.lang.Long")) {
                    b = 4;
                }
                break;
            case -1066470206:
                if (str.equals("class java.lang.Integer")) {
                    b = 5;
                }
                break;
            case -189404693:
                if (str.equals("class android.graphics.Bitmap")) {
                    b = 6;
                }
                break;
            case 104431:
                if (str.equals(XmlErrorCodes.INT)) {
                    b = 7;
                }
                break;
            case 3039496:
                if (str.equals("byte")) {
                    b = 8;
                }
                break;
            case 3052374:
                if (str.equals("char")) {
                    b = 9;
                }
                break;
            case 3327612:
                if (str.equals(XmlErrorCodes.LONG)) {
                    b = 10;
                }
                break;
            case 64711720:
                if (str.equals("boolean")) {
                    b = 11;
                }
                break;
            case 97526364:
                if (str.equals("float")) {
                    b = 12;
                }
                break;
            case 109413500:
                if (str.equals("short")) {
                    b = 13;
                }
                break;
            case 216618354:
                if (str.equals("class android.graphics.PointF")) {
                    b = 14;
                }
                break;
            case 239044557:
                if (str.equals("class java.lang.Double")) {
                    b = 15;
                }
                break;
            case 474318382:
                if (str.equals("class android.hardware.camera2.params.MeteringRectangle")) {
                    b = 16;
                }
                break;
            case 563652320:
                if (str.equals("class java.lang.Float")) {
                    b = 17;
                }
                break;
            case 575539456:
                if (str.equals("class java.lang.Short")) {
                    b = 18;
                }
                break;
            case 673016845:
                if (str.equals("class java.lang.String")) {
                    b = 19;
                }
                break;
            case 692373231:
                if (str.equals("class [B")) {
                    b = 20;
                }
                break;
            case 692373238:
                if (str.equals("class [I")) {
                    b = 21;
                }
                break;
            case 1249401126:
                if (str.equals("class android.util.Size")) {
                    b = 22;
                }
                break;
            case 1335156652:
                if (str.equals("class java.lang.Boolean")) {
                    b = 23;
                }
                break;
            case 1421687343:
                if (str.equals("class java.util.ArrayList")) {
                    b = 24;
                }
                break;
            case 1532551846:
                if (str.equals("class android.graphics.RectF")) {
                    b = 25;
                }
                break;
            case 2001605736:
                if (str.equals("class java.util.concurrent.ConcurrentHashMap")) {
                    b = Ascii.SUB;
                }
                break;
            case 2127647136:
                if (str.equals("class android.graphics.Rect")) {
                    b = Ascii.ESC;
                }
                break;
        }
        switch (b) {
            case 0:
                strSerializeParcelableObject = serializeParcelableObject((Location) obj);
                if (strSerializeParcelableObject == null) {
                    StringBuilder sbG = P.g("valueToString, value string is null, type: ", str, ", name: ", str2, ", value: ");
                    sbG.append(obj);
                    sbG.append(", member stack: ");
                    sbG.append(arrayList);
                    Log.w(TAG, sbG.toString(), new Object[0]);
                }
                return strSerializeParcelableObject;
            case 1:
            case 3:
            case 4:
            case 5:
            case 15:
            case 17:
            case 18:
            case 23:
                strSerializeParcelableObject = obj.toString();
                if (strSerializeParcelableObject == null) {
                }
                return strSerializeParcelableObject;
            case 2:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                strSerializeParcelableObject = String.valueOf(obj);
                if (strSerializeParcelableObject == null) {
                }
                return strSerializeParcelableObject;
            case 6:
                Bitmap bitmap = (Bitmap) obj;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    String strByteArrayToString = byteArrayToString(byteArrayOutputStream.toByteArray(), true);
                    closeSilently(byteArrayOutputStream);
                    strSerializeParcelableObject = strByteArrayToString;
                    if (strSerializeParcelableObject == null) {
                    }
                    return strSerializeParcelableObject;
                } catch (Throwable th2) {
                    closeSilently(byteArrayOutputStream);
                    throw th2;
                }
            case 14:
                strSerializeParcelableObject = serializeParcelableObject((PointF) obj);
                if (strSerializeParcelableObject == null) {
                }
                return strSerializeParcelableObject;
            case 16:
                MeteringRectangle meteringRectangle = (MeteringRectangle) obj;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("rect", serializeParcelableObject(meteringRectangle.getRect()));
                    jSONObject.put("weight", meteringRectangle.getMeteringWeight());
                    strSerializeParcelableObject = jSONObject.toString();
                    if (strSerializeParcelableObject == null) {
                    }
                    return strSerializeParcelableObject;
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            case 19:
                strSerializeParcelableObject = (String) obj;
                if (strSerializeParcelableObject == null) {
                }
                return strSerializeParcelableObject;
            case 20:
                strSerializeParcelableObject = byteArrayToString((byte[]) obj, true);
                if (strSerializeParcelableObject == null) {
                }
                return strSerializeParcelableObject;
            case 21:
                strSerializeParcelableObject = objectToStringViaGson((int[]) obj);
                if (strSerializeParcelableObject == null) {
                }
                return strSerializeParcelableObject;
            case 22:
                strSerializeParcelableObject = ((Size) obj).toString();
                if (strSerializeParcelableObject == null) {
                }
                return strSerializeParcelableObject;
            case 24:
                ArrayList arrayList2 = (ArrayList) obj;
                if (arrayList2.size() > 0) {
                    strObjectToStringViaGson = objectToStringViaGson(obj);
                    String string = arrayList2.get(0).getClass().toString();
                    if (string != null) {
                        strObjectToStringViaGson = N.g(TYPE_NAME_START_ARRAYLIST, string, TYPE_SEPARATOR, strObjectToStringViaGson);
                    }
                    strSerializeParcelableObject = strObjectToStringViaGson;
                }
                if (strSerializeParcelableObject == null) {
                }
                return strSerializeParcelableObject;
            case 25:
                strSerializeParcelableObject = serializeParcelableObject((RectF) obj);
                if (strSerializeParcelableObject == null) {
                }
                return strSerializeParcelableObject;
            case 26:
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj;
                if (concurrentHashMap.size() > 0) {
                    strObjectToStringViaGson = objectToStringViaGson(obj);
                    String string2 = null;
                    for (Map.Entry<K, V> entry : concurrentHashMap.entrySet()) {
                        string2 = entry.getKey().getClass().toString();
                        strSerializeParcelableObject = entry.getValue().getClass().toString();
                    }
                    if (strSerializeParcelableObject != null) {
                        StringBuilder sbG2 = P.g(TYPE_NAME_START_MAP_KEY, string2, "_TypeMapValue_", strSerializeParcelableObject, TYPE_SEPARATOR);
                        sbG2.append(strObjectToStringViaGson);
                        strObjectToStringViaGson = sbG2.toString();
                    }
                    strSerializeParcelableObject = strObjectToStringViaGson;
                }
                if (strSerializeParcelableObject == null) {
                }
                return strSerializeParcelableObject;
            case 27:
                strSerializeParcelableObject = serializeParcelableObject((Rect) obj);
                if (strSerializeParcelableObject == null) {
                }
                return strSerializeParcelableObject;
            default:
                if (isNeedCovertType(str) && (strMemberVariableDataToJSON = memberVariableDataToJSON(obj, arrayList)) != null) {
                    strSerializeParcelableObject = N.g(TYPE_NAME_START, str, TYPE_SEPARATOR, strMemberVariableDataToJSON);
                }
                if (strSerializeParcelableObject == null) {
                }
                return strSerializeParcelableObject;
        }
    }

    public String byteArrayToString(byte[] bArr, boolean z4) {
        return z4 ? Base64.getEncoder().encodeToString(bArr) : new String(bArr);
    }

    public void closeSilently(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th2) {
            Log.e(TAG, "close silently, t:", th2);
        }
    }

    public byte[] combineParallelTaskDataToSmallJpeg(byte[] bArr, String str, long j10) {
        Log.d(TAG, "combine parallel task data to small jpeg, pictureName: " + str + ", frameNumber: " + j10, new Object[0]);
        if (str == null || j10 == 0) {
            Log.d(TAG, "combine parallel task data to small jpeg, picture name is null or frame number is 0.", new Object[0]);
            return bArr;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        o parallelTaskData = MIVICaptureManager.getParallelTaskData(str, j10, false);
        if (parallelTaskData == null || parallelTaskData.f7779m0) {
            Log.d(TAG, "combine parallel task data to small jpeg, parallel task data is null or image is received.", new Object[0]);
            return bArr;
        }
        ParallelItem parallelItemConvertTaskDataItem = convertTaskDataItem(parallelTaskData, false);
        if (parallelItemConvertTaskDataItem == null) {
            Log.d(TAG, "combine parallel task data to small jpeg, parallel item is null.", new Object[0]);
            return bArr;
        }
        byte[] bArrGenerateJpegWithXmp = generateJpegWithXmp(bArr, parallelItemConvertTaskDataItem);
        if (bArrGenerateJpegWithXmp != null && bArrGenerateJpegWithXmp.length >= bArr.length) {
            Log.d(TAG, C0594m2.d(jCurrentTimeMillis, new StringBuilder("combine parallel task data to small jpeg, time: ")), new Object[0]);
            return bArrGenerateJpegWithXmp;
        }
        Log.d(TAG, "combine parallel task data to small jpeg, jpeg with xmp is null or is empty: " + bArrGenerateJpegWithXmp, new Object[0]);
        return bArr;
    }

    @Nullable
    public ParallelItem convertTaskDataItem(o oVar, boolean z4) {
        int i10 = 0;
        if (!isNeedParallelTaskDataConvert(oVar.f7792t)) {
            Log.d(TAG, A.b(oVar.f7792t, new StringBuilder("convert parallel task data item, module: 0x")), new Object[0]);
            return null;
        }
        String cacheMapKey = getCacheMapKey(oVar.f7753W, oVar.f7759b0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.d(TAG, O.b("convert parallel task data item enter lock, cache: ", z4), new Object[0]);
        this.mConvertLock.lock();
        try {
            try {
                ParallelItem parallelItemRemove = this.mParallelItemCacheMap.remove(cacheMapKey);
                Log.d(TAG, "convert parallel task data item, remove item: " + parallelItemRemove, new Object[0]);
                if (parallelItemRemove == null) {
                    parallelItemRemove = new ParallelItem(i10);
                    byte[] bArrParallelTaskDataToBytes = parallelTaskDataToBytes(oVar);
                    if (bArrParallelTaskDataToBytes != null && bArrParallelTaskDataToBytes.length != 0) {
                        parallelItemRemove.data = bArrParallelTaskDataToBytes;
                        String strGenerateParallelXmpMetadata = generateParallelXmpMetadata(bArrParallelTaskDataToBytes);
                        if (TextUtils.isEmpty(strGenerateParallelXmpMetadata)) {
                            Log.w(TAG, "convert parallel task data item, parallel xml meta data is null.", new Object[0]);
                            this.mConvertLock.unlock();
                            Log.d(TAG, "convert parallel task data item quit lock, cache map size: " + this.mParallelItemCacheMap.size() + ", time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                            return null;
                        }
                        parallelItemRemove.xmpMetadata = strGenerateParallelXmpMetadata;
                        int i11 = C2839b.f23279a;
                        C2740q c2740q = C2663e.f22296a;
                        parallelItemRemove.xmpMeta = new C2735l();
                        ((C2735l) parallelItemRemove.xmpMeta).o("http://ns.xiaomi.com/photos/1.0/camera/", "XMPMeta", parallelItemRemove.xmpMetadata);
                        if (z4) {
                            this.mParallelItemCacheMap.put(cacheMapKey, parallelItemRemove);
                            Log.d(TAG, "convert parallel task data item, put item: " + parallelItemRemove, new Object[0]);
                        }
                    }
                    Log.w(TAG, "convert parallel task data item, parallel task data bytes is empty.", new Object[0]);
                    this.mConvertLock.unlock();
                    Log.d(TAG, "convert parallel task data item quit lock, cache map size: " + this.mParallelItemCacheMap.size() + ", time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                    return null;
                }
                this.mConvertLock.unlock();
                Log.d(TAG, "convert parallel task data item quit lock, cache map size: " + this.mParallelItemCacheMap.size() + ", time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                return parallelItemRemove;
            } catch (C2661c e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th2) {
            this.mConvertLock.unlock();
            Log.d(TAG, "convert parallel task data item quit lock, cache map size: " + this.mParallelItemCacheMap.size() + ", time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            throw th2;
        }
    }

    public String getCacheSizeInfo() {
        final AtomicInteger atomicInteger = new AtomicInteger();
        this.mParallelItemCacheMap.forEach(new BiConsumer() { // from class: com.xiaomi.camera.mivi.qcom.e
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ParallelTaskDataConverter.lambda$getCacheSizeInfo$0(atomicInteger, (String) obj, (ParallelTaskDataConverter.ParallelItem) obj2);
            }
        });
        Locale locale = Locale.ENGLISH;
        return X.g(this.mParallelItemCacheMap.size(), atomicInteger.get(), "{\"mParallelItemCacheMap\": ", ", \"cacheSize\": ", "}");
    }

    public String getJsonStringValue(JSONObject jSONObject, String str) {
        if (jSONObject == null || str == null) {
            Log.d(TAG, "get json string value, json: " + jSONObject + ", key: " + str, new Object[0]);
            return null;
        }
        try {
            return jSONObject.getString(str);
        } catch (JSONException e) {
            Log.w(TAG, "get json string value, e: " + e + ", key: " + str, new Object[0]);
            return null;
        }
    }

    public Object getSpecifiedTypeValue(String str) {
        str.getClass();
        switch (str) {
            case "class java.lang.Character":
            case "char":
                return '0';
            case "double":
            case "class java.lang.Double":
                return Double.valueOf(0.0d);
            case "class java.lang.Byte":
            case "byte":
                return (byte) 0;
            case "class java.lang.Long":
            case "long":
                return 0L;
            case "class java.lang.Integer":
            case "int":
                return 0;
            case "boolean":
            case "class java.lang.Boolean":
                return Boolean.FALSE;
            case "float":
            case "class java.lang.Float":
                return Float.valueOf(0.0f);
            case "short":
            case "class java.lang.Short":
                return (short) 0;
            case "class java.lang.String":
                return "str";
            case "class android.util.Size":
                return new Size(0, 0);
            default:
                return null;
        }
    }

    public boolean isBasicTypeOrString(String str) {
        str.getClass();
        switch (str) {
            case "double":
            case "int":
            case "byte":
            case "char":
            case "long":
            case "boolean":
            case "float":
            case "short":
            case "class java.lang.String":
                return true;
            default:
                return false;
        }
    }

    public boolean isMemberUnassigned(String str, Object obj) {
        str.getClass();
        switch (str) {
            case "double":
            case "float":
                return IdManager.DEFAULT_VERSION_NAME.equals(String.valueOf(obj));
            case "int":
            case "byte":
            case "char":
            case "long":
            case "short":
                return SessionDescription.SUPPORTED_SDP_VERSION.equals(String.valueOf(obj));
            case "boolean":
                return "false".equals(String.valueOf(obj));
            default:
                return obj == null;
        }
    }

    public String objectToStringViaGson(Object obj) {
        return new Gson().toJson(obj);
    }

    public o readParallelTaskDataFromSmallJpeg(Context context, String str) {
        File file;
        FileInputStream fileInputStream;
        byte[] bArr;
        Log.d(TAG, N2.g("read parallel task data from small jpeg, pictureName: ", str), new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strF = P.f(new StringBuilder(), C.f23452f, "/", str);
        Path thumbnailPath = getThumbnailPath(context, strF);
        if (thumbnailPath == null || !thumbnailPath.toFile().exists()) {
            Log.w(TAG, "[1]read parallel task data, thumbnail path is null.", new Object[0]);
            Path path = Paths.get(strF, new String[0]);
            if (path == null || !path.toFile().exists()) {
                Log.w(TAG, "[2]read parallel task data, file path is null.", new Object[0]);
                return null;
            }
            file = path.toFile();
        } else {
            file = thumbnailPath.toFile();
        }
        try {
            fileInputStream = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            Log.e(TAG, "read parallel task data, get input stream from thumbnail", file.getPath(), e);
            fileInputStream = null;
        }
        if (fileInputStream == null) {
            Log.d(TAG, "read parallel task data, input stream is null.", new Object[0]);
            return null;
        }
        try {
            try {
                C2839b.C0326b c0326b = new C2839b.C0326b();
                c0326b.f23282a = TAG_PARALLEL_DATA;
                C2839b.a(fileInputStream, new C2839b.C0326b[]{c0326b});
                bArr = c0326b.d;
            } catch (Exception e2) {
                Log.w(TAG, "read parallel task data, extract xmp fail. e: ", e2);
                closeSilently(fileInputStream);
                bArr = null;
            }
            if (bArr == null || bArr.length == 0) {
                Log.d(TAG, "read parallel task data, xmp parallel task data is empty.", new Object[0]);
                return null;
            }
            o oVarStringToParallelTaskData = stringToParallelTaskData(context, byteArrayToString(bArr, true));
            if (oVarStringToParallelTaskData != null) {
                oVarStringToParallelTaskData.f7787q0 = true;
            }
            StringBuilder sb2 = new StringBuilder("read parallel task data, data: ");
            sb2.append(oVarStringToParallelTaskData);
            sb2.append(", time: ");
            Log.d(TAG, C0594m2.d(jCurrentTimeMillis, sb2), new Object[0]);
            return oVarStringToParallelTaskData;
        } finally {
            closeSilently(fileInputStream);
        }
    }

    public String serializeParcelableObject(Parcelable parcelable) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeParcelable(parcelable, 0);
        parcelObtain.writeValue(parcelable);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return byteArrayToString(bArrMarshall, true);
    }

    public byte[] stringToByteArray(String str, boolean z4) {
        return z4 ? Base64.getDecoder().decode(str) : str.getBytes();
    }

    public Object stringToObjectViaGson(String str, Type type) {
        return new Gson().fromJson(str, type);
    }

    public Object unSerializeParcelableData(ClassLoader classLoader, String str) {
        byte[] bArrStringToByteArray = stringToByteArray(str, true);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArrStringToByteArray, 0, bArrStringToByteArray.length);
        parcelObtain.setDataPosition(0);
        Parcelable parcelable = parcelObtain.readParcelable(classLoader);
        parcelObtain.recycle();
        return parcelable;
    }
}
