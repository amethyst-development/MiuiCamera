package com.android.camera.fragment.watermark.wmSettingV2.preference;

import Z.a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import b0.C1293d0;
import com.android.camera.R;
import com.xiaomi.cam.watermark.b;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.preference.BasePreference;
import n9.C3012E;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000  2\u00020\u0001:\u0001 B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0002J\b\u0010\u0019\u001a\u00020\u0013H\u0002J\b\u0010\u001a\u001a\u00020\u0013H\u0002J\b\u0010\u001b\u001a\u00020\u0013H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010\u001d\u001a\u00020\u0013H\u0002J\b\u0010\u001e\u001a\u00020\u0013H\u0002J\b\u0010\u001f\u001a\u00020\u0013H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/preference/WmReminderPreference;", "Lmiuix/preference/BasePreference;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "mWmReminderNotSupportModeText", "Landroid/widget/TextView;", "mWmReminderNotSupportModeText2", "reminderNotSupportMode", "", "", "mNotSupportModeResultList", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "getNotSupportList", "checkAndAddFrontSupport", "checkAndAddMultiSupport", "checkAndAddRawSupport", "checkAndAdd200MSupport", "checkAndAddDocSupport", "checkAndAddPanoSupport", "checkAndAddMimojiSupport", "checkAndAddInstantSupport", "getFormatString", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmReminderPreference extends BasePreference {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f15247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f15248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f15249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f15250i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WmReminderPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        l.f(context, "context");
    }

    @Override // miuix.preference.BasePreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        int i10;
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        View viewFindViewById = holder.findViewById(R.id.watermark_reminder_not_support_tx);
        l.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.f15247f = (TextView) viewFindViewById;
        View viewFindViewById2 = holder.findViewById(R.id.watermark_reminder_not_support_tx_2);
        l.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.f15248g = (TextView) viewFindViewById2;
        ArrayList arrayList = this.f15250i;
        arrayList.clear();
        C3012E c3012e = C3012E.f26691a;
        b bVarA = c3012e.a();
        String strA = null;
        ArrayList arrayList2 = bVarA != null ? bVarA.l().f28812c.f30046l : null;
        this.f15249h = arrayList2;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            TextView textView = this.f15247f;
            if (textView != null) {
                textView.setVisibility(0);
            }
            ArrayList arrayList3 = this.f15249h;
            if (arrayList3 != null) {
                if (arrayList3.contains("front")) {
                    String string = getContext().getString(R.string.gjt);
                    l.e(string, "getString(...)");
                    arrayList.add(string);
                }
                ArrayList arrayList4 = this.f15249h;
                l.c(arrayList4);
                if (arrayList4.contains("multi")) {
                    String string2 = getContext().getString(R.string.gjw);
                    l.e(string2, "getString(...)");
                    arrayList.add(string2);
                }
                ArrayList arrayList5 = this.f15249h;
                l.c(arrayList5);
                if (arrayList5.contains("raw")) {
                    boolean z4 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.m()) {
                        String string3 = getContext().getString(R.string.gjy);
                        l.e(string3, "getString(...)");
                        arrayList.add(string3);
                    }
                }
                C1293d0 c1293d0 = (C1293d0) a.a().v(C1293d0.class);
                ArrayList arrayList6 = this.f15249h;
                l.c(arrayList6);
                if (arrayList6.contains("200m") && c1293d0 != null && c1293d0.p()) {
                    String string4 = getContext().getString(R.string.gjl);
                    l.e(string4, "getString(...)");
                    arrayList.add(string4);
                }
                ArrayList arrayList7 = this.f15249h;
                l.c(arrayList7);
                if (arrayList7.contains("doc")) {
                    boolean z7 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.l0()) {
                        String string5 = getContext().getString(R.string.gjs);
                        l.e(string5, "getString(...)");
                        arrayList.add(string5);
                    }
                }
                ArrayList arrayList8 = this.f15249h;
                l.c(arrayList8);
                if (arrayList8.contains("pano")) {
                    boolean z10 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.Y4()) {
                        String string6 = getContext().getString(R.string.gjx);
                        l.e(string6, "getString(...)");
                        arrayList.add(string6);
                    }
                }
                ArrayList arrayList9 = this.f15249h;
                l.c(arrayList9);
                if (arrayList9.contains("mimoji")) {
                    boolean z11 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.z1() > 0) {
                        String string7 = getContext().getString(R.string.gjv);
                        l.e(string7, "getString(...)");
                        arrayList.add(string7);
                    }
                }
                ArrayList arrayList10 = this.f15249h;
                l.c(arrayList10);
                if (arrayList10.contains("instant")) {
                    boolean z12 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.L0()) {
                        String string8 = getContext().getString(R.string.gju);
                        l.e(string8, "getString(...)");
                        arrayList.add(string8);
                    }
                }
            }
            if (arrayList.size() > 0) {
                switch (arrayList.size()) {
                    case 1:
                        i10 = R.string.gjj;
                        break;
                    case 2:
                        i10 = R.string.gjk;
                        break;
                    case 3:
                        i10 = R.string.gjm;
                        break;
                    case 4:
                        i10 = R.string.gjn;
                        break;
                    case 5:
                        i10 = R.string.gjo;
                        break;
                    case 6:
                        i10 = R.string.gjp;
                        break;
                    case 7:
                        i10 = R.string.gjq;
                        break;
                    default:
                        i10 = R.string.gjr;
                        break;
                }
                Context context = getContext();
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                String string9 = context.getString(i10, Arrays.copyOf(strArr, strArr.length));
                l.e(string9, "getString(...)");
                TextView textView2 = this.f15247f;
                if (textView2 != null) {
                    textView2.setText(string9);
                }
            }
        }
        b bVarA2 = c3012e.a();
        if (bVarA2 != null) {
            String str = bVarA2.l().f28812c.b;
            if (str == null) {
                l.n("wmReminder");
                throw null;
            }
            strA = str.length() == 0 ? "" : bVarA2.x().a(str);
        }
        if (strA == null || strA.length() == 0) {
            return;
        }
        TextView textView3 = this.f15248g;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = this.f15248g;
        if (textView4 != null) {
            textView4.setText(strA);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    public WmReminderPreference(Context context, AttributeSet attributeSet, int i10) {
        attributeSet = (i10 & 2) != 0 ? null : attributeSet;
        l.f(context, "context");
        super(context, attributeSet, 0, R.attr.amj);
        this.f15249h = new ArrayList();
        this.f15250i = new ArrayList();
        setLayoutResource(R.layout.eo5);
    }
}
