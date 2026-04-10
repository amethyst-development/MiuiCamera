package v8;

import A.N2;
import Ae.b;
import Cg.m;
import Eg.J;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.IdRes;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.ResourcesCompat;
import com.miui.camerainfra.rl.xx.ResourceLoader;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.l;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import s8.C3320a;

/* JADX INFO: renamed from: v8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class C3496a {
    public static Drawable a(Resources resources, byte[] bArr) throws XmlPullParserException, IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        Object objNewInstance = x8.a.a(Class.forName("android.content.res.XmlBlock"), byte[].class).newInstance(bArr);
        for (Class<?> superclass = objNewInstance.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod("newParser", null);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                Object objInvoke = declaredMethod.invoke(objNewInstance, null);
                l.d(objInvoke, "null cannot be cast to non-null type org.xmlpull.v1.XmlPullParser");
                Drawable drawableCreateFromXml = Drawable.createFromXml(resources, (XmlPullParser) objInvoke);
                l.c(drawableCreateFromXml);
                return drawableCreateFromXml;
            } catch (NoSuchMethodException unused) {
            }
        }
        throw new NoSuchMethodException("Method newParser with parameters " + Arrays.asList(null) + " not found in " + objNewInstance.getClass());
    }

    public static final Drawable b(Resources resources, int i10, Resources.Theme theme) {
        l.f(resources, "resources");
        return C3320a.a(resources).contains(Integer.valueOf(i10)) ? c(resources, i10, null) : ResourcesCompat.getDrawable(resources, i10, theme);
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static Drawable c(Resources resources, @IdRes int i10, Integer num) throws IOException {
        if (!l.a(resources.getResourceTypeName(i10), "drawable")) {
            return null;
        }
        if (l.a(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            Log.w("DrawableManager", "Only the nonUI thread can load encrypted drawable.");
        }
        TypedValue typedValue = new TypedValue();
        resources.getValueForDensity(i10, num != null ? num.intValue() : 0, typedValue, true);
        String strG = N2.g("obfu_res/", typedValue.string.toString());
        InputStream inputStreamOpen = resources.getAssets().open(strG);
        try {
            l.c(inputStreamOpen);
            InputStream inputStreamA = ResourceLoader.a(inputStreamOpen);
            try {
                Drawable drawableA = m.H(strG, ".xml", false) ? a(resources, b.r(inputStreamA)) : Drawable.createFromResourceStream(resources, typedValue, inputStreamA, null);
                J.b(inputStreamA, null);
                J.b(inputStreamOpen, null);
                return drawableA;
            } finally {
            }
        } finally {
        }
    }
}
