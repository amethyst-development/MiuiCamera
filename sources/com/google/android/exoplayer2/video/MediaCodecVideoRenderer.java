package com.google.android.exoplayer2.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.gms.common.Scopes;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes3.dex */
public class MediaCodecVideoRenderer extends MediaCodecRenderer {
    private static final float INITIAL_FORMAT_MAX_INPUT_SIZE_SCALE_FACTOR = 1.5f;
    private static final String KEY_CROP_BOTTOM = "crop-bottom";
    private static final String KEY_CROP_LEFT = "crop-left";
    private static final String KEY_CROP_RIGHT = "crop-right";
    private static final String KEY_CROP_TOP = "crop-top";
    private static final int[] STANDARD_LONG_EDGE_VIDEO_PX = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static final String TAG = "MediaCodecVideoRenderer";
    private static final long TUNNELING_EOS_PRESENTATION_TIME_US = Long.MAX_VALUE;
    private static boolean deviceNeedsSetOutputSurfaceWorkaround;
    private static boolean evaluatedDeviceNeedsSetOutputSurfaceWorkaround;
    private final long allowedJoiningTimeMs;
    private int buffersInCodecCount;
    private boolean codecHandlesHdr10PlusOutOfBandMetadata;
    private CodecMaxValues codecMaxValues;
    private boolean codecNeedsSetOutputSurfaceWorkaround;
    private int consecutiveDroppedFrameCount;
    private final Context context;
    private int currentHeight;
    private float currentPixelWidthHeightRatio;
    private int currentUnappliedRotationDegrees;
    private int currentWidth;
    private final boolean deviceNeedsNoPostProcessWorkaround;
    private long droppedFrameAccumulationStartTimeMs;
    private int droppedFrames;
    private final VideoRendererEventListener.EventDispatcher eventDispatcher;

    @Nullable
    private VideoFrameMetadataListener frameMetadataListener;
    private final VideoFrameReleaseHelper frameReleaseHelper;
    private boolean haveReportedFirstFrameRenderedForCurrentSurface;
    private long initialPositionUs;
    private long joiningDeadlineMs;
    private long lastBufferPresentationTimeUs;
    private long lastRenderRealtimeUs;
    private final int maxDroppedFramesToNotify;
    private boolean mayRenderFirstFrameAfterEnableIfNotStarted;

    @Nullable
    private PlaceholderSurface placeholderSurface;
    private boolean renderedFirstFrameAfterEnable;
    private boolean renderedFirstFrameAfterReset;

    @Nullable
    private VideoSize reportedVideoSize;
    private int scalingMode;

    @Nullable
    private Surface surface;
    private long totalVideoFrameProcessingOffsetUs;
    private boolean tunneling;
    private int tunnelingAudioSessionId;

    @Nullable
    OnFrameRenderedListenerV23 tunnelingOnFrameRenderedListener;
    private int videoFrameProcessingOffsetCount;

    public static final class CodecMaxValues {
        public final int height;
        public final int inputSize;
        public final int width;

        public CodecMaxValues(int i10, int i11, int i12) {
            this.width = i10;
            this.height = i11;
            this.inputSize = i12;
        }
    }

    @RequiresApi(23)
    public final class OnFrameRenderedListenerV23 implements MediaCodecAdapter.OnFrameRenderedListener, Handler.Callback {
        private static final int HANDLE_FRAME_RENDERED = 0;
        private final Handler handler;

        public OnFrameRenderedListenerV23(MediaCodecAdapter mediaCodecAdapter) {
            Handler handlerCreateHandlerForCurrentLooper = Util.createHandlerForCurrentLooper(this);
            this.handler = handlerCreateHandlerForCurrentLooper;
            mediaCodecAdapter.setOnFrameRenderedListener(this, handlerCreateHandlerForCurrentLooper);
        }

        private void handleFrameRendered(long j10) {
            MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
            if (this != mediaCodecVideoRenderer.tunnelingOnFrameRenderedListener) {
                return;
            }
            if (j10 == Long.MAX_VALUE) {
                mediaCodecVideoRenderer.onProcessedTunneledEndOfStream();
                return;
            }
            try {
                mediaCodecVideoRenderer.onProcessedTunneledBuffer(j10);
            } catch (ExoPlaybackException e) {
                MediaCodecVideoRenderer.this.setPendingPlaybackException(e);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            handleFrameRendered(Util.toLong(message.arg1, message.arg2));
            return true;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.OnFrameRenderedListener
        public void onFrameRendered(MediaCodecAdapter mediaCodecAdapter, long j10, long j11) {
            if (Util.SDK_INT >= 30) {
                handleFrameRendered(j10);
            } else {
                this.handler.sendMessageAtFrontOfQueue(Message.obtain(this.handler, 0, (int) (j10 >> 32), (int) j10));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector) {
        this(context, mediaCodecSelector, 0L);
    }

    private void clearRenderedFirstFrame() {
        MediaCodecAdapter codec;
        this.renderedFirstFrameAfterReset = false;
        if (Util.SDK_INT < 23 || !this.tunneling || (codec = getCodec()) == null) {
            return;
        }
        this.tunnelingOnFrameRenderedListener = new OnFrameRenderedListenerV23(codec);
    }

    private void clearReportedVideoSize() {
        this.reportedVideoSize = null;
    }

    @RequiresApi(21)
    private static void configureTunnelingV21(MediaFormat mediaFormat, int i10) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i10);
    }

    private static boolean deviceNeedsNoPostProcessWorkaround() {
        return "NVIDIA".equals(Util.MANUFACTURER);
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    private static boolean evaluateDeviceNeedsSetOutputSurfaceWorkaround() {
        /*
            r0 = 26
            r1 = 27
            r2 = 7
            r3 = 6
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = -1
            r9 = 0
            int r10 = com.google.android.exoplayer2.util.Util.SDK_INT
            r11 = 28
            r12 = 1
            if (r10 > r11) goto L7e
            java.lang.String r13 = com.google.android.exoplayer2.util.Util.DEVICE
            r13.getClass()
            int r14 = r13.hashCode()
            switch(r14) {
                case -1339091551: goto L6f;
                case -1220081023: goto L64;
                case -1220066608: goto L59;
                case -1012436106: goto L4e;
                case -760312546: goto L43;
                case -64886864: goto L38;
                case 3415681: goto L2d;
                case 825323514: goto L22;
                default: goto L1f;
            }
        L1f:
            r13 = r8
            goto L79
        L22:
            java.lang.String r14 = "machuca"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L2b
            goto L1f
        L2b:
            r13 = r2
            goto L79
        L2d:
            java.lang.String r14 = "once"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L36
            goto L1f
        L36:
            r13 = r3
            goto L79
        L38:
            java.lang.String r14 = "magnolia"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L41
            goto L1f
        L41:
            r13 = r4
            goto L79
        L43:
            java.lang.String r14 = "aquaman"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L4c
            goto L1f
        L4c:
            r13 = r5
            goto L79
        L4e:
            java.lang.String r14 = "oneday"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L57
            goto L1f
        L57:
            r13 = r6
            goto L79
        L59:
            java.lang.String r14 = "dangalUHD"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L62
            goto L1f
        L62:
            r13 = r7
            goto L79
        L64:
            java.lang.String r14 = "dangalFHD"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L6d
            goto L1f
        L6d:
            r13 = r12
            goto L79
        L6f:
            java.lang.String r14 = "dangal"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L78
            goto L1f
        L78:
            r13 = r9
        L79:
            switch(r13) {
                case 0: goto L7d;
                case 1: goto L7d;
                case 2: goto L7d;
                case 3: goto L7d;
                case 4: goto L7d;
                case 5: goto L7d;
                case 6: goto L7d;
                case 7: goto L7d;
                default: goto L7c;
            }
        L7c:
            goto L7e
        L7d:
            return r12
        L7e:
            if (r10 > r1) goto L8b
            java.lang.String r13 = "HWEML"
            java.lang.String r14 = com.google.android.exoplayer2.util.Util.DEVICE
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L8b
            return r12
        L8b:
            if (r10 > r0) goto L861
            java.lang.String r10 = com.google.android.exoplayer2.util.Util.DEVICE
            r10.getClass()
            int r13 = r10.hashCode()
            switch(r13) {
                case -2144781245: goto L822;
                case -2144781185: goto L816;
                case -2144781160: goto L80a;
                case -2097309513: goto L7fe;
                case -2022874474: goto L7f2;
                case -1978993182: goto L7e6;
                case -1978990237: goto L7da;
                case -1936688988: goto L7ce;
                case -1936688066: goto L7c0;
                case -1936688065: goto L7b2;
                case -1931988508: goto L7a4;
                case -1885099851: goto L796;
                case -1696512866: goto L788;
                case -1680025915: goto L77a;
                case -1615810839: goto L76c;
                case -1600724499: goto L75e;
                case -1554255044: goto L74f;
                case -1481772737: goto L741;
                case -1481772730: goto L733;
                case -1481772729: goto L725;
                case -1320080169: goto L717;
                case -1217592143: goto L709;
                case -1180384755: goto L6fb;
                case -1139198265: goto L6ed;
                case -1052835013: goto L6df;
                case -993250464: goto L6d1;
                case -993250458: goto L6c7;
                case -965403638: goto L6b9;
                case -958336948: goto L6ac;
                case -879245230: goto L69d;
                case -842500323: goto L68f;
                case -821392978: goto L681;
                case -797483286: goto L673;
                case -794946968: goto L664;
                case -788334647: goto L655;
                case -782144577: goto L647;
                case -575125681: goto L639;
                case -521118391: goto L62b;
                case -430914369: goto L61d;
                case -290434366: goto L60e;
                case -282781963: goto L600;
                case -277133239: goto L5f2;
                case -173639913: goto L5e4;
                case -56598463: goto L5d5;
                case 2126: goto L5c7;
                case 2564: goto L5b9;
                case 2715: goto L5ab;
                case 2719: goto L59d;
                case 3091: goto L58f;
                case 3483: goto L581;
                case 73405: goto L573;
                case 75537: goto L565;
                case 75739: goto L557;
                case 76779: goto L549;
                case 78669: goto L53b;
                case 79305: goto L52d;
                case 80618: goto L51f;
                case 88274: goto L511;
                case 98846: goto L503;
                case 98848: goto L4f5;
                case 99329: goto L4e7;
                case 101481: goto L4d9;
                case 1513190: goto L4cb;
                case 1514184: goto L4bd;
                case 1514185: goto L4af;
                case 2133089: goto L4a1;
                case 2133091: goto L493;
                case 2133120: goto L485;
                case 2133151: goto L477;
                case 2133182: goto L469;
                case 2133184: goto L45b;
                case 2436959: goto L44d;
                case 2463773: goto L43f;
                case 2464648: goto L431;
                case 2689555: goto L423;
                case 3154429: goto L415;
                case 3284551: goto L407;
                case 3351335: goto L3f9;
                case 3386211: goto L3eb;
                case 41325051: goto L3dd;
                case 51349633: goto L3cf;
                case 51350594: goto L3c1;
                case 55178625: goto L3b3;
                case 61542055: goto L3a5;
                case 65355429: goto L397;
                case 66214468: goto L389;
                case 66214470: goto L37b;
                case 66214473: goto L36d;
                case 66215429: goto L35f;
                case 66215431: goto L351;
                case 66215433: goto L343;
                case 66216390: goto L335;
                case 76402249: goto L327;
                case 76404105: goto L319;
                case 76404911: goto L30b;
                case 80963634: goto L2fd;
                case 82882791: goto L2ef;
                case 98715550: goto L2e1;
                case 101370885: goto L2d3;
                case 102844228: goto L2c5;
                case 165221241: goto L2b7;
                case 182191441: goto L2a9;
                case 245388979: goto L29b;
                case 287431619: goto L28d;
                case 307593612: goto L27f;
                case 308517133: goto L271;
                case 316215098: goto L263;
                case 316215116: goto L255;
                case 316246811: goto L247;
                case 316246818: goto L239;
                case 407160593: goto L22b;
                case 507412548: goto L21d;
                case 793982701: goto L20f;
                case 794038622: goto L201;
                case 794040393: goto L1f3;
                case 835649806: goto L1e5;
                case 917340916: goto L1d7;
                case 958008161: goto L1c9;
                case 1060579533: goto L1bb;
                case 1150207623: goto L1ad;
                case 1176899427: goto L19f;
                case 1280332038: goto L191;
                case 1306947716: goto L183;
                case 1349174697: goto L175;
                case 1522194893: goto L166;
                case 1691543273: goto L158;
                case 1691544261: goto L14a;
                case 1709443163: goto L13c;
                case 1865889110: goto L12d;
                case 1906253259: goto L11f;
                case 1977196784: goto L111;
                case 2006372676: goto L104;
                case 2019281702: goto Lf7;
                case 2029784656: goto Lea;
                case 2030379515: goto Ldd;
                case 2033393791: goto Ld0;
                case 2047190025: goto Lc3;
                case 2047252157: goto Lb6;
                case 2048319463: goto La9;
                case 2048855701: goto L9c;
                default: goto L99;
            }
        L99:
            r0 = r8
            goto L82d
        L9c:
            java.lang.String r0 = "HWWAS-H"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto La5
            goto L99
        La5:
            r0 = 139(0x8b, float:1.95E-43)
            goto L82d
        La9:
            java.lang.String r0 = "HWVNS-H"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto Lb2
            goto L99
        Lb2:
            r0 = 138(0x8a, float:1.93E-43)
            goto L82d
        Lb6:
            java.lang.String r0 = "ELUGA_Prim"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto Lbf
            goto L99
        Lbf:
            r0 = 137(0x89, float:1.92E-43)
            goto L82d
        Lc3:
            java.lang.String r0 = "ELUGA_Note"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto Lcc
            goto L99
        Lcc:
            r0 = 136(0x88, float:1.9E-43)
            goto L82d
        Ld0:
            java.lang.String r0 = "ASUS_X00AD_2"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto Ld9
            goto L99
        Ld9:
            r0 = 135(0x87, float:1.89E-43)
            goto L82d
        Ldd:
            java.lang.String r0 = "HWCAM-H"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto Le6
            goto L99
        Le6:
            r0 = 134(0x86, float:1.88E-43)
            goto L82d
        Lea:
            java.lang.String r0 = "HWBLN-H"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto Lf3
            goto L99
        Lf3:
            r0 = 133(0x85, float:1.86E-43)
            goto L82d
        Lf7:
            java.lang.String r0 = "DM-01K"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L100
            goto L99
        L100:
            r0 = 132(0x84, float:1.85E-43)
            goto L82d
        L104:
            java.lang.String r0 = "BRAVIA_ATV3_4K"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L10d
            goto L99
        L10d:
            r0 = 131(0x83, float:1.84E-43)
            goto L82d
        L111:
            java.lang.String r0 = "Infinix-X572"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L11b
            goto L99
        L11b:
            r0 = 130(0x82, float:1.82E-43)
            goto L82d
        L11f:
            java.lang.String r0 = "PB2-670M"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L129
            goto L99
        L129:
            r0 = 129(0x81, float:1.81E-43)
            goto L82d
        L12d:
            java.lang.String r0 = "santoni"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L138
            goto L99
        L138:
            r0 = 128(0x80, float:1.794E-43)
            goto L82d
        L13c:
            java.lang.String r0 = "iball8735_9806"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L146
            goto L99
        L146:
            r0 = 127(0x7f, float:1.78E-43)
            goto L82d
        L14a:
            java.lang.String r0 = "CPH1715"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L154
            goto L99
        L154:
            r0 = 126(0x7e, float:1.77E-43)
            goto L82d
        L158:
            java.lang.String r0 = "CPH1609"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L162
            goto L99
        L162:
            r0 = 125(0x7d, float:1.75E-43)
            goto L82d
        L166:
            java.lang.String r0 = "woods_f"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L171
            goto L99
        L171:
            r0 = 124(0x7c, float:1.74E-43)
            goto L82d
        L175:
            java.lang.String r0 = "htc_e56ml_dtul"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L17f
            goto L99
        L17f:
            r0 = 123(0x7b, float:1.72E-43)
            goto L82d
        L183:
            java.lang.String r0 = "EverStar_S"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L18d
            goto L99
        L18d:
            r0 = 122(0x7a, float:1.71E-43)
            goto L82d
        L191:
            java.lang.String r0 = "hwALE-H"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L19b
            goto L99
        L19b:
            r0 = 121(0x79, float:1.7E-43)
            goto L82d
        L19f:
            java.lang.String r0 = "itel_S41"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L1a9
            goto L99
        L1a9:
            r0 = 120(0x78, float:1.68E-43)
            goto L82d
        L1ad:
            java.lang.String r0 = "LS-5017"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L1b7
            goto L99
        L1b7:
            r0 = 119(0x77, float:1.67E-43)
            goto L82d
        L1bb:
            java.lang.String r0 = "panell_d"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L1c5
            goto L99
        L1c5:
            r0 = 118(0x76, float:1.65E-43)
            goto L82d
        L1c9:
            java.lang.String r0 = "j2xlteins"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L1d3
            goto L99
        L1d3:
            r0 = 117(0x75, float:1.64E-43)
            goto L82d
        L1d7:
            java.lang.String r0 = "A7000plus"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L1e1
            goto L99
        L1e1:
            r0 = 116(0x74, float:1.63E-43)
            goto L82d
        L1e5:
            java.lang.String r0 = "manning"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L1ef
            goto L99
        L1ef:
            r0 = 115(0x73, float:1.61E-43)
            goto L82d
        L1f3:
            java.lang.String r0 = "GIONEE_WBL7519"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L1fd
            goto L99
        L1fd:
            r0 = 114(0x72, float:1.6E-43)
            goto L82d
        L201:
            java.lang.String r0 = "GIONEE_WBL7365"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L20b
            goto L99
        L20b:
            r0 = 113(0x71, float:1.58E-43)
            goto L82d
        L20f:
            java.lang.String r0 = "GIONEE_WBL5708"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L219
            goto L99
        L219:
            r0 = 112(0x70, float:1.57E-43)
            goto L82d
        L21d:
            java.lang.String r0 = "QM16XE_U"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L227
            goto L99
        L227:
            r0 = 111(0x6f, float:1.56E-43)
            goto L82d
        L22b:
            java.lang.String r0 = "Pixi5-10_4G"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L235
            goto L99
        L235:
            r0 = 110(0x6e, float:1.54E-43)
            goto L82d
        L239:
            java.lang.String r0 = "TB3-850M"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L243
            goto L99
        L243:
            r0 = 109(0x6d, float:1.53E-43)
            goto L82d
        L247:
            java.lang.String r0 = "TB3-850F"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L251
            goto L99
        L251:
            r0 = 108(0x6c, float:1.51E-43)
            goto L82d
        L255:
            java.lang.String r0 = "TB3-730X"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L25f
            goto L99
        L25f:
            r0 = 107(0x6b, float:1.5E-43)
            goto L82d
        L263:
            java.lang.String r0 = "TB3-730F"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L26d
            goto L99
        L26d:
            r0 = 106(0x6a, float:1.49E-43)
            goto L82d
        L271:
            java.lang.String r0 = "A7020a48"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L27b
            goto L99
        L27b:
            r0 = 105(0x69, float:1.47E-43)
            goto L82d
        L27f:
            java.lang.String r0 = "A7010a48"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L289
            goto L99
        L289:
            r0 = 104(0x68, float:1.46E-43)
            goto L82d
        L28d:
            java.lang.String r0 = "griffin"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L297
            goto L99
        L297:
            r0 = 103(0x67, float:1.44E-43)
            goto L82d
        L29b:
            java.lang.String r0 = "marino_f"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L2a5
            goto L99
        L2a5:
            r0 = 102(0x66, float:1.43E-43)
            goto L82d
        L2a9:
            java.lang.String r0 = "CPY83_I00"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L2b3
            goto L99
        L2b3:
            r0 = 101(0x65, float:1.42E-43)
            goto L82d
        L2b7:
            java.lang.String r0 = "A2016a40"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L2c1
            goto L99
        L2c1:
            r0 = 100
            goto L82d
        L2c5:
            java.lang.String r0 = "le_x6"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L2cf
            goto L99
        L2cf:
            r0 = 99
            goto L82d
        L2d3:
            java.lang.String r0 = "l5460"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L2dd
            goto L99
        L2dd:
            r0 = 98
            goto L82d
        L2e1:
            java.lang.String r0 = "i9031"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L2eb
            goto L99
        L2eb:
            r0 = 97
            goto L82d
        L2ef:
            java.lang.String r0 = "X3_HK"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L2f9
            goto L99
        L2f9:
            r0 = 96
            goto L82d
        L2fd:
            java.lang.String r0 = "V23GB"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L307
            goto L99
        L307:
            r0 = 95
            goto L82d
        L30b:
            java.lang.String r0 = "Q4310"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L315
            goto L99
        L315:
            r0 = 94
            goto L82d
        L319:
            java.lang.String r0 = "Q4260"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L323
            goto L99
        L323:
            r0 = 93
            goto L82d
        L327:
            java.lang.String r0 = "PRO7S"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L331
            goto L99
        L331:
            r0 = 92
            goto L82d
        L335:
            java.lang.String r0 = "F3311"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L33f
            goto L99
        L33f:
            r0 = 91
            goto L82d
        L343:
            java.lang.String r0 = "F3215"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L34d
            goto L99
        L34d:
            r0 = 90
            goto L82d
        L351:
            java.lang.String r0 = "F3213"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L35b
            goto L99
        L35b:
            r0 = 89
            goto L82d
        L35f:
            java.lang.String r0 = "F3211"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L369
            goto L99
        L369:
            r0 = 88
            goto L82d
        L36d:
            java.lang.String r0 = "F3116"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L377
            goto L99
        L377:
            r0 = 87
            goto L82d
        L37b:
            java.lang.String r0 = "F3113"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L385
            goto L99
        L385:
            r0 = 86
            goto L82d
        L389:
            java.lang.String r0 = "F3111"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L393
            goto L99
        L393:
            r0 = 85
            goto L82d
        L397:
            java.lang.String r0 = "E5643"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L3a1
            goto L99
        L3a1:
            r0 = 84
            goto L82d
        L3a5:
            java.lang.String r0 = "A1601"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L3af
            goto L99
        L3af:
            r0 = 83
            goto L82d
        L3b3:
            java.lang.String r0 = "Aura_Note_2"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L3bd
            goto L99
        L3bd:
            r0 = 82
            goto L82d
        L3c1:
            java.lang.String r0 = "602LV"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L3cb
            goto L99
        L3cb:
            r0 = 81
            goto L82d
        L3cf:
            java.lang.String r0 = "601LV"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L3d9
            goto L99
        L3d9:
            r0 = 80
            goto L82d
        L3dd:
            java.lang.String r0 = "MEIZU_M5"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L3e7
            goto L99
        L3e7:
            r0 = 79
            goto L82d
        L3eb:
            java.lang.String r0 = "p212"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L3f5
            goto L99
        L3f5:
            r0 = 78
            goto L82d
        L3f9:
            java.lang.String r0 = "mido"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L403
            goto L99
        L403:
            r0 = 77
            goto L82d
        L407:
            java.lang.String r0 = "kate"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L411
            goto L99
        L411:
            r0 = 76
            goto L82d
        L415:
            java.lang.String r0 = "fugu"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L41f
            goto L99
        L41f:
            r0 = 75
            goto L82d
        L423:
            java.lang.String r0 = "XE2X"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L42d
            goto L99
        L42d:
            r0 = 74
            goto L82d
        L431:
            java.lang.String r0 = "Q427"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L43b
            goto L99
        L43b:
            r0 = 73
            goto L82d
        L43f:
            java.lang.String r0 = "Q350"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L449
            goto L99
        L449:
            r0 = 72
            goto L82d
        L44d:
            java.lang.String r0 = "P681"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L457
            goto L99
        L457:
            r0 = 71
            goto L82d
        L45b:
            java.lang.String r0 = "F04J"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L465
            goto L99
        L465:
            r0 = 70
            goto L82d
        L469:
            java.lang.String r0 = "F04H"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L473
            goto L99
        L473:
            r0 = 69
            goto L82d
        L477:
            java.lang.String r0 = "F03H"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L481
            goto L99
        L481:
            r0 = 68
            goto L82d
        L485:
            java.lang.String r0 = "F02H"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L48f
            goto L99
        L48f:
            r0 = 67
            goto L82d
        L493:
            java.lang.String r0 = "F01J"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L49d
            goto L99
        L49d:
            r0 = 66
            goto L82d
        L4a1:
            java.lang.String r0 = "F01H"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L4ab
            goto L99
        L4ab:
            r0 = 65
            goto L82d
        L4af:
            java.lang.String r0 = "1714"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L4b9
            goto L99
        L4b9:
            r0 = 64
            goto L82d
        L4bd:
            java.lang.String r0 = "1713"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L4c7
            goto L99
        L4c7:
            r0 = 63
            goto L82d
        L4cb:
            java.lang.String r0 = "1601"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L4d5
            goto L99
        L4d5:
            r0 = 62
            goto L82d
        L4d9:
            java.lang.String r0 = "flo"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L4e3
            goto L99
        L4e3:
            r0 = 61
            goto L82d
        L4e7:
            java.lang.String r0 = "deb"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L4f1
            goto L99
        L4f1:
            r0 = 60
            goto L82d
        L4f5:
            java.lang.String r0 = "cv3"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L4ff
            goto L99
        L4ff:
            r0 = 59
            goto L82d
        L503:
            java.lang.String r0 = "cv1"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L50d
            goto L99
        L50d:
            r0 = 58
            goto L82d
        L511:
            java.lang.String r0 = "Z80"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L51b
            goto L99
        L51b:
            r0 = 57
            goto L82d
        L51f:
            java.lang.String r0 = "QX1"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L529
            goto L99
        L529:
            r0 = 56
            goto L82d
        L52d:
            java.lang.String r0 = "PLE"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L537
            goto L99
        L537:
            r0 = 55
            goto L82d
        L53b:
            java.lang.String r0 = "P85"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L545
            goto L99
        L545:
            r0 = 54
            goto L82d
        L549:
            java.lang.String r0 = "MX6"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L553
            goto L99
        L553:
            r0 = 53
            goto L82d
        L557:
            java.lang.String r0 = "M5c"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L561
            goto L99
        L561:
            r0 = 52
            goto L82d
        L565:
            java.lang.String r0 = "M04"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L56f
            goto L99
        L56f:
            r0 = 51
            goto L82d
        L573:
            java.lang.String r0 = "JGZ"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L57d
            goto L99
        L57d:
            r0 = 50
            goto L82d
        L581:
            java.lang.String r0 = "mh"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L58b
            goto L99
        L58b:
            r0 = 49
            goto L82d
        L58f:
            java.lang.String r0 = "b5"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L599
            goto L99
        L599:
            r0 = 48
            goto L82d
        L59d:
            java.lang.String r0 = "V5"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L5a7
            goto L99
        L5a7:
            r0 = 47
            goto L82d
        L5ab:
            java.lang.String r0 = "V1"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L5b5
            goto L99
        L5b5:
            r0 = 46
            goto L82d
        L5b9:
            java.lang.String r0 = "Q5"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L5c3
            goto L99
        L5c3:
            r0 = 45
            goto L82d
        L5c7:
            java.lang.String r0 = "C1"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L5d1
            goto L99
        L5d1:
            r0 = 44
            goto L82d
        L5d5:
            java.lang.String r0 = "woods_fn"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L5e0
            goto L99
        L5e0:
            r0 = 43
            goto L82d
        L5e4:
            java.lang.String r0 = "ELUGA_A3_Pro"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L5ee
            goto L99
        L5ee:
            r0 = 42
            goto L82d
        L5f2:
            java.lang.String r0 = "Z12_PRO"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L5fc
            goto L99
        L5fc:
            r0 = 41
            goto L82d
        L600:
            java.lang.String r0 = "BLACK-1X"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L60a
            goto L99
        L60a:
            r0 = 40
            goto L82d
        L60e:
            java.lang.String r0 = "taido_row"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L619
            goto L99
        L619:
            r0 = 39
            goto L82d
        L61d:
            java.lang.String r0 = "Pixi4-7_3G"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L627
            goto L99
        L627:
            r0 = 38
            goto L82d
        L62b:
            java.lang.String r0 = "GIONEE_GBL7360"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L635
            goto L99
        L635:
            r0 = 37
            goto L82d
        L639:
            java.lang.String r0 = "GiONEE_CBL7513"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L643
            goto L99
        L643:
            r0 = 36
            goto L82d
        L647:
            java.lang.String r0 = "OnePlus5T"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L651
            goto L99
        L651:
            r0 = 35
            goto L82d
        L655:
            java.lang.String r0 = "whyred"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L660
            goto L99
        L660:
            r0 = 34
            goto L82d
        L664:
            java.lang.String r0 = "watson"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L66f
            goto L99
        L66f:
            r0 = 33
            goto L82d
        L673:
            java.lang.String r0 = "SVP-DTV15"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L67d
            goto L99
        L67d:
            r0 = 32
            goto L82d
        L681:
            java.lang.String r0 = "A7000-a"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L68b
            goto L99
        L68b:
            r0 = 31
            goto L82d
        L68f:
            java.lang.String r0 = "nicklaus_f"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L699
            goto L99
        L699:
            r0 = 30
            goto L82d
        L69d:
            java.lang.String r0 = "tcl_eu"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L6a8
            goto L99
        L6a8:
            r0 = 29
            goto L82d
        L6ac:
            java.lang.String r0 = "ELUGA_Ray_X"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L6b6
            goto L99
        L6b6:
            r0 = r11
            goto L82d
        L6b9:
            java.lang.String r0 = "s905x018"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L6c4
            goto L99
        L6c4:
            r0 = r1
            goto L82d
        L6c7:
            java.lang.String r1 = "A10-70L"
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L82d
            goto L99
        L6d1:
            java.lang.String r0 = "A10-70F"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L6db
            goto L99
        L6db:
            r0 = 25
            goto L82d
        L6df:
            java.lang.String r0 = "namath"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L6e9
            goto L99
        L6e9:
            r0 = 24
            goto L82d
        L6ed:
            java.lang.String r0 = "Slate_Pro"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L6f7
            goto L99
        L6f7:
            r0 = 23
            goto L82d
        L6fb:
            java.lang.String r0 = "iris60"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L705
            goto L99
        L705:
            r0 = 22
            goto L82d
        L709:
            java.lang.String r0 = "BRAVIA_ATV2"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L713
            goto L99
        L713:
            r0 = 21
            goto L82d
        L717:
            java.lang.String r0 = "GiONEE_GBL7319"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L721
            goto L99
        L721:
            r0 = 20
            goto L82d
        L725:
            java.lang.String r0 = "panell_dt"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L72f
            goto L99
        L72f:
            r0 = 19
            goto L82d
        L733:
            java.lang.String r0 = "panell_ds"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L73d
            goto L99
        L73d:
            r0 = 18
            goto L82d
        L741:
            java.lang.String r0 = "panell_dl"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L74b
            goto L99
        L74b:
            r0 = 17
            goto L82d
        L74f:
            java.lang.String r0 = "vernee_M5"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L75a
            goto L99
        L75a:
            r0 = 16
            goto L82d
        L75e:
            java.lang.String r0 = "pacificrim"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L768
            goto L99
        L768:
            r0 = 15
            goto L82d
        L76c:
            java.lang.String r0 = "Phantom6"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L776
            goto L99
        L776:
            r0 = 14
            goto L82d
        L77a:
            java.lang.String r0 = "ComioS1"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L784
            goto L99
        L784:
            r0 = 13
            goto L82d
        L788:
            java.lang.String r0 = "XT1663"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L792
            goto L99
        L792:
            r0 = 12
            goto L82d
        L796:
            java.lang.String r0 = "RAIJIN"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L7a0
            goto L99
        L7a0:
            r0 = 11
            goto L82d
        L7a4:
            java.lang.String r0 = "AquaPowerM"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L7ae
            goto L99
        L7ae:
            r0 = 10
            goto L82d
        L7b2:
            java.lang.String r0 = "PGN611"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L7bc
            goto L99
        L7bc:
            r0 = 9
            goto L82d
        L7c0:
            java.lang.String r0 = "PGN610"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L7ca
            goto L99
        L7ca:
            r0 = 8
            goto L82d
        L7ce:
            java.lang.String r0 = "PGN528"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L7d8
            goto L99
        L7d8:
            r0 = r2
            goto L82d
        L7da:
            java.lang.String r0 = "NX573J"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L7e4
            goto L99
        L7e4:
            r0 = r3
            goto L82d
        L7e6:
            java.lang.String r0 = "NX541J"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L7f0
            goto L99
        L7f0:
            r0 = r4
            goto L82d
        L7f2:
            java.lang.String r0 = "CP8676_I02"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L7fc
            goto L99
        L7fc:
            r0 = r5
            goto L82d
        L7fe:
            java.lang.String r0 = "K50a40"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L808
            goto L99
        L808:
            r0 = r6
            goto L82d
        L80a:
            java.lang.String r0 = "GIONEE_SWW1631"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L814
            goto L99
        L814:
            r0 = r7
            goto L82d
        L816:
            java.lang.String r0 = "GIONEE_SWW1627"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L820
            goto L99
        L820:
            r0 = r12
            goto L82d
        L822:
            java.lang.String r0 = "GIONEE_SWW1609"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L82c
            goto L99
        L82c:
            r0 = r9
        L82d:
            switch(r0) {
                case 0: goto L860;
                case 1: goto L860;
                case 2: goto L860;
                case 3: goto L860;
                case 4: goto L860;
                case 5: goto L860;
                case 6: goto L860;
                case 7: goto L860;
                case 8: goto L860;
                case 9: goto L860;
                case 10: goto L860;
                case 11: goto L860;
                case 12: goto L860;
                case 13: goto L860;
                case 14: goto L860;
                case 15: goto L860;
                case 16: goto L860;
                case 17: goto L860;
                case 18: goto L860;
                case 19: goto L860;
                case 20: goto L860;
                case 21: goto L860;
                case 22: goto L860;
                case 23: goto L860;
                case 24: goto L860;
                case 25: goto L860;
                case 26: goto L860;
                case 27: goto L860;
                case 28: goto L860;
                case 29: goto L860;
                case 30: goto L860;
                case 31: goto L860;
                case 32: goto L860;
                case 33: goto L860;
                case 34: goto L860;
                case 35: goto L860;
                case 36: goto L860;
                case 37: goto L860;
                case 38: goto L860;
                case 39: goto L860;
                case 40: goto L860;
                case 41: goto L860;
                case 42: goto L860;
                case 43: goto L860;
                case 44: goto L860;
                case 45: goto L860;
                case 46: goto L860;
                case 47: goto L860;
                case 48: goto L860;
                case 49: goto L860;
                case 50: goto L860;
                case 51: goto L860;
                case 52: goto L860;
                case 53: goto L860;
                case 54: goto L860;
                case 55: goto L860;
                case 56: goto L860;
                case 57: goto L860;
                case 58: goto L860;
                case 59: goto L860;
                case 60: goto L860;
                case 61: goto L860;
                case 62: goto L860;
                case 63: goto L860;
                case 64: goto L860;
                case 65: goto L860;
                case 66: goto L860;
                case 67: goto L860;
                case 68: goto L860;
                case 69: goto L860;
                case 70: goto L860;
                case 71: goto L860;
                case 72: goto L860;
                case 73: goto L860;
                case 74: goto L860;
                case 75: goto L860;
                case 76: goto L860;
                case 77: goto L860;
                case 78: goto L860;
                case 79: goto L860;
                case 80: goto L860;
                case 81: goto L860;
                case 82: goto L860;
                case 83: goto L860;
                case 84: goto L860;
                case 85: goto L860;
                case 86: goto L860;
                case 87: goto L860;
                case 88: goto L860;
                case 89: goto L860;
                case 90: goto L860;
                case 91: goto L860;
                case 92: goto L860;
                case 93: goto L860;
                case 94: goto L860;
                case 95: goto L860;
                case 96: goto L860;
                case 97: goto L860;
                case 98: goto L860;
                case 99: goto L860;
                case 100: goto L860;
                case 101: goto L860;
                case 102: goto L860;
                case 103: goto L860;
                case 104: goto L860;
                case 105: goto L860;
                case 106: goto L860;
                case 107: goto L860;
                case 108: goto L860;
                case 109: goto L860;
                case 110: goto L860;
                case 111: goto L860;
                case 112: goto L860;
                case 113: goto L860;
                case 114: goto L860;
                case 115: goto L860;
                case 116: goto L860;
                case 117: goto L860;
                case 118: goto L860;
                case 119: goto L860;
                case 120: goto L860;
                case 121: goto L860;
                case 122: goto L860;
                case 123: goto L860;
                case 124: goto L860;
                case 125: goto L860;
                case 126: goto L860;
                case 127: goto L860;
                case 128: goto L860;
                case 129: goto L860;
                case 130: goto L860;
                case 131: goto L860;
                case 132: goto L860;
                case 133: goto L860;
                case 134: goto L860;
                case 135: goto L860;
                case 136: goto L860;
                case 137: goto L860;
                case 138: goto L860;
                case 139: goto L860;
                default: goto L830;
            }
        L830:
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.MODEL
            r0.getClass()
            int r1 = r0.hashCode()
            switch(r1) {
                case -594534941: goto L852;
                case 2006354: goto L847;
                case 2006367: goto L83e;
                default: goto L83c;
            }
        L83c:
            r7 = r8
            goto L85c
        L83e:
            java.lang.String r1 = "AFTN"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L85c
            goto L83c
        L847:
            java.lang.String r1 = "AFTA"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L850
            goto L83c
        L850:
            r7 = r12
            goto L85c
        L852:
            java.lang.String r1 = "JSN-L21"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L85b
            goto L83c
        L85b:
            r7 = r9
        L85c:
            switch(r7) {
                case 0: goto L860;
                case 1: goto L860;
                case 2: goto L860;
                default: goto L85f;
            }
        L85f:
            goto L861
        L860:
            return r12
        L861:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.MediaCodecVideoRenderer.evaluateDeviceNeedsSetOutputSurfaceWorkaround():boolean");
    }

    public static int getCodecMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        int iCeilDivide;
        int iIntValue;
        int i10 = 4;
        int i11 = format.width;
        int i12 = format.height;
        if (i11 == -1 || i12 == -1) {
            return -1;
        }
        String str = format.sampleMimeType;
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str)) {
            Pair<Integer, Integer> codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format);
            str = (codecProfileAndLevel == null || !((iIntValue = ((Integer) codecProfileAndLevel.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? MimeTypes.VIDEO_H265 : MimeTypes.VIDEO_H264;
        }
        str.getClass();
        switch (str) {
            case "video/3gpp":
            case "video/av01":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                iCeilDivide = i11 * i12;
                i10 = 2;
                break;
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                iCeilDivide = i11 * i12;
                break;
            case "video/avc":
                String str2 = Util.MODEL;
                if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Util.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !mediaCodecInfo.secure)))) {
                    iCeilDivide = Util.ceilDivide(i12, 16) * Util.ceilDivide(i11, 16) * 256;
                    i10 = 2;
                    break;
                }
                break;
        }
        return -1;
    }

    private static Point getCodecMaxSize(MediaCodecInfo mediaCodecInfo, Format format) {
        int i10 = format.height;
        int i11 = format.width;
        boolean z4 = i10 > i11;
        int i12 = z4 ? i10 : i11;
        if (z4) {
            i10 = i11;
        }
        float f10 = i10 / i12;
        for (int i13 : STANDARD_LONG_EDGE_VIDEO_PX) {
            int i14 = (int) (i13 * f10);
            if (i13 <= i12 || i14 <= i10) {
                break;
            }
            if (Util.SDK_INT >= 21) {
                int i15 = z4 ? i14 : i13;
                if (!z4) {
                    i13 = i14;
                }
                Point pointAlignVideoSizeV21 = mediaCodecInfo.alignVideoSizeV21(i15, i13);
                if (mediaCodecInfo.isVideoSizeAndRateSupportedV21(pointAlignVideoSizeV21.x, pointAlignVideoSizeV21.y, format.frameRate)) {
                    return pointAlignVideoSizeV21;
                }
            } else {
                try {
                    int iCeilDivide = Util.ceilDivide(i13, 16) * 16;
                    int iCeilDivide2 = Util.ceilDivide(i14, 16) * 16;
                    if (iCeilDivide * iCeilDivide2 <= MediaCodecUtil.maxH264DecodableFrameSize()) {
                        int i16 = z4 ? iCeilDivide2 : iCeilDivide;
                        if (!z4) {
                            iCeilDivide = iCeilDivide2;
                        }
                        return new Point(i16, iCeilDivide);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    public static int getMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.maxInputSize == -1) {
            return getCodecMaxInputSize(mediaCodecInfo, format);
        }
        int size = format.initializationData.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += format.initializationData.get(i10).length;
        }
        return format.maxInputSize + length;
    }

    private static boolean isBufferLate(long j10) {
        return j10 < -30000;
    }

    private static boolean isBufferVeryLate(long j10) {
        return j10 < -500000;
    }

    private void maybeNotifyDroppedFrames() {
        if (this.droppedFrames > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.eventDispatcher.droppedFrames(this.droppedFrames, jElapsedRealtime - this.droppedFrameAccumulationStartTimeMs);
            this.droppedFrames = 0;
            this.droppedFrameAccumulationStartTimeMs = jElapsedRealtime;
        }
    }

    private void maybeNotifyVideoFrameProcessingOffset() {
        int i10 = this.videoFrameProcessingOffsetCount;
        if (i10 != 0) {
            this.eventDispatcher.reportVideoFrameProcessingOffset(this.totalVideoFrameProcessingOffsetUs, i10);
            this.totalVideoFrameProcessingOffsetUs = 0L;
            this.videoFrameProcessingOffsetCount = 0;
        }
    }

    private void maybeNotifyVideoSizeChanged() {
        int i10 = this.currentWidth;
        if (i10 == -1 && this.currentHeight == -1) {
            return;
        }
        VideoSize videoSize = this.reportedVideoSize;
        if (videoSize != null && videoSize.width == i10 && videoSize.height == this.currentHeight && videoSize.unappliedRotationDegrees == this.currentUnappliedRotationDegrees && videoSize.pixelWidthHeightRatio == this.currentPixelWidthHeightRatio) {
            return;
        }
        VideoSize videoSize2 = new VideoSize(this.currentWidth, this.currentHeight, this.currentUnappliedRotationDegrees, this.currentPixelWidthHeightRatio);
        this.reportedVideoSize = videoSize2;
        this.eventDispatcher.videoSizeChanged(videoSize2);
    }

    private void maybeRenotifyRenderedFirstFrame() {
        if (this.haveReportedFirstFrameRenderedForCurrentSurface) {
            this.eventDispatcher.renderedFirstFrame(this.surface);
        }
    }

    private void maybeRenotifyVideoSizeChanged() {
        VideoSize videoSize = this.reportedVideoSize;
        if (videoSize != null) {
            this.eventDispatcher.videoSizeChanged(videoSize);
        }
    }

    private void notifyFrameMetadataListener(long j10, long j11, Format format) {
        VideoFrameMetadataListener videoFrameMetadataListener = this.frameMetadataListener;
        if (videoFrameMetadataListener != null) {
            videoFrameMetadataListener.onVideoFrameAboutToBeRendered(j10, j11, format, getCodecOutputMediaFormat());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProcessedTunneledEndOfStream() {
        setPendingOutputEndOfStream();
    }

    @RequiresApi(17)
    private void releasePlaceholderSurface() {
        Surface surface = this.surface;
        PlaceholderSurface placeholderSurface = this.placeholderSurface;
        if (surface == placeholderSurface) {
            this.surface = null;
        }
        placeholderSurface.release();
        this.placeholderSurface = null;
    }

    @RequiresApi(29)
    private static void setHdr10PlusInfoV29(MediaCodecAdapter mediaCodecAdapter, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mediaCodecAdapter.setParameters(bundle);
    }

    private void setJoiningDeadlineMs() {
        this.joiningDeadlineMs = this.allowedJoiningTimeMs > 0 ? SystemClock.elapsedRealtime() + this.allowedJoiningTimeMs : C.TIME_UNSET;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:6:0x0008 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.exoplayer2.video.VideoFrameReleaseHelper] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.video.MediaCodecVideoRenderer] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.android.exoplayer2.video.PlaceholderSurface] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void setOutput(@Nullable Object obj) throws ExoPlaybackException {
        ?? NewInstanceV17 = obj instanceof Surface ? (Surface) obj : 0;
        if (NewInstanceV17 == 0) {
            PlaceholderSurface placeholderSurface = this.placeholderSurface;
            if (placeholderSurface != null) {
                NewInstanceV17 = placeholderSurface;
            } else {
                MediaCodecInfo codecInfo = getCodecInfo();
                if (codecInfo != null && shouldUseDummySurface(codecInfo)) {
                    NewInstanceV17 = PlaceholderSurface.newInstanceV17(this.context, codecInfo.secure);
                    this.placeholderSurface = NewInstanceV17;
                }
            }
        }
        if (this.surface == NewInstanceV17) {
            if (NewInstanceV17 == 0 || NewInstanceV17 == this.placeholderSurface) {
                return;
            }
            maybeRenotifyVideoSizeChanged();
            maybeRenotifyRenderedFirstFrame();
            return;
        }
        this.surface = NewInstanceV17;
        this.frameReleaseHelper.onSurfaceChanged(NewInstanceV17);
        this.haveReportedFirstFrameRenderedForCurrentSurface = false;
        int state = getState();
        MediaCodecAdapter codec = getCodec();
        if (codec != null) {
            if (Util.SDK_INT < 23 || NewInstanceV17 == 0 || this.codecNeedsSetOutputSurfaceWorkaround) {
                releaseCodec();
                maybeInitCodecOrBypass();
            } else {
                setOutputSurfaceV23(codec, NewInstanceV17);
            }
        }
        if (NewInstanceV17 == 0 || NewInstanceV17 == this.placeholderSurface) {
            clearReportedVideoSize();
            clearRenderedFirstFrame();
            return;
        }
        maybeRenotifyVideoSizeChanged();
        clearRenderedFirstFrame();
        if (state == 2) {
            setJoiningDeadlineMs();
        }
    }

    private boolean shouldUseDummySurface(MediaCodecInfo mediaCodecInfo) {
        return Util.SDK_INT >= 23 && !this.tunneling && !codecNeedsSetOutputSurfaceWorkaround(mediaCodecInfo.name) && (!mediaCodecInfo.secure || PlaceholderSurface.isSecureSupported(this.context));
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public DecoderReuseEvaluation canReuseCodec(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation decoderReuseEvaluationCanReuseCodec = mediaCodecInfo.canReuseCodec(format, format2);
        int i10 = decoderReuseEvaluationCanReuseCodec.discardReasons;
        int i11 = format2.width;
        CodecMaxValues codecMaxValues = this.codecMaxValues;
        if (i11 > codecMaxValues.width || format2.height > codecMaxValues.height) {
            i10 |= 256;
        }
        if (getMaxInputSize(mediaCodecInfo, format2) > this.codecMaxValues.inputSize) {
            i10 |= 64;
        }
        int i12 = i10;
        return new DecoderReuseEvaluation(mediaCodecInfo.name, format, format2, i12 != 0 ? 0 : decoderReuseEvaluationCanReuseCodec.result, i12);
    }

    public boolean codecNeedsSetOutputSurfaceWorkaround(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodecVideoRenderer.class) {
            try {
                if (!evaluatedDeviceNeedsSetOutputSurfaceWorkaround) {
                    deviceNeedsSetOutputSurfaceWorkaround = evaluateDeviceNeedsSetOutputSurfaceWorkaround();
                    evaluatedDeviceNeedsSetOutputSurfaceWorkaround = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return deviceNeedsSetOutputSurfaceWorkaround;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public MediaCodecDecoderException createDecoderException(Throwable th2, @Nullable MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecVideoDecoderException(th2, mediaCodecInfo, this.surface);
    }

    public void dropOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i10, long j10) {
        TraceUtil.beginSection("dropVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, false);
        TraceUtil.endSection();
        updateDroppedBufferCounters(0, 1);
    }

    public CodecMaxValues getCodecMaxValues(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        int codecMaxInputSize;
        int iMax = format.width;
        int iMax2 = format.height;
        int maxInputSize = getMaxInputSize(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            if (maxInputSize != -1 && (codecMaxInputSize = getCodecMaxInputSize(mediaCodecInfo, format)) != -1) {
                maxInputSize = Math.min((int) (maxInputSize * INITIAL_FORMAT_MAX_INPUT_SIZE_SCALE_FACTOR), codecMaxInputSize);
            }
            return new CodecMaxValues(iMax, iMax2, maxInputSize);
        }
        int length = formatArr.length;
        boolean z4 = false;
        for (int i10 = 0; i10 < length; i10++) {
            Format formatBuild = formatArr[i10];
            if (format.colorInfo != null && formatBuild.colorInfo == null) {
                formatBuild = formatBuild.buildUpon().setColorInfo(format.colorInfo).build();
            }
            if (mediaCodecInfo.canReuseCodec(format, formatBuild).result != 0) {
                int i11 = formatBuild.width;
                z4 |= i11 == -1 || formatBuild.height == -1;
                iMax = Math.max(iMax, i11);
                iMax2 = Math.max(iMax2, formatBuild.height);
                maxInputSize = Math.max(maxInputSize, getMaxInputSize(mediaCodecInfo, formatBuild));
            }
        }
        if (z4) {
            Log.w(TAG, "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point codecMaxSize = getCodecMaxSize(mediaCodecInfo, format);
            if (codecMaxSize != null) {
                iMax = Math.max(iMax, codecMaxSize.x);
                iMax2 = Math.max(iMax2, codecMaxSize.y);
                maxInputSize = Math.max(maxInputSize, getCodecMaxInputSize(mediaCodecInfo, format.buildUpon().setWidth(iMax).setHeight(iMax2).build()));
                Log.w(TAG, "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new CodecMaxValues(iMax, iMax2, maxInputSize);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean getCodecNeedsEosPropagation() {
        return this.tunneling && Util.SDK_INT < 23;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public float getCodecOperatingRateV23(float f10, Format format, Format[] formatArr) {
        float fMax = -1.0f;
        for (Format format2 : formatArr) {
            float f11 = format2.frameRate;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public List<MediaCodecInfo> getDecoderInfos(MediaCodecSelector mediaCodecSelector, Format format, boolean z4) throws MediaCodecUtil.DecoderQueryException {
        return MediaCodecUtil.getDecoderInfosSortedByFormatSupport(getDecoderInfos(mediaCodecSelector, format, z4, this.tunneling), format);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @TargetApi(17)
    public MediaCodecAdapter.Configuration getMediaCodecConfiguration(MediaCodecInfo mediaCodecInfo, Format format, @Nullable MediaCrypto mediaCrypto, float f10) {
        PlaceholderSurface placeholderSurface = this.placeholderSurface;
        if (placeholderSurface != null && placeholderSurface.secure != mediaCodecInfo.secure) {
            releasePlaceholderSurface();
        }
        String str = mediaCodecInfo.codecMimeType;
        CodecMaxValues codecMaxValues = getCodecMaxValues(mediaCodecInfo, format, getStreamFormats());
        this.codecMaxValues = codecMaxValues;
        MediaFormat mediaFormat = getMediaFormat(format, str, codecMaxValues, f10, this.deviceNeedsNoPostProcessWorkaround, this.tunneling ? this.tunnelingAudioSessionId : 0);
        if (this.surface == null) {
            if (!shouldUseDummySurface(mediaCodecInfo)) {
                throw new IllegalStateException();
            }
            if (this.placeholderSurface == null) {
                this.placeholderSurface = PlaceholderSurface.newInstanceV17(this.context, mediaCodecInfo.secure);
            }
            this.surface = this.placeholderSurface;
        }
        return MediaCodecAdapter.Configuration.createForVideoDecoding(mediaCodecInfo, mediaFormat, format, this.surface, mediaCrypto);
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    public MediaFormat getMediaFormat(Format format, String str, CodecMaxValues codecMaxValues, float f10, boolean z4, int i10) {
        Pair<Integer, Integer> codecProfileAndLevel;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("width", format.width);
        mediaFormat.setInteger("height", format.height);
        MediaFormatUtil.setCsdBuffers(mediaFormat, format.initializationData);
        MediaFormatUtil.maybeSetFloat(mediaFormat, "frame-rate", format.frameRate);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "rotation-degrees", format.rotationDegrees);
        MediaFormatUtil.maybeSetColorInfo(mediaFormat, format.colorInfo);
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(format.sampleMimeType) && (codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format)) != null) {
            MediaFormatUtil.maybeSetInteger(mediaFormat, Scopes.PROFILE, ((Integer) codecProfileAndLevel.first).intValue());
        }
        mediaFormat.setInteger("max-width", codecMaxValues.width);
        mediaFormat.setInteger("max-height", codecMaxValues.height);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "max-input-size", codecMaxValues.inputSize);
        if (Util.SDK_INT >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (z4) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i10 != 0) {
            configureTunnelingV21(mediaFormat, i10);
        }
        return mediaFormat;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return TAG;
    }

    public Surface getSurface() {
        return this.surface;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @TargetApi(29)
    public void handleInputBufferSupplementalData(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        if (this.codecHandlesHdr10PlusOutOfBandMetadata) {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(decoderInputBuffer.supplementalData);
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s9 = byteBuffer.getShort();
                short s10 = byteBuffer.getShort();
                byte b4 = byteBuffer.get();
                byte b10 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s9 == 60 && s10 == 1 && b4 == 4 && b10 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    setHdr10PlusInfoV29(getCodec(), bArr);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException {
        if (i10 == 1) {
            setOutput(obj);
            return;
        }
        if (i10 == 7) {
            this.frameMetadataListener = (VideoFrameMetadataListener) obj;
            return;
        }
        if (i10 == 10) {
            int iIntValue = ((Integer) obj).intValue();
            if (this.tunnelingAudioSessionId != iIntValue) {
                this.tunnelingAudioSessionId = iIntValue;
                if (this.tunneling) {
                    releaseCodec();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                super.handleMessage(i10, obj);
                return;
            } else {
                this.frameReleaseHelper.setChangeFrameRateStrategy(((Integer) obj).intValue());
                return;
            }
        }
        this.scalingMode = ((Integer) obj).intValue();
        MediaCodecAdapter codec = getCodec();
        if (codec != null) {
            codec.setVideoScalingMode(this.scalingMode);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        PlaceholderSurface placeholderSurface;
        if (super.isReady() && (this.renderedFirstFrameAfterReset || (((placeholderSurface = this.placeholderSurface) != null && this.surface == placeholderSurface) || getCodec() == null || this.tunneling))) {
            this.joiningDeadlineMs = C.TIME_UNSET;
            return true;
        }
        if (this.joiningDeadlineMs == C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.joiningDeadlineMs) {
            return true;
        }
        this.joiningDeadlineMs = C.TIME_UNSET;
        return false;
    }

    public boolean maybeDropBuffersToKeyframe(long j10, boolean z4) throws ExoPlaybackException {
        int iSkipSource = skipSource(j10);
        if (iSkipSource == 0) {
            return false;
        }
        if (z4) {
            DecoderCounters decoderCounters = this.decoderCounters;
            decoderCounters.skippedInputBufferCount += iSkipSource;
            decoderCounters.skippedOutputBufferCount += this.buffersInCodecCount;
        } else {
            this.decoderCounters.droppedToKeyframeCount++;
            updateDroppedBufferCounters(iSkipSource, this.buffersInCodecCount);
        }
        flushOrReinitializeCodec();
        return true;
    }

    public void maybeNotifyRenderedFirstFrame() {
        this.renderedFirstFrameAfterEnable = true;
        if (this.renderedFirstFrameAfterReset) {
            return;
        }
        this.renderedFirstFrameAfterReset = true;
        this.eventDispatcher.renderedFirstFrame(this.surface);
        this.haveReportedFirstFrameRenderedForCurrentSurface = true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onCodecError(Exception exc) {
        Log.e(TAG, "Video codec error", exc);
        this.eventDispatcher.videoCodecError(exc);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onCodecInitialized(String str, MediaCodecAdapter.Configuration configuration, long j10, long j11) {
        this.eventDispatcher.decoderInitialized(str, j10, j11);
        this.codecNeedsSetOutputSurfaceWorkaround = codecNeedsSetOutputSurfaceWorkaround(str);
        this.codecHandlesHdr10PlusOutOfBandMetadata = ((MediaCodecInfo) Assertions.checkNotNull(getCodecInfo())).isHdr10PlusOutOfBandMetadataSupported();
        if (Util.SDK_INT < 23 || !this.tunneling) {
            return;
        }
        this.tunnelingOnFrameRenderedListener = new OnFrameRenderedListenerV23((MediaCodecAdapter) Assertions.checkNotNull(getCodec()));
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onCodecReleased(String str) {
        this.eventDispatcher.decoderReleased(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onDisabled() {
        clearReportedVideoSize();
        clearRenderedFirstFrame();
        this.haveReportedFirstFrameRenderedForCurrentSurface = false;
        this.tunnelingOnFrameRenderedListener = null;
        try {
            super.onDisabled();
        } finally {
            this.eventDispatcher.disabled(this.decoderCounters);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onEnabled(boolean z4, boolean z7) throws ExoPlaybackException {
        super.onEnabled(z4, z7);
        boolean z10 = getConfiguration().tunneling;
        Assertions.checkState((z10 && this.tunnelingAudioSessionId == 0) ? false : true);
        if (this.tunneling != z10) {
            this.tunneling = z10;
            releaseCodec();
        }
        this.eventDispatcher.enabled(this.decoderCounters);
        this.mayRenderFirstFrameAfterEnableIfNotStarted = z7;
        this.renderedFirstFrameAfterEnable = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @Nullable
    public DecoderReuseEvaluation onInputFormatChanged(FormatHolder formatHolder) throws ExoPlaybackException {
        DecoderReuseEvaluation decoderReuseEvaluationOnInputFormatChanged = super.onInputFormatChanged(formatHolder);
        this.eventDispatcher.inputFormatChanged(formatHolder.format, decoderReuseEvaluationOnInputFormatChanged);
        return decoderReuseEvaluationOnInputFormatChanged;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onOutputFormatChanged(Format format, @Nullable MediaFormat mediaFormat) {
        MediaCodecAdapter codec = getCodec();
        if (codec != null) {
            codec.setVideoScalingMode(this.scalingMode);
        }
        if (this.tunneling) {
            this.currentWidth = format.width;
            this.currentHeight = format.height;
        } else {
            Assertions.checkNotNull(mediaFormat);
            boolean z4 = mediaFormat.containsKey(KEY_CROP_RIGHT) && mediaFormat.containsKey(KEY_CROP_LEFT) && mediaFormat.containsKey(KEY_CROP_BOTTOM) && mediaFormat.containsKey(KEY_CROP_TOP);
            this.currentWidth = z4 ? (mediaFormat.getInteger(KEY_CROP_RIGHT) - mediaFormat.getInteger(KEY_CROP_LEFT)) + 1 : mediaFormat.getInteger("width");
            this.currentHeight = z4 ? (mediaFormat.getInteger(KEY_CROP_BOTTOM) - mediaFormat.getInteger(KEY_CROP_TOP)) + 1 : mediaFormat.getInteger("height");
        }
        float f10 = format.pixelWidthHeightRatio;
        this.currentPixelWidthHeightRatio = f10;
        if (Util.SDK_INT >= 21) {
            int i10 = format.rotationDegrees;
            if (i10 == 90 || i10 == 270) {
                int i11 = this.currentWidth;
                this.currentWidth = this.currentHeight;
                this.currentHeight = i11;
                this.currentPixelWidthHeightRatio = 1.0f / f10;
            }
        } else {
            this.currentUnappliedRotationDegrees = format.rotationDegrees;
        }
        this.frameReleaseHelper.onFormatChanged(format.frameRate);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onPositionReset(long j10, boolean z4) throws ExoPlaybackException {
        super.onPositionReset(j10, z4);
        clearRenderedFirstFrame();
        this.frameReleaseHelper.onPositionReset();
        this.lastBufferPresentationTimeUs = C.TIME_UNSET;
        this.initialPositionUs = C.TIME_UNSET;
        this.consecutiveDroppedFrameCount = 0;
        if (z4) {
            setJoiningDeadlineMs();
        } else {
            this.joiningDeadlineMs = C.TIME_UNSET;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void onProcessedOutputBuffer(long j10) {
        super.onProcessedOutputBuffer(j10);
        if (this.tunneling) {
            return;
        }
        this.buffersInCodecCount--;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void onProcessedStreamChange() {
        super.onProcessedStreamChange();
        clearRenderedFirstFrame();
    }

    public void onProcessedTunneledBuffer(long j10) throws ExoPlaybackException {
        updateOutputFormatForTime(j10);
        maybeNotifyVideoSizeChanged();
        this.decoderCounters.renderedOutputBufferCount++;
        maybeNotifyRenderedFirstFrame();
        onProcessedOutputBuffer(j10);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void onQueueInputBuffer(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        boolean z4 = this.tunneling;
        if (!z4) {
            this.buffersInCodecCount++;
        }
        if (Util.SDK_INT >= 23 || !z4) {
            return;
        }
        onProcessedTunneledBuffer(decoderInputBuffer.timeUs);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    @TargetApi(17)
    public void onReset() {
        try {
            super.onReset();
        } finally {
            if (this.placeholderSurface != null) {
                releasePlaceholderSurface();
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onStarted() {
        super.onStarted();
        this.droppedFrames = 0;
        this.droppedFrameAccumulationStartTimeMs = SystemClock.elapsedRealtime();
        this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
        this.totalVideoFrameProcessingOffsetUs = 0L;
        this.videoFrameProcessingOffsetCount = 0;
        this.frameReleaseHelper.onStarted();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    public void onStopped() {
        this.joiningDeadlineMs = C.TIME_UNSET;
        maybeNotifyDroppedFrames();
        maybeNotifyVideoFrameProcessingOffset();
        this.frameReleaseHelper.onStopped();
        super.onStopped();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean processOutputBuffer(long j10, long j11, @Nullable MediaCodecAdapter mediaCodecAdapter, @Nullable ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z4, boolean z7, Format format) throws ExoPlaybackException {
        boolean z10;
        long j13;
        Assertions.checkNotNull(mediaCodecAdapter);
        if (this.initialPositionUs == C.TIME_UNSET) {
            this.initialPositionUs = j10;
        }
        if (j12 != this.lastBufferPresentationTimeUs) {
            this.frameReleaseHelper.onNextFrame(j12);
            this.lastBufferPresentationTimeUs = j12;
        }
        long outputStreamOffsetUs = getOutputStreamOffsetUs();
        long j14 = j12 - outputStreamOffsetUs;
        if (z4 && !z7) {
            skipOutputBuffer(mediaCodecAdapter, i10, j14);
            return true;
        }
        double playbackSpeed = getPlaybackSpeed();
        boolean z11 = getState() == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j15 = (long) ((j12 - j10) / playbackSpeed);
        if (z11) {
            j15 -= jElapsedRealtime - j11;
        }
        if (this.surface == this.placeholderSurface) {
            if (!isBufferLate(j15)) {
                return false;
            }
            skipOutputBuffer(mediaCodecAdapter, i10, j14);
            updateVideoFrameProcessingOffsetCounters(j15);
            return true;
        }
        long j16 = jElapsedRealtime - this.lastRenderRealtimeUs;
        if (this.renderedFirstFrameAfterEnable ? this.renderedFirstFrameAfterReset : !(z11 || this.mayRenderFirstFrameAfterEnableIfNotStarted)) {
            j13 = j16;
            z10 = false;
        } else {
            z10 = true;
            j13 = j16;
        }
        if (this.joiningDeadlineMs == C.TIME_UNSET && j10 >= outputStreamOffsetUs && (z10 || (z11 && shouldForceRenderOutputBuffer(j15, j13)))) {
            long jNanoTime = System.nanoTime();
            notifyFrameMetadataListener(j14, jNanoTime, format);
            if (Util.SDK_INT >= 21) {
                renderOutputBufferV21(mediaCodecAdapter, i10, j14, jNanoTime);
            } else {
                renderOutputBuffer(mediaCodecAdapter, i10, j14);
            }
            updateVideoFrameProcessingOffsetCounters(j15);
            return true;
        }
        if (z11 && j10 != this.initialPositionUs) {
            long jNanoTime2 = System.nanoTime();
            long jAdjustReleaseTime = this.frameReleaseHelper.adjustReleaseTime((j15 * 1000) + jNanoTime2);
            long j17 = (jAdjustReleaseTime - jNanoTime2) / 1000;
            boolean z12 = this.joiningDeadlineMs != C.TIME_UNSET;
            if (shouldDropBuffersToKeyframe(j17, j11, z7) && maybeDropBuffersToKeyframe(j10, z12)) {
                return false;
            }
            if (shouldDropOutputBuffer(j17, j11, z7)) {
                if (z12) {
                    skipOutputBuffer(mediaCodecAdapter, i10, j14);
                } else {
                    dropOutputBuffer(mediaCodecAdapter, i10, j14);
                }
                updateVideoFrameProcessingOffsetCounters(j17);
                return true;
            }
            if (Util.SDK_INT >= 21) {
                if (j17 < 50000) {
                    notifyFrameMetadataListener(j14, jAdjustReleaseTime, format);
                    renderOutputBufferV21(mediaCodecAdapter, i10, j14, jAdjustReleaseTime);
                    updateVideoFrameProcessingOffsetCounters(j17);
                    return true;
                }
            } else if (j17 < 30000) {
                if (j17 > 11000) {
                    try {
                        Thread.sleep((j17 - WorkRequest.MIN_BACKOFF_MILLIS) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                notifyFrameMetadataListener(j14, jAdjustReleaseTime, format);
                renderOutputBuffer(mediaCodecAdapter, i10, j14);
                updateVideoFrameProcessingOffsetCounters(j17);
                return true;
            }
        }
        return false;
    }

    public void renderOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i10, long j10) {
        maybeNotifyVideoSizeChanged();
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, true);
        TraceUtil.endSection();
        this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
        this.decoderCounters.renderedOutputBufferCount++;
        this.consecutiveDroppedFrameCount = 0;
        maybeNotifyRenderedFirstFrame();
    }

    @RequiresApi(21)
    public void renderOutputBufferV21(MediaCodecAdapter mediaCodecAdapter, int i10, long j10, long j11) {
        maybeNotifyVideoSizeChanged();
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, j11);
        TraceUtil.endSection();
        this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
        this.decoderCounters.renderedOutputBufferCount++;
        this.consecutiveDroppedFrameCount = 0;
        maybeNotifyRenderedFirstFrame();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void resetCodecStateForFlush() {
        super.resetCodecStateForFlush();
        this.buffersInCodecCount = 0;
    }

    @RequiresApi(23)
    public void setOutputSurfaceV23(MediaCodecAdapter mediaCodecAdapter, Surface surface) {
        mediaCodecAdapter.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        super.setPlaybackSpeed(f10, f11);
        this.frameReleaseHelper.onPlaybackSpeed(f10);
    }

    public boolean shouldDropBuffersToKeyframe(long j10, long j11, boolean z4) {
        return isBufferVeryLate(j10) && !z4;
    }

    public boolean shouldDropOutputBuffer(long j10, long j11, boolean z4) {
        return isBufferLate(j10) && !z4;
    }

    public boolean shouldForceRenderOutputBuffer(long j10, long j11) {
        return isBufferLate(j10) && j11 > 100000;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean shouldInitCodec(MediaCodecInfo mediaCodecInfo) {
        return this.surface != null || shouldUseDummySurface(mediaCodecInfo);
    }

    public void skipOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i10, long j10) {
        TraceUtil.beginSection("skipVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, false);
        TraceUtil.endSection();
        this.decoderCounters.skippedOutputBufferCount++;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int supportsFormat(MediaCodecSelector mediaCodecSelector, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z4;
        int i10 = 0;
        if (!MimeTypes.isVideo(format.sampleMimeType)) {
            return RendererCapabilities.create(0);
        }
        boolean z7 = format.drmInitData != null;
        List<MediaCodecInfo> decoderInfos = getDecoderInfos(mediaCodecSelector, format, z7, false);
        if (z7 && decoderInfos.isEmpty()) {
            decoderInfos = getDecoderInfos(mediaCodecSelector, format, false, false);
        }
        if (decoderInfos.isEmpty()) {
            return RendererCapabilities.create(1);
        }
        if (!MediaCodecRenderer.supportsFormatDrm(format)) {
            return RendererCapabilities.create(2);
        }
        MediaCodecInfo mediaCodecInfo = decoderInfos.get(0);
        boolean zIsFormatSupported = mediaCodecInfo.isFormatSupported(format);
        if (zIsFormatSupported) {
            z4 = true;
        } else {
            for (int i11 = 1; i11 < decoderInfos.size(); i11++) {
                MediaCodecInfo mediaCodecInfo2 = decoderInfos.get(i11);
                if (mediaCodecInfo2.isFormatSupported(format)) {
                    z4 = false;
                    zIsFormatSupported = true;
                    mediaCodecInfo = mediaCodecInfo2;
                    break;
                }
            }
            z4 = true;
        }
        int i12 = zIsFormatSupported ? 4 : 3;
        int i13 = mediaCodecInfo.isSeamlessAdaptationSupported(format) ? 16 : 8;
        int i14 = mediaCodecInfo.hardwareAccelerated ? 64 : 0;
        int i15 = z4 ? 128 : 0;
        if (zIsFormatSupported) {
            List<MediaCodecInfo> decoderInfos2 = getDecoderInfos(mediaCodecSelector, format, z7, true);
            if (!decoderInfos2.isEmpty()) {
                MediaCodecInfo mediaCodecInfo3 = MediaCodecUtil.getDecoderInfosSortedByFormatSupport(decoderInfos2, format).get(0);
                if (mediaCodecInfo3.isFormatSupported(format) && mediaCodecInfo3.isSeamlessAdaptationSupported(format)) {
                    i10 = 32;
                }
            }
        }
        return RendererCapabilities.create(i12, i13, i10, i14, i15);
    }

    public void updateDroppedBufferCounters(int i10, int i11) {
        DecoderCounters decoderCounters = this.decoderCounters;
        decoderCounters.droppedInputBufferCount += i10;
        int i12 = i10 + i11;
        decoderCounters.droppedBufferCount += i12;
        this.droppedFrames += i12;
        int i13 = this.consecutiveDroppedFrameCount + i12;
        this.consecutiveDroppedFrameCount = i13;
        decoderCounters.maxConsecutiveDroppedBufferCount = Math.max(i13, decoderCounters.maxConsecutiveDroppedBufferCount);
        int i14 = this.maxDroppedFramesToNotify;
        if (i14 <= 0 || this.droppedFrames < i14) {
            return;
        }
        maybeNotifyDroppedFrames();
    }

    public void updateVideoFrameProcessingOffsetCounters(long j10) {
        this.decoderCounters.addVideoFrameProcessingOffset(j10);
        this.totalVideoFrameProcessingOffsetUs += j10;
        this.videoFrameProcessingOffsetCount++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j10) {
        this(context, mediaCodecSelector, j10, null, null, 0);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j10, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i10) {
        this(context, MediaCodecAdapter.Factory.DEFAULT, mediaCodecSelector, j10, false, handler, videoRendererEventListener, i10, 30.0f);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j10, boolean z4, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i10) {
        this(context, MediaCodecAdapter.Factory.DEFAULT, mediaCodecSelector, j10, z4, handler, videoRendererEventListener, i10, 30.0f);
    }

    private static List<MediaCodecInfo> getDecoderInfos(MediaCodecSelector mediaCodecSelector, Format format, boolean z4, boolean z7) throws MediaCodecUtil.DecoderQueryException {
        String str = format.sampleMimeType;
        if (str == null) {
            return ImmutableList.of();
        }
        List<MediaCodecInfo> decoderInfos = mediaCodecSelector.getDecoderInfos(str, z4, z7);
        String alternativeCodecMimeType = MediaCodecUtil.getAlternativeCodecMimeType(format);
        if (alternativeCodecMimeType == null) {
            return ImmutableList.copyOf((Collection) decoderInfos);
        }
        return ImmutableList.builder().addAll((Iterable) decoderInfos).addAll((Iterable) mediaCodecSelector.getDecoderInfos(alternativeCodecMimeType, z4, z7)).build();
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j10, boolean z4, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i10) {
        this(context, factory, mediaCodecSelector, j10, z4, handler, videoRendererEventListener, i10, 30.0f);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j10, boolean z4, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i10, float f10) {
        super(2, factory, mediaCodecSelector, z4, f10);
        this.allowedJoiningTimeMs = j10;
        this.maxDroppedFramesToNotify = i10;
        Context applicationContext = context.getApplicationContext();
        this.context = applicationContext;
        this.frameReleaseHelper = new VideoFrameReleaseHelper(applicationContext);
        this.eventDispatcher = new VideoRendererEventListener.EventDispatcher(handler, videoRendererEventListener);
        this.deviceNeedsNoPostProcessWorkaround = deviceNeedsNoPostProcessWorkaround();
        this.joiningDeadlineMs = C.TIME_UNSET;
        this.currentWidth = -1;
        this.currentHeight = -1;
        this.currentPixelWidthHeightRatio = -1.0f;
        this.scalingMode = 1;
        this.tunnelingAudioSessionId = 0;
        clearReportedVideoSize();
    }
}
