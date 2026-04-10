package com.faceunity.core.avatar.model;

import We.s;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.wrapper.faceunity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"LWe/s;", "invoke", "()V", "com/faceunity/core/avatar/model/Avatar$initAvatarFromJson$1$1", "<anonymous>"}, k = 3, mv = {1, 4, 2})
public final class Avatar$initAvatarFromJson$$inlined$apply$lambda$1 extends Lambda implements InterfaceC2906a<s> {
    final /* synthetic */ faceunity.AvatarSetting $this_apply;
    final /* synthetic */ Avatar this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Avatar$initAvatarFromJson$$inlined$apply$lambda$1(faceunity.AvatarSetting avatarSetting, Avatar avatar) {
        super(0);
        this.$this_apply = avatarSetting;
        this.this$0 = avatar;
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
        String[] strArr = this.$this_apply.mBundleList;
        if (strArr != null) {
            for (String it : strArr) {
                ArrayList<FUBundleData> mComponents$lib_core_release = this.this$0.getMComponents$lib_core_release();
                l.e(it, "it");
                mComponents$lib_core_release.add(new FUBundleData(it, null, it, null, 10, null));
            }
        }
    }
}
