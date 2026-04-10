package com.faceunity.core.controller.bgSegGreen;

import We.s;
import com.faceunity.core.controller.BaseSingleController;
import com.faceunity.core.enumeration.FUExternalInputEnum;
import com.faceunity.core.support.FURenderBridge;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0019\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001d\u0010\u0003R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001fR\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/faceunity/core/controller/bgSegGreen/BgSegGreenController;", "Lcom/faceunity/core/controller/BaseSingleController;", "<init>", "()V", "", "handle", "LWe/s;", "updateScale", "(I)V", "", "modelId", "", "zoom", "centerX", "centerY", "setScale", "(JFFF)V", "", "rgba", "width", "height", "createSafeAreaSegment", "(J[BII)V", "removeSafeAreaSegment", "(J)V", "createBgSegment", "removeBgSegment", "updateRotationMode$lib_core_release", "updateRotationMode", "updateFlipMode$lib_core_release", "updateFlipMode", "F", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class BgSegGreenController extends BaseSingleController {
    private float zoom = 1.0f;
    private float centerX = 0.5f;
    private float centerY = 0.5f;

    /* JADX INFO: renamed from: com.faceunity.core.controller.bgSegGreen.BgSegGreenController$createBgSegment$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "handle", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass1 extends Lambda implements l<Integer, s> {
        final /* synthetic */ int $height;
        final /* synthetic */ byte[] $rgba;
        final /* synthetic */ int $width;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(byte[] bArr, int i10, int i11) {
            super(1);
            this.$rgba = bArr;
            this.$width = i10;
            this.$height = i11;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public /* bridge */ /* synthetic */ s invoke(Integer num) {
            invoke(num.intValue());
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public final void invoke(int i10) {
            BgSegGreenController.this.deleteItemTex(i10, BgSegGreenParam.TAX_BG);
            BgSegGreenController.this.createItemTex(i10, BgSegGreenParam.TAX_BG, this.$rgba, this.$width, this.$height);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.bgSegGreen.BgSegGreenController$createSafeAreaSegment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "handle", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18671 extends Lambda implements l<Integer, s> {
        final /* synthetic */ int $height;
        final /* synthetic */ byte[] $rgba;
        final /* synthetic */ int $width;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18671(byte[] bArr, int i10, int i11) {
            super(1);
            this.$rgba = bArr;
            this.$width = i10;
            this.$height = i11;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public /* bridge */ /* synthetic */ s invoke(Integer num) {
            invoke(num.intValue());
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public final void invoke(int i10) {
            BgSegGreenController.this.deleteItemTex(i10, BgSegGreenParam.TEX_TEMPLATE);
            BgSegGreenController.this.createItemTex(i10, BgSegGreenParam.TEX_TEMPLATE, this.$rgba, this.$width, this.$height);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.bgSegGreen.BgSegGreenController$removeBgSegment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "handle", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18681 extends Lambda implements l<Integer, s> {
        public C18681() {
            super(1);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public /* bridge */ /* synthetic */ s invoke(Integer num) {
            invoke(num.intValue());
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public final void invoke(int i10) {
            BgSegGreenController.this.deleteItemTex(i10, BgSegGreenParam.TAX_BG);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.bgSegGreen.BgSegGreenController$removeSafeAreaSegment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "handle", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18691 extends Lambda implements l<Integer, s> {
        public C18691() {
            super(1);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public /* bridge */ /* synthetic */ s invoke(Integer num) {
            invoke(num.intValue());
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public final void invoke(int i10) {
            BgSegGreenController.this.deleteItemTex(i10, BgSegGreenParam.TEX_TEMPLATE);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.bgSegGreen.BgSegGreenController$setScale$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "handle", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18701 extends Lambda implements l<Integer, s> {
        final /* synthetic */ float $centerX;
        final /* synthetic */ float $centerY;
        final /* synthetic */ float $zoom;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18701(float f10, float f11, float f12) {
            super(1);
            this.$zoom = f10;
            this.$centerX = f11;
            this.$centerY = f12;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public /* bridge */ /* synthetic */ s invoke(Integer num) {
            invoke(num.intValue());
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public final void invoke(int i10) {
            BgSegGreenController.this.zoom = this.$zoom;
            BgSegGreenController.this.centerX = this.$centerX;
            BgSegGreenController.this.centerY = this.$centerY;
            BgSegGreenController.this.updateScale(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateScale(int handle) {
        float fSqrt = (float) Math.sqrt(this.zoom);
        float f10 = this.centerX;
        float f11 = this.centerY;
        FURenderBridge.Companion companion = FURenderBridge.INSTANCE;
        if (companion.getInstance$lib_core_release().getMExternalInputType() == FUExternalInputEnum.EXTERNAL_INPUT_TYPE_VIDEO) {
            int mRotationMode = companion.getInstance$lib_core_release().getMRotationMode();
            if (mRotationMode == 1) {
                f11 = this.centerX;
                f10 = 1 - this.centerY;
            } else if (mRotationMode == 2) {
                float f12 = 1;
                float f13 = f12 - this.centerX;
                f11 = f12 - this.centerY;
                f10 = f13;
            } else if (mRotationMode == 3) {
                f10 = this.centerY;
                f11 = 1 - this.centerX;
            }
        }
        double d = f10;
        double d10 = ((double) fSqrt) * 0.5d;
        double d11 = f11;
        itemSetParam(handle, BgSegGreenParam.START_X, Double.valueOf(d - d10));
        itemSetParam(handle, BgSegGreenParam.START_Y, Double.valueOf(d11 - d10));
        itemSetParam(handle, BgSegGreenParam.END_X, Double.valueOf(d + d10));
        itemSetParam(handle, BgSegGreenParam.END_Y, Double.valueOf(d11 + d10));
    }

    public final void createBgSegment(long modelId, byte[] rgba, int width, int height) {
        kotlin.jvm.internal.l.f(rgba, "rgba");
        doControllerActionGL(modelId, new AnonymousClass1(rgba, width, height));
    }

    public final void createSafeAreaSegment(long modelId, byte[] rgba, int width, int height) {
        kotlin.jvm.internal.l.f(rgba, "rgba");
        doControllerActionBackgroundGL(modelId, new C18671(rgba, width, height));
    }

    public final void removeBgSegment(long modelId) {
        doControllerActionGL(modelId, new C18681());
    }

    public final void removeSafeAreaSegment(long modelId) {
        doControllerActionBackgroundGL(modelId, new C18691());
    }

    public final void setScale(long modelId, float zoom, float centerX, float centerY) {
        doControllerActionBackground(modelId, new C18701(zoom, centerX, centerY));
    }

    public final void updateFlipMode$lib_core_release() {
        Iterator<Map.Entry<Long, Integer>> it = getMModelIdMap().entrySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().getValue().intValue();
            itemSetParam(iIntValue, "rotation_mode", Double.valueOf(FURenderBridge.INSTANCE.getInstance$lib_core_release().getMRotationMode()));
            updateScale(iIntValue);
        }
    }

    public final void updateRotationMode$lib_core_release() {
        Iterator<Map.Entry<Long, Integer>> it = getMModelIdMap().entrySet().iterator();
        while (it.hasNext()) {
            itemSetParam(it.next().getValue().intValue(), "rotation_mode", Double.valueOf(FURenderBridge.INSTANCE.getInstance$lib_core_release().getMRotationMode()));
        }
    }
}
