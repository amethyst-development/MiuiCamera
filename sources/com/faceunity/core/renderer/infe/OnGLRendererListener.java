package com.faceunity.core.renderer.infe;

import com.faceunity.core.entity.FURenderInputData;
import com.faceunity.core.entity.FURenderOutputData;
import com.faceunity.core.renderer.entity.FUDrawFrameMatrix;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0004¨\u0006\u0016"}, d2 = {"Lcom/faceunity/core/renderer/infe/OnGLRendererListener;", "", "LWe/s;", "onSurfaceCreated", "()V", "", "width", "height", "onSurfaceChanged", "(II)V", "Lcom/faceunity/core/entity/FURenderInputData;", "inputData", "onRenderBefore", "(Lcom/faceunity/core/entity/FURenderInputData;)V", "Lcom/faceunity/core/entity/FURenderOutputData;", "outputData", "Lcom/faceunity/core/renderer/entity/FUDrawFrameMatrix;", "drawMatrix", "onRenderAfter", "(Lcom/faceunity/core/entity/FURenderOutputData;Lcom/faceunity/core/renderer/entity/FUDrawFrameMatrix;)V", "onDrawFrameAfter", "onSurfaceDestroy", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public interface OnGLRendererListener {
    void onDrawFrameAfter();

    void onRenderAfter(FURenderOutputData outputData, FUDrawFrameMatrix drawMatrix);

    void onRenderBefore(FURenderInputData inputData);

    void onSurfaceChanged(int width, int height);

    void onSurfaceCreated();

    void onSurfaceDestroy();
}
