package I3;

import Ib.g;
import Ib.i;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import com.iqiyi.android.qigsaw.core.splitdownload.DownloadCallback;
import com.iqiyi.android.qigsaw.core.splitdownload.DownloadRequest;
import com.iqiyi.android.qigsaw.core.splitdownload.Downloader;
import ie.C2772a;
import ie.C2773b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import le.EnumC2904a;
import ne.e;
import te.AbstractC3383a;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Downloader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<C2772a> f3694a = new SparseArray<>();
    public final SparseArray<DownloadCallback> b = new SparseArray<>();

    public class a extends AbstractC3383a {
        public final /* synthetic */ DownloadCallback b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f3695c;

        public a(DownloadCallback downloadCallback, int i10) {
            this.b = downloadCallback;
            this.f3695c = i10;
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void a(@NonNull C2772a c2772a) {
            Log.d("SplitPluginDownloader", "okDownload retry: " + c2772a.f22752p.f27257a, new Object[0]);
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void b(@NonNull C2772a c2772a) {
            Log.d("SplitPluginDownloader", "okDownload connected: " + c2772a.f22752p.f27257a, new Object[0]);
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void c(@NonNull C2772a c2772a) {
            Log.d("SplitPluginDownloader", "okDownload taskStart: " + c2772a.f22752p.f27257a, new Object[0]);
            this.b.onStart();
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void d(@NonNull C2772a c2772a, @NonNull EnumC2904a enumC2904a, @Nullable IOException iOException) {
            Log.d("SplitPluginDownloader", "okDownload taskEnd: " + c2772a.f22752p.f27257a + ", endCause=" + enumC2904a, new Object[0]);
            int iOrdinal = enumC2904a.ordinal();
            if (iOrdinal == 0) {
                this.b.onCompleted();
                c.this.a(this.f3695c);
                return;
            }
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    this.b.onCanceled();
                    return;
                } else if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    return;
                }
            }
            StringBuilder sb2 = new StringBuilder("okDownload error:");
            sb2.append(iOException == null ? enumC2904a.toString() : iOException.getMessage());
            Log.e("SplitPluginDownloader", sb2.toString(), new Object[0]);
            i iVar = new i();
            iVar.f3746a = "key_feature";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(iOException == null ? enumC2904a.toString() : iOException.toString(), "attr_feature_install_error");
            iVar.d();
            this.b.onError(257);
            c.this.a(this.f3695c);
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void e(@NonNull C2772a c2772a, long j10) {
            this.b.onProgress(j10);
        }
    }

    public final void a(int i10) {
        this.b.remove(i10);
        C2772a c2772a = this.f3694a.get(i10);
        if (c2772a != null) {
            e eVar = C2773b.a().f22768a;
            eVar.f26800h.incrementAndGet();
            synchronized (eVar) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                try {
                    eVar.b(c2772a, arrayList, arrayList2);
                    eVar.d(arrayList, arrayList2);
                    if (arrayList.size() <= 0) {
                        arrayList2.size();
                    }
                } catch (Throwable th2) {
                    eVar.d(arrayList, arrayList2);
                    throw th2;
                }
            }
            eVar.f26800h.decrementAndGet();
            eVar.h();
            this.f3694a.remove(i10);
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitdownload.Downloader
    public final boolean cancelDownloadSync(int i10) {
        DownloadCallback downloadCallback = this.b.get(i10);
        if (downloadCallback == null) {
            return false;
        }
        downloadCallback.onCanceled();
        a(i10);
        return true;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitdownload.Downloader
    public final void deferredDownload(int i10, List<DownloadRequest> list, DownloadCallback downloadCallback, boolean z4) {
        throw new RuntimeException("not supported yet");
    }

    @Override // com.iqiyi.android.qigsaw.core.splitdownload.Downloader
    public final long getDownloadSizeThresholdWhenUsingMobileData() {
        return 1048576000L;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitdownload.Downloader
    public final boolean isDeferredDownloadOnlyWhenUsingWifiData() {
        return false;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitdownload.Downloader
    public final void startDownload(int i10, List<DownloadRequest> list, DownloadCallback downloadCallback) {
        DownloadRequest downloadRequest = list.get(0);
        this.b.put(i10, downloadCallback);
        C2772a.C0313a c0313a = new C2772a.C0313a(downloadRequest.getUrl(), downloadRequest.getFileDir(), downloadRequest.getFileName());
        c0313a.f22761h = 150;
        c0313a.f22763j = false;
        C2772a c2772aA = c0313a.a();
        c2772aA.i(new a(downloadCallback, i10));
        this.f3694a.append(i10, c2772aA);
    }
}
