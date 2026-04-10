package miuix.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.PreferenceViewHolder;
import vi.C3560A;
import vi.s;
import vi.u;
import vi.w;
import vi.z;

/* JADX INFO: loaded from: classes6.dex */
public class CommentPreference extends BasePreference {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f26224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f26225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f26226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f26227i;

    /* JADX WARN: Illegal instructions before constructor call */
    public CommentPreference(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int i10 = s.commentPreferenceStyle;
        int i11 = z.Miuix_Preference_CommentPreference;
        super(context, attributeSet, i10, i11);
        this.f26224f = "";
        this.f26227i = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3560A.CommentPreference, i10, i11);
        this.f26227i = typedArrayObtainStyledAttributes.getInt(C3560A.CommentPreference_verticalMarginChoice, -1);
        int i12 = C3560A.CommentPreference_android_text;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(i12, 0);
        if (resourceId != 0) {
            this.f26224f = context.getString(resourceId);
        } else {
            this.f26224f = typedArrayObtainStyledAttributes.getText(i12);
        }
        this.f26221a = typedArrayObtainStyledAttributes.getBoolean(C3560A.BasePreference_clickable, false);
        this.f26222c = typedArrayObtainStyledAttributes.getBoolean(C3560A.BasePreference_cardEnable, false);
        this.b = typedArrayObtainStyledAttributes.getBoolean(C3560A.BasePreference_touchAnimationEnable, false);
        this.f26225g = context.getResources().getDimensionPixelSize(u.miuix_preference_comment_margin_vertical_traditional);
        this.f26226h = context.getResources().getDimensionPixelSize(u.miuix_preference_comment_margin_vertical_card);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    @Override // miuix.preference.BasePreference, androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(@NonNull PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        View view = preferenceViewHolder.itemView;
        TextView textView = (TextView) view.findViewById(w.content);
        LinearLayout linearLayout = view instanceof LinearLayout ? (LinearLayout) view : null;
        if (textView != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{s.preferenceCardStyleEnable});
            try {
                int i10 = typedArrayObtainStyledAttributes.getInt(0, 1);
                typedArrayObtainStyledAttributes.recycle();
                boolean z4 = i10 == 2 || (Ec.a.j() > 1 && i10 == 1);
                int i11 = this.f26226h;
                int i12 = this.f26225g;
                int i13 = this.f26227i;
                if (i13 == -1) {
                    if (z4) {
                        i12 = i11;
                    } else {
                        i11 = i12;
                    }
                } else if (i13 != 1) {
                }
                int[] iArr = {i11, i12};
                if (linearLayout != null && iArr[0] != iArr[1]) {
                    linearLayout.setGravity(48);
                } else if (linearLayout != null) {
                    linearLayout.setGravity(16);
                }
                layoutParams.setMargins(0, iArr[0], 0, iArr[1]);
                textView.setText(this.f26224f);
            } catch (Throwable th2) {
                if (typedArrayObtainStyledAttributes != null) {
                    try {
                        typedArrayObtainStyledAttributes.recycle();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }
}
