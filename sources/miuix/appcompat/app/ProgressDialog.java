package miuix.appcompat.app;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.text.NumberFormat;
import miuix.androidbasewidget.widget.ProgressBar;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class ProgressDialog extends AlertDialog {
    public ProgressBar e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f24612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f24613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f24614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public NumberFormat f24615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f24616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f24617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f24618l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f24619m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f24620n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f24621o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a f24622p;

    public class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f24623a;

        public a(int i10) {
            this.f24623a = i10;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            ProgressDialog progressDialog = ProgressDialog.this;
            progressDialog.f24612f.setText(progressDialog.f24620n);
            if (progressDialog.f24615i == null || progressDialog.f24613g == null) {
                return;
            }
            double max = ((double) progressDialog.f24617k) / ((double) progressDialog.e.getMax());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String str = progressDialog.f24615i.format(max);
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f24623a), 0, str.length(), 34);
            progressDialog.e.setProgress(progressDialog.f24617k);
            progressDialog.f24613g.setText(spannableStringBuilder);
        }
    }

    public ProgressDialog(Context context) {
        super(context, 0);
        this.f24614h = 0;
        NumberFormat percentInstance = NumberFormat.getPercentInstance();
        this.f24615i = percentInstance;
        percentInstance.setMaximumFractionDigits(0);
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        View viewInflate;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, C3113a.m.AlertDialog, R.attr.alertDialogStyle, 0);
        TypedArray typedArrayObtainStyledAttributes2 = getContext().getTheme().obtainStyledAttributes(new int[]{C3113a.c.dialogProgressPercentColor});
        int color = typedArrayObtainStyledAttributes2.getColor(0, getContext().getResources().getColor(C3113a.e.miuix_appcompat_dialog_default_progress_percent_color));
        typedArrayObtainStyledAttributes2.recycle();
        boolean z4 = Ih.k.e(getContext()) == 2;
        if (this.f24614h == 1) {
            this.f24622p = new a(color);
            viewInflate = layoutInflaterFrom.inflate(typedArrayObtainStyledAttributes.getResourceId(C3113a.m.AlertDialog_horizontalProgressLayout, z4 ? C3113a.j.miuix_appcompat_alert_dialog_progress_xl_font : C3113a.j.miuix_appcompat_alert_dialog_progress), (ViewGroup) null);
            this.f24613g = (TextView) viewInflate.findViewById(C3113a.h.progress_percent);
        } else {
            viewInflate = layoutInflaterFrom.inflate(typedArrayObtainStyledAttributes.getResourceId(C3113a.m.AlertDialog_progressLayout, C3113a.j.miuix_appcompat_progress_dialog), (ViewGroup) null);
        }
        this.e = (ProgressBar) viewInflate.findViewById(R.id.progress);
        this.f24612f = (TextView) viewInflate.findViewById(C3113a.h.message);
        AlertController alertController = this.f24554a;
        alertController.f24530o = viewInflate;
        alertController.f24532p = 0;
        typedArrayObtainStyledAttributes.recycle();
        int i10 = this.f24616j;
        if (i10 > 0) {
            r(i10);
        }
        int i11 = this.f24617k;
        if (i11 > 0) {
            s(i11);
        }
        int i12 = this.f24618l;
        if (i12 > 0) {
            ProgressBar progressBar = this.e;
            if (progressBar != null) {
                progressBar.incrementProgressBy(i12);
                q();
            } else {
                this.f24618l = i12 + i12;
            }
        }
        int i13 = this.f24619m;
        if (i13 > 0) {
            ProgressBar progressBar2 = this.e;
            if (progressBar2 != null) {
                progressBar2.incrementSecondaryProgressBy(i13);
                q();
            } else {
                this.f24619m = i13 + i13;
            }
        }
        String str = this.f24620n;
        if (str != null) {
            setMessage(str);
        }
        ProgressBar progressBar3 = this.e;
        if (progressBar3 != null) {
            progressBar3.setIndeterminate(false);
        }
        q();
        super.onCreate(bundle);
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.view.ComponentDialog, android.app.Dialog
    public final void onStart() {
        super.onStart();
        this.f24621o = true;
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public final void onStop() {
        super.onStop();
        this.f24621o = false;
    }

    public final void q() {
        a aVar;
        if (this.f24614h != 1 || (aVar = this.f24622p) == null || aVar.hasMessages(0)) {
            return;
        }
        this.f24622p.sendEmptyMessage(0);
    }

    public final void r(int i10) {
        ProgressBar progressBar = this.e;
        if (progressBar == null) {
            this.f24616j = i10;
        } else {
            progressBar.setMax(i10);
            q();
        }
    }

    public final void s(int i10) {
        this.f24617k = i10;
        if (this.f24621o) {
            q();
        }
    }

    @Override // miuix.appcompat.app.AlertDialog
    public final void setMessage(CharSequence charSequence) {
        if (this.e == null) {
            this.f24620n = (String) charSequence;
            return;
        }
        if (this.f24614h == 1) {
            this.f24620n = (String) charSequence;
        }
        this.f24612f.setText(charSequence);
    }
}
