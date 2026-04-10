package com.android.camera.fragment.watermark.wmSettingV2.preference;

import A.N;
import A3.s2;
import Cg.m;
import Cg.p;
import Dh.d;
import I2.InterfaceC0884a;
import L2.i;
import L2.j;
import L2.n;
import L2.o;
import Xe.k;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.log.Log;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.cam.watermark.b;
import com.xiaomi.idm.api.IDMServer;
import com.xiaomi.onetrack.api.al;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import n9.C3012E;
import n9.I;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 ?2\u00020\u0001:\u0001?B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020$H\u0002J\u000e\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020\u001bJ\u000e\u0010*\u001a\u00020$2\u0006\u0010)\u001a\u00020\u001dJ\b\u0010+\u001a\u00020$H\u0002J\u0010\u0010,\u001a\u00020$2\u0006\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020$H\u0002J\u0012\u00100\u001a\u00020$2\b\u00101\u001a\u0004\u0018\u000102H\u0002J\u0010\u00103\u001a\u00020$2\u0006\u00104\u001a\u000205H\u0002J\u0010\u00106\u001a\u00020$2\u0006\u00104\u001a\u000205H\u0002J\u0010\u00107\u001a\u00020\u00132\u0006\u00108\u001a\u000205H\u0002J\u000e\u00109\u001a\u00020$2\u0006\u00108\u001a\u000205J\u0010\u0010:\u001a\u00020$2\u0006\u0010;\u001a\u00020.H\u0002J\b\u0010<\u001a\u00020$H\u0002J\b\u0010=\u001a\u00020$H\u0002J\b\u0010>\u001a\u00020$H\u0016R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/preference/WmSignaturePreference;", "Landroidx/preference/Preference;", "context", "Landroid/content/Context;", IDMServer.PERSIST_TYPE_ACTIVITY, "Landroid/app/Activity;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/app/Activity;Landroid/util/AttributeSet;II)V", "mActivity", "mScrollView", "Landroid/widget/HorizontalScrollView;", "watermarkSignatureContainer", "Lmiuix/visual/check/VisualCheckGroup;", "mwReferenceSignatureOff", "Lmiuix/visual/check/VisualCheckBox;", "mwReferenceSignatureDefault", "mwReferenceSignatureAdd", "mLastSelectItem", "mCurDeletePosition", "mDynamicSignatureIds", "", "mSignatureRequestListener", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/OnSignatureRequestListener;", "mWmSettingPreviewListener", "Lcom/android/camera/fragment/watermark/wmSettingV2/OnWmSettingPreviewListener;", "mSignatureModePopupWindow", "Lmiuix/appcompat/widget/PopupMenu;", "isDarkMode", "", "isInit", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "loadSignatureData", "setOnSignatureRequestListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnWmSettingPreviewListener", "setAddCustomSignatureListener", "showSignatureModePopupWindow", al.f19795ah, "Landroid/view/View;", "setCheckedChangeListener", "deleteSignatureData", "fileName", "", "initCustomSignatureItem", "resultUri", "Landroid/net/Uri;", "addCustomSignatureItem", "createCheckBox", "uri", "requestAddSignature", "showDeleteDialog", "checkBox", "resetContentDesc", "initReferenceCheckState", "onDetached", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmSignaturePreference extends Preference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentActivity f15253a;
    public HorizontalScrollView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public VisualCheckGroup f15254c;
    public VisualCheckBox d;
    public VisualCheckBox e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public VisualCheckBox f15255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f15257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WmSettingFragment f15258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InterfaceC0884a f15259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f15260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15261l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WmSignaturePreference(Context context, FragmentActivity activity) {
        super(context, null, 0, R.attr.amj);
        l.f(context, "context");
        l.f(activity, "activity");
        this.f15253a = activity;
        this.f15256g = -1;
        this.f15257h = new ArrayList();
        setLayoutResource(R.layout.eo7);
    }

    public final VisualCheckBox h(Uri uri) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        VisualCheckGroup visualCheckGroup = this.f15254c;
        if (visualCheckGroup == null) {
            l.n("watermarkSignatureContainer");
            throw null;
        }
        View viewInflate = layoutInflaterFrom.inflate(R.layout.eo8, (ViewGroup) visualCheckGroup, false);
        l.d(viewInflate, "null cannot be cast to non-null type miuix.visual.check.VisualCheckBox");
        VisualCheckBox visualCheckBox = (VisualCheckBox) viewInflate;
        visualCheckBox.setId(View.generateViewId());
        visualCheckBox.setTag(uri.getPath());
        Context context = getContext();
        ArrayList arrayList = this.f15257h;
        visualCheckBox.setContentDescription(context.getString(R.string.gic, Integer.valueOf(arrayList.size() + 1)));
        if (this.f15260k) {
            String path = uri.getPath();
            ((ImageView) visualCheckBox.findViewById(R.id.watermark_signature_item_image)).setImageURI(path != null ? Uri.parse(m.N(path, "black", "white")) : null);
        } else {
            String path2 = uri.getPath();
            ((ImageView) visualCheckBox.findViewById(R.id.watermark_signature_item_image)).setImageURI(path2 != null ? Uri.parse(m.N(path2, "white", "black")) : null);
        }
        ImageView imageView = (ImageView) visualCheckBox.findViewById(R.id.watermark_signature_item_delete_icon);
        imageView.setOnClickListener(new L2.l(0, this, visualCheckBox));
        imageView.setContentDescription(imageView.getContext().getString(R.string.gib, Integer.valueOf(arrayList.size() + 1)));
        arrayList.add(Integer.valueOf(visualCheckBox.getId()));
        return visualCheckBox;
    }

    public final void i(Uri uri) {
        VisualCheckBox visualCheckBoxH = h(uri);
        VisualCheckGroup visualCheckGroup = this.f15254c;
        if (visualCheckGroup == null) {
            l.n("watermarkSignatureContainer");
            throw null;
        }
        int childCount = visualCheckGroup.getChildCount() - 1;
        VisualCheckGroup visualCheckGroup2 = this.f15254c;
        if (visualCheckGroup2 == null) {
            l.n("watermarkSignatureContainer");
            throw null;
        }
        visualCheckGroup2.addView(visualCheckBoxH, childCount);
        VisualCheckGroup visualCheckGroup3 = this.f15254c;
        if (visualCheckGroup3 == null) {
            l.n("watermarkSignatureContainer");
            throw null;
        }
        visualCheckGroup3.getViewTreeObserver().addOnGlobalLayoutListener(new n(this));
        visualCheckBoxH.setChecked(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd  */
    @Override // androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        String strSubstring;
        I i10;
        I i11;
        I i12;
        I i13;
        I i14;
        String strS;
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        if (this.f15261l) {
            return;
        }
        this.f15261l = true;
        this.f15260k = s2.n(this.f15253a);
        View viewFindViewById = holder.findViewById(R.id.scrollView);
        l.d(viewFindViewById, "null cannot be cast to non-null type android.widget.HorizontalScrollView");
        this.b = (HorizontalScrollView) viewFindViewById;
        View viewFindViewById2 = holder.findViewById(R.id.eo7);
        l.d(viewFindViewById2, "null cannot be cast to non-null type miuix.visual.check.VisualCheckGroup");
        this.f15254c = (VisualCheckGroup) viewFindViewById2;
        View viewFindViewById3 = holder.findViewById(R.id.wm_signature_off);
        l.d(viewFindViewById3, "null cannot be cast to non-null type miuix.visual.check.VisualCheckBox");
        View viewFindViewById4 = holder.findViewById(R.id.wm_signature_default);
        l.d(viewFindViewById4, "null cannot be cast to non-null type miuix.visual.check.VisualCheckBox");
        this.d = (VisualCheckBox) viewFindViewById4;
        C3012E c3012e = C3012E.f26691a;
        b bVarA = c3012e.a();
        if (bVarA != null && (strS = bVarA.s(this.f15260k)) != null) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strS);
            VisualCheckBox visualCheckBox = this.d;
            if (visualCheckBox == null) {
                l.n("mwReferenceSignatureDefault");
                throw null;
            }
            ((ImageView) visualCheckBox.findViewById(R.id.default_signature_iv)).setImageBitmap(bitmapDecodeFile);
        }
        View viewFindViewById5 = holder.findViewById(R.id.wm_signature_add);
        l.d(viewFindViewById5, "null cannot be cast to non-null type miuix.visual.check.VisualCheckBox");
        this.e = (VisualCheckBox) viewFindViewById5;
        if (getParent() == null) {
            holder.findViewById(R.id.xv).setVisibility(4);
        } else {
            PreferenceGroup parent = getParent();
            l.c(parent);
            int preferenceCount = parent.getPreferenceCount();
            int i15 = 0;
            while (true) {
                if (i15 >= preferenceCount) {
                    i15 = -1;
                    break;
                }
                PreferenceGroup parent2 = getParent();
                l.c(parent2);
                Preference preference = parent2.getPreference(i15);
                l.e(preference, "getPreference(...)");
                if (preference.equals(this)) {
                    break;
                } else {
                    i15++;
                }
            }
            PreferenceGroup parent3 = getParent();
            l.c(parent3);
            if (i15 == parent3.getPreferenceCount() - 1) {
            }
        }
        b bVarA2 = c3012e.a();
        String strB = (bVarA2 == null || (i14 = bVarA2.f18248f) == null) ? null : i14.b();
        b bVarA3 = c3012e.a();
        if (((bVarA3 == null || (i13 = bVarA3.f18248f) == null) ? null : i13.e()) != null) {
            b bVarA4 = c3012e.a();
            Boolean boolE = (bVarA4 == null || (i12 = bVarA4.f18248f) == null) ? null : i12.e();
            l.c(boolE);
            if (!boolE.booleanValue() || strB == null || strB.length() == 0 || p.Q(strB, "userData/current/signature", false)) {
                b bVarA5 = c3012e.a();
                Boolean boolE2 = (bVarA5 == null || (i11 = bVarA5.f18248f) == null) ? null : i11.e();
                l.c(boolE2);
                if (!boolE2.booleanValue()) {
                    VisualCheckGroup visualCheckGroup = this.f15254c;
                    if (visualCheckGroup == null) {
                        l.n("watermarkSignatureContainer");
                        throw null;
                    }
                    VisualCheckBox visualCheckBox2 = (VisualCheckBox) visualCheckGroup.findViewById(R.id.wm_signature_off);
                    visualCheckBox2.setChecked(true);
                    this.f15255f = visualCheckBox2;
                }
            } else {
                VisualCheckGroup visualCheckGroup2 = this.f15254c;
                if (visualCheckGroup2 == null) {
                    l.n("watermarkSignatureContainer");
                    throw null;
                }
                VisualCheckBox visualCheckBox3 = (VisualCheckBox) visualCheckGroup2.findViewById(R.id.wm_signature_default);
                visualCheckBox3.setChecked(true);
                this.f15255f = visualCheckBox3;
            }
        }
        b bVarA6 = c3012e.a();
        File file = new File(String.valueOf(bVarA6 != null ? bVarA6.f18246a : null), "userData/resource/signature");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new j());
            if (fileArrListFiles != null) {
                Iterator it = k.Q(new o(), fileArrListFiles).iterator();
                while (it.hasNext()) {
                    Uri uriFromFile = Uri.fromFile((File) it.next());
                    l.e(uriFromFile, "fromFile(...)");
                    VisualCheckBox visualCheckBoxH = h(uriFromFile);
                    VisualCheckGroup visualCheckGroup3 = this.f15254c;
                    if (visualCheckGroup3 == null) {
                        l.n("watermarkSignatureContainer");
                        throw null;
                    }
                    int childCount = visualCheckGroup3.getChildCount() - 1;
                    VisualCheckGroup visualCheckGroup4 = this.f15254c;
                    if (visualCheckGroup4 == null) {
                        l.n("watermarkSignatureContainer");
                        throw null;
                    }
                    visualCheckGroup4.addView(visualCheckBoxH, childCount);
                    Object tag = visualCheckBoxH.getTag();
                    String str = tag instanceof String ? (String) tag : null;
                    if (str != null) {
                        strSubstring = str.substring(p.a0(str, '/', 0, 6) + 1);
                        l.e(strSubstring, "substring(...)");
                    } else {
                        strSubstring = null;
                    }
                    b bVarA7 = C3012E.f26691a.a();
                    String strB2 = (bVarA7 == null || (i10 = bVarA7.f18248f) == null) ? null : i10.b();
                    Log.d("WmSignaturePreference", N.g("fileName: ", strSubstring, "  saveCustomSignaturePath: ", strB2), new Object[0]);
                    String strN = strSubstring != null ? m.N(strSubstring, "white", "black") : null;
                    String strN2 = strSubstring != null ? m.N(strSubstring, "black", "white") : null;
                    if (!l.a("userData/current/signature/" + strN, strB2)) {
                        if (l.a("userData/current/signature/" + strN2, strB2)) {
                        }
                    }
                    visualCheckBoxH.setChecked(true);
                    ((ImageView) visualCheckBoxH.findViewById(R.id.watermark_signature_item_delete_icon)).setVisibility(0);
                    this.f15255f = visualCheckBoxH;
                }
            }
            VisualCheckBox visualCheckBox4 = this.f15255f;
            if (visualCheckBox4 != null) {
                VisualCheckGroup visualCheckGroup5 = this.f15254c;
                if (visualCheckGroup5 == null) {
                    l.n("watermarkSignatureContainer");
                    throw null;
                }
                visualCheckGroup5.getViewTreeObserver().addOnGlobalLayoutListener(new L2.p(this, visualCheckBox4));
            }
        }
        VisualCheckBox visualCheckBox5 = this.e;
        if (visualCheckBox5 == null) {
            l.n("mwReferenceSignatureAdd");
            throw null;
        }
        visualCheckBox5.setOnClickListener(new d(this, 1));
        VisualCheckGroup visualCheckGroup6 = this.f15254c;
        if (visualCheckGroup6 != null) {
            visualCheckGroup6.setOnCheckedChangeListener(new i(this));
        } else {
            l.n("watermarkSignatureContainer");
            throw null;
        }
    }

    @Override // androidx.preference.Preference
    public final void onDetached() {
        super.onDetached();
        this.f15258i = null;
    }
}
