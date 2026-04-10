package com.faceunity.core.avatar.model;

import We.s;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUVisibleBundleData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
public final class Avatar$getComponentInvisibleList$1 extends Lambda implements InterfaceC2906a<s> {
    final /* synthetic */ LinkedHashSet $visibleSet;
    final /* synthetic */ Avatar this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Avatar$getComponentInvisibleList$1(Avatar avatar, LinkedHashSet linkedHashSet) {
        super(0);
        this.this$0 = avatar;
        this.$visibleSet = linkedHashSet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public /* bridge */ /* synthetic */ s invoke() {
        invoke2();
        return s.f9920a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ArrayList<FUBundleData> mComponents$lib_core_release = this.this$0.getMComponents$lib_core_release();
        ArrayList arrayList = new ArrayList();
        for (Object obj : mComponents$lib_core_release) {
            if (obj instanceof FUVisibleBundleData) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int[] visibleList = ((FUVisibleBundleData) it.next()).getVisibleList();
            if (visibleList != null) {
                for (int i10 : visibleList) {
                    this.$visibleSet.add(Integer.valueOf(i10));
                }
            }
        }
    }
}
