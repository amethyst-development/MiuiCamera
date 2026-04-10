package com.faceunity.core.renderer.impl;

import com.faceunity.core.media.photo.FUPhotoRecordHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/faceunity/core/media/photo/FUPhotoRecordHelper;", "invoke"}, k = 3, mv = {1, 4, 2})
public final class FUCustomSuperRenderer$mFUPhotoRecordHelper$2 extends Lambda implements InterfaceC2906a<FUPhotoRecordHelper> {
    final /* synthetic */ FUCustomSuperRenderer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FUCustomSuperRenderer$mFUPhotoRecordHelper$2(FUCustomSuperRenderer fUCustomSuperRenderer) {
        super(0);
        this.this$0 = fUCustomSuperRenderer;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // lf.InterfaceC2906a
    public final FUPhotoRecordHelper invoke() {
        FUPhotoRecordHelper fUPhotoRecordHelper = new FUPhotoRecordHelper();
        fUPhotoRecordHelper.bindListener(this.this$0.mOnPhotoRecordingListener);
        return fUPhotoRecordHelper;
    }
}
