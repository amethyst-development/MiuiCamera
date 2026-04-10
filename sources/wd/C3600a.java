package wd;

import Cc.b;
import Gd.d;
import Hd.c;
import Hg.g;
import Xb.t;
import android.text.TextUtils;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.faceunity.FURenderKit;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: wd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3600a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f29915a = d.f3091h;

    public final Scene a() {
        String strF = this.f29915a.f();
        if (TextUtils.isEmpty(strF)) {
            b.b(4, "SceneAvatarData", "createScene configPath isEmpty");
            return null;
        }
        if (!t.i(strF)) {
            b.b(4, "SceneAvatarData", "createScene configFile not exists");
            return null;
        }
        Scene scene = new Scene(new FUBundleData(strF));
        scene.camera.setEnableRenderCamera(false);
        FURenderKit.getInstance().setMultiSamples(4);
        scene.setEnableShadow(true);
        return scene;
    }

    public final c b(int i10) {
        AvatarItem avatarItem;
        Avatar avatarF;
        c cVar = new c();
        d dVar = this.f29915a;
        ArrayList<AvatarItem> arrayListG = dVar.g();
        Avatar avatar = null;
        if (g.t(i10, arrayListG)) {
            b.b(4, "SceneAvatarData", "getAvatarItemByIndex index:" + i10 + " isIllegalIndex");
            avatarItem = null;
        } else {
            avatarItem = arrayListG.get(i10);
        }
        cVar.f3500a = avatarItem;
        if (g.t(i10, dVar.g())) {
            b.b(4, "SceneAvatarData", "getAvatarByIndex index:" + i10 + " isIllegalIndex");
        } else {
            ReentrantLock reentrantLock = dVar.e;
            reentrantLock.lock();
            try {
                if (dVar.f3095f.get()) {
                    avatarF = dVar.f3094c.f(i10);
                } else {
                    b.b(4, "FUDataCenter", "getAvatar Uninitialized");
                    reentrantLock.unlock();
                    avatarF = null;
                }
                if (avatarF == null) {
                    b.b(4, "SceneAvatarData", "getAvatarByIndex index:" + i10 + " avatar isEmpty");
                } else {
                    String strI = dVar.i("animLogic_xiaoai.json");
                    String strI2 = dVar.i("animGraph_xiaoai.json");
                    if (TextUtils.isEmpty(strI) || TextUtils.isEmpty(strI2)) {
                        b.b(4, "SceneAvatarData", "getAvatarByIndex index :" + i10 + " mAnimLogic or mAnimGraph isEmpty");
                    } else {
                        avatarF.animationGraph.setAnimationGraphAndLogic(strI2, strI);
                    }
                    avatar = avatarF;
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        cVar.b = avatar;
        return cVar;
    }
}
