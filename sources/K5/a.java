package K5;

import A.b4;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.StringRes;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Toast {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f4250a;
    public final TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f4251c;

    public a(Context context, boolean z4) {
        super(context);
        this.f4251c = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.emv, (ViewGroup) null);
        this.f4250a = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(R.id.toast_tv);
        this.b = textView;
        textView.setHighlightColor(context.getResources().getColor(android.R.color.transparent));
        textView.setTypeface(Typeface.create("mipro-medium", 0));
        WindowManager.LayoutParams layoutParamsA = b4.a(this);
        if (layoutParamsA != null) {
            layoutParamsA.type = 2038;
            layoutParamsA.flags = 136;
            if (z4) {
                layoutParamsA.flags = 524424;
            }
        }
        setView(viewInflate);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Toast
    @JacocoForceIgnore
    public final void setText(@StringRes int i10) {
        String string = this.f4251c.getResources().getString(i10);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.b.setText(string);
    }

    @Override // android.widget.Toast
    @JacocoForceIgnore
    public final void setText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.b.setText(charSequence);
    }
}
