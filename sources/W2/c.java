package W2;

import A.B2;
import A.RunnableC0571i;
import A.W;
import Bg.l;
import Cg.m;
import E2.q;
import O1.t;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.DialogStatusData;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog.TextEditDialog;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu.DialogFontMenuViewModel;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.recyclerview.SingleChoiceRecyclerView;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.textstyle.MarketTextStyle;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.textstyle.TextStyle;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface.TextEditStyleItemDecoration;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface.TypeFaceAdapter;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.C;
import com.market.sdk.utils.Constants$Properties;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import okhttp3.CacheControl;
import org.apache.poi.ss.util.CellUtil;
import z8.C3765e;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends f<DialogStatusData> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f9781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public DialogFontMenuViewModel f9782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SingleChoiceRecyclerView f9783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TypeFaceAdapter f9784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextEditStyleItemDecoration f9785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextEditDialog.a f9786k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<TextStyle> f9787l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public DialogStatusData f9788m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9789n;

    public class a {
        public a() {
        }
    }

    public class b {
        public b() {
        }
    }

    @Override // W2.f
    public final ViewGroup a(Context context, ViewGroup viewGroup) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(externalFilesDir);
        String str = File.separator;
        Hg.g.f3582a = B2.g(W.h(sb2, str, "text_font"), str, CellUtil.FONT);
        this.f9787l = new ArrayList<>();
        ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.emo, viewGroup, false);
        this.f9783h = (SingleChoiceRecyclerView) viewGroup2.findViewById(R.id.text_edit_dialog_tab_font_recycler);
        return viewGroup2;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // W2.f
    public final void b(DialogStatusData dialogStatusData) {
        DialogStatusData dialogStatusData2 = dialogStatusData;
        this.f9787l.add(TextStyle.j());
        TextStyle.j();
        int i10 = 0;
        Log.d("DialogFontMenu", "fetchResourceData: TextStyle.getLocalTextStyle() > 0", new Object[0]);
        Locale locale = Locale.getDefault();
        String[] strArr = Z2.a.f10411a;
        while (true) {
            if (i10 >= 2) {
                String strB = Wb.f.b(Constants$Properties.RO_PRODUCT_MOD_DEVICE, "");
                if (strB == null || !strB.contains("_global")) {
                    l.u(Schedulers.io(), new RunnableC0571i(this, 8));
                }
            } else if (strArr[i10].equals(locale.toString())) {
                break;
            } else {
                i10++;
            }
        }
        if (dialogStatusData2 == null) {
            return;
        }
        this.f9788m = dialogStatusData2;
    }

    @Override // W2.f
    public final void c() {
        TextStyle textStyle = this.f9787l.get(this.f9784i.f15337a);
        e();
        g(this.f9787l.indexOf(textStyle));
        Context context = this.f9781f;
        int integer = context.getResources().getInteger(R.integer.e5b);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dkm);
        ((GridLayoutManager) this.f9783h.getLayoutManager()).setSpanCount(integer);
        TextEditStyleItemDecoration textEditStyleItemDecoration = this.f9785j;
        textEditStyleItemDecoration.f15356a = integer;
        textEditStyleItemDecoration.b = dimensionPixelSize;
        this.f9783h.invalidateItemDecorations();
        this.f9784i.notifyDataSetChanged();
    }

    @Override // W2.f
    public final void d(boolean z4) {
        super.d(z4);
        if (!z4 || this.f9783h == null) {
            return;
        }
        this.f9784i.notifyDataSetChanged();
    }

    public final void e() {
        ArrayList<TextStyle> arrayList = new ArrayList();
        Iterator<TextStyle> it = this.f9787l.iterator();
        while (it.hasNext()) {
            TextStyle next = it.next();
            if ((next instanceof MarketTextStyle) && com.xiaomi.onetrack.h.d.a.f20309r.equals(((MarketTextStyle) next).f15343l)) {
                arrayList.add(next);
                it.remove();
            }
        }
        int integer = this.f9781f.getResources().getInteger(R.integer.e5b);
        int i10 = -1;
        for (TextStyle textStyle : arrayList) {
            i10 += integer;
            if (i10 < this.f9787l.size()) {
                this.f9787l.add(i10, textStyle);
            } else {
                this.f9787l.add(textStyle);
            }
        }
    }

    public final void f() {
        int i10 = 1;
        int i11 = 0;
        Locale locale = Locale.getDefault();
        a aVar = new a();
        V2.a aVar2 = com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.a.f15325a;
        kotlin.jvm.internal.l.f(locale, "locale");
        CacheControl cacheControl = Eh.a.f() ? com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.a.b : com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.a.f15326c;
        String language = locale.getLanguage();
        kotlin.jvm.internal.l.e(language, "getLanguage(...)");
        Observable<R> newObservable = com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.a.f15325a.a(m.P(language, "zh", false) ? "cn" : com.xiaomi.onetrack.h.d.a.f20309r, cacheControl).f30651a.flatMap(new Tc.e(new t(i10), i10));
        kotlin.jvm.internal.l.e(newObservable, "newObservable");
        Scheduler schedulerIo = Schedulers.io();
        kotlin.jvm.internal.l.e(schedulerIo, "io(...)");
        Observable observableSubscribeOn = newObservable.subscribeOn(schedulerIo);
        kotlin.jvm.internal.l.e(observableSubscribeOn, "defaultObservable.subscribeOn(scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        kotlin.jvm.internal.l.e(schedulerMainThread, "mainThread(...)");
        Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
        kotlin.jvm.internal.l.e(observableObserveOn, "defaultObservable.observeOn(scheduler)");
        Observable observableRetryWhen = observableObserveOn.retryWhen(new C3765e(5, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS));
        kotlin.jvm.internal.l.e(observableRetryWhen, "defaultObservable.retryW…yTimes, retryDelayMills))");
        kotlin.jvm.internal.l.e(observableRetryWhen.subscribe(new q(new V2.c(aVar, i11), 3), new Tc.f(new F0.d(aVar), 8)), "defaultObservable.subscr…eException(it))\n        }");
    }

    public final void g(int i10) {
        TextStyle textStyle = this.f9787l.get(i10);
        TextEditDialog textEditDialog = TextEditDialog.this;
        if (textStyle == null) {
            textEditDialog.getClass();
        } else {
            textEditDialog.f15304n = textStyle;
            textEditDialog.Fb();
        }
        TypeFaceAdapter typeFaceAdapter = this.f9784i;
        int i11 = typeFaceAdapter.f15337a;
        if (i10 != i11) {
            typeFaceAdapter.b = i11;
            typeFaceAdapter.notifyItemChanged(i11, 1);
            TypeFaceAdapter typeFaceAdapter2 = this.f9784i;
            typeFaceAdapter2.f15337a = i10;
            typeFaceAdapter2.notifyItemChanged(i10, 1);
            TypeFaceAdapter typeFaceAdapter3 = this.f9784i;
            typeFaceAdapter3.notifyItemChanged(typeFaceAdapter3.b, 1);
        }
    }
}
