package s8;

import Eg.J;
import We.k;
import We.l;
import We.s;
import android.annotation.SuppressLint;
import android.app.ResourcesManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.ResourcesImpl;
import android.content.res.ResourcesKey;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.content.res.loader.ResourcesLoader;
import android.graphics.Movie;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.RequiresApi;
import com.miui.camerainfra.rl.xx.ResourceLoader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import v8.C3496a;
import w8.C3595a;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"PrivateApi"})
public class d extends Resources {
    public static final ArrayMap<ResourcesKey, WeakReference<ResourcesImpl>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f28296c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f28297a;

    static {
        Object objA;
        Object objA2;
        ResourcesManager resourcesManager = ResourcesManager.getInstance();
        try {
            ArrayMap<ResourcesKey, WeakReference<ResourcesImpl>> arrayMap = (ArrayMap) x8.a.c(resourcesManager, "mResourceImpls").get(resourcesManager);
            b = arrayMap;
            f28296c = arrayMap;
            objA = s.f9920a;
        } catch (Throwable th2) {
            objA = l.a(th2);
        }
        Throwable thA = k.a(objA);
        if (thA != null) {
            Log.e("MagicStringResources", "ResourcesManager reflection failed, this app do not have permission to obtain ResourceManager\n", thA);
            b = null;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                f28296c = x8.a.b(ResourcesManager.class, "mLock").get(resourcesManager);
                objA2 = s.f9920a;
            } catch (Throwable th3) {
                objA2 = l.a(th3);
            }
            Throwable thA2 = k.a(objA2);
            if (thA2 != null) {
                Log.e("MagicStringResources", "ResourcesManager reflection failed, this app do not have permission to obtain mLock\n", thA2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        r1 = r0.keyAt(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d(Resources resources) throws IllegalAccessException {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f28297a = resources;
        ArrayMap<ResourcesKey, WeakReference<ResourcesImpl>> arrayMap = b;
        ResourcesKey resourcesKeyKeyAt = null;
        try {
            ResourcesImpl resourcesImpl = (ResourcesImpl) x8.a.b(Resources.class, "mResourcesImpl").get(resources);
            if (arrayMap != null && !arrayMap.isEmpty()) {
                int size = arrayMap.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        break;
                    } else if (resourcesImpl == arrayMap.valueAt(i10).get()) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        } catch (Exception e) {
            Log.e("ResourcesUtil", "find ResourcesImpl failed\n", e);
        }
        Object obj = f28296c;
        kotlin.jvm.internal.l.c(obj);
        synchronized (obj) {
            setImpl(e.a(resourcesKeyKeyAt, this.f28297a.getDisplayMetrics().densityDpi));
            s sVar = s.f9920a;
        }
        try {
            x8.a.b(Resources.class, "mCallbacks").set(this, x8.a.b(Resources.class, "mCallbacks").get(this.f28297a));
        } catch (Exception e2) {
            Log.e("MagicStringResources", "reflect error\n", e2);
        }
        x8.a.b(Resources.class, "mClassLoader").set(this, x8.a.b(Resources.class, "mClassLoader").get(this.f28297a));
    }

    @Override // android.content.res.Resources
    @RequiresApi(30)
    public final void addLoaders(ResourcesLoader... loaders) {
        kotlin.jvm.internal.l.f(loaders, "loaders");
        this.f28297a.addLoaders((ResourcesLoader[]) Arrays.copyOf(loaders, loaders.length));
    }

    @Override // android.content.res.Resources
    public final XmlResourceParser getAnimation(int i10) throws Resources.NotFoundException {
        XmlResourceParser animation = this.f28297a.getAnimation(i10);
        kotlin.jvm.internal.l.e(animation, "getAnimation(...)");
        return animation;
    }

    @Override // android.content.res.Resources
    public final boolean getBoolean(int i10) throws Resources.NotFoundException {
        return this.f28297a.getBoolean(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.res.Resources
    public final int getColor(int i10) throws Resources.NotFoundException {
        return this.f28297a.getColor(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.res.Resources
    @RequiresApi(23)
    public final ColorStateList getColorStateList(int i10, Resources.Theme theme) {
        ColorStateList colorStateList = this.f28297a.getColorStateList(i10, theme);
        kotlin.jvm.internal.l.e(colorStateList, "getColorStateList(...)");
        return colorStateList;
    }

    @Override // android.content.res.Resources
    public final Configuration getConfiguration() {
        Configuration configuration = this.f28297a.getConfiguration();
        kotlin.jvm.internal.l.e(configuration, "getConfiguration(...)");
        return configuration;
    }

    @Override // android.content.res.Resources
    public final float getDimension(int i10) throws Resources.NotFoundException {
        return this.f28297a.getDimension(i10);
    }

    @Override // android.content.res.Resources
    public final int getDimensionPixelOffset(int i10) throws Resources.NotFoundException {
        return this.f28297a.getDimensionPixelOffset(i10);
    }

    @Override // android.content.res.Resources
    public final int getDimensionPixelSize(int i10) throws Resources.NotFoundException {
        return this.f28297a.getDimensionPixelSize(i10);
    }

    @Override // android.content.res.Resources
    public final DisplayMetrics getDisplayMetrics() {
        DisplayMetrics displayMetrics = this.f28297a.getDisplayMetrics();
        kotlin.jvm.internal.l.e(displayMetrics, "getDisplayMetrics(...)");
        return displayMetrics;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.res.Resources
    public final Drawable getDrawable(int i10) throws Resources.NotFoundException {
        return C3496a.b(this.f28297a, i10, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.res.Resources
    public final Drawable getDrawableForDensity(int i10, int i11) throws Resources.NotFoundException {
        Resources resources = this.f28297a;
        kotlin.jvm.internal.l.f(resources, "resources");
        return C3320a.a(resources).contains(Integer.valueOf(i10)) ? C3496a.c(resources, i10, Integer.valueOf(i11)) : resources.getDrawableForDensity(i10, i11, null);
    }

    @Override // android.content.res.Resources
    @RequiresApi(29)
    public final float getFloat(int i10) {
        return this.f28297a.getFloat(i10);
    }

    @Override // android.content.res.Resources
    @RequiresApi(26)
    public final Typeface getFont(int i10) {
        Typeface font = this.f28297a.getFont(i10);
        kotlin.jvm.internal.l.e(font, "getFont(...)");
        return font;
    }

    @Override // android.content.res.Resources
    public final float getFraction(int i10, int i11, int i12) {
        return this.f28297a.getFraction(i10, i11, i12);
    }

    @Override // android.content.res.Resources
    public final int getIdentifier(String str, String str2, String str3) {
        return this.f28297a.getIdentifier(str, str2, str3);
    }

    @Override // android.content.res.Resources
    public final int[] getIntArray(int i10) throws Resources.NotFoundException {
        int[] intArray = this.f28297a.getIntArray(i10);
        kotlin.jvm.internal.l.e(intArray, "getIntArray(...)");
        return intArray;
    }

    @Override // android.content.res.Resources
    public final int getInteger(int i10) throws Resources.NotFoundException {
        return this.f28297a.getInteger(i10);
    }

    @Override // android.content.res.Resources
    public final XmlResourceParser getLayout(int i10) throws Resources.NotFoundException {
        XmlResourceParser layout = this.f28297a.getLayout(i10);
        kotlin.jvm.internal.l.e(layout, "getLayout(...)");
        return layout;
    }

    @Override // android.content.res.Resources
    public final Movie getMovie(int i10) throws Resources.NotFoundException {
        return this.f28297a.getMovie(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.res.Resources
    @RequiresApi(24)
    public final String getQuantityString(int i10, int i11, Object... formatArgs) throws Resources.NotFoundException {
        kotlin.jvm.internal.l.f(formatArgs, "formatArgs");
        String string = getQuantityText(i10, i11).toString();
        Locale locale = this.f28297a.getConfiguration().getLocales().get(0);
        Object[] objArrCopyOf = Arrays.copyOf(formatArgs, formatArgs.length);
        return String.format(locale, string, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // android.content.res.Resources
    public final CharSequence getQuantityText(int i10, int i11) throws Resources.NotFoundException {
        Resources resources = this.f28297a;
        kotlin.jvm.internal.l.f(resources, "resources");
        CharSequence quantityText = resources.getQuantityText(i10, i11);
        kotlin.jvm.internal.l.e(quantityText, "getQuantityText(...)");
        if (!C3320a.b(resources).contains(Integer.valueOf(i10))) {
            return quantityText;
        }
        String strA = x8.d.a(quantityText.toString());
        kotlin.jvm.internal.l.c(strA);
        return strA;
    }

    @Override // android.content.res.Resources
    public final String getResourceEntryName(int i10) throws Resources.NotFoundException {
        return this.f28297a.getResourceEntryName(i10);
    }

    @Override // android.content.res.Resources
    public final String getResourceName(int i10) throws Resources.NotFoundException {
        return this.f28297a.getResourceName(i10);
    }

    @Override // android.content.res.Resources
    public final String getResourcePackageName(int i10) throws Resources.NotFoundException {
        return this.f28297a.getResourcePackageName(i10);
    }

    @Override // android.content.res.Resources
    public final String getResourceTypeName(int i10) throws Resources.NotFoundException {
        return this.f28297a.getResourceTypeName(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.res.Resources
    public final String getString(int i10) throws Resources.NotFoundException {
        Resources resources = this.f28297a;
        kotlin.jvm.internal.l.f(resources, "resources");
        String string = resources.getString(i10);
        kotlin.jvm.internal.l.e(string, "getString(...)");
        if (!C3320a.b(resources).contains(Integer.valueOf(i10))) {
            return string;
        }
        String strA = x8.d.a(string);
        kotlin.jvm.internal.l.c(strA);
        return strA;
    }

    @Override // android.content.res.Resources
    public final String[] getStringArray(int i10) throws Resources.NotFoundException {
        String string;
        Resources resources = this.f28297a;
        kotlin.jvm.internal.l.f(resources, "resources");
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        kotlin.jvm.internal.l.e(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        int length = typedArrayObtainTypedArray.length();
        String[] strArr = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            int resourceId = typedArrayObtainTypedArray.getResourceId(i11, -1);
            if (resourceId != -1) {
                string = resources.getString(resourceId);
                kotlin.jvm.internal.l.e(string, "getString(...)");
                if (C3320a.b(resources).contains(Integer.valueOf(resourceId))) {
                    string = x8.d.a(string);
                    kotlin.jvm.internal.l.c(string);
                }
            } else {
                string = typedArrayObtainTypedArray.getString(i11);
                if (string == null) {
                    string = null;
                } else if (C3320a.b(resources).contains(Integer.valueOf(i10))) {
                    string = x8.d.a(string);
                }
            }
            strArr[i11] = string;
        }
        typedArrayObtainTypedArray.recycle();
        return strArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.res.Resources
    public final CharSequence getText(int i10) throws Resources.NotFoundException {
        Resources resources = this.f28297a;
        kotlin.jvm.internal.l.f(resources, "resources");
        CharSequence text = resources.getText(i10);
        if (!C3320a.b(resources).contains(Integer.valueOf(i10))) {
            kotlin.jvm.internal.l.c(text);
            return text;
        }
        String strA = x8.d.a(text.toString());
        kotlin.jvm.internal.l.c(strA);
        return strA;
    }

    @Override // android.content.res.Resources
    public final CharSequence[] getTextArray(int i10) throws Resources.NotFoundException {
        CharSequence text;
        Resources resources = this.f28297a;
        kotlin.jvm.internal.l.f(resources, "resources");
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        kotlin.jvm.internal.l.e(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        int length = typedArrayObtainTypedArray.length();
        CharSequence[] charSequenceArr = new CharSequence[length];
        for (int i11 = 0; i11 < length; i11++) {
            int resourceId = typedArrayObtainTypedArray.getResourceId(i11, -1);
            if (resourceId != -1) {
                text = resources.getText(resourceId);
                if (C3320a.b(resources).contains(Integer.valueOf(resourceId))) {
                    text = x8.d.a(text.toString());
                    kotlin.jvm.internal.l.c(text);
                } else {
                    kotlin.jvm.internal.l.c(text);
                }
            } else {
                text = typedArrayObtainTypedArray.getText(i11);
                if (text == null) {
                    text = null;
                } else if (C3320a.b(resources).contains(Integer.valueOf(i10))) {
                    text = x8.d.a(text.toString());
                }
            }
            charSequenceArr[i11] = text;
        }
        typedArrayObtainTypedArray.recycle();
        return charSequenceArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.res.Resources
    public final void getValue(int i10, TypedValue typedValue, boolean z4) throws Resources.NotFoundException {
        this.f28297a.getValue(i10, typedValue, z4);
    }

    @Override // android.content.res.Resources
    public final void getValueForDensity(int i10, int i11, TypedValue typedValue, boolean z4) throws Resources.NotFoundException {
        this.f28297a.getValueForDensity(i10, i11, typedValue, z4);
    }

    @Override // android.content.res.Resources
    public final XmlResourceParser getXml(int i10) throws Resources.NotFoundException {
        XmlResourceParser xml = this.f28297a.getXml(i10);
        kotlin.jvm.internal.l.e(xml, "getXml(...)");
        return xml;
    }

    @Override // android.content.res.Resources
    public final TypedArray obtainAttributes(AttributeSet attributeSet, int[] iArr) {
        return this.f28297a.obtainAttributes(attributeSet, iArr);
    }

    @Override // android.content.res.Resources
    public final TypedArray obtainTypedArray(int i10) throws Resources.NotFoundException {
        TypedArray typedArrayObtainTypedArray = this.f28297a.obtainTypedArray(i10);
        kotlin.jvm.internal.l.e(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        return typedArrayObtainTypedArray;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.res.Resources
    public final InputStream openRawResource(int i10) throws Resources.NotFoundException {
        return C3595a.a(this.f28297a, i10, null);
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // android.content.res.Resources
    public final AssetFileDescriptor openRawResourceFd(int i10) throws Resources.NotFoundException {
        Resources resources = this.f28297a;
        kotlin.jvm.internal.l.f(resources, "resources");
        if (resources instanceof d) {
            throw new IllegalArgumentException("Not supported for application use");
        }
        if (!C3320a.a(resources).contains(Integer.valueOf(i10))) {
            return resources.openRawResourceFd(i10);
        }
        String resourceEntryName = resources.getResourceEntryName(i10);
        InputStream inputStreamOpenRawResource = resources.openRawResource(i10);
        try {
            kotlin.jvm.internal.l.c(inputStreamOpenRawResource);
            InputStream inputStreamA = ResourceLoader.a(inputStreamOpenRawResource);
            int iAvailable = inputStreamOpenRawResource.available();
            kotlin.jvm.internal.l.c(resourceEntryName);
            File fileB = C3595a.b(inputStreamA, resourceEntryName, iAvailable);
            AssetFileDescriptor assetFileDescriptor = new AssetFileDescriptor(ParcelFileDescriptor.open(fileB, 268435456), 0L, fileB.length());
            J.b(inputStreamOpenRawResource, null);
            return assetFileDescriptor;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                J.b(inputStreamOpenRawResource, th2);
                throw th3;
            }
        }
    }

    @Override // android.content.res.Resources
    public final void parseBundleExtra(String str, AttributeSet attributeSet, Bundle bundle) throws XmlPullParserException {
        this.f28297a.parseBundleExtra(str, attributeSet, bundle);
    }

    @Override // android.content.res.Resources
    public final void parseBundleExtras(XmlResourceParser xmlResourceParser, Bundle bundle) throws XmlPullParserException, IOException {
        this.f28297a.parseBundleExtras(xmlResourceParser, bundle);
    }

    @Override // android.content.res.Resources
    public final void removeLoaders(ResourcesLoader... loaders) {
        kotlin.jvm.internal.l.f(loaders, "loaders");
        this.f28297a.removeLoaders((ResourcesLoader[]) Arrays.copyOf(loaders, loaders.length));
    }

    public final void setImpl(ResourcesImpl resourcesImpl) throws IllegalAccessException, InvocationTargetException {
        if (resourcesImpl != null) {
            x8.a.b(Resources.class, "mResourcesImpl").set(this, resourcesImpl);
            x8.a.d(Resources.class, "setImpl", ResourcesImpl.class).invoke(this.f28297a, resourcesImpl);
        }
    }

    @Override // android.content.res.Resources
    public final void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        super.updateConfiguration(configuration, displayMetrics);
        this.f28297a.updateConfiguration(configuration, displayMetrics);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.content.res.Resources
    @RequiresApi(23)
    public final int getColor(int i10, Resources.Theme theme) {
        return this.f28297a.getColor(i10, theme);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.content.res.Resources
    public final ColorStateList getColorStateList(int i10) throws Resources.NotFoundException {
        ColorStateList colorStateList = this.f28297a.getColorStateList(i10);
        kotlin.jvm.internal.l.e(colorStateList, "getColorStateList(...)");
        return colorStateList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.content.res.Resources
    public final Drawable getDrawable(int i10, Resources.Theme theme) throws Resources.NotFoundException {
        return C3496a.b(this.f28297a, i10, theme);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.content.res.Resources
    public final void getValue(String str, TypedValue typedValue, boolean z4) throws Resources.NotFoundException {
        this.f28297a.getValue(str, typedValue, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.content.res.Resources
    public final InputStream openRawResource(int i10, TypedValue typedValue) throws Resources.NotFoundException {
        return C3595a.a(this.f28297a, i10, typedValue);
    }

    @Override // android.content.res.Resources
    public final String getQuantityString(int i10, int i11) throws Resources.NotFoundException {
        return getQuantityText(i10, i11).toString();
    }

    @Override // android.content.res.Resources
    public final Drawable getDrawableForDensity(int i10, int i11, Resources.Theme theme) throws Resources.NotFoundException {
        Resources resources = this.f28297a;
        kotlin.jvm.internal.l.f(resources, "resources");
        if (C3320a.a(resources).contains(Integer.valueOf(i10))) {
            return C3496a.c(resources, i10, Integer.valueOf(i11));
        }
        return resources.getDrawableForDensity(i10, i11, theme);
    }

    @Override // android.content.res.Resources
    @RequiresApi(24)
    public final String getString(int i10, Object... formatArgs) throws Resources.NotFoundException {
        kotlin.jvm.internal.l.f(formatArgs, "formatArgs");
        Resources resources = this.f28297a;
        kotlin.jvm.internal.l.f(resources, "resources");
        String string = resources.getString(i10);
        kotlin.jvm.internal.l.e(string, "getString(...)");
        if (C3320a.b(resources).contains(Integer.valueOf(i10))) {
            string = x8.d.a(string);
            kotlin.jvm.internal.l.c(string);
        }
        Locale locale = resources.getConfiguration().getLocales().get(0);
        Object[] objArrCopyOf = Arrays.copyOf(formatArgs, formatArgs.length);
        return String.format(locale, string, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // android.content.res.Resources
    public final CharSequence getText(int i10, CharSequence def) {
        kotlin.jvm.internal.l.f(def, "def");
        Resources resources = this.f28297a;
        kotlin.jvm.internal.l.f(resources, "resources");
        CharSequence text = resources.getText(i10, def);
        if (C3320a.b(resources).contains(Integer.valueOf(i10))) {
            String strA = x8.d.a(text.toString());
            kotlin.jvm.internal.l.c(strA);
            return strA;
        }
        kotlin.jvm.internal.l.c(text);
        return text;
    }
}
