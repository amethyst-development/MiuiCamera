package net.majorkernelpanic.streaming.hw;

import A.C0542c0;
import A.Q;
import A.W;
import A.X;
import Mf.f;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.preference.PreferenceManager;
import android.util.Base64;
import android.view.Surface;
import com.android.camera.log.Log;
import com.google.android.gms.common.Scopes;
import com.xiaomi.onetrack.b.a;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import net.majorkernelpanic.streaming.hw.CodecManager;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class EncoderDebugger {
    private static final boolean ALWAYS_RECHECK = false;
    private static final int BITRATE = 1000000;
    private static final int FRAMERATE = 20;
    private static final String MIME_TYPE = "video/avc";
    private static final int NB_DECODED = 34;
    private static final int NB_ENCODED = 50;
    private static final String PREF_PREFIX = "libstreaming-";
    public static final String TAG = "EncoderDebugger";
    private static final boolean VERBOSE = true;
    private static final int VERSION = 4;
    private String mB64PPS;
    private String mB64SPS;
    private byte[] mData;
    private MediaFormat mDecOutputFormat;
    private byte[][] mDecodedVideo;
    private MediaCodec mDecoder;
    private int mDecoderColorFormat;
    private String mDecoderName;
    private MediaCodec mEncoder;
    private int mEncoderColorFormat;
    private String mEncoderName;
    private String mErrorLog;
    private final int mHeight;
    private byte[] mInitialImage;
    private NV21Convertor mNV21;
    private byte[] mPPS;
    private final SharedPreferences mPreferences;
    private byte[] mSPS;
    private final int mSize;
    private byte[][] mVideo;
    private final int mWidth;

    private EncoderDebugger(SharedPreferences sharedPreferences, int i10, int i11) {
        this.mPreferences = sharedPreferences;
        this.mWidth = i10;
        this.mHeight = i11;
        this.mSize = i10 * i11;
        reset();
    }

    private void check(boolean z4, String str) {
        if (z4) {
            return;
        }
        Log.e(TAG, str, new Object[0]);
        throw new IllegalStateException(str);
    }

    private int checkPaddingNeeded() {
        int i10 = ((this.mSize * 3) / 2) - 1;
        int[] iArr = new int[34];
        int i11 = 0;
        for (int i12 = 0; i12 < 34; i12++) {
            if (this.mDecodedVideo[i12] != null) {
                int i13 = 0;
                while (i13 < i10 && (this.mDecodedVideo[i12][i10 - i13] & 255) < 50) {
                    i13 += 2;
                }
                if (i13 > 0) {
                    int i14 = (i13 >> 6) << 6;
                    iArr[i12] = i14;
                    if (i14 > i11) {
                        i11 = i14;
                    }
                    Log.e(TAG, "Padding needed: " + iArr[i12], new Object[0]);
                } else {
                    Log.v(TAG, "No padding needed.");
                }
            }
        }
        return (i11 >> 6) << 6;
    }

    private boolean checkTestNeeded() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mWidth);
        sb2.append("x");
        String strK = C0542c0.k(sb2, "-", this.mHeight);
        SharedPreferences sharedPreferences = this.mPreferences;
        if (sharedPreferences == null) {
            return true;
        }
        if (!sharedPreferences.contains(PREF_PREFIX + strK + "lastSdk")) {
            return true;
        }
        int i10 = this.mPreferences.getInt(PREF_PREFIX + strK + "lastSdk", 0);
        SharedPreferences sharedPreferences2 = this.mPreferences;
        StringBuilder sb3 = new StringBuilder(PREF_PREFIX);
        sb3.append(strK);
        sb3.append("lastVersion");
        return Build.VERSION.SDK_INT > i10 || 4 > sharedPreferences2.getInt(sb3.toString(), 0);
    }

    private boolean compareChromaPanes(boolean z4) {
        int i10 = 0;
        for (int i11 = 0; i11 < 34; i11++) {
            if (this.mDecodedVideo[i11] != null) {
                if (z4) {
                    for (int i12 = this.mSize; i12 < (this.mSize * 3) / 2; i12 += 2) {
                        int i13 = (this.mInitialImage[i12] & 255) - (this.mDecodedVideo[i11][i12 + 1] & 255);
                        if (i13 < 0) {
                            i13 = -i13;
                        }
                        if (i13 > 50) {
                            i10++;
                        }
                    }
                } else {
                    int i14 = this.mSize;
                    while (true) {
                        if (i14 >= (this.mSize * 3) / 2) {
                            break;
                        }
                        int i15 = (this.mInitialImage[i14] & 255) - (this.mDecodedVideo[i11][i14] & 255);
                        if (i15 < 0) {
                            i15 = -i15;
                        }
                        if (i15 > 50) {
                            i10++;
                            break;
                        }
                        i14++;
                    }
                }
            }
        }
        return i10 <= 17;
    }

    private boolean compareLumaPanes() {
        int i10 = 0;
        for (int i11 = 0; i11 < 34; i11++) {
            int i12 = 0;
            while (true) {
                if (i12 < this.mSize) {
                    byte[] bArr = this.mInitialImage;
                    int i13 = bArr[i12] & 255;
                    byte[][] bArr2 = this.mDecodedVideo;
                    byte[] bArr3 = bArr2[i11];
                    int i14 = i13 - (bArr3[i12] & 255);
                    int i15 = i12 + 1;
                    int i16 = (bArr[i15] & 255) - (bArr3[i15] & 255);
                    if (i14 < 0) {
                        i14 = -i14;
                    }
                    if (i16 < 0) {
                        i16 = -i16;
                    }
                    if (i14 > 50 && i16 > 50) {
                        bArr2[i11] = null;
                        i10++;
                        break;
                    }
                    i12 += 10;
                }
            }
        }
        return i10 <= 17;
    }

    private void configureDecoder() throws IOException {
        byte[] bArr = {0, 0, 0, 1};
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.mSPS.length + 8 + this.mPPS.length);
        byteBufferAllocate.put(new byte[]{0, 0, 0, 1});
        byteBufferAllocate.put(this.mSPS);
        byteBufferAllocate.put(new byte[]{0, 0, 0, 1});
        byteBufferAllocate.put(this.mPPS);
        this.mDecoder = MediaCodec.createByCodecName(this.mDecoderName);
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.mWidth, this.mHeight);
        mediaFormatCreateVideoFormat.setByteBuffer("csd-0", byteBufferAllocate);
        mediaFormatCreateVideoFormat.setInteger("color-format", this.mDecoderColorFormat);
        this.mDecoder.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 0);
        this.mDecoder.start();
        ByteBuffer[] inputBuffers = this.mDecoder.getInputBuffers();
        int iDequeueInputBuffer = this.mDecoder.dequeueInputBuffer(50000L);
        if (iDequeueInputBuffer >= 0) {
            inputBuffers[iDequeueInputBuffer].clear();
            inputBuffers[iDequeueInputBuffer].put(bArr);
            inputBuffers[iDequeueInputBuffer].put(this.mSPS);
            this.mDecoder.queueInputBuffer(iDequeueInputBuffer, 0, inputBuffers[iDequeueInputBuffer].position(), timestamp(), 0);
        } else {
            Log.e(TAG, "No buffer available !", new Object[0]);
        }
        int iDequeueInputBuffer2 = this.mDecoder.dequeueInputBuffer(50000L);
        if (iDequeueInputBuffer2 < 0) {
            Log.e(TAG, "No buffer available !", new Object[0]);
            return;
        }
        inputBuffers[iDequeueInputBuffer2].clear();
        inputBuffers[iDequeueInputBuffer2].put(bArr);
        inputBuffers[iDequeueInputBuffer2].put(this.mPPS);
        this.mDecoder.queueInputBuffer(iDequeueInputBuffer2, 0, inputBuffers[iDequeueInputBuffer2].position(), timestamp(), 0);
    }

    private void configureEncoder() throws IOException {
        this.mEncoder = MediaCodec.createByCodecName(this.mEncoderName);
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.mWidth, this.mHeight);
        mediaFormatCreateVideoFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, 1000000);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 20);
        mediaFormatCreateVideoFormat.setInteger("color-format", this.mEncoderColorFormat);
        mediaFormatCreateVideoFormat.setFloat("i-frame-interval", 1.0f);
        mediaFormatCreateVideoFormat.setInteger(Scopes.PROFILE, 2);
        mediaFormatCreateVideoFormat.setInteger(a.d, 512);
        this.mEncoder.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.mEncoder.start();
    }

    private void convertToNV21(int i10) {
        boolean z4;
        int i11;
        int i12;
        byte[] bArr = new byte[(this.mSize * 3) / 2];
        int integer = this.mWidth;
        int integer2 = this.mHeight;
        int integer3 = this.mDecoderColorFormat;
        MediaFormat mediaFormat = this.mDecOutputFormat;
        if (mediaFormat != null && mediaFormat != null) {
            if (mediaFormat.containsKey("slice-height") && (integer2 = mediaFormat.getInteger("slice-height")) < (i12 = this.mHeight)) {
                integer2 = i12;
            }
            if (mediaFormat.containsKey("stride") && (integer = mediaFormat.getInteger("stride")) < (i11 = this.mWidth)) {
                integer = i11;
            }
            if (mediaFormat.containsKey("color-format") && mediaFormat.getInteger("color-format") > 0) {
                integer3 = mediaFormat.getInteger("color-format");
            }
        }
        int i13 = 0;
        if (integer3 != 39 && integer3 != 2130706688) {
            switch (integer3) {
                case 19:
                case 20:
                    z4 = true;
                    break;
                case 21:
                default:
                    z4 = false;
                    break;
            }
        } else {
            z4 = false;
        }
        int i14 = 0;
        while (i14 < this.mSize) {
            int i15 = this.mWidth;
            if (i14 % i15 == 0) {
                i14 += integer - i15;
            }
            bArr[i14] = this.mDecodedVideo[i10][i14];
            i14++;
        }
        if (z4) {
            int iB = 0;
            while (true) {
                int i16 = this.mSize;
                if (i13 < i16 / 4) {
                    int i17 = this.mWidth;
                    if ((iB % i17) / 2 == 0) {
                        iB = androidx.appcompat.widget.a.b(integer, i17, 2, iB);
                    }
                    int i18 = i13 * 2;
                    byte[] bArr2 = this.mDecodedVideo[i10];
                    int i19 = integer * integer2;
                    bArr[i16 + i18 + 1] = bArr2[i19 + iB];
                    bArr[i16 + i18] = bArr2[androidx.concurrent.futures.a.d(i19, 5, 4, iB)];
                    iB++;
                    i13++;
                }
            }
        } else {
            int iB2 = 0;
            while (true) {
                int i20 = this.mSize;
                if (i13 < i20 / 4) {
                    int i21 = this.mWidth;
                    if ((iB2 % i21) / 2 == 0) {
                        iB2 = androidx.appcompat.widget.a.b(integer, i21, 2, iB2);
                    }
                    int i22 = i13 * 2;
                    byte[] bArr3 = this.mDecodedVideo[i10];
                    int i23 = (iB2 * 2) + (integer * integer2);
                    bArr[i20 + i22 + 1] = bArr3[i23];
                    bArr[i20 + i22] = bArr3[i23 + 1];
                    iB2++;
                    i13++;
                }
            }
        }
        this.mDecodedVideo[i10] = bArr;
    }

    private void createTestImage() {
        int i10;
        this.mInitialImage = new byte[(this.mSize * 3) / 2];
        int i11 = 0;
        while (true) {
            i10 = this.mSize;
            if (i11 >= i10) {
                break;
            }
            this.mInitialImage[i11] = (byte) ((i11 % 199) + 40);
            i11++;
        }
        while (i10 < (this.mSize * 3) / 2) {
            byte[] bArr = this.mInitialImage;
            bArr[i10] = (byte) ((i10 % 200) + 40);
            bArr[i10 + 1] = (byte) (((i10 + 99) % 200) + 40);
            i10 += 2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized EncoderDebugger debug(Context context, int i10, int i11) {
        return debug(PreferenceManager.getDefaultSharedPreferences(context), i10, i11);
    }

    private long decode(boolean z4) {
        long j10;
        int i10;
        long jTimestamp = timestamp();
        ByteBuffer[] inputBuffers = this.mDecoder.getInputBuffers();
        ByteBuffer[] outputBuffers = this.mDecoder.getOutputBuffers();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        long jTimestamp2 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (jTimestamp2 < 3000000) {
            long j11 = jTimestamp;
            if (i11 < 50) {
                int iDequeueInputBuffer = this.mDecoder.dequeueInputBuffer(50000L);
                if (iDequeueInputBuffer >= 0) {
                    int iCapacity = inputBuffers[iDequeueInputBuffer].capacity();
                    int length = this.mVideo[i11].length;
                    inputBuffers[iDequeueInputBuffer].clear();
                    if ((z4 && hasPrefix(this.mVideo[i11])) || (!z4 && !hasPrefix(this.mVideo[i11]))) {
                        check(iCapacity >= length, X.g(length, iCapacity, "The decoder input buffer is not big enough (nal=", ", capacity=", ")."));
                        ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
                        byte[] bArr = this.mVideo[i11];
                        byteBuffer.put(bArr, 0, bArr.length);
                        j10 = jTimestamp2;
                    } else if (!z4 || hasPrefix(this.mVideo[i11])) {
                        j10 = jTimestamp2;
                        if (!z4 && hasPrefix(this.mVideo[i11])) {
                            int i14 = length - 4;
                            check(iCapacity >= i14, X.g(i14, iCapacity, "The decoder input buffer is not big enough (nal=", ", capacity=", ")."));
                            ByteBuffer byteBuffer2 = inputBuffers[iDequeueInputBuffer];
                            byte[] bArr2 = this.mVideo[i11];
                            byteBuffer2.put(bArr2, 4, bArr2.length - 4);
                        }
                        this.mDecoder.queueInputBuffer(iDequeueInputBuffer, 0, length, timestamp(), 0);
                        i11++;
                    } else {
                        j10 = jTimestamp2;
                        int i15 = length + 4;
                        check(iCapacity >= i15, X.g(i15, iCapacity, "The decoder input buffer is not big enough (nal=", ", capacity=", ")."));
                        inputBuffers[iDequeueInputBuffer].put(new byte[]{0, 0, 0, 1});
                        ByteBuffer byteBuffer3 = inputBuffers[iDequeueInputBuffer];
                        byte[] bArr3 = this.mVideo[i11];
                        byteBuffer3.put(bArr3, 0, bArr3.length);
                    }
                    this.mDecoder.queueInputBuffer(iDequeueInputBuffer, 0, length, timestamp(), 0);
                    i11++;
                } else {
                    j10 = jTimestamp2;
                    Log.d(TAG, "No buffer available !", new Object[0]);
                }
            } else {
                j10 = jTimestamp2;
            }
            int iDequeueOutputBuffer = this.mDecoder.dequeueOutputBuffer(bufferInfo, 50000L);
            if (iDequeueOutputBuffer == -3) {
                outputBuffers = this.mDecoder.getOutputBuffers();
            } else if (iDequeueOutputBuffer == -2) {
                this.mDecOutputFormat = this.mDecoder.getOutputFormat();
            } else {
                if (iDequeueOutputBuffer >= 0) {
                    if (i12 > 2) {
                        int i16 = bufferInfo.size;
                        this.mDecodedVideo[i13] = new byte[i16];
                        outputBuffers[iDequeueOutputBuffer].clear();
                        outputBuffers[iDequeueOutputBuffer].get(this.mDecodedVideo[i13], 0, i16);
                        convertToNV21(i13);
                        if (i13 >= 33) {
                            flushMediaCodec(this.mDecoder);
                            StringBuilder sbG = f.g(i12, "Decoding ", " frames took ");
                            sbG.append(j10 / 1000);
                            sbG.append(" ms");
                            Log.v(TAG, sbG.toString());
                            return j10;
                        }
                        i10 = 1;
                        i13++;
                    } else {
                        i10 = 1;
                    }
                    this.mDecoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    i12 += i10;
                }
                jTimestamp2 = timestamp() - j11;
                jTimestamp = j11;
            }
            jTimestamp2 = timestamp() - j11;
            jTimestamp = j11;
        }
        throw new RuntimeException("The decoder did not decode anything.");
    }

    private long encode() {
        long jTimestamp = timestamp();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        ByteBuffer[] inputBuffers = this.mEncoder.getInputBuffers();
        ByteBuffer[] outputBuffers = this.mEncoder.getOutputBuffers();
        long jTimestamp2 = 0;
        int i10 = 0;
        while (jTimestamp2 < 5000000) {
            int iDequeueInputBuffer = this.mEncoder.dequeueInputBuffer(50000L);
            if (iDequeueInputBuffer >= 0) {
                check(inputBuffers[iDequeueInputBuffer].capacity() >= this.mData.length, "The input buffer is not big enough.");
                inputBuffers[iDequeueInputBuffer].clear();
                ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
                byte[] bArr = this.mData;
                byteBuffer.put(bArr, 0, bArr.length);
                this.mEncoder.queueInputBuffer(iDequeueInputBuffer, 0, this.mData.length, timestamp(), 0);
            } else {
                Log.d(TAG, "No buffer available !", new Object[0]);
            }
            int iDequeueOutputBuffer = this.mEncoder.dequeueOutputBuffer(bufferInfo, 50000L);
            if (iDequeueOutputBuffer == -3) {
                outputBuffers = this.mEncoder.getOutputBuffers();
            } else if (iDequeueOutputBuffer >= 0) {
                this.mVideo[i10] = new byte[bufferInfo.size];
                outputBuffers[iDequeueOutputBuffer].clear();
                int i11 = i10 + 1;
                outputBuffers[iDequeueOutputBuffer].get(this.mVideo[i10], 0, bufferInfo.size);
                this.mEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if (i11 >= 50) {
                    flushMediaCodec(this.mEncoder);
                    return jTimestamp2;
                }
                i10 = i11;
            } else {
                continue;
            }
            jTimestamp2 = timestamp() - jTimestamp;
        }
        throw new RuntimeException("The encoder is too slow.");
    }

    private void encodeDecode() throws IOException {
        encode();
        try {
            configureDecoder();
            decode(true);
        } finally {
            releaseDecoder();
        }
    }

    private void flushMediaCodec(MediaCodec mediaCodec) {
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iDequeueOutputBuffer = 0;
        while (iDequeueOutputBuffer != -1) {
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 50000L);
            if (iDequeueOutputBuffer >= 0) {
                mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
            }
        }
    }

    private boolean hasPrefix(byte[] bArr) {
        return bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 1;
    }

    private void releaseDecoder() {
        MediaCodec mediaCodec = this.mDecoder;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (Exception unused) {
            }
            try {
                this.mDecoder.release();
            } catch (Exception unused2) {
            }
        }
    }

    private void releaseEncoder() {
        MediaCodec mediaCodec = this.mEncoder;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (Exception unused) {
            }
            try {
                this.mEncoder.release();
            } catch (Exception unused2) {
            }
        }
    }

    private void reset() {
        this.mNV21 = new NV21Convertor();
        this.mVideo = new byte[50][];
        this.mDecodedVideo = new byte[34][];
        this.mErrorLog = "";
        this.mPPS = null;
        this.mSPS = null;
    }

    private void saveTestResult(boolean z4) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mWidth);
        sb2.append("x");
        String strK = C0542c0.k(sb2, "-", this.mHeight);
        SharedPreferences.Editor editorEdit = this.mPreferences.edit();
        editorEdit.putBoolean(PREF_PREFIX + strK + "success", z4);
        if (z4) {
            editorEdit.putInt(Q.e(PREF_PREFIX, strK, "lastSdk"), Build.VERSION.SDK_INT);
            editorEdit.putInt(PREF_PREFIX + strK + "lastVersion", 4);
            editorEdit.putInt(W.h(new StringBuilder(PREF_PREFIX), strK, "sliceHeight"), this.mNV21.getSliceHeight());
            editorEdit.putInt(PREF_PREFIX + strK + "stride", this.mNV21.getStride());
            editorEdit.putInt(PREF_PREFIX + strK + "padding", this.mNV21.getYPadding());
            editorEdit.putBoolean(PREF_PREFIX + strK + "planar", this.mNV21.getPlanar());
            editorEdit.putBoolean(PREF_PREFIX + strK + "reversed", this.mNV21.getUVPanesReversed());
            editorEdit.putString(PREF_PREFIX + strK + "encoderName", this.mEncoderName);
            editorEdit.putInt(PREF_PREFIX + strK + "colorFormat", this.mEncoderColorFormat);
            editorEdit.putString(PREF_PREFIX + strK + "encoderName", this.mEncoderName);
            editorEdit.putString(PREF_PREFIX + strK + "pps", this.mB64PPS);
            editorEdit.putString(PREF_PREFIX + strK + "sps", this.mB64SPS);
        }
        editorEdit.apply();
    }

    private long searchSPSandPPS() {
        char c6;
        byte[] bArr;
        ByteBuffer[] inputBuffers = this.mEncoder.getInputBuffers();
        ByteBuffer[] outputBuffers = this.mEncoder.getOutputBuffers();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        byte[] bArr2 = new byte[128];
        long jTimestamp = timestamp();
        long jTimestamp2 = 0;
        int i10 = 4;
        int i11 = 4;
        while (true) {
            if (jTimestamp2 >= 3000000 || !(this.mSPS == null || this.mPPS == null)) {
                break;
            }
            byte[] bArr3 = bArr2;
            int iDequeueInputBuffer = this.mEncoder.dequeueInputBuffer(50000L);
            if (iDequeueInputBuffer >= 0) {
                check(inputBuffers[iDequeueInputBuffer].capacity() >= this.mData.length, "The input buffer is not big enough.");
                inputBuffers[iDequeueInputBuffer].clear();
                ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
                byte[] bArr4 = this.mData;
                byteBuffer.put(bArr4, 0, bArr4.length);
                this.mEncoder.queueInputBuffer(iDequeueInputBuffer, 0, this.mData.length, timestamp(), 0);
            } else {
                Log.e(TAG, "No buffer available !", new Object[0]);
            }
            int iDequeueOutputBuffer = this.mEncoder.dequeueOutputBuffer(bufferInfo, 50000L);
            if (iDequeueOutputBuffer == -2) {
                MediaFormat outputFormat = this.mEncoder.getOutputFormat();
                ByteBuffer byteBuffer2 = outputFormat.getByteBuffer("csd-0");
                ByteBuffer byteBuffer3 = outputFormat.getByteBuffer("csd-1");
                this.mSPS = new byte[byteBuffer2.capacity() - 4];
                byteBuffer2.position(4);
                byte[] bArr5 = this.mSPS;
                byteBuffer2.get(bArr5, 0, bArr5.length);
                this.mPPS = new byte[byteBuffer3.capacity() - 4];
                byteBuffer3.position(4);
                byte[] bArr6 = this.mPPS;
                byteBuffer3.get(bArr6, 0, bArr6.length);
                break;
            }
            if (iDequeueOutputBuffer == -3) {
                outputBuffers = this.mEncoder.getOutputBuffers();
            } else {
                if (iDequeueOutputBuffer >= 0) {
                    int i12 = bufferInfo.size;
                    c6 = 128;
                    if (i12 < 128) {
                        bArr = bArr3;
                        outputBuffers[iDequeueOutputBuffer].get(bArr, 0, i12);
                        if (i12 > 0 && bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 1) {
                            while (i10 < i12) {
                                while (true) {
                                    if (bArr[i10] == 0 && bArr[i10 + 1] == 0 && bArr[i10 + 2] == 0) {
                                        if (bArr[i10 + 3] == 1) {
                                            break;
                                        }
                                    }
                                    if (i10 + 3 >= i12) {
                                        break;
                                    }
                                    i10++;
                                }
                                if (i10 + 3 >= i12) {
                                    i10 = i12;
                                }
                                if ((bArr[i11] & 31) == 7) {
                                    int i13 = i10 - i11;
                                    byte[] bArr7 = new byte[i13];
                                    this.mSPS = bArr7;
                                    System.arraycopy(bArr, i11, bArr7, 0, i13);
                                } else {
                                    int i14 = i10 - i11;
                                    byte[] bArr8 = new byte[i14];
                                    this.mPPS = bArr8;
                                    System.arraycopy(bArr, i11, bArr8, 0, i14);
                                }
                                i11 = i10 + 4;
                                i10 = i11;
                            }
                        }
                    } else {
                        bArr = bArr3;
                    }
                    this.mEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                }
                jTimestamp2 = timestamp() - jTimestamp;
                bArr2 = bArr;
            }
            bArr = bArr3;
            c6 = 128;
            jTimestamp2 = timestamp() - jTimestamp;
            bArr2 = bArr;
        }
        check((this.mPPS == null || this.mSPS == null) ? false : true, "Could not determine the SPS & PPS.");
        byte[] bArr9 = this.mPPS;
        this.mB64PPS = Base64.encodeToString(bArr9, 0, bArr9.length, 2);
        byte[] bArr10 = this.mSPS;
        this.mB64SPS = Base64.encodeToString(bArr10, 0, bArr10.length, 2);
        return jTimestamp2;
    }

    private long timestamp() {
        return System.nanoTime() / 1000;
    }

    public String getB64PPS() {
        return this.mB64PPS;
    }

    public String getB64SPS() {
        return this.mB64SPS;
    }

    public int getEncoderColorFormat() {
        return this.mEncoderColorFormat;
    }

    public String getEncoderName() {
        return this.mEncoderName;
    }

    public String getErrorLog() {
        return this.mErrorLog;
    }

    public NV21Convertor getNV21Convertor() {
        return this.mNV21;
    }

    public static synchronized EncoderDebugger debug(SharedPreferences sharedPreferences, int i10, int i11) {
        EncoderDebugger encoderDebugger;
        encoderDebugger = new EncoderDebugger(sharedPreferences, i10, i11);
        encoderDebugger.debug();
        return encoderDebugger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    private void debug() {
        CodecManager.Codec[] codecArr;
        CodecManager.Codec[] codecArr2;
        int i10;
        CodecManager.Codec codec;
        boolean z4 = false;
        if (!checkTestNeeded()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.mWidth);
            sb2.append("x");
            String strK = C0542c0.k(sb2, "-", this.mHeight);
            if (this.mPreferences.getBoolean(PREF_PREFIX + strK + "success", false)) {
                this.mNV21.setSize(this.mWidth, this.mHeight);
                this.mNV21.setSliceHeight(this.mPreferences.getInt(PREF_PREFIX + strK + "sliceHeight", 0));
                this.mNV21.setStride(this.mPreferences.getInt(PREF_PREFIX + strK + "stride", 0));
                this.mNV21.setYPadding(this.mPreferences.getInt(PREF_PREFIX + strK + "padding", 0));
                this.mNV21.setPlanar(this.mPreferences.getBoolean(PREF_PREFIX + strK + "planar", false));
                this.mNV21.setColorPanesReversed(this.mPreferences.getBoolean(PREF_PREFIX + strK + "reversed", false));
                this.mEncoderName = this.mPreferences.getString(PREF_PREFIX + strK + "encoderName", "");
                this.mEncoderColorFormat = this.mPreferences.getInt(PREF_PREFIX + strK + "colorFormat", 0);
                this.mB64PPS = this.mPreferences.getString(PREF_PREFIX + strK + "pps", "");
                this.mB64SPS = this.mPreferences.getString(PREF_PREFIX + strK + "sps", "");
                return;
            }
            StringBuilder sb3 = new StringBuilder("Phone not supported with this resolution (");
            sb3.append(this.mWidth);
            sb3.append("x");
            throw new RuntimeException(C0542c0.k(sb3, ")", this.mHeight));
        }
        Log.d(TAG, ">>>> Testing the phone for resolution " + this.mWidth + "x" + this.mHeight, new Object[0]);
        CodecManager.Codec[] codecArrFindEncodersForMimeType = CodecManager.findEncodersForMimeType("video/avc");
        CodecManager.Codec[] codecArrFindDecodersForMimeType = CodecManager.findDecodersForMimeType("video/avc");
        int length = codecArrFindEncodersForMimeType.length;
        int length2 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            CodecManager.Codec codec2 = codecArrFindEncodersForMimeType[i11];
            if (codec2.isHardwareAccelerated) {
                length2 += codec2.formats.length;
            }
        }
        int length3 = codecArrFindEncodersForMimeType.length;
        int i12 = 0;
        int i13 = 1;
        while (i12 < length3) {
            CodecManager.Codec codec3 = codecArrFindEncodersForMimeType[i12];
            if (codec3.isHardwareAccelerated) {
                for (?? r13 = z4; r13 < codec3.formats.length; r13++) {
                    reset();
                    this.mEncoderName = codec3.name;
                    this.mEncoderColorFormat = codec3.formats[r13].intValue();
                    StringBuilder sb4 = new StringBuilder(">> Test ");
                    int i14 = i13 + 1;
                    sb4.append(i13);
                    sb4.append("/");
                    sb4.append(length2);
                    sb4.append(": ");
                    sb4.append(this.mEncoderName);
                    sb4.append(" with color format ");
                    sb4.append(this.mEncoderColorFormat);
                    sb4.append(" at ");
                    sb4.append(this.mWidth);
                    sb4.append("x");
                    sb4.append(this.mHeight);
                    Log.v(TAG, sb4.toString());
                    this.mNV21.setSize(this.mWidth, this.mHeight);
                    this.mNV21.setSliceHeight(this.mHeight);
                    this.mNV21.setStride(this.mWidth);
                    this.mNV21.setYPadding(0);
                    this.mNV21.setEncoderColorFormat(this.mEncoderColorFormat);
                    createTestImage();
                    this.mData = this.mNV21.convert(this.mInitialImage);
                    try {
                        try {
                            configureEncoder();
                            searchSPSandPPS();
                            Log.v(TAG, "SPS and PPS in b64: SPS=" + this.mB64SPS + ", PPS=" + this.mB64PPS);
                            encode();
                            int i15 = 0;
                            boolean z7 = false;
                            while (i15 < codecArrFindDecodersForMimeType.length && !z7) {
                                codecArr = codecArrFindEncodersForMimeType;
                                int i16 = 0;
                                while (true) {
                                    try {
                                        codec = codecArrFindDecodersForMimeType[i15];
                                        codecArr2 = codecArrFindDecodersForMimeType;
                                    } catch (Exception e) {
                                        e = e;
                                        codecArr2 = codecArrFindDecodersForMimeType;
                                        i10 = length3;
                                        String string = new StringWriter().toString();
                                        String str = "Encoder " + this.mEncoderName + " cannot be used with color format " + this.mEncoderColorFormat;
                                        Log.e(TAG, str, e);
                                        this.mErrorLog += str + "\n" + string;
                                        releaseEncoder();
                                        i13 = i14;
                                        codecArrFindEncodersForMimeType = codecArr;
                                        codecArrFindDecodersForMimeType = codecArr2;
                                        length3 = i10;
                                    }
                                    try {
                                        Integer[] numArr = codec.formats;
                                        i10 = length3;
                                        try {
                                            if (i16 >= numArr.length || z7) {
                                                break;
                                            }
                                            this.mDecoderName = codec.name;
                                            this.mDecoderColorFormat = numArr[i16].intValue();
                                            try {
                                                configureDecoder();
                                                try {
                                                    decode(true);
                                                    Log.d(TAG, this.mDecoderName + " successfully decoded the NALs (color format " + this.mDecoderColorFormat + ")", new Object[0]);
                                                    z7 = true;
                                                } catch (Exception unused) {
                                                    Log.e(TAG, this.mDecoderName + " failed to decode the NALs", new Object[0]);
                                                } finally {
                                                    releaseDecoder();
                                                }
                                                i16++;
                                                codecArrFindDecodersForMimeType = codecArr2;
                                                length3 = i10;
                                            } catch (Exception unused2) {
                                                Log.d(TAG, this.mDecoderName + " can't be used with " + this.mDecoderColorFormat + " at " + this.mWidth + "x" + this.mHeight, new Object[0]);
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            String string2 = new StringWriter().toString();
                                            String str2 = "Encoder " + this.mEncoderName + " cannot be used with color format " + this.mEncoderColorFormat;
                                            Log.e(TAG, str2, e);
                                            this.mErrorLog += str2 + "\n" + string2;
                                            releaseEncoder();
                                            i13 = i14;
                                            codecArrFindEncodersForMimeType = codecArr;
                                            codecArrFindDecodersForMimeType = codecArr2;
                                            length3 = i10;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        i10 = length3;
                                        String string22 = new StringWriter().toString();
                                        String str22 = "Encoder " + this.mEncoderName + " cannot be used with color format " + this.mEncoderColorFormat;
                                        Log.e(TAG, str22, e);
                                        this.mErrorLog += str22 + "\n" + string22;
                                        releaseEncoder();
                                        i13 = i14;
                                        codecArrFindEncodersForMimeType = codecArr;
                                        codecArrFindDecodersForMimeType = codecArr2;
                                        length3 = i10;
                                    }
                                }
                                i15++;
                                codecArrFindEncodersForMimeType = codecArr;
                                codecArrFindDecodersForMimeType = codecArr2;
                                length3 = i10;
                            }
                            codecArr = codecArrFindEncodersForMimeType;
                            codecArr2 = codecArrFindDecodersForMimeType;
                            i10 = length3;
                            try {
                                if (z7) {
                                    compareLumaPanes();
                                    int iCheckPaddingNeeded = checkPaddingNeeded();
                                    if (iCheckPaddingNeeded > 0) {
                                        if (iCheckPaddingNeeded < 4096) {
                                            Log.d(TAG, "Some padding is needed: " + iCheckPaddingNeeded, new Object[0]);
                                            this.mNV21.setYPadding(iCheckPaddingNeeded);
                                            createTestImage();
                                            this.mData = this.mNV21.convert(this.mInitialImage);
                                            encodeDecode();
                                        } else {
                                            throw new RuntimeException("It is likely that sliceHeight!=height");
                                        }
                                    }
                                    createTestImage();
                                    if (!compareChromaPanes(false)) {
                                        if (compareChromaPanes(true)) {
                                            this.mNV21.setColorPanesReversed(true);
                                            Log.d(TAG, "U and V pane are reversed", new Object[0]);
                                        } else {
                                            throw new RuntimeException("Incorrect U or V pane...");
                                        }
                                    }
                                    saveTestResult(true);
                                    Log.v(TAG, "The encoder " + this.mEncoderName + " is usable with resolution " + this.mWidth + "x" + this.mHeight);
                                    return;
                                }
                                throw new RuntimeException("Failed to decode NALs from the encoder.");
                            } catch (Exception e7) {
                                e = e7;
                                String string222 = new StringWriter().toString();
                                String str222 = "Encoder " + this.mEncoderName + " cannot be used with color format " + this.mEncoderColorFormat;
                                Log.e(TAG, str222, e);
                                this.mErrorLog += str222 + "\n" + string222;
                                releaseEncoder();
                                i13 = i14;
                                codecArrFindEncodersForMimeType = codecArr;
                                codecArrFindDecodersForMimeType = codecArr2;
                                length3 = i10;
                            }
                        } finally {
                            releaseEncoder();
                        }
                    } catch (Exception e10) {
                        e = e10;
                        codecArr = codecArrFindEncodersForMimeType;
                    }
                }
            }
            i12++;
            codecArrFindEncodersForMimeType = codecArrFindEncodersForMimeType;
            codecArrFindDecodersForMimeType = codecArrFindDecodersForMimeType;
            length3 = length3;
            z4 = false;
        }
        saveTestResult(z4);
        throw new RuntimeException("No usable encoder were found on the phone for resolution " + this.mWidth + "x" + this.mHeight);
    }
}
