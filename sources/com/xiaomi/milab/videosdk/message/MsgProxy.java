package com.xiaomi.milab.videosdk.message;

import A.C0589l2;
import Mf.f;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MsgProxy {
    private static final String TAG = "MsgProxy";
    private static SparseArray<List<IHandler>> msgIdentiSpArray = new SparseArray<>();

    public static void destroy() {
        int size = msgIdentiSpArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            SparseArray<List<IHandler>> sparseArray = msgIdentiSpArray;
            List<IHandler> list = sparseArray.get(sparseArray.keyAt(i10));
            if (list != null) {
                list.clear();
            }
        }
        msgIdentiSpArray.clear();
        Log.i(TAG, "destory");
    }

    public static void dispatchMessage(int i10, int i11, int i12, Object obj) {
        String str = TAG;
        StringBuilder sbB = C0589l2.b(i10, i11, "dispatchMessage type :", " arg: ", " arg2: ");
        sbB.append(i12);
        Log.i(str, sbB.toString());
        synchronized (msgIdentiSpArray) {
            try {
                List<IHandler> list = msgIdentiSpArray.get(i10);
                if (list != null && !list.isEmpty()) {
                    Iterator<IHandler> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().handle(i10, i11, i12, obj);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void registerMessageHandler(int i10, IHandler iHandler) {
        String str = TAG;
        StringBuilder sbG = f.g(i10, "registerMessageHandler type : ", " ");
        sbG.append(iHandler.getClass().getSimpleName());
        Log.i(str, sbG.toString());
        synchronized (msgIdentiSpArray) {
            try {
                List<IHandler> list = msgIdentiSpArray.get(i10);
                if (list == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(iHandler);
                    msgIdentiSpArray.put(i10, arrayList);
                } else if (!list.contains(iHandler)) {
                    list.add(iHandler);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void unRegisterMessageHandler(int i10, IHandler iHandler) {
        Log.i(TAG, "unRegisterMessageHandler type :" + i10);
        if (iHandler != null) {
            iHandler.onUnregister();
            synchronized (msgIdentiSpArray) {
                try {
                    List<IHandler> list = msgIdentiSpArray.get(i10);
                    if (list != null) {
                        list.remove(iHandler);
                    }
                } finally {
                }
            }
        }
    }
}
