package com.faceunity.core.model.prop;

import Ag.a;
import We.f;
import com.faceunity.core.callback.OnPropCallBack;
import com.faceunity.core.controller.prop.BasePropController;
import com.faceunity.core.controller.prop.PropController;
import com.faceunity.toolbox.utils.FULogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\fJ!\u0010\u0014\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\tJ\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR$\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u00040!j\b\u0012\u0004\u0012\u00020\u0004`\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/faceunity/core/model/prop/PropContainer;", "", "<init>", "()V", "Lcom/faceunity/core/model/prop/Prop;", "oldProp", "newProp", "", "doReplaceProp", "(Lcom/faceunity/core/model/prop/Prop;Lcom/faceunity/core/model/prop/Prop;)Z", "prop", "addProp", "(Lcom/faceunity/core/model/prop/Prop;)Z", "removeProp", "removeAllProp", "()Z", "", "getAllProp", "()Ljava/util/List;", "hasContains", "replaceProp", "LWe/s;", "release", "Lcom/faceunity/core/callback/OnPropCallBack;", "onPropCallBack", "setOnPropCallBack", "(Lcom/faceunity/core/callback/OnPropCallBack;)V", "Lcom/faceunity/core/controller/prop/PropController;", "mPropController$delegate", "LWe/f;", "getMPropController", "()Lcom/faceunity/core/controller/prop/PropController;", "mPropController", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "mProps", "Ljava/util/ArrayList;", "Ljava/lang/Object;", "mPropLock", "Ljava/lang/Object;", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class PropContainer {
    public static final String TAG = "KIT_PropContainer";

    /* JADX INFO: renamed from: mPropController$delegate, reason: from kotlin metadata */
    private final f mPropController = a.w(PropContainer$mPropController$2.INSTANCE);
    private final ArrayList<Prop> mProps = new ArrayList<>();
    private Object mPropLock = new Object();

    private final boolean doReplaceProp(Prop oldProp, Prop newProp) {
        synchronized (this.mPropLock) {
            if (oldProp != null) {
                try {
                    this.mProps.remove(oldProp);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (newProp != null) {
                this.mProps.add(newProp);
            }
        }
        getMPropController().replaceProp(oldProp, newProp);
        return true;
    }

    private final PropController getMPropController() {
        return (PropController) this.mPropController.getValue();
    }

    public final boolean addProp(Prop prop) {
        l.f(prop, "prop");
        return replaceProp(null, prop);
    }

    public final List<Prop> getAllProp() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mPropLock) {
            arrayList.addAll(this.mProps);
        }
        return arrayList;
    }

    public final boolean hasContains(Prop prop) {
        boolean zContains;
        l.f(prop, "prop");
        synchronized (this.mPropLock) {
            zContains = this.mProps.contains(prop);
        }
        return zContains;
    }

    public final void release() throws InterruptedException {
        BasePropController.release$lib_core_release$default(getMPropController(), null, 1, null);
        this.mProps.clear();
    }

    public final boolean removeAllProp() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mPropLock) {
            arrayList.addAll(this.mProps);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            replaceProp((Prop) it.next(), null);
        }
        return true;
    }

    public final boolean removeProp(Prop prop) {
        l.f(prop, "prop");
        return replaceProp(prop, null);
    }

    public final boolean replaceProp(Prop oldProp, Prop newProp) {
        if (l.a(oldProp, newProp)) {
            FULogger.e(TAG, "oldProp and newProp is same");
            return false;
        }
        Prop prop = null;
        if (oldProp == null) {
            oldProp = null;
        } else if (!hasContains(oldProp)) {
            FULogger.e(TAG, "The prop  does not exist ");
            oldProp = null;
        }
        if (newProp != null) {
            if (hasContains(newProp)) {
                FULogger.e(TAG, "this prop already added ");
                newProp = null;
            }
            prop = newProp;
        }
        if (oldProp != null || prop != null) {
            return doReplaceProp(oldProp, prop);
        }
        FULogger.e(TAG, "cacheProp and targetProp is null");
        return false;
    }

    public final void setOnPropCallBack(OnPropCallBack onPropCallBack) {
        getMPropController().setMOnPropCallBack(onPropCallBack);
    }
}
