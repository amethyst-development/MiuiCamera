package Dd;

import A.C0644w3;
import A.N;
import A.N2;
import A3.H2;
import Jg.i;
import L0.Q;
import L0.f0;
import P9.o;
import P9.r;
import android.content.Context;
import android.util.ArrayMap;
import android.util.Base64;
import android.util.LongSparseArray;
import androidx.profileinstaller.ProfileInstallerInitializer;
import ce.l;
import com.android.camera.R;
import com.android.camera.dualvideo.remote.setupwizard.SetupWizardFragment;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera.saliencychecker.SaliencyChecker;
import com.android.camera.saliencychecker.data.SaliencyFreeObject;
import com.faceunity.toolbox.utils.FULogger;
import com.faceunity.toolbox.utils.FUVerifyUtils;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import lf.InterfaceC2906a;
import ob.C3107a;
import ob.k;
import ob.q;
import ob.r;
import ob.t;
import q0.C3170a;
import zd.e;
import zd.f;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1918a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1919c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f1918a = i10;
        this.b = obj;
        this.f1919c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.saliencychecker.SaliencyChecker.a(com.android.camera.saliencychecker.SaliencyChecker, com.android.camera.saliencychecker.data.SaliencyFreeObject):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher.b(com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher, java.lang.Exception):void */
    /* JADX WARN: Type inference failed for: r13v36, types: [com.android.camera.fragment.BaseFragment, com.android.camera.litegallery.GalleryContainerManager$a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        int size;
        final int i10 = 0;
        int i11 = 3;
        final int i12 = 1;
        switch (this.f1918a) {
            case 0:
                d dVar = (d) this.b;
                dVar.getClass();
                dVar.releaseGLResource();
                ((CountDownLatch) this.f1919c).countDown();
                return;
            case 1:
                J0.c cVar = ((SetupWizardFragment) this.b).f12915c;
                if (cVar != null) {
                    cVar.onConnectivityStateChanged((I0.c) this.f1919c);
                    return;
                }
                return;
            case 2:
                r rVar = (r) this.b;
                Iterator it = ((ArrayList) this.f1919c).iterator();
                while (it.hasNext()) {
                    o oVarU = rVar.u(((Long) it.next()).longValue());
                    if (oVarU != null) {
                        C3170a.b(oVarU.f7786q);
                    }
                }
                rVar.l();
                return;
            case 3:
                ((ProfileInstallerInitializer) this.b).lambda$delayAfterFirstFrame$0((Context) this.f1919c);
                return;
            case 4:
                l lVar = (l) this.b;
                Bd.c cVar2 = lVar.f11804i;
                if (cVar2 != null) {
                    zd.d minor = (zd.d) this.f1919c;
                    kotlin.jvm.internal.l.f(minor, "minor");
                    String str = minor.f30765a;
                    Ed.c cVar3 = cVar2.f1101a;
                    ArrayList<f> arrayList = cVar3.f2231f.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    for (f fVar : arrayList) {
                        for (final e eVar : cVar3.h(fVar.f30771a, "")) {
                            if (FUVerifyUtils.isNotBlank(eVar.b)) {
                                final String failedPath = eVar.b;
                                String strW = i.w(failedPath);
                                Gd.d dVar2 = cVar2.f1102c;
                                Hd.b bVar = dVar2.b.f5807l.size() == 0 ? null : dVar2.b.f5807l.get(strW);
                                boolean zL = H2.l(failedPath);
                                final String str2 = fVar.f30771a;
                                if (zL) {
                                    FragmentFu2Edit.b bVar2 = lVar.f11808m;
                                    if (bVar2 != null) {
                                        FragmentFu2Edit fragmentFu2Edit = FragmentFu2Edit.this;
                                        if (!fragmentFu2Edit.f19544p) {
                                            fragmentFu2Edit.getActivity().runOnUiThread(new androidx.room.a(bVar2, str2, eVar, i12));
                                        }
                                    }
                                    FULogger.e("KIT_EditorViewModel", (InterfaceC2906a<? extends Object>) new InterfaceC2906a() { // from class: ce.j
                                        @Override // lf.InterfaceC2906a
                                        public final Object invoke() {
                                            return C0644w3.l(new StringBuilder("preloadingMinorCategoryIcon filed  subKey:"), str2, "  failedPath:", eVar.b, "  failedMsg:loadBitmap is null");
                                        }
                                    });
                                } else if (bVar == null) {
                                    final String failedMsg = "version.json not contains this tag:" + strW;
                                    kotlin.jvm.internal.l.f(failedPath, "failedPath");
                                    kotlin.jvm.internal.l.f(failedMsg, "failedMsg");
                                    FULogger.e("KIT_EditorViewModel", (InterfaceC2906a<? extends Object>) new InterfaceC2906a() { // from class: ce.i
                                        @Override // lf.InterfaceC2906a
                                        public final Object invoke() {
                                            return "preloadingMinorCategoryIcon filed  subKey:" + str2 + "  failedPath:" + failedPath + "  failedMsg:" + failedMsg;
                                        }
                                    });
                                } else {
                                    String str3 = bVar.f3499a;
                                    kotlin.jvm.internal.l.e(str3, "getUrl(...)");
                                    eVar.f30768c = str3;
                                    FragmentFu2Edit.b bVar3 = lVar.f11808m;
                                    if (bVar3 != null) {
                                        FragmentFu2Edit fragmentFu2Edit2 = FragmentFu2Edit.this;
                                        if (!fragmentFu2Edit2.f19544p) {
                                            fragmentFu2Edit2.getActivity().runOnUiThread(new androidx.room.a(bVar3, str2, eVar, i12));
                                        }
                                    }
                                    FULogger.e("KIT_EditorViewModel", (InterfaceC2906a<? extends Object>) new InterfaceC2906a() { // from class: ce.j
                                        @Override // lf.InterfaceC2906a
                                        public final Object invoke() {
                                            return C0644w3.l(new StringBuilder("preloadingMinorCategoryIcon filed  subKey:"), str2, "  failedPath:", eVar.b, "  failedMsg:loadBitmap is null");
                                        }
                                    });
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                ((FragmentTopAlert) this.b).lambda$setAudioMapMoveVolumeValue$56((float[]) this.f1919c);
                return;
            case 6:
                ((AudioRendererEventListener.EventDispatcher) this.b).lambda$audioCodecError$9((Exception) this.f1919c);
                return;
            case 7:
                ((CrashlyticsCore) this.b).lambda$finishInitSynchronously$9((SettingsProvider) this.f1919c);
                return;
            case 8:
                ((SaliencyChecker) this.b).lambda$destroy$0((SaliencyFreeObject) this.f1919c);
                return;
            case 9:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                FragmentModeSelector fragmentModeSelector = (FragmentModeSelector) this.b;
                if (fragmentModeSelector.isAdded()) {
                    fragmentModeSelector.f14440k.announceForAccessibility(fragmentModeSelector.getString(R.string.et1, (String) this.f1919c));
                    return;
                }
                return;
            case 10:
                String str4 = GalleryContainerManager.f15485s;
                final GalleryContainerManager galleryContainerManager = (GalleryContainerManager) this.b;
                galleryContainerManager.getClass();
                String str5 = GalleryContainerManager.f15485s;
                Log.d(str5, "queryDone", new Object[0]);
                LongSparseArray longSparseArray = (LongSparseArray) this.f1919c;
                if (longSparseArray == null) {
                    Log.w(str5, "queryDone allMatch == null", new Object[0]);
                } else if (longSparseArray.size() > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LinkedList linkedList2 = galleryContainerManager.f15487a;
                    List list = (List) linkedList2.stream().filter(new Q(longSparseArray, i12)).collect(Collectors.toList());
                    StringBuilder sbJ = N.j(str5, "queryDone cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", inValid.size(): " + list.size(), new Object[0], "checkUpdating mUpdatingItems : ");
                    ConcurrentHashMap<com.android.camera.litegallery.a, Boolean> concurrentHashMap = galleryContainerManager.e;
                    sbJ.append(concurrentHashMap.size());
                    Log.d(str5, sbJ.toString(), new Object[0]);
                    if (!concurrentHashMap.isEmpty() && !list.isEmpty()) {
                        List list2 = (List) list.stream().filter(new f0(galleryContainerManager, i11)).collect(Collectors.toList());
                        Log.d(str5, "checkUpdating skip.size(): " + list2.size(), new Object[0]);
                        if (!list2.isEmpty()) {
                            list.removeAll(list2);
                        }
                    }
                    if (!list.isEmpty()) {
                        linkedList2.removeAll(list);
                        galleryContainerManager.b.removeAll(list);
                        list.stream().forEach(new Consumer() { // from class: m3.i
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                GalleryContainerManager galleryContainerManager2 = galleryContainerManager;
                                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) obj;
                                switch (i12) {
                                    case 0:
                                        String str6 = GalleryContainerManager.f15485s;
                                        galleryContainerManager2.j(aVar, true);
                                        break;
                                    default:
                                        String str7 = GalleryContainerManager.f15485s;
                                        galleryContainerManager2.j(aVar, true);
                                        break;
                                }
                            }
                        });
                    }
                } else {
                    Log.d(str5, "reset", new Object[0]);
                    LinkedList linkedList3 = galleryContainerManager.f15487a;
                    if (linkedList3 != null && (size = linkedList3.size()) > 0) {
                        linkedList3.stream().forEach(new Consumer() { // from class: m3.i
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                GalleryContainerManager galleryContainerManager2 = galleryContainerManager;
                                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) obj;
                                switch (i10) {
                                    case 0:
                                        String str6 = GalleryContainerManager.f15485s;
                                        galleryContainerManager2.j(aVar, true);
                                        break;
                                    default:
                                        String str7 = GalleryContainerManager.f15485s;
                                        galleryContainerManager2.j(aVar, true);
                                        break;
                                }
                            }
                        });
                        linkedList3.clear();
                        ?? r13 = galleryContainerManager.f15492i;
                        if (r13 != 0) {
                            r13.S(size);
                        }
                    }
                    ArrayList arrayList2 = galleryContainerManager.b;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    }
                    ArrayMap<String, com.android.camera.litegallery.a> arrayMap = galleryContainerManager.f15488c;
                    if (arrayMap != null) {
                        arrayMap.clear();
                    }
                }
                galleryContainerManager.g();
                return;
            case 11:
                C3107a c3107a = (C3107a) this.b;
                String str6 = (String) this.f1919c;
                if (c3107a.d != C3107a.EnumC0371a.b) {
                    c3107a.d("sending msg in non connected state.");
                    return;
                }
                r.a aVar = c3107a.b.f27205c;
                aVar.getClass();
                String str7 = ob.r.d;
                String strG = N2.g("Send: ", str6);
                boolean z4 = t.f27213a;
                android.util.Log.println(3, str7, strG);
                synchronized (aVar.f27206a) {
                    try {
                        PrintWriter printWriter = aVar.b;
                        if (printWriter == null) {
                            ob.r.this.a("Sending data on closed socket.");
                        } else {
                            printWriter.write("v1");
                            aVar.b.write(Base64.encodeToString(str6.getBytes(), 2) + "\n");
                            aVar.b.flush();
                        }
                    } finally {
                    }
                }
                return;
            default:
                Iterator it2 = ((q) this.b).b.iterator();
                while (it2.hasNext()) {
                    ((k) it2.next()).onClientCancel((String) this.f1919c);
                }
                return;
        }
    }
}
