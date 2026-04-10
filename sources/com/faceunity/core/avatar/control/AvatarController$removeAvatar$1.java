package com.faceunity.core.avatar.control;

import We.s;
import com.faceunity.core.avatar.entity.FUAAvatarData;
import com.faceunity.core.avatar.entity.FUACompareData;
import com.faceunity.core.listener.OnExecuteListener;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
public final class AvatarController$removeAvatar$1 extends Lambda implements l<Integer, s> {
    final /* synthetic */ FUACompareData $compareData;
    final /* synthetic */ OnExecuteListener $listener;
    final /* synthetic */ List $oldAvatarData;
    final /* synthetic */ long $sceneId;
    final /* synthetic */ AvatarController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarController$removeAvatar$1(AvatarController avatarController, List list, long j10, FUACompareData fUACompareData, OnExecuteListener onExecuteListener) {
        super(1);
        this.this$0 = avatarController;
        this.$oldAvatarData = list;
        this.$sceneId = j10;
        this.$compareData = fUACompareData;
        this.$listener = onExecuteListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public /* bridge */ /* synthetic */ s invoke(Integer num) throws InterruptedException {
        invoke(num.intValue());
        return s.f9920a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void invoke(int i10) throws InterruptedException {
        Iterator it = this.$oldAvatarData.iterator();
        while (it.hasNext()) {
            this.this$0.getMFUAvatarDataConverter().converterRemoveAvatar(this.$sceneId, (FUAAvatarData) it.next(), this.$compareData);
        }
        this.this$0.applyCompData(this.$compareData, this.$listener);
    }
}
