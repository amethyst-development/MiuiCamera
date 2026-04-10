package Qc;

import A.C0644w3;
import A.RunnableC0645x;
import A.X;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.audio.AacUtil;
import com.xiaomi.milab.videosdk.AudioExtraction;
import com.xiaomi.milab.videosdk.interfaces.AudioExtractCallback;
import com.xiaomi.milive.data.MusicItem;
import hf.C2712j;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.nio.channels.Channel;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioExtraction f8043a;
    public CountDownLatch b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ConcurrentHashMap<String, double[]> f8044c;
    public C0093a d;

    /* JADX INFO: renamed from: Qc.a$a, reason: collision with other inner class name */
    public class C0093a implements AudioExtractCallback {
        public C0093a() {
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.AudioExtractCallback
        public final void onExtractFinished() {
            a aVar = a.this;
            aVar.getClass();
            CountDownLatch countDownLatch = aVar.b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
                Log.d("AudioExtractor", "onExtractFinished: ", new Object[0]);
            }
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.AudioExtractCallback
        public final void onExtractProgress(int i10) {
            Log.d("AudioExtractor", C0644w3.i("onExtractProgress:i ", i10), new Object[0]);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8046a;

        static {
            a aVar = new a();
            aVar.f8044c = new ConcurrentHashMap<>();
            aVar.d = aVar.new C0093a();
            f8046a = aVar;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, CONSTRUCTOR, INVOKE, CONST, NEW_ARRAY, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    public final double[] a(MusicItem musicItem) throws InterruptedException {
        double[] dArr;
        FileInputStream fileInputStream;
        double[] dArr2;
        double[] dArr3;
        int i10 = 0;
        Log.d("AudioExtractor", "generatePcmInfo: begin", new Object[0]);
        this.b = new CountDownLatch(1);
        String str = Oc.a.f6185f;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        sbG.append(Xb.t.d("temp", musicItem.getFormat()));
        String path = sbG.toString();
        String musicPath = musicItem.getMusicPath();
        File file2 = new File(path);
        if (file2.exists()) {
            C2712j.I(file2);
        }
        this.f8043a.setInputFile(musicPath);
        this.f8043a.setOutputFile(path, 1, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND);
        this.f8043a.extract();
        this.b.await();
        if (TextUtils.isEmpty(path)) {
            Xb.t.b(path);
            return new double[0];
        }
        kotlin.jvm.internal.l.f(path, "path");
        Channel channel = null;
        try {
            try {
                fileInputStream = new FileInputStream(new File(path));
            } finally {
            }
        } catch (Exception e) {
            Log.e("AudioExtractor", "getPcmInfo error: " + e.getMessage(), new Object[0]);
            double[] dArr4 = new double[0];
            if (0 != 0) {
                try {
                    channel.close();
                } catch (IOException e2) {
                    Log.e("AudioExtractor", X.h(e2, new StringBuilder("readableByteChannel close error ")), new Object[0]);
                }
            }
            dArr = dArr4;
        }
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(fileInputStream.available());
            ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(fileInputStream);
            readableByteChannelNewChannel.read(byteBufferAllocate);
            byteBufferAllocate.rewind();
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            ShortBuffer shortBufferAsShortBuffer = byteBufferAllocate.asShortBuffer();
            int iRemaining = (shortBufferAsShortBuffer.remaining() / 100) + 1;
            double[] dArr5 = new double[iRemaining];
            int i11 = 0;
            while (true) {
                if (i11 >= iRemaining) {
                    dArr2 = dArr5;
                    break;
                }
                double dLog10 = 0.0d;
                int i12 = i10;
                int i13 = i12;
                while (i12 < 100) {
                    if (shortBufferAsShortBuffer.hasRemaining()) {
                        dArr3 = dArr5;
                        double d = shortBufferAsShortBuffer.get();
                        if (d >= 1.0d) {
                            dLog10 += Math.log10(d) * 20.0d;
                        }
                        i13++;
                    } else {
                        dArr3 = dArr5;
                    }
                    i12++;
                    dArr5 = dArr3;
                }
                dArr2 = dArr5;
                if (i13 == 0) {
                    break;
                }
                dArr2[i11] = dLog10 / ((double) i13);
                i11++;
                dArr5 = dArr2;
                i10 = 0;
            }
            dArr = new double[iRemaining];
            for (int i14 = 0; i14 < iRemaining; i14++) {
                dArr[i14] = dArr2[i14] / 96.0d;
            }
            fileInputStream.close();
            try {
                readableByteChannelNewChannel.close();
            } catch (IOException e4) {
                Log.e("AudioExtractor", X.h(e4, new StringBuilder("readableByteChannel close error ")), new Object[0]);
            }
            this.f8044c.put(musicItem.getName(), dArr);
            Bg.l.u(Schedulers.io(), new RunnableC0645x(2, this, dArr, musicItem));
            Log.d("AudioExtractor", "generatePcmInfo: end", new Object[0]);
            return dArr;
        } finally {
        }
    }
}
