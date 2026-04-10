package y8;

import Cg.m;
import Cg.p;
import Eg.C0833f;
import Tg.q;
import We.n;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.MultiAutoCompleteTextView;
import android.widget.RadioButton;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.annotation.RestrictTo;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.collection.SimpleArrayMap;
import com.xiaomi.onetrack.api.al;
import java.lang.reflect.Constructor;
import java.util.Set;
import kotlin.jvm.internal.l;
import s8.C3320a;

/* JADX INFO: renamed from: y8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class LayoutInflaterFactory2C3699a implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f30300c = {"android.widget.", "android.view.", "android.app.", "android.webkit."};
    public static final ThreadLocal<SimpleArrayMap<String, Constructor<? extends View>>> d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f30301a;
    public final n b;

    /* JADX INFO: renamed from: y8.a$a, reason: collision with other inner class name */
    public static final class C0451a {
    }

    public LayoutInflaterFactory2C3699a(Activity activity) {
        l.f(activity, "activity");
        this.f30301a = activity;
        this.b = Ag.a.w(new q(this, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static View a(String str, Context context, AttributeSet attributeSet, String str2) {
        ThreadLocal<SimpleArrayMap<String, Constructor<? extends View>>> threadLocal = d;
        SimpleArrayMap<String, Constructor<? extends View>> simpleArrayMap = threadLocal.get();
        if (simpleArrayMap == null) {
            simpleArrayMap = new SimpleArrayMap<>();
            threadLocal.set(simpleArrayMap);
        }
        Constructor<? extends View> constructor = simpleArrayMap.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    String str3 = str2 + str;
                    if (str3 == null) {
                        str3 = str;
                    }
                    constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(Context.class, AttributeSet.class);
                    SimpleArrayMap<String, Constructor<? extends View>> simpleArrayMap2 = threadLocal.get();
                    if (simpleArrayMap2 == null) {
                        simpleArrayMap2 = new SimpleArrayMap<>();
                        threadLocal.set(simpleArrayMap2);
                    }
                    simpleArrayMap2.put(str, constructor);
                } catch (Exception unused) {
                    return null;
                }
            }
        }
        if (constructor == null) {
            return null;
        }
        constructor.setAccessible(true);
        return constructor.newInstance(context, attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String name, Context context, AttributeSet attrs) {
        l.f(name, "name");
        l.f(context, "context");
        l.f(attrs, "attrs");
        return onCreateView(null, name, context, attrs);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0178  */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(View view, String name, Context context, AttributeSet attrs) {
        View ratingBar;
        int i10;
        int i11;
        int i12 = 1;
        l.f(name, "name");
        l.f(context, "context");
        l.f(attrs, "attrs");
        switch (name.hashCode()) {
            case -1946472170:
                ratingBar = name.equals("RatingBar") ? new RatingBar(context, attrs) : ((AppCompatDelegate) this.b.getValue()).createView(view, name, context, attrs);
                break;
            case -1455429095:
                if (name.equals("CheckedTextView")) {
                    ratingBar = new CheckedTextView(context, attrs);
                    break;
                }
                break;
            case -1346021293:
                if (name.equals("MultiAutoCompleteTextView")) {
                    ratingBar = new MultiAutoCompleteTextView(context, attrs);
                    break;
                }
                break;
            case -938935918:
                if (name.equals("TextView")) {
                    ratingBar = new TextView(context, attrs);
                    break;
                }
                break;
            case -937446323:
                if (name.equals("ImageButton")) {
                    ratingBar = new ImageButton(context, attrs);
                    break;
                }
                break;
            case -658531749:
                if (name.equals("SeekBar")) {
                    ratingBar = new SeekBar(context, attrs);
                    break;
                }
                break;
            case -339785223:
                if (name.equals("Spinner")) {
                    ratingBar = new Spinner(context, attrs);
                    break;
                }
                break;
            case 776382189:
                if (name.equals("RadioButton")) {
                    ratingBar = new RadioButton(context, attrs);
                    break;
                }
                break;
            case 799298502:
                if (name.equals("ToggleButton")) {
                    ratingBar = new ToggleButton(context, attrs);
                    break;
                }
                break;
            case 1125864064:
                if (name.equals("ImageView")) {
                    ratingBar = new ImageView(context, attrs);
                    break;
                }
                break;
            case 1413872058:
                if (name.equals("AutoCompleteTextView")) {
                    ratingBar = new AutoCompleteTextView(context, attrs);
                    break;
                }
                break;
            case 1601505219:
                if (name.equals("CheckBox")) {
                    ratingBar = new CheckBox(context, attrs);
                    break;
                }
                break;
            case 1666676343:
                if (name.equals("EditText")) {
                    ratingBar = new EditText(context, attrs);
                    break;
                }
                break;
            case 2001146706:
                if (name.equals("Button")) {
                    ratingBar = new Button(context, attrs);
                    break;
                }
                break;
        }
        boolean z4 = false;
        if (ratingBar == null) {
            String attributeValue = name.equals(al.f19795ah) ? attrs.getAttributeValue(null, "class") : name;
            l.c(attributeValue);
            if (p.Q(attributeValue, ".", false)) {
                ratingBar = a(attributeValue, context, attrs, null);
            } else {
                String[] strArr = f30300c;
                int i13 = 0;
                while (true) {
                    if (i13 < 4) {
                        View viewA = a(attributeValue, context, attrs, strArr[i13]);
                        if (viewA != null) {
                            ratingBar = viewA;
                        } else {
                            i13++;
                        }
                    } else {
                        ratingBar = null;
                    }
                }
            }
        }
        if (ratingBar == null) {
            ratingBar = a(name, context, attrs, null);
        }
        if (ratingBar == null) {
            return null;
        }
        boolean z7 = ratingBar instanceof TextView;
        Activity context2 = this.f30301a;
        if (z7) {
            Set<String> set = C3703e.f30309a;
            TextView textView = (TextView) ratingBar;
            l.f(context2, "context");
            int attributeCount = attrs.getAttributeCount();
            int i14 = 0;
            while (i14 < attributeCount) {
                String attributeName = attrs.getAttributeName(i14);
                String attributeValue2 = attrs.getAttributeValue(i14);
                if (C3703e.f30309a.contains(attributeName) && attributeValue2 != null && m.P(attributeValue2, "@", z4)) {
                    String strSubstring = attributeValue2.substring(1);
                    l.e(strSubstring, "substring(...)");
                    Integer numE = Cg.l.E(strSubstring);
                    int iIntValue = numE != null ? numE.intValue() : -1;
                    Resources resources = context2.getResources();
                    l.e(resources, "getResources(...)");
                    if (C3320a.b(resources).contains(Integer.valueOf(iIntValue))) {
                        i10 = i14;
                        i11 = attributeCount;
                        C0833f.b(u8.b.a(textView), null, new C3702d(textView, attributeName, iIntValue, context2, null), 3);
                    } else {
                        i10 = i14;
                        i11 = attributeCount;
                    }
                }
                i14 = i10 + 1;
                attributeCount = i11;
                z4 = false;
            }
        }
        Set<String> set2 = C3701c.f30305a;
        l.f(context2, "context");
        int attributeCount2 = attrs.getAttributeCount();
        for (int i15 = 0; i15 < attributeCount2; i15 += i12) {
            String attributeName2 = attrs.getAttributeName(i15);
            String attributeValue3 = attrs.getAttributeValue(i15);
            if (C3701c.f30305a.contains(attributeName2)) {
                if (attributeValue3 != null && m.P(attributeValue3, "@", false) == i12) {
                    C0833f.b(u8.b.a(ratingBar), null, new C3700b(attributeValue3, context2, ratingBar, attributeName2, null), 3);
                }
                i12 = 1;
            }
        }
        return ratingBar;
    }
}
