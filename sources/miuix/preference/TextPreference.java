package miuix.preference;

import A.N2;
import Ih.k;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.preference.PreferenceViewHolder;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import miuix.flexible.template.b;
import miuix.flexible.view.HyperCellLayout;
import miuix.preference.flexible.AbstractBaseTemplate;
import vi.C3560A;
import vi.s;
import vi.u;
import vi.w;
import vi.x;
import vi.z;

/* JADX INFO: loaded from: classes6.dex */
public class TextPreference extends BasePreference {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f26380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f26381g;

    public interface a<T extends TextPreference> {
        CharSequence a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    public TextPreference(Context context, AttributeSet attributeSet, int i10) {
        int i11 = z.Miuix_Preference_TextPreference;
        super(context, attributeSet, i10, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3560A.TextPreference, i10, i11);
        CharSequence text = typedArrayObtainStyledAttributes.getText(C3560A.TextPreference_android_text);
        String string = typedArrayObtainStyledAttributes.getString(C3560A.TextPreference_textProvider);
        typedArrayObtainStyledAttributes.recycle();
        if (!TextUtils.isEmpty(text)) {
            setText(text.toString());
        }
        a aVar = null;
        if (!TextUtils.isEmpty(string)) {
            try {
                Constructor constructor = context.getClassLoader().loadClass(string).asSubclass(a.class).getConstructor(null);
                constructor.setAccessible(true);
                aVar = (a) constructor.newInstance(null);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException(N2.g("Can't find provider: ", string), e);
            } catch (IllegalAccessException e2) {
                throw new IllegalStateException(N2.g("Can't access non-public constructor ", string), e2);
            } catch (InstantiationException e4) {
                throw new IllegalStateException(N2.g("Could not instantiate the TextProvider: ", string), e4);
            } catch (NoSuchMethodException e7) {
                throw new IllegalStateException(N2.g("Error creating TextProvider ", string), e7);
            } catch (InvocationTargetException e10) {
                throw new IllegalStateException(N2.g("Could not instantiate the TextProvider: ", string), e10);
            }
        }
        this.f26381g = aVar;
        notifyChanged();
    }

    @Override // miuix.preference.BasePreference, androidx.preference.Preference
    public void onBindViewHolder(@NonNull PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        View view = preferenceViewHolder.itemView;
        TextView textView = (TextView) view.findViewById(w.text_right);
        if (textView != null) {
            int visibility = textView.getVisibility();
            a aVar = this.f26381g;
            CharSequence charSequenceA = aVar != null ? aVar.a() : this.f26380f;
            if (TextUtils.isEmpty(charSequenceA)) {
                textView.setVisibility(8);
            } else {
                boolean z4 = k.e(getContext()) == 2;
                boolean z7 = getLayoutResource() == x.miuix_preference_flexible_text && getWidgetLayoutResource() == x.miuix_preference_widget_text;
                int dimensionPixelOffset = z4 ? Integer.MAX_VALUE : getContext().getResources().getDimensionPixelOffset(u.miuix_preference_widget_layout_max_width);
                int i10 = z4 ? 5 : 6;
                if (z7) {
                    textView.setTextAlignment(i10);
                    textView.setMaxWidth(dimensionPixelOffset);
                }
                textView.setText(charSequenceA);
                textView.setVisibility(0);
            }
            if (visibility == textView.getVisibility() || !(view instanceof HyperCellLayout)) {
                return;
            }
            b template = ((HyperCellLayout) view).getTemplate();
            if (template instanceof AbstractBaseTemplate) {
                ((AbstractBaseTemplate) template).refreshLayout((ViewGroup) view);
            }
        }
    }

    public final void setText(String str) {
        if (this.f26381g != null) {
            throw new IllegalStateException("Preference already has a TextProvider set.");
        }
        if (TextUtils.equals(str, this.f26380f)) {
            return;
        }
        this.f26380f = str;
        notifyChanged();
    }

    public TextPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, s.textPreferenceStyle);
    }
}
