package com.faceunity.core.callback;

import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J5\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/faceunity/core/callback/OnPosterRenderCallback;", "", "", "trackFace", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "array", "LWe/s;", "onPhotoLoaded", "(ILjava/util/ArrayList;)V", "onTemplateLoaded", "(I)V", "", "isSuccess", "texId", "onMergeResult", "(ZI)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public interface OnPosterRenderCallback {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public static final class DefaultImpls {
        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.faceunity.core.callback.OnPosterRenderCallback */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void onPhotoLoaded$default(OnPosterRenderCallback onPosterRenderCallback, int i10, ArrayList arrayList, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPhotoLoaded");
            }
            if ((i11 & 2) != 0) {
                arrayList = null;
            }
            onPosterRenderCallback.onPhotoLoaded(i10, arrayList);
        }
    }

    void onMergeResult(boolean isSuccess, int texId);

    void onPhotoLoaded(int trackFace, ArrayList<float[]> array);

    void onTemplateLoaded(int trackFace);
}
