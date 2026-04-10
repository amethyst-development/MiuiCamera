package y8;

import Eg.C0833f;
import Eg.F;
import Eg.X;
import We.l;
import We.s;
import af.InterfaceC1188e;
import android.content.Context;
import android.widget.TextView;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import java.util.Set;
import lf.p;

/* JADX INFO: renamed from: y8.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC1448e(c = "com.miui.camerainfra.resguard.internal.xml.MagicStringTextViewHelper$handleDecryptTextView$1", f = "MagicStringTextViewHelper.kt", l = {41}, m = "invokeSuspend")
public final class C3702d extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30306a;
    public final /* synthetic */ TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f30307c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Context e;

    /* JADX INFO: renamed from: y8.d$a */
    @InterfaceC1448e(c = "com.miui.camerainfra.resguard.internal.xml.MagicStringTextViewHelper$handleDecryptTextView$1$encrypted$1", f = "MagicStringTextViewHelper.kt", l = {}, m = "invokeSuspend")
    public static final class a extends AbstractC1452i implements p<F, InterfaceC1188e<? super String>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f30308a;
        public final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, InterfaceC1188e interfaceC1188e, Context context) {
            super(2, interfaceC1188e);
            this.f30308a = i10;
            this.b = context;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new a(this.f30308a, interfaceC1188e, this.b);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super String> interfaceC1188e) {
            return ((a) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            l.b(obj);
            Set<String> set = C3703e.f30309a;
            String string = this.b.getString(this.f30308a);
            kotlin.jvm.internal.l.e(string, "getString(...)");
            return string;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3702d(TextView textView, String str, int i10, Context context, InterfaceC1188e<? super C3702d> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.b = textView;
        this.f30307c = str;
        this.d = i10;
        this.e = context;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new C3702d(this.b, this.f30307c, this.d, this.e, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((C3702d) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f30306a;
        TextView textView = this.b;
        if (i10 == 0) {
            l.b(obj);
            textView.setText("");
            Lg.c cVar = X.f2441a;
            Lg.b bVar = Lg.b.f5006a;
            a aVar = new a(this.d, null, this.e);
            this.f30306a = 1;
            obj = C0833f.e(aVar, bVar, this);
            if (obj == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
        }
        String str = (String) obj;
        String str2 = this.f30307c;
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != -74260515) {
                if (iHashCode != 3202695) {
                    if (iHashCode == 3556653 && str2.equals("text")) {
                        textView.setText(str);
                    }
                } else if (str2.equals("hint")) {
                    textView.setHint(str);
                }
            } else if (str2.equals("imeActionLabel")) {
                textView.setImeActionLabel(str, textView.getImeActionId());
            }
        }
        return s.f9920a;
    }
}
