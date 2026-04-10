package com.android.camera.fragment.watermark.wmSettingV2.preference;

import A.T1;
import Cg.p;
import H1.d;
import I2.InterfaceC0884a;
import Xe.B;
import Xe.u;
import Xe.z;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.core.util.TypedValueCompat;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.cam.watermark.b;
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
import org.apache.xmlbeans.impl.common.NameUtil;
import yc.C3722d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 /2\u00020\u0001:\u0001/B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\b\u0010%\u001a\u00020!H\u0002J\u0018\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u001fH\u0002J(\u0010)\u001a\u00020!2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u001fH\u0002J\b\u0010,\u001a\u00020!H\u0002J\u000e\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020\u001dR\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u000ej\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u000ej\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/preference/WmLayoutTypePreference;", "Landroidx/preference/Preference;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "normalBgColor", "checkedBgColor", "verticalTypeIdMap", "Ljava/util/LinkedHashMap;", "Lmiuix/visual/check/VisualCheckBox;", "Lkotlin/collections/LinkedHashMap;", "horizontalTypeIdMap", "verticalTypeList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "horizontalTypeList", "checkVerticalGroup", "Lmiuix/visual/check/VisualCheckGroup;", "checkHorizontalGroup", "curVerticalLayoutType", "curHorizontalLayoutType", "mWmSettingPreviewListener", "Lcom/android/camera/fragment/watermark/wmSettingV2/OnWmSettingPreviewListener;", "isInit", "", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "updateHorizontalGroupConstraints", "setOnCheckedChangeListener", "setItemImage", "checkBox", "isChecked", "setCheckBoxBackground", "groupCount", "position", "initReferenceCheckState", "setOnWmSettingPreviewListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmLayoutTypePreference extends Preference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15237a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap<Integer, VisualCheckBox> f15238c;
    public final LinkedHashMap<Integer, VisualCheckBox> d;
    public ArrayList<String> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<String> f15239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public VisualCheckGroup f15240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VisualCheckGroup f15241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f15242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f15243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public InterfaceC0884a f15244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15245l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WmLayoutTypePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        l.f(context, "context");
    }

    public final void h(VisualCheckBox visualCheckBox, int i10, int i11, boolean z4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float fDpToPx = TypedValueCompat.dpToPx(8.0f, getContext().getResources().getDisplayMetrics());
        float[] fArr = null;
        if (i10 != 2) {
            if (i10 == 3) {
                if (i11 == 0) {
                    fArr = new float[]{fDpToPx, fDpToPx, 0.0f, 0.0f, 0.0f, 0.0f, fDpToPx, fDpToPx};
                } else if (i11 == 2) {
                    fArr = new float[]{0.0f, 0.0f, fDpToPx, fDpToPx, fDpToPx, fDpToPx, 0.0f, 0.0f};
                }
            }
        } else if (i11 == 0) {
            fArr = new float[]{fDpToPx, fDpToPx, 0.0f, 0.0f, 0.0f, 0.0f, fDpToPx, fDpToPx};
        } else if (i11 == 1) {
            fArr = new float[]{0.0f, 0.0f, fDpToPx, fDpToPx, fDpToPx, fDpToPx, 0.0f, 0.0f};
        }
        gradientDrawable.setCornerRadii(fArr);
        if (z4) {
            gradientDrawable.setColor(this.b);
        } else {
            gradientDrawable.setColor(this.f15237a);
        }
        visualCheckBox.setBackground(gradientDrawable);
    }

    public final void i(VisualCheckBox visualCheckBox, boolean z4) {
        View viewFindViewById = visualCheckBox.findViewById(R.id.layout_item_image);
        l.e(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        imageView.setImportantForAccessibility(2);
        Object tag = visualCheckBox.getTag();
        if (l.a(tag, "top")) {
            imageView.setImageResource(z4 ? R.drawable.wm_layout_vertical_top_checked_view : R.drawable.wm_layout_vertical_top_normal_view);
            imageView.setContentDescription(getContext().getResources().getString(R.string.giu));
            return;
        }
        if (l.a(tag, TtmlNode.CENTER)) {
            imageView.setImageResource(z4 ? R.drawable.wm_layout_vertical_center_checked_view : R.drawable.wm_layout_vertical_center_normal_view);
            imageView.setContentDescription(getContext().getResources().getString(R.string.git));
            return;
        }
        if (l.a(tag, "bottom")) {
            imageView.setImageResource(z4 ? R.drawable.wm_layout_vertical_bottom_checked_view : R.drawable.wm_layout_vertical_bottom_normal_view);
            imageView.setContentDescription(getContext().getResources().getString(R.string.gis));
            return;
        }
        if (l.a(tag, TtmlNode.LEFT)) {
            imageView.setImageResource(z4 ? R.drawable.wm_layout_horizontal_left_checked_view : R.drawable.wm_layout_horizontal_left_normal_view);
            imageView.setContentDescription(getContext().getResources().getString(R.string.gio));
        } else if (l.a(tag, "middle")) {
            imageView.setImageResource(z4 ? R.drawable.wm_layout_horizontal_middle_checked_view : R.drawable.wm_layout_horizontal_middle_normal_view);
            imageView.setContentDescription(getContext().getResources().getString(R.string.gip));
        } else if (l.a(tag, TtmlNode.RIGHT)) {
            imageView.setImageResource(z4 ? R.drawable.wm_layout_horizontal_right_checked_view : R.drawable.wm_layout_horizontal_right_normal_view);
            imageView.setContentDescription(getContext().getResources().getString(R.string.giq));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        boolean z4;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        C3722d c3722d;
        LinkedHashMap linkedHashMap;
        ArrayList<String> arrayList;
        int i10 = 1;
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        if (this.f15245l) {
            return;
        }
        this.f15245l = true;
        if (getParent() == null) {
            z4 = true;
        } else {
            PreferenceGroup parent = getParent();
            l.c(parent);
            int preferenceCount = parent.getPreferenceCount();
            int i11 = 0;
            while (true) {
                if (i11 >= preferenceCount) {
                    i11 = -1;
                    break;
                }
                PreferenceGroup parent2 = getParent();
                l.c(parent2);
                Preference preference = parent2.getPreference(i11);
                l.e(preference, "getPreference(...)");
                if (preference.equals(this)) {
                    break;
                } else {
                    i11++;
                }
            }
            PreferenceGroup parent3 = getParent();
            l.c(parent3);
            if (i11 != parent3.getPreferenceCount() - 1) {
                z4 = false;
            }
        }
        if (z4) {
            holder.findViewById(R.id.xv).setVisibility(4);
        }
        b bVarA = C3012E.f26691a.a();
        if (bVarA != null && (c3722d = bVarA.l().b.d) != null && (linkedHashMap = c3722d.f30396a) != null) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (l.a(entry.getKey(), "orientation_vertical")) {
                    ArrayList<String> arrayList2 = ((C3722d.a) entry.getValue()).f30397a;
                    if (arrayList2 != null) {
                        this.e = arrayList2;
                    }
                } else if (l.a(entry.getKey(), "orientation_horizontal") && (arrayList = ((C3722d.a) entry.getValue()).f30397a) != null) {
                    this.f15239f = arrayList;
                }
            }
        }
        boolean zIsEmpty = this.e.isEmpty();
        LinkedHashMap<Integer, VisualCheckBox> linkedHashMap2 = this.f15238c;
        if (!zIsEmpty) {
            View viewFindViewById = holder.findViewById(R.id.layout_vertical_group);
            l.d(viewFindViewById, "null cannot be cast to non-null type miuix.visual.check.VisualCheckGroup");
            VisualCheckGroup visualCheckGroup = (VisualCheckGroup) viewFindViewById;
            this.f15240g = visualCheckGroup;
            visualCheckGroup.setVisibility(0);
            for (String str : this.e) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                VisualCheckGroup visualCheckGroup2 = this.f15240g;
                if (visualCheckGroup2 == null) {
                    l.n("checkVerticalGroup");
                    throw null;
                }
                View viewInflate = layoutInflaterFrom.inflate(R.layout.eo2, (ViewGroup) visualCheckGroup2, false);
                l.d(viewInflate, "null cannot be cast to non-null type miuix.visual.check.VisualCheckBox");
                VisualCheckBox visualCheckBox = (VisualCheckBox) viewInflate;
                visualCheckBox.setId(View.generateViewId());
                visualCheckBox.setTag(str);
                linkedHashMap2.put(Integer.valueOf(visualCheckBox.getId()), visualCheckBox);
                VisualCheckGroup visualCheckGroup3 = this.f15240g;
                if (visualCheckGroup3 == null) {
                    l.n("checkVerticalGroup");
                    throw null;
                }
                visualCheckGroup3.addView(visualCheckBox);
            }
        }
        if (this.f15240g == null) {
            View viewFindViewById2 = holder.findViewById(R.id.constraintLayout);
            l.d(viewFindViewById2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById2;
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.connect(R.id.layout_horizontal_group, 6, 0, 6);
            constraintSet.clear(R.id.layout_horizontal_group, 7);
            constraintSet.connect(R.id.xv, 3, R.id.layout_horizontal_group, 4);
            constraintSet.applyTo(constraintLayout);
        }
        boolean zIsEmpty2 = this.f15239f.isEmpty();
        LinkedHashMap<Integer, VisualCheckBox> linkedHashMap3 = this.d;
        if (!zIsEmpty2) {
            View viewFindViewById3 = holder.findViewById(R.id.layout_horizontal_group);
            l.d(viewFindViewById3, "null cannot be cast to non-null type miuix.visual.check.VisualCheckGroup");
            VisualCheckGroup visualCheckGroup4 = (VisualCheckGroup) viewFindViewById3;
            this.f15241h = visualCheckGroup4;
            visualCheckGroup4.setVisibility(0);
            for (String str2 : this.f15239f) {
                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(getContext());
                VisualCheckGroup visualCheckGroup5 = this.f15241h;
                if (visualCheckGroup5 == null) {
                    l.n("checkHorizontalGroup");
                    throw null;
                }
                View viewInflate2 = layoutInflaterFrom2.inflate(R.layout.eo2, (ViewGroup) visualCheckGroup5, false);
                l.d(viewInflate2, "null cannot be cast to non-null type miuix.visual.check.VisualCheckBox");
                VisualCheckBox visualCheckBox2 = (VisualCheckBox) viewInflate2;
                visualCheckBox2.setId(View.generateViewId());
                visualCheckBox2.setTag(str2);
                linkedHashMap3.put(Integer.valueOf(visualCheckBox2.getId()), visualCheckBox2);
                VisualCheckGroup visualCheckGroup6 = this.f15241h;
                if (visualCheckGroup6 == null) {
                    l.n("checkHorizontalGroup");
                    throw null;
                }
                visualCheckGroup6.addView(visualCheckBox2);
            }
        }
        b bVarA2 = C3012E.f26691a.a();
        I i12 = bVarA2 != null ? bVarA2.f18248f : null;
        l.c(i12);
        String strI = i12.i();
        if (strI != null) {
            if (p.Q(strI, "_", false)) {
                Object obj5 = p.g0(strI, new char[]{NameUtil.USCORE}).get(0);
                obj3 = p.g0(strI, new char[]{NameUtil.USCORE}).get(1);
                obj4 = obj5;
            } else {
                String str3 = this.e.isEmpty() ? null : strI;
                obj3 = strI;
                obj4 = str3;
                if (this.f15239f.isEmpty()) {
                    obj3 = null;
                    obj4 = str3;
                }
            }
            this.f15242i = (String) obj4;
            this.f15243j = (String) obj3;
            obj = obj3;
            obj2 = obj4;
        } else {
            obj = null;
            obj2 = null;
        }
        Log.d("WmLayoutTypePreference", "initReferenceCheckState->verticalType:" + obj2 + ",horizontalType:" + obj, new Object[0]);
        Set<Map.Entry<Integer, VisualCheckBox>> setEntrySet = linkedHashMap2.entrySet();
        l.e(setEntrySet, "<get-entries>(...)");
        Iterator it = u.x0(u.s0(setEntrySet)).iterator();
        while (true) {
            B b = (B) it;
            if (!b.f10149a.hasNext()) {
                break;
            }
            z zVar = (z) b.next();
            T t10 = zVar.b;
            l.e(t10, "component2(...)");
            Map.Entry entry2 = (Map.Entry) t10;
            boolean zA = l.a(((VisualCheckBox) entry2.getValue()).getTag(), obj2);
            int i13 = zVar.f10171a;
            if (zA) {
                ((VisualCheckBox) entry2.getValue()).setChecked(true);
                Object value = entry2.getValue();
                l.e(value, "<get-value>(...)");
                h((VisualCheckBox) value, linkedHashMap2.size(), i13, true);
                Object value2 = entry2.getValue();
                l.e(value2, "<get-value>(...)");
                i((VisualCheckBox) value2, true);
            } else {
                ((VisualCheckBox) entry2.getValue()).setChecked(false);
                Object value3 = entry2.getValue();
                l.e(value3, "<get-value>(...)");
                h((VisualCheckBox) value3, linkedHashMap2.size(), i13, false);
                Object value4 = entry2.getValue();
                l.e(value4, "<get-value>(...)");
                i((VisualCheckBox) value4, false);
            }
        }
        Set<Map.Entry<Integer, VisualCheckBox>> setEntrySet2 = linkedHashMap3.entrySet();
        l.e(setEntrySet2, "<get-entries>(...)");
        Iterator it2 = u.x0(u.s0(setEntrySet2)).iterator();
        while (true) {
            B b4 = (B) it2;
            if (!b4.f10149a.hasNext()) {
                break;
            }
            z zVar2 = (z) b4.next();
            T t11 = zVar2.b;
            l.e(t11, "component2(...)");
            Map.Entry entry3 = (Map.Entry) t11;
            boolean zA2 = l.a(((VisualCheckBox) entry3.getValue()).getTag(), obj);
            int i14 = zVar2.f10171a;
            if (zA2) {
                ((VisualCheckBox) entry3.getValue()).setChecked(true);
                Object value5 = entry3.getValue();
                l.e(value5, "<get-value>(...)");
                h((VisualCheckBox) value5, linkedHashMap3.size(), i14, true);
                Object value6 = entry3.getValue();
                l.e(value6, "<get-value>(...)");
                i((VisualCheckBox) value6, true);
            } else {
                ((VisualCheckBox) entry3.getValue()).setChecked(false);
                Object value7 = entry3.getValue();
                l.e(value7, "<get-value>(...)");
                h((VisualCheckBox) value7, linkedHashMap3.size(), i14, false);
                Object value8 = entry3.getValue();
                l.e(value8, "<get-value>(...)");
                i((VisualCheckBox) value8, false);
            }
        }
        if (!this.e.isEmpty()) {
            VisualCheckGroup visualCheckGroup7 = this.f15240g;
            if (visualCheckGroup7 == null) {
                l.n("checkVerticalGroup");
                throw null;
            }
            visualCheckGroup7.setOnCheckedChangeListener(new d(this, i10));
        }
        if (this.f15239f.isEmpty()) {
            return;
        }
        VisualCheckGroup visualCheckGroup8 = this.f15241h;
        if (visualCheckGroup8 == null) {
            l.n("checkHorizontalGroup");
            throw null;
        }
        visualCheckGroup8.setOnCheckedChangeListener(new T1(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    public WmLayoutTypePreference(Context context, AttributeSet attributeSet, int i10) {
        attributeSet = (i10 & 2) != 0 ? null : attributeSet;
        l.f(context, "context");
        super(context, attributeSet, 0, R.attr.amj);
        this.f15237a = ContextCompat.getColor(context, R.color.preference_watermark_edit_item_bg_normal_color);
        this.b = ContextCompat.getColor(context, R.color.preference_watermark_edit_item_bg_checked_color);
        this.f15238c = new LinkedHashMap<>();
        this.d = new LinkedHashMap<>();
        this.e = new ArrayList<>();
        this.f15239f = new ArrayList<>();
        setLayoutResource(R.layout.eo1);
    }
}
