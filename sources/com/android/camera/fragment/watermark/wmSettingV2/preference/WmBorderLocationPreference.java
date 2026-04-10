package com.android.camera.fragment.watermark.wmSettingV2.preference;

import A.C0600n3;
import A.N2;
import A3.s2;
import I2.InterfaceC0884a;
import Xe.B;
import Xe.u;
import Xe.z;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.cam.watermark.b;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import n9.C3012E;
import n9.I;
import yc.C3722d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 %2\u00020\u0001:\u0001%B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u001eH\u0002J\b\u0010\"\u001a\u00020\u001eH\u0002J\u000e\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001aR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0010j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0011`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/preference/WmBorderLocationPreference;", "Landroidx/preference/Preference;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "mScrollView", "Landroid/widget/HorizontalScrollView;", "checkBorderLocationGroup", "Lmiuix/visual/check/VisualCheckGroup;", "borderLocationIdMap", "Ljava/util/LinkedHashMap;", "Lmiuix/visual/check/VisualCheckBox;", "Lkotlin/collections/LinkedHashMap;", "borderLocationList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "borderLocationDescList", "borderLocationIconList", "mWmSettingPreviewListener", "Lcom/android/camera/fragment/watermark/wmSettingV2/OnWmSettingPreviewListener;", "isInit", "", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "setOnCheckedChangeListener", "initReferenceCheckState", "setOnWmSettingPreviewListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmBorderLocationPreference extends Preference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public VisualCheckGroup f15224a;
    public final LinkedHashMap<Integer, VisualCheckBox> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<String> f15225c;
    public ArrayList<String> d;
    public ArrayList<String> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC0884a f15226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15227g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WmBorderLocationPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        l.f(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    @Override // androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        C3722d c3722d;
        LinkedHashMap linkedHashMap;
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        if (this.f15227g) {
            return;
        }
        this.f15227g = true;
        View viewFindViewById = holder.findViewById(R.id.scrollView);
        l.d(viewFindViewById, "null cannot be cast to non-null type android.widget.HorizontalScrollView");
        if (getParent() == null) {
            holder.findViewById(R.id.xv).setVisibility(4);
        } else {
            PreferenceGroup parent = getParent();
            l.c(parent);
            int preferenceCount = parent.getPreferenceCount();
            int i10 = 0;
            while (true) {
                if (i10 >= preferenceCount) {
                    i10 = -1;
                    break;
                }
                PreferenceGroup parent2 = getParent();
                l.c(parent2);
                Preference preference = parent2.getPreference(i10);
                l.e(preference, "getPreference(...)");
                if (preference.equals(this)) {
                    break;
                } else {
                    i10++;
                }
            }
            PreferenceGroup parent3 = getParent();
            l.c(parent3);
            if (i10 == parent3.getPreferenceCount() - 1) {
            }
        }
        b bVarA = C3012E.f26691a.a();
        if (bVarA != null && (c3722d = bVarA.l().b.d) != null && (linkedHashMap = c3722d.f30396a) != null) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (l.a(entry.getKey(), "orientation_border")) {
                    ArrayList<String> arrayList = ((C3722d.a) entry.getValue()).f30397a;
                    if (arrayList != null) {
                        this.f15225c = arrayList;
                    }
                    ArrayList<String> arrayList2 = ((C3722d.a) entry.getValue()).d;
                    if (arrayList2 != null) {
                        this.d = arrayList2;
                    }
                    if (s2.n(getContext())) {
                        ArrayList<String> arrayList3 = ((C3722d.a) entry.getValue()).b;
                        if (arrayList3 != null) {
                            this.e = arrayList3;
                        }
                    } else {
                        ArrayList<String> arrayList4 = ((C3722d.a) entry.getValue()).f30398c;
                        if (arrayList4 != null) {
                            this.e = arrayList4;
                        }
                    }
                }
            }
        }
        boolean zIsEmpty = this.f15225c.isEmpty();
        LinkedHashMap<Integer, VisualCheckBox> linkedHashMap2 = this.b;
        if (!zIsEmpty) {
            View viewFindViewById2 = holder.findViewById(R.id.border_location_group);
            l.d(viewFindViewById2, "null cannot be cast to non-null type miuix.visual.check.VisualCheckGroup");
            VisualCheckGroup visualCheckGroup = (VisualCheckGroup) viewFindViewById2;
            this.f15224a = visualCheckGroup;
            visualCheckGroup.setVisibility(0);
            Iterator it = u.x0(this.f15225c).iterator();
            while (true) {
                B b = (B) it;
                if (!b.f10149a.hasNext()) {
                    break;
                }
                z zVar = (z) b.next();
                int i11 = zVar.f10171a;
                String str = (String) zVar.b;
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                VisualCheckGroup visualCheckGroup2 = this.f15224a;
                if (visualCheckGroup2 == null) {
                    l.n("checkBorderLocationGroup");
                    throw null;
                }
                View viewInflate = layoutInflaterFrom.inflate(R.layout.eo0, (ViewGroup) visualCheckGroup2, false);
                l.d(viewInflate, "null cannot be cast to non-null type miuix.visual.check.VisualCheckBox");
                VisualCheckBox visualCheckBox = (VisualCheckBox) viewInflate;
                View viewFindViewById3 = visualCheckBox.findViewById(R.id.border_location_item_image);
                l.e(viewFindViewById3, "findViewById(...)");
                ImageView imageView = (ImageView) viewFindViewById3;
                b bVarA2 = C3012E.f26691a.a();
                l.c(bVarA2);
                Path pathResolve = bVarA2.f18246a.resolve(this.e.get(i11));
                imageView.setImageBitmap(pathResolve != null ? BitmapFactory.decodeFile(pathResolve.toString()) : null);
                visualCheckBox.setId(View.generateViewId());
                visualCheckBox.setTag(str);
                imageView.setContentDescription(this.d.get(i11));
                linkedHashMap2.put(Integer.valueOf(visualCheckBox.getId()), visualCheckBox);
                VisualCheckGroup visualCheckGroup3 = this.f15224a;
                if (visualCheckGroup3 == null) {
                    l.n("checkBorderLocationGroup");
                    throw null;
                }
                visualCheckGroup3.addView(visualCheckBox);
            }
        }
        b bVarA3 = C3012E.f26691a.a();
        I i12 = bVarA3 != null ? bVarA3.f18248f : null;
        l.c(i12);
        String strI = i12.i();
        Log.d("WmBorderLocationPreference", N2.g("initReferenceCheckState->borderLocation:", strI), new Object[0]);
        Set<Map.Entry<Integer, VisualCheckBox>> setEntrySet = linkedHashMap2.entrySet();
        l.e(setEntrySet, "<get-entries>(...)");
        Iterator it2 = u.x0(u.s0(setEntrySet)).iterator();
        while (true) {
            B b4 = (B) it2;
            if (!b4.f10149a.hasNext()) {
                break;
            }
            T t10 = ((z) b4.next()).b;
            l.e(t10, "component2(...)");
            Map.Entry entry2 = (Map.Entry) t10;
            if (l.a(((VisualCheckBox) entry2.getValue()).getTag(), strI)) {
                ((VisualCheckBox) entry2.getValue()).setChecked(true);
            }
        }
        if (this.f15225c.isEmpty()) {
            return;
        }
        VisualCheckGroup visualCheckGroup4 = this.f15224a;
        if (visualCheckGroup4 == null) {
            l.n("checkBorderLocationGroup");
            throw null;
        }
        visualCheckGroup4.setOnCheckedChangeListener(new C0600n3(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    public WmBorderLocationPreference(Context context, AttributeSet attributeSet, int i10) {
        attributeSet = (i10 & 2) != 0 ? null : attributeSet;
        l.f(context, "context");
        super(context, attributeSet, 0, R.attr.amj);
        this.b = new LinkedHashMap<>();
        this.f15225c = new ArrayList<>();
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
        setLayoutResource(R.layout.enz);
    }
}
