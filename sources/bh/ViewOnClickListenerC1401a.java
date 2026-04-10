package bh;

import We.j;
import android.view.View;
import java.util.Map;
import kotlin.jvm.internal.l;
import lf.p;
import micamx.compat.ui.widget.recyclerview.CamXAdapter;
import miuix.pickerwidget.widget.DateTimePicker;
import miuix.preference.StretchablePickerPreference;
import miuix.slidingwidget.widget.SlidingButton;

/* JADX INFO: renamed from: bh.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ViewOnClickListenerC1401a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11567a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11568c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ViewOnClickListenerC1401a(int i10, Object obj, Object obj2, Object obj3) {
        this.f11567a = i10;
        this.b = obj;
        this.f11568c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.d;
        Object obj2 = this.f11568c;
        Object obj3 = this.b;
        switch (this.f11567a) {
            case 0:
                int i10 = CamXAdapter.BaseViewHolder.f24237c;
                Map.Entry clickListener = (Map.Entry) obj3;
                l.f(clickListener, "$clickListener");
                CamXAdapter this$0 = (CamXAdapter) obj2;
                l.f(this$0, "this$0");
                CamXAdapter.BaseViewHolder this$1 = (CamXAdapter.BaseViewHolder) obj;
                l.f(this$1, "this$1");
                p pVar = (p) ((j) clickListener.getValue()).f9910a;
                if (pVar == null) {
                    int i11 = CamXAdapter.f24227m;
                    pVar = null;
                }
                if (pVar != null) {
                    pVar.mo1invoke(this$1, Integer.valueOf(view.getId()));
                }
                break;
            default:
                StretchablePickerPreference stretchablePickerPreference = (StretchablePickerPreference) obj3;
                stretchablePickerPreference.getClass();
                SlidingButton slidingButton = (SlidingButton) obj2;
                boolean z4 = !slidingButton.isChecked();
                slidingButton.setChecked(z4);
                DateTimePicker dateTimePicker = (DateTimePicker) obj;
                dateTimePicker.setLunarMode(z4);
                stretchablePickerPreference.i(dateTimePicker.getTimeInMillis(), z4);
                stretchablePickerPreference.f26366s = z4;
                break;
        }
    }
}
