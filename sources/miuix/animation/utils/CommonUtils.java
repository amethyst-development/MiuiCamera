package miuix.animation.utils;

import A.C0594m2;
import android.animation.ArgbEvaluator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import miuix.animation.IAnimTarget;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.ViewProperty;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public class CommonUtils {
    public static final String D_TAG = "folme_design";
    public static final String TAG = "miuix_anim";
    public static final int UNIT_MILLIS_SECOND = 1000000000;
    public static final int UNIT_SECOND = 1000;
    private static float sTouchSlop;
    public static final ArgbEvaluator sArgbEvaluator = new ArgbEvaluator();
    private static final Class<?>[] BUILT_IN = {String.class, Integer.TYPE, Integer.class, Long.TYPE, Long.class, Short.TYPE, Short.class, Float.TYPE, Float.class, Double.TYPE, Double.class};
    private static ArrayMap<String, Long> sTimeStatArray = new ArrayMap<>();

    public static class OnPreDrawTask implements ViewTreeObserver.OnPreDrawListener {
        Runnable mTask;
        WeakReference<View> mView;

        public OnPreDrawTask(Runnable runnable) {
            this.mTask = runnable;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            View view = this.mView.get();
            if (view != null) {
                Runnable runnable = this.mTask;
                if (runnable != null) {
                    runnable.run();
                }
                view.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            this.mTask = null;
            return true;
        }

        public void start(View view) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.mView = new WeakReference<>(view);
            viewTreeObserver.addOnPreDrawListener(this);
        }
    }

    private CommonUtils() {
    }

    public static <T> void addTo(Collection<T> collection, Collection<T> collection2) {
        for (T t10 : collection) {
            if (!collection2.contains(t10)) {
                collection2.add(t10);
            }
        }
    }

    private static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                Log.w(TAG, "close " + closeable + " failed", e);
            }
        }
    }

    public static Bitmap compressImage(@NonNull Bitmap bitmap, @IntRange(from = 0, to = 100) int i10, @IntRange(from = 1, to = 50) int i11) {
        StringBuilder sb2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Bitmap bitmapDecodeStream = null;
        try {
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, i10, byteArrayOutputStream);
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = i11;
                bitmapDecodeStream = BitmapFactory.decodeStream(parseToInputStream(byteArrayOutputStream), null, options);
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    e = e;
                    sb2 = new StringBuilder("IO close fail, ");
                    sb2.append(e);
                    Log.i(TAG, sb2.toString());
                }
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e2) {
                    Log.i(TAG, "IO close fail, " + e2);
                }
                throw th2;
            }
        } catch (Exception e4) {
            Log.w(TAG, "TintDrawable.compressImage failed, " + e4);
            try {
                byteArrayOutputStream.close();
            } catch (IOException e7) {
                e = e7;
                sb2 = new StringBuilder("IO close fail, ");
                sb2.append(e);
                Log.i(TAG, sb2.toString());
            }
        }
        return bitmapDecodeStream;
    }

    public static double getDistance(float f10, float f11, float f12, float f13) {
        return Math.sqrt(Math.pow(f13 - f11, 2.0d) + Math.pow(f12 - f10, 2.0d));
    }

    public static <T> T getLocal(ObjectPool objectPool, ThreadLocal<T> threadLocal, Class cls) {
        T t10 = threadLocal.get();
        if (t10 != null || cls == null) {
            return t10;
        }
        T t11 = (T) ObjectPool.acquire(objectPool, cls, new Object[0]);
        threadLocal.set(t11);
        return t11;
    }

    public static void getRect(IAnimTarget iAnimTarget, RectF rectF) {
        rectF.left = iAnimTarget.getValue(ViewProperty.f24433X);
        rectF.top = iAnimTarget.getValue(ViewProperty.f24434Y);
        rectF.right = iAnimTarget.getValue(ViewProperty.WIDTH) + rectF.left;
        rectF.bottom = iAnimTarget.getValue(ViewProperty.HEIGHT) + rectF.top;
    }

    public static float getSize(IAnimTarget iAnimTarget, FloatProperty floatProperty) {
        if (floatProperty == ViewProperty.f24433X) {
            floatProperty = ViewProperty.WIDTH;
        } else if (floatProperty == ViewProperty.f24434Y) {
            floatProperty = ViewProperty.HEIGHT;
        } else if (floatProperty != ViewProperty.WIDTH && floatProperty != ViewProperty.HEIGHT) {
            floatProperty = null;
        }
        if (floatProperty == null) {
            return 0.0f;
        }
        return iAnimTarget.getValue(floatProperty);
    }

    public static float getTouchSlop(View view) {
        if (sTouchSlop == 0.0f && view != null) {
            sTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        }
        return sTouchSlop;
    }

    public static boolean hasFlags(long j10, long j11) {
        return (j10 & j11) != 0;
    }

    public static <T> boolean inArray(T[] tArr, T t10) {
        if (t10 != null && tArr != null && tArr.length > 0) {
            for (T t11 : tArr) {
                if (t11.equals(t10)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static <T> boolean isArrayEmpty(T[] tArr) {
        return tArr == null || tArr.length == 0;
    }

    public static boolean isBuiltInClass(Class<?> cls) {
        return inArray(BUILT_IN, cls);
    }

    public static <K, V> StringBuilder mapToString(Map<K, V> map, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('{');
        if (map != null && map.size() > 0) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                sb2.append('\n');
                sb2.append(str);
                sb2.append(entry.getKey());
                sb2.append('=');
                sb2.append(entry.getValue());
            }
            sb2.append('\n');
        }
        sb2.append("\t}");
        return sb2;
    }

    public static String mapsToString(Map[] mapArr) {
        StringBuilder sb2 = new StringBuilder("[");
        for (int i10 = 0; i10 < mapArr.length; i10++) {
            sb2.append('\n');
            sb2.append(i10);
            sb2.append(NameUtil.PERIOD);
            sb2.append((CharSequence) mapToString(mapArr[i10], "    "));
        }
        sb2.append("\n]");
        return sb2.toString();
    }

    @SafeVarargs
    public static <T> T[] mergeArray(T[] tArr, T... tArr2) {
        if (tArr == null) {
            return tArr2;
        }
        if (tArr2 == null) {
            return tArr;
        }
        Object objNewInstance = Array.newInstance(tArr.getClass().getComponentType(), tArr.length + tArr2.length);
        System.arraycopy(tArr, 0, objNewInstance, 0, tArr.length);
        System.arraycopy(tArr2, 0, objNewInstance, tArr.length, tArr2.length);
        return (T[]) ((Object[]) objNewInstance);
    }

    public static ByteArrayInputStream parseToInputStream(ByteArrayOutputStream byteArrayOutputStream) throws Exception {
        return new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:10:0x0032 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:8:0x0030 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable, java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.Closeable] */
    public static String readProp(String str) throws Throwable {
        Throwable th2;
        IOException e;
        BufferedReader bufferedReader;
        ?? inputStreamReader = "getprop ";
        try {
            try {
                inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec("getprop " + ((String) str)).getInputStream());
            } catch (Throwable th3) {
                th2 = th3;
            }
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
                try {
                    String line = bufferedReader.readLine();
                    closeQuietly(bufferedReader);
                    closeQuietly(inputStreamReader);
                    return line;
                } catch (IOException e2) {
                    e = e2;
                    Log.i(TAG, "readProp failed", e);
                    closeQuietly(bufferedReader);
                    closeQuietly(inputStreamReader);
                    return "";
                }
            } catch (IOException e4) {
                e = e4;
                bufferedReader = null;
            } catch (Throwable th4) {
                th2 = th4;
                str = 0;
                closeQuietly(str);
                closeQuietly(inputStreamReader);
                throw th2;
            }
        } catch (IOException e7) {
            inputStreamReader = 0;
            e = e7;
            bufferedReader = null;
        } catch (Throwable th5) {
            inputStreamReader = 0;
            th2 = th5;
            str = 0;
        }
    }

    public static void runOnPreDraw(View view, Runnable runnable) {
        if (view == null) {
            return;
        }
        new OnPreDrawTask(runnable).start(view);
    }

    public static StringBuilder setToString(Set set) {
        StringBuilder sb2 = new StringBuilder();
        if (set == null) {
            sb2.append("null");
            return sb2;
        }
        sb2.append('{');
        Object[] array = set.toArray();
        for (int i10 = 0; i10 < set.size(); i10++) {
            sb2.append('\n');
            sb2.append(i10);
            sb2.append(NameUtil.PERIOD);
            sb2.append(array[i10]);
        }
        sb2.append("\n}");
        return sb2;
    }

    public static void timeStatBegin(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (String str : strArr) {
            if (TextUtils.isEmpty(str)) {
                sTimeStatArray.put(str, Long.valueOf(jCurrentTimeMillis));
            }
        }
    }

    public static void timeStatClear() {
        sTimeStatArray.clear();
    }

    public static long timeStatEnd(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = jCurrentTimeMillis - (sTimeStatArray.get(str) != null ? jCurrentTimeMillis : 0L);
        if (LogUtils.isLogMainEnabled()) {
            LogUtils.debug("打印当前用时： TAG=" + str + " 用时为 " + j10, new Object[0]);
        }
        return j10;
    }

    public static float toFloatValue(Object obj) {
        if (obj instanceof Integer) {
            return ((Integer) obj).floatValue();
        }
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        throw new IllegalArgumentException(C0594m2.e(obj, "toFloat failed, value is "));
    }

    public static int[] toIntArray(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            iArr[i10] = (int) fArr[i10];
        }
        return iArr;
    }

    public static int toIntValue(Object obj) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Float) {
            return ((Float) obj).intValue();
        }
        throw new IllegalArgumentException(C0594m2.e(obj, "toFloat failed, value is "));
    }
}
