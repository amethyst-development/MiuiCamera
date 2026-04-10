package y8;

import Eg.C0833f;
import Eg.F;
import Eg.X;
import We.l;
import We.s;
import af.InterfaceC1188e;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.Set;
import lf.p;
import s8.C3320a;
import v8.C3496a;

/* JADX INFO: renamed from: y8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC1448e(c = "com.miui.camerainfra.resguard.internal.xml.MagicResourceViewHelper$handleDecryptResource$1", f = "MagicResourceViewHelper.kt", l = {41}, m = "invokeSuspend")
public final class C3700b extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30302a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f30303c;
    public final /* synthetic */ View d;
    public final /* synthetic */ String e;

    /* JADX INFO: renamed from: y8.b$a */
    @InterfaceC1448e(c = "com.miui.camerainfra.resguard.internal.xml.MagicResourceViewHelper$handleDecryptResource$1$drawable$1", f = "MagicResourceViewHelper.kt", l = {}, m = "invokeSuspend")
    public static final class a extends AbstractC1452i implements p<F, InterfaceC1188e<? super Drawable>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f30304a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, InterfaceC1188e interfaceC1188e, Context context) {
            super(2, interfaceC1188e);
            this.f30304a = context;
            this.b = i10;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new a(this.b, interfaceC1188e, this.f30304a);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super Drawable> interfaceC1188e) {
            return ((a) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            l.b(obj);
            Context context = this.f30304a;
            Resources resources = context.getResources();
            kotlin.jvm.internal.l.e(resources, "getResources(...)");
            return C3496a.b(resources, this.b, context.getTheme());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3700b(String str, Context context, View view, String str2, InterfaceC1188e<? super C3700b> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.b = str;
        this.f30303c = context;
        this.d = view;
        this.e = str2;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new C3700b(this.b, this.f30303c, this.d, this.e, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((C3700b) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f30302a;
        if (i10 == 0) {
            l.b(obj);
            String strSubstring = this.b.substring(1);
            kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
            Integer numE = Cg.l.E(strSubstring);
            int iIntValue = numE != null ? numE.intValue() : -1;
            Context context = this.f30303c;
            Resources resources = context.getResources();
            kotlin.jvm.internal.l.e(resources, "getResources(...)");
            if (C3320a.a(resources).contains(Integer.valueOf(iIntValue))) {
                Lg.c cVar = X.f2441a;
                Lg.b bVar = Lg.b.f5006a;
                a aVar = new a(iIntValue, null, context);
                this.f30302a = 1;
                obj = C0833f.e(aVar, bVar, this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            }
            return s.f9920a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        l.b(obj);
        Drawable drawable = (Drawable) obj;
        if (drawable != null) {
            Set<String> set = C3701c.f30305a;
            String str = this.e;
            kotlin.jvm.internal.l.c(str);
            int iHashCode = str.hashCode();
            View view = this.d;
            if (iHashCode != -1332194002) {
                if (iHashCode != 114148) {
                    if (iHashCode == 1984457027 && str.equals(DownloadService.KEY_FOREGROUND)) {
                        view.setForeground(drawable);
                    }
                } else if (str.equals("src") && (view instanceof ImageView)) {
                    ((ImageView) view).setImageDrawable(drawable);
                }
            } else if (str.equals("background")) {
                view.setBackground(drawable);
            }
        }
        return s.f9920a;
    }
}
