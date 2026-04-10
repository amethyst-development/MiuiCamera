package com.faceunity.core.controller.poster;

import We.s;
import com.faceunity.core.controller.BaseSingleController;
import com.faceunity.core.controller.bgSegGreen.BgSegGreenParam;
import com.faceunity.core.support.FUSDKController;
import com.faceunity.toolbox.utils.FULogger;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/faceunity/core/controller/poster/PosterController;", "Lcom/faceunity/core/controller/BaseSingleController;", "<init>", "()V", "", "getRotationData", "()[F", "", "modelId", "", "inputWidth", "inputHeight", "", "input", "landmark", "LWe/s;", "loadPosterPhoto", "(JII[B[F)V", "loadPosterTemplate", "", "value", "fixPosterFaceParam", "(JD)V", "", "checkRotation", "()Z", "faceId", "landmarks", "getLandmarksData", "(I[F)V", "index", "getFaceRectData", "(I)[F", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class PosterController extends BaseSingleController {

    /* JADX INFO: renamed from: com.faceunity.core.controller.poster.PosterController$fixPosterFaceParam$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "handle", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass1 extends Lambda implements l<Integer, s> {
        final /* synthetic */ double $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(double d) {
            super(1);
            this.$value = d;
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
            PosterController.this.itemSetParam(i10, "warp_intensity", Double.valueOf(this.$value));
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.poster.PosterController$loadPosterPhoto$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "handle", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18711 extends Lambda implements l<Integer, s> {
        final /* synthetic */ byte[] $input;
        final /* synthetic */ int $inputHeight;
        final /* synthetic */ int $inputWidth;
        final /* synthetic */ float[] $landmark;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18711(float[] fArr, int i10, int i11, byte[] bArr) {
            super(1);
            this.$landmark = fArr;
            this.$inputWidth = i10;
            this.$inputHeight = i11;
            this.$input = bArr;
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
            float[] fArr = this.$landmark;
            ArrayList arrayList = new ArrayList(fArr.length);
            for (float f10 : fArr) {
                arrayList.add(Double.valueOf(f10));
            }
            PosterController.this.itemSetParam(i10, "input_width", Integer.valueOf(this.$inputWidth));
            PosterController.this.itemSetParam(i10, "input_height", Integer.valueOf(this.$inputHeight));
            PosterController.this.itemSetParam(i10, "input_face_points", arrayList);
            FUSDKController.INSTANCE.createTexForItem$lib_core_release(i10, "tex_input", this.$input, this.$inputWidth, this.$inputHeight);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.poster.PosterController$loadPosterTemplate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "handle", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18721 extends Lambda implements l<Integer, s> {
        final /* synthetic */ byte[] $input;
        final /* synthetic */ int $inputHeight;
        final /* synthetic */ int $inputWidth;
        final /* synthetic */ float[] $landmark;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18721(float[] fArr, int i10, int i11, byte[] bArr) {
            super(1);
            this.$landmark = fArr;
            this.$inputWidth = i10;
            this.$inputHeight = i11;
            this.$input = bArr;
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
            float[] fArr = this.$landmark;
            ArrayList arrayList = new ArrayList(fArr.length);
            for (float f10 : fArr) {
                arrayList.add(Double.valueOf(f10));
            }
            PosterController.this.itemSetParam(i10, "template_width", Integer.valueOf(this.$inputWidth));
            PosterController.this.itemSetParam(i10, "template_height", Integer.valueOf(this.$inputHeight));
            PosterController.this.itemSetParam(i10, "template_face_points", arrayList);
            FUSDKController.INSTANCE.createTexForItem$lib_core_release(i10, BgSegGreenParam.TEX_TEMPLATE, this.$input, this.$inputWidth, this.$inputHeight);
        }
    }

    private final float[] getRotationData() {
        float[] fArr = new float[4];
        FUSDKController.INSTANCE.getFaceInfo(0, "rotation", fArr);
        return fArr;
    }

    public final boolean checkRotation() {
        float[] rotationData = getRotationData();
        double d = rotationData[0];
        double d10 = rotationData[1];
        double d11 = rotationData[2];
        double d12 = rotationData[3];
        double d13 = 2;
        double d14 = 1;
        double d15 = d10 * d10;
        double d16 = 180;
        double dAtan2 = (Math.atan2(((d10 * d11) + (d12 * d)) * d13, d14 - (((d * d) + d15) * d13)) / 3.141592653589793d) * d16;
        double dAsin = (Math.asin(((d12 * d10) - (d11 * d)) * d13) / 3.141592653589793d) * d16;
        Math.atan2(((d * d10) + (d12 * d11)) * d13, d14 - (((d11 * d11) + d15) * d13));
        return dAtan2 > ((double) 30) || dAtan2 < ((double) (-30)) || dAsin > ((double) 15) || dAsin < ((double) (-15));
    }

    public final void fixPosterFaceParam(long modelId, double value) {
        FULogger.i(BaseSingleController.INSTANCE.getTAG(), "fixPosterFaceParam value:" + value);
        doControllerActionBackground(modelId, new AnonymousClass1(value));
    }

    public final float[] getFaceRectData(int index) {
        float[] fArr = new float[4];
        FUSDKController.INSTANCE.getFaceInfo(index, "face_rect_origin", fArr);
        return fArr;
    }

    public final void getLandmarksData(int faceId, float[] landmarks) {
        kotlin.jvm.internal.l.f(landmarks, "landmarks");
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        if (fUSDKController.isTracking() > 0) {
            fUSDKController.getFaceInfo(faceId, "landmarks_origin", landmarks);
        }
    }

    public final void loadPosterPhoto(long modelId, int inputWidth, int inputHeight, byte[] input, float[] landmark) {
        kotlin.jvm.internal.l.f(input, "input");
        kotlin.jvm.internal.l.f(landmark, "landmark");
        doControllerActionGL(modelId, new C18711(landmark, inputWidth, inputHeight, input));
    }

    public final void loadPosterTemplate(long modelId, int inputWidth, int inputHeight, byte[] input, float[] landmark) {
        kotlin.jvm.internal.l.f(input, "input");
        kotlin.jvm.internal.l.f(landmark, "landmark");
        doControllerActionGL(modelId, new C18721(landmark, inputWidth, inputHeight, input));
    }
}
