package com.android.camera.fragment.dialog;

import A.C0594m2;
import Sb.e;
import Sb.f;
import Sb.g;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AlertDialog;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import miuix.visual.check.VisualCheckedTextView;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 /2\u00020\u0001:\u0003/01B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u001e\u001a\u00020\u001d2#\u0010\u001f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u001d0\u001aJ\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020\u001dH\u0002J \u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020\u001dH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082.¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R-\u0010\u0019\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/android/camera/fragment/dialog/KitTwoTypeGuideDialogFragment;", "Lcom/android/camera/fragment/dialog/BaseDialogFragment;", "<init>", "()V", "title", "", "confirmText", "arrayOfGuideData", "", "Lcom/android/camera/fragment/dialog/KitTwoTypeGuideDialogFragment$GuideData;", "[Lcom/android/camera/fragment/dialog/KitTwoTypeGuideDialogFragment$GuideData;", "isFlipExternalScreen", "", "mCallBack", "Lcom/android/camera/fragment/dialog/KitTwoTypeGuideDialogFragment$CallBack;", "mTitleTv", "Landroid/widget/TextView;", "leftCheckBox", "Lmiuix/visual/check/VisualCheckBox;", "rightCheckBox", "leftModeItem", "Lmiuix/visual/check/VisualCheckedTextView;", "rightModeItem", "mSelectedItem", "", "viewCreateListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "setViewCreateListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "initRootView", "rootView", "Landroid/view/View;", "updateSelectView", "onKey", "dialog", "Landroid/content/DialogInterface;", "keyCode", "event", "Landroid/view/KeyEvent;", "check", "Companion", "GuideData", "CallBack", "ui-kit_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class KitTwoTypeGuideDialogFragment extends BaseDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14023a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GuideData[] f14024c;
    public TextView d;
    public VisualCheckBox e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public VisualCheckBox f14025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public VisualCheckedTextView f14026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VisualCheckedTextView f14027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14028i;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012JB\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u0006J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u0006HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006("}, d2 = {"Lcom/android/camera/fragment/dialog/KitTwoTypeGuideDialogFragment$GuideData;", "Landroid/os/Parcelable;", "title", "", "content", "drawable", "", "logo", "guideType", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IILjava/lang/Integer;)V", "getTitle", "()Ljava/lang/CharSequence;", "getContent", "getDrawable", "()I", "getLogo", "getGuideType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IILjava/lang/Integer;)Lcom/android/camera/fragment/dialog/KitTwoTypeGuideDialogFragment$GuideData;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ui-kit_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GuideData implements Parcelable {
        public static final Parcelable.Creator<GuideData> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f14029a;
        public final CharSequence b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f14030c;
        public final int d;
        public final Integer e;

        public static final class a implements Parcelable.Creator<GuideData> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final GuideData createFromParcel(Parcel parcel) {
                l.f(parcel, "parcel");
                Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
                return new GuideData((CharSequence) creator.createFromParcel(parcel), (CharSequence) creator.createFromParcel(parcel), parcel.readInt(), parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final GuideData[] newArray(int i10) {
                return new GuideData[i10];
            }
        }

        public GuideData(CharSequence title, CharSequence content, @DrawableRes int i10, @DrawableRes int i11, Integer num) {
            l.f(title, "title");
            l.f(content, "content");
            this.f14029a = title;
            this.b = content;
            this.f14030c = i10;
            this.d = i11;
            this.e = num;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuideData)) {
                return false;
            }
            GuideData guideData = (GuideData) other;
            return l.a(this.f14029a, guideData.f14029a) && l.a(this.b, guideData.b) && this.f14030c == guideData.f14030c && this.d == guideData.d && l.a(this.e, guideData.e);
        }

        public final int hashCode() {
            int iA = C0594m2.a(this.d, C0594m2.a(this.f14030c, (this.b.hashCode() + (this.f14029a.hashCode() * 31)) * 31, 31), 31);
            Integer num = this.e;
            return iA + (num == null ? 0 : num.hashCode());
        }

        public final String toString() {
            return "GuideData(title=" + ((Object) this.f14029a) + ", content=" + ((Object) this.b) + ", drawable=" + this.f14030c + ", logo=" + this.d + ", guideType=" + this.e + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int iIntValue;
            l.f(dest, "dest");
            TextUtils.writeToParcel(this.f14029a, dest, flags);
            TextUtils.writeToParcel(this.b, dest, flags);
            dest.writeInt(this.f14030c);
            dest.writeInt(this.d);
            Integer num = this.e;
            if (num == null) {
                iIntValue = 0;
            } else {
                dest.writeInt(1);
                iIntValue = num.intValue();
            }
            dest.writeInt(iIntValue);
        }
    }

    public final void Ma(View view) {
        Parcelable[] parcelableArray;
        this.f14023a = requireArguments().getString("title");
        this.b = requireArguments().getString("confirmText");
        requireArguments().getBoolean("isFlipExternalScreen");
        this.f14028i = requireArguments().getInt("selectedItem", 0);
        Bundle bundleRequireArguments = requireArguments();
        l.e(bundleRequireArguments, "requireArguments(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelableArray = (Parcelable[]) bundleRequireArguments.getParcelableArray("guideData", GuideData.class);
        } else {
            parcelableArray = bundleRequireArguments.getParcelableArray("guideData");
            if (parcelableArray == null) {
                parcelableArray = null;
            }
        }
        GuideData[] guideDataArr = (GuideData[]) parcelableArray;
        if (guideDataArr == null) {
            guideDataArr = new GuideData[0];
        }
        this.f14024c = guideDataArr;
        this.d = (TextView) view.findViewById(e.two_type_guide_title);
        int i10 = e.btn_confirm;
        Button button = (Button) view.findViewById(i10);
        if (button != null) {
            String string = this.b;
            if (string == null) {
                string = getString(g.kit_mode_confirm_text);
                l.e(string, "getString(...)");
            }
            button.setText(string);
        }
        GuideData[] guideDataArr2 = this.f14024c;
        if (guideDataArr2 == null) {
            l.n("arrayOfGuideData");
            throw null;
        }
        if (guideDataArr2[0].d == 0) {
            ImageView imageView = (ImageView) view.findViewById(e.mode_logo_civi_left);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        } else {
            ImageView imageView2 = (ImageView) view.findViewById(e.mode_logo_civi_left);
            if (imageView2 != null) {
                GuideData[] guideDataArr3 = this.f14024c;
                if (guideDataArr3 == null) {
                    l.n("arrayOfGuideData");
                    throw null;
                }
                imageView2.setImageResource(guideDataArr3[0].d);
            }
        }
        GuideData[] guideDataArr4 = this.f14024c;
        if (guideDataArr4 == null) {
            l.n("arrayOfGuideData");
            throw null;
        }
        if (guideDataArr4[1].d == 0) {
            ImageView imageView3 = (ImageView) view.findViewById(e.mode_logo_civi_right);
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        } else {
            ImageView imageView4 = (ImageView) view.findViewById(e.mode_logo_civi_right);
            if (imageView4 != null) {
                GuideData[] guideDataArr5 = this.f14024c;
                if (guideDataArr5 == null) {
                    l.n("arrayOfGuideData");
                    throw null;
                }
                imageView4.setImageResource(guideDataArr5[1].d);
            }
        }
        this.e = (VisualCheckBox) view.findViewById(e.mode_checkbox_left);
        this.f14025f = (VisualCheckBox) view.findViewById(e.mode_checkbox_right);
        this.f14026g = (VisualCheckedTextView) view.findViewById(e.mode_item_left);
        this.f14027h = (VisualCheckedTextView) view.findViewById(e.mode_item_right);
        ImageView imageView5 = (ImageView) view.findViewById(e.mode_img_left);
        if (imageView5 != null) {
            GuideData[] guideDataArr6 = this.f14024c;
            if (guideDataArr6 == null) {
                l.n("arrayOfGuideData");
                throw null;
            }
            imageView5.setImageResource(guideDataArr6[0].f14030c);
        }
        ImageView imageView6 = (ImageView) view.findViewById(e.mode_img_right);
        if (imageView6 != null) {
            GuideData[] guideDataArr7 = this.f14024c;
            if (guideDataArr7 == null) {
                l.n("arrayOfGuideData");
                throw null;
            }
            imageView6.setImageResource(guideDataArr7[1].f14030c);
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(this.f14023a);
        }
        GuideData[] guideDataArr8 = this.f14024c;
        if (guideDataArr8 == null) {
            l.n("arrayOfGuideData");
            throw null;
        }
        if (guideDataArr8[0].f14029a.length() == 0) {
            VisualCheckedTextView visualCheckedTextView = (VisualCheckedTextView) view.findViewById(e.mode_title_left);
            if (visualCheckedTextView != null) {
                visualCheckedTextView.setVisibility(8);
            }
        } else {
            VisualCheckedTextView visualCheckedTextView2 = (VisualCheckedTextView) view.findViewById(e.mode_title_left);
            if (visualCheckedTextView2 != null) {
                GuideData[] guideDataArr9 = this.f14024c;
                if (guideDataArr9 == null) {
                    l.n("arrayOfGuideData");
                    throw null;
                }
                visualCheckedTextView2.setText(guideDataArr9[0].f14029a);
            }
            VisualCheckBox visualCheckBox = this.e;
            if (visualCheckBox != null) {
                GuideData[] guideDataArr10 = this.f14024c;
                if (guideDataArr10 == null) {
                    l.n("arrayOfGuideData");
                    throw null;
                }
                GuideData guideData = guideDataArr10[0];
                visualCheckBox.setContentDescription(((Object) guideData.f14029a) + " " + ((Object) guideData.b));
            }
        }
        GuideData[] guideDataArr11 = this.f14024c;
        if (guideDataArr11 == null) {
            l.n("arrayOfGuideData");
            throw null;
        }
        if (guideDataArr11[1].f14029a.length() == 0) {
            VisualCheckedTextView visualCheckedTextView3 = (VisualCheckedTextView) view.findViewById(e.mode_title_right);
            if (visualCheckedTextView3 != null) {
                visualCheckedTextView3.setVisibility(8);
            }
        } else {
            VisualCheckedTextView visualCheckedTextView4 = (VisualCheckedTextView) view.findViewById(e.mode_title_right);
            if (visualCheckedTextView4 != null) {
                GuideData[] guideDataArr12 = this.f14024c;
                if (guideDataArr12 == null) {
                    l.n("arrayOfGuideData");
                    throw null;
                }
                visualCheckedTextView4.setText(guideDataArr12[1].f14029a);
            }
            VisualCheckBox visualCheckBox2 = this.f14025f;
            if (visualCheckBox2 != null) {
                GuideData[] guideDataArr13 = this.f14024c;
                if (guideDataArr13 == null) {
                    l.n("arrayOfGuideData");
                    throw null;
                }
                GuideData guideData2 = guideDataArr13[1];
                visualCheckBox2.setContentDescription(((Object) guideData2.f14029a) + " " + ((Object) guideData2.b));
            }
        }
        VisualCheckedTextView visualCheckedTextView5 = this.f14026g;
        if (visualCheckedTextView5 != null) {
            GuideData[] guideDataArr14 = this.f14024c;
            if (guideDataArr14 == null) {
                l.n("arrayOfGuideData");
                throw null;
            }
            visualCheckedTextView5.setText(guideDataArr14[0].b);
        }
        VisualCheckedTextView visualCheckedTextView6 = this.f14027h;
        if (visualCheckedTextView6 != null) {
            GuideData[] guideDataArr15 = this.f14024c;
            if (guideDataArr15 == null) {
                l.n("arrayOfGuideData");
                throw null;
            }
            visualCheckedTextView6.setText(guideDataArr15[1].b);
        }
        VisualCheckBox visualCheckBox3 = this.f14028i == 0 ? this.e : this.f14025f;
        if (visualCheckBox3 != null) {
            visualCheckBox3.setChecked(true);
        }
        hb();
        ((VisualCheckGroup) view.findViewById(e.two_type_guide_check_group)).setOnCheckedChangeListener(new G3.a(this, 3));
        Button button2 = (Button) view.findViewById(i10);
        if (button2 != null) {
            button2.setOnClickListener(new X1.g(this, 0));
        }
    }

    public final void hb() {
        VisualCheckedTextView visualCheckedTextView = this.f14026g;
        if (visualCheckedTextView != null) {
            visualCheckedTextView.setSelected(this.f14028i == 0);
        }
        VisualCheckedTextView visualCheckedTextView2 = this.f14027h;
        if (visualCheckedTextView2 != null) {
            visualCheckedTextView2.setSelected(this.f14028i == 1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle savedInstanceState) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
            l.e(dialogOnCreateDialog, "onCreateDialog(...)");
            return dialogOnCreateDialog;
        }
        View viewInflate = LayoutInflater.from(activity).inflate(f.fragment_dialog_two_type_guide, (ViewGroup) null, false);
        l.c(viewInflate);
        Ma(viewInflate);
        AlertDialog.a aVar = new AlertDialog.a(activity);
        aVar.K(viewInflate);
        aVar.z(this);
        AlertDialog alertDialogA = aVar.a();
        alertDialogA.setCanceledOnTouchOutside(false);
        return alertDialogA;
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
        l.f(dialog, "dialog");
        l.f(event, "event");
        return super.onKey(dialog, keyCode, event);
    }
}
