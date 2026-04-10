package yd;

import A.N2;
import K4.g;
import K4.l;
import K4.r;
import Mf.f;
import We.n;
import Xe.u;
import com.faceunity.core.avatar.avatar.Animation;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.toolbox.utils.FULogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;
import lf.InterfaceC2906a;
import yd.e;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Avatar f30403a;
    public e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30404c;
    public final n d;
    public final HashMap<String, List<FUAnimationBundleData>> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<String> f30405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f30406g;

    public static final class a implements e.a {
        public a() {
        }

        @Override // yd.e.a
        public final void a() {
            FUAnimationBundleData fUAnimationBundleData;
            FULogger.i("KIT_EditorAnimationEngine", new l(5));
            c cVar = c.this;
            d dVar = (d) cVar.d.getValue();
            ReentrantLock reentrantLock = dVar.f30409c;
            reentrantLock.lock();
            LinkedList<FUAnimationBundleData> linkedList = dVar.f30408a;
            try {
                if (linkedList.isEmpty()) {
                    reentrantLock.unlock();
                    fUAnimationBundleData = null;
                } else {
                    if (dVar.b == linkedList.size() - 1) {
                        dVar.b = 0;
                    } else {
                        dVar.b++;
                    }
                    fUAnimationBundleData = (FUAnimationBundleData) u.X(dVar.b, linkedList);
                    reentrantLock.unlock();
                }
                if (fUAnimationBundleData != null) {
                    cVar.c(fUAnimationBundleData);
                }
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    public c(Avatar avatar) {
        kotlin.jvm.internal.l.f(avatar, "avatar");
        this.f30403a = avatar;
        this.d = Ag.a.w(new g(6));
        this.e = new HashMap<>();
        this.f30405f = new ArrayList<>();
        this.f30406g = new a();
    }

    public final void a(ArrayList arrayList, HashMap map, ArrayList arrayList2) {
        d dVar = (d) this.d.getValue();
        dVar.getClass();
        ReentrantLock reentrantLock = dVar.f30409c;
        reentrantLock.lock();
        LinkedList<FUAnimationBundleData> linkedList = dVar.f30408a;
        try {
            linkedList.clear();
            linkedList.addAll(arrayList);
            dVar.b = -1;
            reentrantLock.unlock();
            HashMap<String, List<FUAnimationBundleData>> map2 = this.e;
            map2.clear();
            map2.putAll(map);
            ArrayList<String> arrayList3 = this.f30405f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void b(String str) {
        FULogger.i("KIT_EditorAnimationEngine", new Dd.a(str, 3));
        final List<FUAnimationBundleData> list = this.e.get(str);
        if (list == null) {
            return;
        }
        FUAnimationBundleData currentDefaultNodeAnimation = this.f30403a.animation.getCurrentDefaultNodeAnimation();
        String path = currentDefaultNodeAnimation != null ? currentDefaultNodeAnimation.getPath() : null;
        FULogger.i("KIT_EditorAnimationEngine", new Dd.b(path, 2));
        if (u.O(this.f30405f, path)) {
            final int iNextInt = new Random().nextInt(list.size());
            FULogger.i("KIT_EditorAnimationEngine", (InterfaceC2906a<? extends Object>) new InterfaceC2906a() { // from class: yd.b
                @Override // lf.InterfaceC2906a
                public final Object invoke() {
                    StringBuilder sbG = f.g(list.size(), "getRandomAnimation  size:", "  index:");
                    sbG.append(iNextInt);
                    return sbG.toString();
                }
            });
            FUAnimationBundleData fUAnimationBundleData = (FUAnimationBundleData) u.X(iNextInt, list);
            if (fUAnimationBundleData != null) {
                FULogger.i("KIT_EditorAnimationEngine", new r(fUAnimationBundleData, 4));
                c(fUAnimationBundleData);
                d dVar = (d) this.d.getValue();
                ReentrantLock reentrantLock = dVar.f30409c;
                reentrantLock.lock();
                try {
                    dVar.b = -1;
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.faceunity.core.avatar.avatar.Animation.playAnimation$default(com.faceunity.core.avatar.avatar.Animation, com.faceunity.core.entity.FUAnimationBundleData, boolean, int, java.lang.Object):void */
    public final void c(final FUAnimationBundleData fUAnimationBundleData) {
        FULogger.i("KIT_EditorAnimationEngine", (InterfaceC2906a<? extends Object>) new InterfaceC2906a() { // from class: yd.a
            @Override // lf.InterfaceC2906a
            public final Object invoke() {
                return N2.g("playAnimation  animation:", fUAnimationBundleData.getPath());
            }
        });
        Animation.playAnimation$default(this.f30403a.animation, fUAnimationBundleData, false, 2, (Object) null);
    }

    public final void d() {
        e eVar = this.b;
        if (eVar != null) {
            eVar.f30411c = null;
            ((e.b) eVar.b.getValue()).f30412a = false;
        }
        this.b = null;
        this.f30404c = false;
    }

    public final void e() {
        if (this.f30404c) {
            return;
        }
        this.f30404c = true;
        e eVar = new e(this.f30403a);
        a listener = this.f30406g;
        kotlin.jvm.internal.l.f(listener, "listener");
        eVar.f30411c = listener;
        new Thread((e.b) eVar.b.getValue()).start();
        this.b = eVar;
    }
}
