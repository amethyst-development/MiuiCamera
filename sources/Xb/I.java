package Xb;

import A.RunnableC0532a0;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class I {
    public static final Rect a(View view) {
        kotlin.jvm.internal.l.f(view, "<this>");
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }

    public static final boolean b(Context context) {
        kotlin.jvm.internal.l.f(context, "<this>");
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public static final boolean c(Context context) {
        kotlin.jvm.internal.l.f(context, "<this>");
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static final boolean d(View view) {
        kotlin.jvm.internal.l.f(view, "<this>");
        if (view.isLayoutDirectionResolved()) {
            return view.getLayoutDirection() == 1;
        }
        Log.w("ViewExt", "isLayoutRTL: layout direction of view not resolved", new Object[0]);
        Context context = view.getContext();
        kotlin.jvm.internal.l.e(context, "getContext(...)");
        return b(context);
    }

    public static final void e(TextView textView) {
        kotlin.jvm.internal.l.f(textView, "<this>");
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setSingleLine(true);
        textView.setSelected(true);
        textView.setFocusable(true);
        textView.setFocusableInTouchMode(true);
        textView.setMarqueeRepeatLimit(-1);
    }

    public static final void f(EditText editText) {
        kotlin.jvm.internal.l.f(editText, "<this>");
        editText.postDelayed(new RunnableC0532a0(editText, 12), 200L);
    }
}
