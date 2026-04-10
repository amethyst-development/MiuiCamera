package X0;

import A.C0535a3;
import A.N2;
import E2.w;
import L2.i;
import V3.X0;
import We.k;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.AbstractFragment;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera.fragment.FragmentMasterFilter;
import com.android.camera.log.Log;
import com.android.camera.module.VideoBase;
import com.android.camera.module.video.A;
import com.android.camera.module.video.z;
import com.android.camera.provider.CameraFileProvider;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import hf.C2712j;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import j3.C2791b;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import kotlin.jvm.internal.l;
import org.jcodec.containers.mp4.boxes.MtagBox;
import q8.C3187a;
import xa.C3629a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements SingleOnSubscribe, C3187a.d, BaseFilterItemAdapter.b, VideoBase.e, ListenerSet.Event, MaybeOnSubscribe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10011a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10012c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f10011a = i10;
        this.b = obj;
        this.f10012c = obj2;
    }

    @Override // com.android.camera.module.VideoBase.e
    public void a(List list) {
        boolean z4;
        A a10 = (A) this.b;
        boolean z7 = a10.f15695a;
        VideoBase.e eVar = (VideoBase.e) this.f10012c;
        boolean z10 = true;
        if (z7) {
            Optional<X0> optionalImpl = X0.impl();
            if (optionalImpl.isPresent()) {
                X0 x02 = optionalImpl.get();
                x02.V7(new z(list, eVar, x02));
            } else {
                eVar.a(list);
            }
            z4 = true;
        } else {
            z4 = false;
        }
        if (a10.b) {
            if (TextUtils.isEmpty(a10.f15696c)) {
                Log.e("SubtitleAndVideoTagCont", "video tag is empty ", new Object[0]);
            } else {
                list.add(new C2791b.a("com.xiaomi.support_tags", MtagBox.fourcc(), a10.f15696c.getBytes(StandardCharsets.UTF_8)));
            }
            eVar.a(list);
        } else {
            z10 = z4;
        }
        if (z10) {
            return;
        }
        eVar.a(list);
    }

    @Override // com.android.camera.fragment.BaseFilterItemAdapter.b
    public void c(String str) {
        FragmentMasterFilter fragmentMasterFilter = (FragmentMasterFilter) this.b;
        fragmentMasterFilter.getClass();
        View view = ((RecyclerView.ViewHolder) this.f10012c).itemView;
        if (Objects.equals(str, "")) {
            str = fragmentMasterFilter.getString(R.string.fow);
        }
        view.setContentDescription(str);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f10011a) {
            case 4:
                analyticsListener.onAudioAttributesChanged((AnalyticsListener.EventTime) this.b, (AudioAttributes) this.f10012c);
                break;
            default:
                DefaultAnalyticsCollector.lambda$onVideoSizeChanged$57((AnalyticsListener.EventTime) this.b, (VideoSize) this.f10012c, analyticsListener);
                break;
        }
    }

    @Override // q8.C3187a.d
    public void onInflateFinished(View view, int i10, ViewGroup viewGroup) {
        ((AbstractFragment) this.b).lambda$asyncInflater$0((Runnable) this.f10012c, view, i10, viewGroup);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // io.reactivex.MaybeOnSubscribe
    public void subscribe(MaybeEmitter emitter) {
        l.f(emitter, "emitter");
        BarcodeScanner barcodeScanner = ((C3629a.C0446a) this.b).f30015a;
        C3629a.b bVar = (C3629a.b) this.f10012c;
        barcodeScanner.process(bVar.f30016a, bVar.b, bVar.f30017c, bVar.d, 17).addOnSuccessListener(new com.google.android.material.search.d(new com.android.camera2.compat.theme.custom.mm.top.X0(emitter, 2))).addOnFailureListener(new i(emitter)).addOnCanceledListener(new androidx.constraintlayout.core.state.a(emitter));
    }

    @Override // io.reactivex.SingleOnSubscribe
    public void subscribe(SingleEmitter emitter) {
        Object objA;
        String str = (String) this.b;
        e eVar = (e) this.f10012c;
        l.f(emitter, "emitter");
        File file = new File(str);
        File file2 = new File(eVar.f10013a.getFilesDir(), file.getName());
        C2712j.H(file, file2, true);
        Log.d("MediaEditorHelper", "installTask: copy finish, srcFilePath=" + str + ", targetFile=" + file2, new Object[0]);
        FragmentActivity fragmentActivity = eVar.f10013a;
        Uri uriA = CameraFileProvider.a(fragmentActivity, file2);
        l.e(uriA, "getUriForFile(...)");
        a aVar = new a(emitter, file2);
        l.f(fragmentActivity, "<this>");
        try {
            fragmentActivity.grantUriPermission("com.xiaomi.discover", uriA, 1);
            fragmentActivity.grantUriPermission("com.xiaomi.mipicks", uriA, 1);
            C0535a3.B(fragmentActivity);
            if (q7.e.b == null) {
                synchronized (q7.e.class) {
                    try {
                        if (q7.e.b == null) {
                            Context contextI = C0535a3.i();
                            q7.e eVar2 = new q7.e();
                            eVar2.f27637a = contextI.getApplicationContext();
                            q7.e.b = eVar2;
                        }
                    } finally {
                    }
                }
            }
            q7.e eVar3 = q7.e.b;
            w wVar = new w();
            wVar.f2127a = aVar;
            wVar.b = fragmentActivity;
            eVar3.a(uriA, wVar);
            objA = Boolean.TRUE;
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Throwable thA = k.a(objA);
        if (thA != null) {
            Log.e("AppInstaller", N2.g("installForGlobal: exception - ", thA.getMessage()), new Object[0]);
        }
        Boolean bool = Boolean.FALSE;
        if (objA instanceof k.a) {
            objA = bool;
        }
        if (((Boolean) objA).booleanValue()) {
            return;
        }
        emitter.onError(new IllegalStateException("Failed to invoke preload app installation!"));
    }
}
