package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog;

import A.N2;
import A.b4;
import Cg.m;
import Dh.d;
import Eg.C0833f;
import Eg.F;
import Eg.G;
import Eg.J;
import Eg.X;
import F1.k;
import K2.j;
import Lg.c;
import O1.w;
import Q2.f;
import Q2.g;
import W2.c.b;
import W2.e;
import We.h;
import We.l;
import We.s;
import af.InterfaceC1188e;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.view.LifecycleOwner;
import androidx.view.Observer;
import androidx.view.ViewModelProvider;
import androidx.viewbinding.ViewBindings;
import b3.C1349i;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.R;
import com.android.camera.databinding.MarkTextEditDialogBinding;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingActivity;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.DialogStatusData;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu.DialogFontMenuViewModel;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.textstyle.TextStyle;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface.ControlFocusInsetsAnimationCallback;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface.RootViewDeferringInsetsCallback;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface.TextEditStyleItemDecoration;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface.TranslateDeferringInsetsAnimationCallback;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface.TypeFaceAdapter;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.api.al;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import lf.p;
import n9.C3012E;
import n9.I;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000»\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001U\u0018\u0000 ^2\u00020\u00012\u00020\u0002:\u0002^_B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ$\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u001a\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010*\u001a\u00020(H\u0016J\u0010\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020-H\u0016J$\u0010.\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u000e\u00102\u001a\u00020(2\u0006\u00103\u001a\u00020\u001cJ\b\u00104\u001a\u00020(H\u0002J\u0014\u00105\u001a\u00020(*\u0002062\u0006\u00107\u001a\u000208H\u0002J\b\u00109\u001a\u00020(H\u0002J\b\u0010:\u001a\u00020(H\u0002J\b\u0010;\u001a\u00020(H\u0002J\u0012\u0010<\u001a\u00020(2\b\u0010=\u001a\u0004\u0018\u00010>H\u0002J\b\u0010?\u001a\u00020(H\u0002J\b\u0010@\u001a\u00020(H\u0002J\u0014\u0010A\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010DH\u0002J\u001e\u0010E\u001a\u0004\u0018\u00010>2\b\u0010F\u001a\u0004\u0018\u00010B2\b\b\u0002\u0010G\u001a\u00020\bH\u0002J\b\u0010H\u001a\u00020(H\u0002J.\u0010I\u001a\u0004\u0018\u00010B2\u0006\u0010C\u001a\u00020D2\u0006\u0010J\u001a\u00020\u00062\b\b\u0002\u0010K\u001a\u00020L2\b\b\u0002\u0010M\u001a\u00020\u0014H\u0002J\b\u0010N\u001a\u00020(H\u0002J\u0010\u0010O\u001a\u00020(2\b\u0010P\u001a\u0004\u0018\u00010\u001eJ\b\u0010Q\u001a\u00020(H\u0002J\u0010\u0010R\u001a\u00020(2\u0006\u0010S\u001a\u00020\u0014H\u0002J\u0010\u0010W\u001a\u00020(2\u0006\u0010X\u001a\u00020\u0014H\u0002J\b\u0010Y\u001a\u00020(H\u0002J\b\u0010Z\u001a\u00020(H\u0002J\u0010\u0010[\u001a\u00020(2\u0006\u0010\\\u001a\u00020]H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010T\u001a\u00020UX\u0082\u0004¢\u0006\u0004\n\u0002\u0010V¨\u0006`"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/dialog/TextEditDialog;", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/dialog/GalleryDialogFragment;", "Landroid/content/DialogInterface$OnKeyListener;", "initializeData", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/DialogStatusData;", "hint", "", "isHintSelection", "", "<init>", "(Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/DialogStatusData;Ljava/lang/String;Z)V", "_binding", "Lcom/android/camera/databinding/MarkTextEditDialogBinding;", "binding", "getBinding", "()Lcom/android/camera/databinding/MarkTextEditDialogBinding;", "subMenuList", "", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/menu/DialogSubMenu;", "currentTabIndex", "", "hasSelectStyleOrFontTab", "currentKeyboardHeight", "textWatcher", "Landroid/text/TextWatcher;", "mLastOrientation", "resettableMaxImeHeight", "wmSettingPreviewListener", "Lcom/android/camera/fragment/watermark/wmSettingV2/OnWmSettingPreviewListener;", "textStyle", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/textstyle/TextStyle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", al.f19795ah, "onDestroyView", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onKey", "keyCode", "event", "Landroid/view/KeyEvent;", "setWmSettingPreviewListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "initDialog", "setDisplayCutoutMode", "Landroid/view/Window;", "attributes", "Landroid/view/WindowManager$LayoutParams;", "initData", "updateOnlyPreview", "confirm", "updateSignature", "uri", "Landroid/net/Uri;", "exit", "reSelectLastItem", "drawText", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "saveBitmap", "bitmap", "isTemp", "onUpdatePreview", "drawTextToBitmapFromFile", "text", "textSizeSp", "", "textColor", "initTab", "setItemTypeface", "style", "initSoftKeyboard", "selectTab", "index", "imeChangeListener", "com/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/dialog/TextEditDialog$imeChangeListener$1", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/dialog/TextEditDialog$imeChangeListener$1;", "adjustTextTabContainerHeight", "maxImeHeight", "showKeyBoard", "hideKeyboard", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "Companion", "ConfigListenerWrapper", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TextEditDialog extends GalleryDialogFragment implements DialogInterface.OnKeyListener {
    public final DialogStatusData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15295c;
    public final boolean d;
    public MarkTextEditDialogBinding e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f15296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g f15300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15301k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f15302l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WmSettingActivity f15303m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextStyle f15304n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final f f15305o;

    public final class a {
        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a() {
        }
    }

    @InterfaceC1448e(c = "com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog.TextEditDialog$confirm$1$1", f = "TextEditDialog.kt", l = {229}, m = "invokeSuspend")
    public static final class b extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15307a;
        public final /* synthetic */ Context b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f15308c;
        public final /* synthetic */ TextEditDialog d;

        @InterfaceC1448e(c = "com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog.TextEditDialog$confirm$1$1$1", f = "TextEditDialog.kt", l = {}, m = "invokeSuspend")
        public static final class a extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f15309a;
            public final /* synthetic */ TextEditDialog b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z4, TextEditDialog textEditDialog, InterfaceC1188e<? super a> interfaceC1188e) {
                super(2, interfaceC1188e);
                this.f15309a = z4;
                this.b = textEditDialog;
            }

            @Override // cf.AbstractC1444a
            public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
                return new a(this.f15309a, this.b, interfaceC1188e);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // lf.p
            /* JADX INFO: renamed from: invoke */
            public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
                return ((a) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
            }

            @Override // cf.AbstractC1444a
            public final Object invokeSuspend(Object obj) {
                String strSubstring;
                WmSettingFragment wmSettingFragment;
                EnumC1371a enumC1371a = EnumC1371a.f11494a;
                l.b(obj);
                boolean z4 = this.f15309a;
                TextEditDialog textEditDialog = this.b;
                if (z4) {
                    b4.e(textEditDialog.getContext(), textEditDialog.getString(R.string.fed), false);
                    if (textEditDialog.f15288a) {
                        textEditDialog.f15288a = false;
                        textEditDialog.dismissAllowingStateLoss();
                    }
                    textEditDialog.vb();
                    return s.f9920a;
                }
                Uri uriCb = TextEditDialog.Cb(textEditDialog.hb(textEditDialog.getContext()), false);
                if (uriCb != null) {
                    String path = uriCb.getPath();
                    if (path != null) {
                        strSubstring = path.substring(Cg.p.a0(path, '/', 0, 6) + 1);
                        kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
                    } else {
                        strSubstring = null;
                    }
                    C3012E c3012e = C3012E.f26691a;
                    com.xiaomi.cam.watermark.b bVarA = c3012e.a();
                    if (bVarA != null) {
                        bVarA.e(true);
                    }
                    com.xiaomi.cam.watermark.b bVarA2 = c3012e.a();
                    if (bVarA2 != null) {
                        bVarA2.L("userData/current/signature/" + strSubstring, false);
                    }
                    com.xiaomi.cam.watermark.b bVarA3 = c3012e.a();
                    if (bVarA3 != null) {
                        bVarA3.H();
                    }
                    WmSettingActivity wmSettingActivity = textEditDialog.f15303m;
                    if (wmSettingActivity != null && (wmSettingFragment = wmSettingActivity.f15129i) != null) {
                        wmSettingFragment.f15138i0.i(uriCb);
                        G4.a.h("signature_keyboard_save", wmSettingFragment.f15145p0.l().f28812c.a());
                    }
                }
                com.xiaomi.cam.watermark.b bVarA4 = C3012E.f26691a.a();
                if (bVarA4 != null) {
                    TextStyle textStyle = textEditDialog.f15304n;
                    String str = textStyle != null ? (String) textStyle.f10413c : null;
                    I i10 = bVarA4.f18248f;
                    String str2 = i10.b;
                    if (str2 == null) {
                        kotlin.jvm.internal.l.n("watermarkId");
                        throw null;
                    }
                    Ag.a.l("WmUserConfig", "setSignatureKeyboardFont: " + str2 + " " + str);
                    i10.s(str, "signature_keyboard_font");
                }
                TextStyle textStyle2 = textEditDialog.f15304n;
                G4.a.h(textStyle2 != null ? (String) textStyle2.f10413c : null, "attr_signature_keyboard_font_name");
                if (textEditDialog.f15288a) {
                    textEditDialog.f15288a = false;
                    textEditDialog.dismissAllowingStateLoss();
                }
                return s.f9920a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, String str, TextEditDialog textEditDialog, InterfaceC1188e<? super b> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.b = context;
            this.f15308c = str;
            this.d = textEditDialog;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new b(this.b, this.f15308c, this.d, interfaceC1188e);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((b) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.f15307a;
            if (i10 == 0) {
                l.b(obj);
                Uri uri = Cb.a.f1708a;
                boolean zA = Cb.a.a(this.b, m.N(this.f15308c, " ", ""));
                c cVar = X.f2441a;
                Fg.g gVar = Jg.p.f4119a;
                a aVar = new a(zA, this.d, null);
                this.f15307a = 1;
                if (C0833f.e(aVar, gVar, this) == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
            }
            return s.f9920a;
        }
    }

    public TextEditDialog(DialogStatusData dialogStatusData, String hint) {
        kotlin.jvm.internal.l.f(hint, "hint");
        this.b = dialogStatusData;
        this.f15295c = hint;
        this.d = true;
        this.f15296f = new ArrayList();
        this.f15297g = -1;
        this.f15305o = new f(this);
    }

    public static Uri Cb(Bitmap bitmap, boolean z4) {
        Uri uriB;
        if (bitmap == null) {
            return null;
        }
        C3012E c3012e = C3012E.f26691a;
        com.xiaomi.cam.watermark.b bVarA = c3012e.a();
        File file = new File(String.valueOf(bVarA != null ? bVarA.f18246a : null), z4 ? "userData/temp/signature" : "userData/resource/signature");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        if (z4) {
            kotlin.jvm.internal.l.c(absolutePath);
            uriB = C1349i.b(bitmap, absolutePath, null, null, true);
        } else {
            Bitmap bitmapA = C1349i.a(bitmap, -1, true);
            if (bitmapA == null) {
                bitmapA = bitmap;
            }
            Bitmap bitmapA2 = C1349i.a(bitmap, ViewCompat.MEASURED_STATE_MASK, true);
            if (bitmapA2 != null) {
                bitmap = bitmapA2;
            }
            String str = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ENGLISH).format(new Date());
            kotlin.jvm.internal.l.c(absolutePath);
            Uri uriB2 = C1349i.b(bitmapA, absolutePath, str, "white", false);
            uriB = C1349i.b(bitmap, absolutePath, str, "black", false);
            Log.d("WmFileUtil", "saveHandSignature->uriWhite:" + uriB2 + ", uriBlack " + uriB, new Object[0]);
            com.xiaomi.cam.watermark.b bVarA2 = c3012e.a();
            Integer numValueOf = bVarA2 != null ? Integer.valueOf(Color.parseColor(bVarA2.q())) : null;
            if (numValueOf == null || -16777216 != numValueOf.intValue()) {
                return uriB2;
            }
        }
        return uriB;
    }

    public final void Db(int i10) {
        ArrayList arrayList = this.f15296f;
        if (i10 >= arrayList.size() || this.f15297g == i10) {
            Log.w("TextEditDialog", "out of subMenuList's size or currentTabIndex == index", new Object[0]);
            return;
        }
        this.f15297g = i10;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            boolean z4 = i11 == i10;
            ((W2.f) arrayList.get(i11)).d(z4);
            if (z4) {
                MarkTextEditDialogBinding markTextEditDialogBinding = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding);
                markTextEditDialogBinding.f12843f.removeAllViews();
                MarkTextEditDialogBinding markTextEditDialogBinding2 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding2);
                markTextEditDialogBinding2.f12843f.addView(((W2.f) arrayList.get(i11)).f9794c, new FrameLayout.LayoutParams(-1, -1));
            }
            i11++;
        }
        Q2.a[] aVarArr = Q2.a.f7985a;
        if (i10 != 0) {
            Log.d("TextEditDialog", j.g(i10, "hideKeyboard due to Tab[", "] selected"), new Object[0]);
            tb();
            return;
        }
        MarkTextEditDialogBinding markTextEditDialogBinding3 = this.e;
        kotlin.jvm.internal.l.c(markTextEditDialogBinding3);
        markTextEditDialogBinding3.b.requestFocus();
        Object systemService = requireContext().getSystemService("input_method");
        kotlin.jvm.internal.l.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        MarkTextEditDialogBinding markTextEditDialogBinding4 = this.e;
        kotlin.jvm.internal.l.c(markTextEditDialogBinding4);
        ((InputMethodManager) systemService).showSoftInput(markTextEditDialogBinding4.b, 0);
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void Fb() {
        String strSubstring;
        Uri uriCb = Cb(hb(getContext()), true);
        String path = uriCb != null ? uriCb.getPath() : null;
        if (path != null) {
            strSubstring = path.substring(Cg.p.a0(path, '/', 0, 6) + 1);
            kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        C3012E c3012e = C3012E.f26691a;
        com.xiaomi.cam.watermark.b bVarA = c3012e.a();
        if (bVarA != null) {
            bVarA.e(true);
        }
        String strG = N2.g("userData/temp/signature/", strSubstring);
        com.xiaomi.cam.watermark.b bVarA2 = c3012e.a();
        if (bVarA2 != null) {
            if (strG == null || strG.length() == 0) {
                bVarA2.l().v(null);
            } else {
                bVarA2.l().v("pathType=direct;path=".concat(strG));
            }
        }
        com.xiaomi.cam.watermark.b bVarA3 = c3012e.a();
        String strQ = bVarA3 != null ? bVarA3.q() : null;
        Integer numValueOf = strQ != null ? Integer.valueOf(Color.parseColor(strQ)) : null;
        if (strG != null && numValueOf != null) {
            com.xiaomi.cam.watermark.b bVarA4 = c3012e.a();
            File file = new File(String.valueOf(bVarA4 != null ? bVarA4.f18246a : null), strG);
            if (file.exists()) {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
                kotlin.jvm.internal.l.c(bitmapDecodeFile);
                Bitmap bitmapA = C1349i.a(bitmapDecodeFile, numValueOf.intValue(), true);
                if (bitmapA != null) {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        bitmapA.compress(Bitmap.CompressFormat.WEBP_LOSSY, 100, fileOutputStream);
                        fileOutputStream.flush();
                        s sVar = s.f9920a;
                        J.b(fileOutputStream, null);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            J.b(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                }
            }
        }
        WmSettingActivity wmSettingActivity = this.f15303m;
        if (wmSettingActivity != null) {
            wmSettingActivity.T4(true);
        }
    }

    public final void Ma() {
        MarkTextEditDialogBinding markTextEditDialogBinding = this.e;
        kotlin.jvm.internal.l.c(markTextEditDialogBinding);
        String strValueOf = String.valueOf(markTextEditDialogBinding.b.getText());
        Context context = getContext();
        if (context != null) {
            Log.d("TextEditDialog", "checkContent: ".concat(strValueOf), new Object[0]);
            if (!Cg.p.Y(strValueOf)) {
                c cVar = X.f2441a;
                C0833f.b(G.a(Lg.b.f5006a), null, new b(context, strValueOf, this, null), 3);
            } else {
                if (this.f15288a) {
                    this.f15288a = false;
                    dismissAllowingStateLoss();
                }
                vb();
            }
        }
    }

    public final Bitmap hb(Context context) {
        Typeface typefaceCreateFromFile = null;
        if (context == null) {
            return null;
        }
        MarkTextEditDialogBinding markTextEditDialogBinding = this.e;
        kotlin.jvm.internal.l.c(markTextEditDialogBinding);
        Log.d("TextEditDialog", "binding.editText.text.toString(): " + ((Object) markTextEditDialogBinding.b.getText()), new Object[0]);
        MarkTextEditDialogBinding markTextEditDialogBinding2 = this.e;
        kotlin.jvm.internal.l.c(markTextEditDialogBinding2);
        String strValueOf = String.valueOf(markTextEditDialogBinding2.b.getText());
        TextStyle textStyle = this.f15304n;
        String strI = textStyle != null ? textStyle.i() : null;
        File file = strI != null ? new File(strI) : null;
        if (file != null && file.exists()) {
            typefaceCreateFromFile = Typeface.createFromFile(file);
        }
        Paint paint = new Paint(1);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setTextSize(TypedValue.applyDimension(2, 20.0f, context.getResources().getDisplayMetrics()));
        paint.setTypeface(typefaceCreateFromFile);
        Rect rect = new Rect();
        paint.getTextBounds(strValueOf, 0, strValueOf.length(), rect);
        int iWidth = rect.width();
        if (iWidth < 1) {
            iWidth = 1;
        }
        int iHeight = rect.height();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iWidth, iHeight >= 1 ? iHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        canvas.drawText(strValueOf, -rect.left, -rect.top, paint);
        return bitmapCreateBitmap;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.l.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Log.d("TextEditDialog", "onConfigurationChanged", new Object[0]);
        int i10 = this.f15301k;
        int i11 = newConfig.orientation;
        if (i10 == i11) {
            Iterator it = this.f15296f.iterator();
            while (it.hasNext()) {
                ((W2.f) it.next()).c();
            }
            return;
        }
        this.f15301k = i11;
        int i12 = this.f15297g;
        Q2.a[] aVarArr = Q2.a.f7985a;
        if (i12 == 0) {
            Log.d("TextEditDialog", "hideKeyboard due to onConfigurationChanged", new Object[0]);
            tb();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.f(inflater, "inflater");
        Log.d("TextEditDialog", "onCreateDialog: ", new Object[0]);
        View viewInflate = inflater.inflate(R.layout.egj, container, false);
        int i10 = R.id.edit_text;
        StatefulEditText statefulEditText = (StatefulEditText) ViewBindings.findChildViewById(viewInflate, R.id.edit_text);
        if (statefulEditText != null) {
            i10 = R.id.edit_text_layout;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, R.id.edit_text_layout);
            if (constraintLayout != null) {
                i10 = R.id.text_confirm_button;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, R.id.text_confirm_button);
                if (imageView != null) {
                    i10 = R.id.text_input_area;
                    if (((FrameLayout) ViewBindings.findChildViewById(viewInflate, R.id.text_input_area)) != null) {
                        i10 = R.id.text_tab_area;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, R.id.text_tab_area);
                        if (frameLayout != null) {
                            i10 = R.id.text_tab_container;
                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, R.id.text_tab_container);
                            if (frameLayout2 != null) {
                                i10 = R.id.text_tab_group;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, R.id.text_tab_group);
                                if (linearLayout != null) {
                                    LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                                    this.e = new MarkTextEditDialogBinding(linearLayout2, statefulEditText, constraintLayout, imageView, frameLayout, frameLayout2, linearLayout);
                                    kotlin.jvm.internal.l.e(linearLayout2, "getRoot(...)");
                                    return linearLayout2;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Log.d("TextEditDialog", "onDestroyView", new Object[0]);
        g gVar = this.f15300j;
        if (gVar != null) {
            MarkTextEditDialogBinding markTextEditDialogBinding = this.e;
            kotlin.jvm.internal.l.c(markTextEditDialogBinding);
            markTextEditDialogBinding.b.removeTextChangedListener(gVar);
        }
        tb();
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog.GalleryDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.l.f(dialog, "dialog");
        super.onDismiss(dialog);
        Log.d("TextEditDialog", "onDismiss", new Object[0]);
        if (this.f15288a) {
            this.f15288a = false;
            dismissAllowingStateLoss();
        }
        vb();
        tb();
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return false;
        }
        vb();
        if (!this.f15288a) {
            return true;
        }
        this.f15288a = false;
        dismissAllowingStateLoss();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle savedInstanceState) {
        Q2.a[] aVarArr;
        W2.f eVar;
        Window window;
        int i10 = 1;
        kotlin.jvm.internal.l.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowCompat.setDecorFitsSystemWindows(window, false);
            window.setSoftInputMode(4);
            if (C3594c.f29867m) {
                MarkTextEditDialogBinding markTextEditDialogBinding = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding);
                markTextEditDialogBinding.e.setVisibility(8);
            }
            MarkTextEditDialogBinding markTextEditDialogBinding2 = this.e;
            kotlin.jvm.internal.l.c(markTextEditDialogBinding2);
            markTextEditDialogBinding2.b.requestFocus();
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.windowAnimations = R.style.h8t;
                attributes.width = -1;
                attributes.height = -1;
                if (Build.VERSION.SDK_INT >= 30) {
                    attributes.layoutInDisplayCutoutMode = 3;
                }
                window.setAttributes(attributes);
                window.setAttributes(attributes);
            }
            Context context = getContext();
            window.setBackgroundDrawable(context != null ? new ColorDrawable(context.getColor(R.color.watermark_dialog_overlay_color)) : null);
            Dialog dialog2 = getDialog();
            kotlin.jvm.internal.l.c(dialog2);
            dialog2.setOnKeyListener(this);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        Q2.a[] aVarArrValues = Q2.a.values();
        int length = aVarArrValues.length;
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f15296f;
            if (i11 >= length) {
                Q2.a[] aVarArr2 = Q2.a.f7985a;
                Db(0);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((W2.f) it.next()).b(this.b);
                }
                MarkTextEditDialogBinding markTextEditDialogBinding3 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding3);
                markTextEditDialogBinding3.d.setOnClickListener(new d(this, 2));
                MarkTextEditDialogBinding markTextEditDialogBinding4 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding4);
                markTextEditDialogBinding4.b.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: Q2.c
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView, int i12, KeyEvent keyEvent) {
                        this.f7987a.Ma();
                        return false;
                    }
                });
                MarkTextEditDialogBinding markTextEditDialogBinding5 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding5);
                markTextEditDialogBinding5.b.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: Q2.d
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z4) {
                        if (z4) {
                            a[] aVarArr3 = a.f7985a;
                            this.f7988a.Db(0);
                        }
                    }
                });
                MarkTextEditDialogBinding markTextEditDialogBinding6 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding6);
                markTextEditDialogBinding6.f12841a.setOnClickListener(new k(this, 1));
                MarkTextEditDialogBinding markTextEditDialogBinding7 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding7);
                markTextEditDialogBinding7.f12842c.setOnClickListener(new w(0));
                MarkTextEditDialogBinding markTextEditDialogBinding8 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding8);
                markTextEditDialogBinding8.f12843f.setOnClickListener(new w(0));
                String str = this.f15295c;
                if (str.length() > 0) {
                    MarkTextEditDialogBinding markTextEditDialogBinding9 = this.e;
                    kotlin.jvm.internal.l.c(markTextEditDialogBinding9);
                    markTextEditDialogBinding9.b.setText(str);
                    if (this.d) {
                        MarkTextEditDialogBinding markTextEditDialogBinding10 = this.e;
                        kotlin.jvm.internal.l.c(markTextEditDialogBinding10);
                        markTextEditDialogBinding10.b.setSelection(0, str.length());
                    } else {
                        MarkTextEditDialogBinding markTextEditDialogBinding11 = this.e;
                        kotlin.jvm.internal.l.c(markTextEditDialogBinding11);
                        markTextEditDialogBinding11.b.setSelection(str.length());
                    }
                    Fb();
                }
                MarkTextEditDialogBinding markTextEditDialogBinding12 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding12);
                markTextEditDialogBinding12.b.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(6)});
                MarkTextEditDialogBinding markTextEditDialogBinding13 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding13);
                StatefulEditText statefulEditText = markTextEditDialogBinding13.b;
                g gVar = new g(this);
                statefulEditText.addTextChangedListener(gVar);
                this.f15300j = gVar;
                int iSystemBars = WindowInsetsCompat.Type.systemBars();
                int iIme = WindowInsetsCompat.Type.ime();
                f fVar = this.f15305o;
                RootViewDeferringInsetsCallback rootViewDeferringInsetsCallback = new RootViewDeferringInsetsCallback(iSystemBars, iIme, fVar);
                MarkTextEditDialogBinding markTextEditDialogBinding14 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding14);
                ViewCompat.setWindowInsetsAnimationCallback(markTextEditDialogBinding14.f12841a, rootViewDeferringInsetsCallback);
                MarkTextEditDialogBinding markTextEditDialogBinding15 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding15);
                ViewCompat.setOnApplyWindowInsetsListener(markTextEditDialogBinding15.f12841a, rootViewDeferringInsetsCallback);
                MarkTextEditDialogBinding markTextEditDialogBinding16 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding16);
                ViewCompat.setWindowInsetsAnimationCallback(markTextEditDialogBinding16.f12842c, new TranslateDeferringInsetsAnimationCallback(WindowInsetsCompat.Type.systemBars(), WindowInsetsCompat.Type.ime(), fVar));
                MarkTextEditDialogBinding markTextEditDialogBinding17 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding17);
                MarkTextEditDialogBinding markTextEditDialogBinding18 = this.e;
                kotlin.jvm.internal.l.c(markTextEditDialogBinding18);
                ViewCompat.setWindowInsetsAnimationCallback(markTextEditDialogBinding17.b, new ControlFocusInsetsAnimationCallback(markTextEditDialogBinding18.b));
                return;
            }
            final Q2.a aVar = aVarArrValues[i11];
            Context context2 = Global.getContext();
            kotlin.jvm.internal.l.e(context2, "getContext(...)");
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.l.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            MarkTextEditDialogBinding markTextEditDialogBinding19 = this.e;
            kotlin.jvm.internal.l.c(markTextEditDialogBinding19);
            FrameLayout frameLayout = markTextEditDialogBinding19.f12843f;
            a aVar2 = new a();
            aVar.getClass();
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                aVarArr = aVarArrValues;
                eVar = new e(context2, viewLifecycleOwner, null, R.string.gp6, R.drawable.text_edit_dialog_tab_icon_keyboard, false);
            } else {
                if (iOrdinal != i10) {
                    throw new h();
                }
                aVarArr = aVarArrValues;
                final W2.c cVar = new W2.c(context2, viewLifecycleOwner, frameLayout, R.string.gp4, R.drawable.text_edit_dialog_tab_icon_font, false);
                cVar.f9781f = context2;
                cVar.f9786k = aVar2;
                DialogFontMenuViewModel dialogFontMenuViewModel = (DialogFontMenuViewModel) new ViewModelProvider(this).get(DialogFontMenuViewModel.class);
                cVar.f9782g = dialogFontMenuViewModel;
                dialogFontMenuViewModel.f15327a.observe(viewLifecycleOwner, new Observer() { // from class: W2.a
                    @Override // androidx.view.Observer
                    public final void onChanged(Object obj) {
                        TextStyle textStyle = (TextStyle) obj;
                        c cVar2 = cVar;
                        int iIndexOf = cVar2.f9787l.indexOf(textStyle);
                        TypeFaceAdapter typeFaceAdapter = cVar2.f9784i;
                        if (typeFaceAdapter != null) {
                            typeFaceAdapter.notifyItemChanged(iIndexOf);
                        }
                        int i12 = textStyle.f15346g;
                        if ((i12 == 1 || i12 == 3) && iIndexOf == cVar2.f9789n) {
                            Log.d("DialogFontMenu", "download onCompleted, font:%s selected", (String) textStyle.f10413c);
                            cVar2.g(iIndexOf);
                        }
                    }
                });
                int integer = context2.getResources().getInteger(R.integer.e5b);
                context2.getResources().getDimensionPixelSize(R.dimen.dkm);
                int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.dkm);
                TextEditStyleItemDecoration textEditStyleItemDecoration = new TextEditStyleItemDecoration();
                textEditStyleItemDecoration.f15356a = integer;
                textEditStyleItemDecoration.b = dimensionPixelSize;
                cVar.f9785j = textEditStyleItemDecoration;
                cVar.f9783h.addItemDecoration(textEditStyleItemDecoration);
                ArrayList<TextStyle> arrayList2 = cVar.f9787l;
                TypeFaceAdapter typeFaceAdapter = new TypeFaceAdapter();
                typeFaceAdapter.d = arrayList2;
                typeFaceAdapter.e = LayoutInflater.from(context2);
                cVar.f9784i = typeFaceAdapter;
                cVar.f9783h.setLayoutManager(new GridLayoutManager(context2, integer));
                cVar.f9783h.setAdapter(cVar.f9784i);
                cVar.f9784i.f15338c = cVar.new b();
                eVar = cVar;
            }
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: Q2.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f7989a.Db(aVar.ordinal());
                }
            };
            View view2 = eVar.b;
            view2.setOnClickListener(onClickListener);
            MarkTextEditDialogBinding markTextEditDialogBinding20 = this.e;
            kotlin.jvm.internal.l.c(markTextEditDialogBinding20);
            markTextEditDialogBinding20.f12844g.addView(view2, layoutParams);
            arrayList.add(aVar.ordinal(), eVar);
            i10 = 1;
            i11++;
            aVarArrValues = aVarArr;
        }
    }

    public final void tb() {
        this.f15302l = 0;
        Object systemService = requireContext().getSystemService("input_method");
        kotlin.jvm.internal.l.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        MarkTextEditDialogBinding markTextEditDialogBinding = this.e;
        kotlin.jvm.internal.l.c(markTextEditDialogBinding);
        ((InputMethodManager) systemService).hideSoftInputFromWindow(markTextEditDialogBinding.f12841a.getWindowToken(), 0);
        MarkTextEditDialogBinding markTextEditDialogBinding2 = this.e;
        kotlin.jvm.internal.l.c(markTextEditDialogBinding2);
        markTextEditDialogBinding2.b.clearFocus();
    }

    public final void vb() {
        I i10;
        C3012E c3012e = C3012E.f26691a;
        com.xiaomi.cam.watermark.b bVarA = c3012e.a();
        String strB = (bVarA == null || (i10 = bVarA.f18248f) == null) ? null : i10.b();
        if (strB != null) {
            com.xiaomi.cam.watermark.b bVarA2 = c3012e.a();
            if (bVarA2 != null) {
                bVarA2.e(true);
            }
            com.xiaomi.cam.watermark.b bVarA3 = c3012e.a();
            if (bVarA3 != null) {
                bVarA3.L(strB, false);
            }
            WmSettingActivity wmSettingActivity = this.f15303m;
            if (wmSettingActivity != null) {
                wmSettingActivity.T4(true);
            }
        }
    }
}
