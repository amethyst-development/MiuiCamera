package ob;

import A.H1;
import A.N2;
import A.RunnableC0650y;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import ob.b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends b {
    public final LinkedBlockingQueue<u> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f27168c;
    public a d;
    public final AtomicBoolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f27169f;

    public class a extends Thread {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public BufferedReader f27171c;
        public Socket d;
        public final InetAddress e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public OutputStream f27172f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public BufferedOutputStream f27173g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f27174h = false;
        public final Object b = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27170a = 5000;

        public a(InetAddress inetAddress) {
            this.e = inetAddress;
        }

        public final void a() {
            try {
                synchronized (this.b) {
                    try {
                        this.f27174h = true;
                        Socket socket = this.d;
                        if (socket != null) {
                            socket.close();
                            this.d = null;
                        }
                        BufferedReader bufferedReader = this.f27171c;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                            this.f27171c = null;
                        }
                        OutputStream outputStream = this.f27172f;
                        if (outputStream != null) {
                            outputStream.flush();
                            this.f27172f.close();
                            this.f27172f = null;
                        }
                        b.a aVar = d.this.f27165a;
                        if (aVar != null) {
                            aVar.e();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (IOException e) {
                d.this.d("Failed to close rawSocket: " + e.getMessage());
            }
        }

        public final void b(int i10) {
            if (i10 == 1) {
                boolean z4 = t.f27213a;
                Log.println(3, "FileChannelClient", "handleRevFailed");
                Socket socket = this.d;
                if (socket != null) {
                    try {
                        socket.shutdownOutput();
                        return;
                    } catch (IOException e) {
                        Log.println(3, "FileChannelClient", "handleRevFailed: " + e);
                        return;
                    }
                }
                return;
            }
            if (i10 != 2) {
                return;
            }
            boolean z7 = t.f27213a;
            Log.println(3, "FileChannelClient", "handleRevSuccess");
            d dVar = d.this;
            ExecutorService executorService = dVar.f27168c;
            if (executorService == null || executorService.isShutdown()) {
                return;
            }
            ExecutorService executorService2 = dVar.f27168c;
            if (executorService2.isTerminated()) {
                return;
            }
            executorService2.execute(new RunnableC0650y(this, 29));
        }

        public final void c(BufferedReader bufferedReader) throws IOException {
            String line;
            int iOptInt;
            if (bufferedReader == null) {
                throw new IOException("BufferedReader is null");
            }
            synchronized (this.b) {
                try {
                    line = bufferedReader.readLine();
                } catch (IOException e) {
                    if (this.d == null) {
                        boolean z4 = t.f27213a;
                        Log.println(3, "FileChannelClient", "run: this is expected");
                    }
                    d.this.d("Failed to read from rawSocket: " + e.getMessage());
                    line = null;
                }
                if (line == null) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(line);
                    String strConcat = "receive : ".concat(line);
                    boolean z7 = t.f27213a;
                    Log.println(3, "FileChannelClient", strConcat);
                    iOptInt = jSONObject.optInt("type");
                } catch (JSONException e2) {
                    d.this.d("TCP message JSON parsing error: " + e2);
                    iOptInt = -1;
                }
                b(iOptInt);
            }
        }

        public final void d(FileInputStream fileInputStream, String str, int i10, long j10) throws IOException {
            int i11;
            String str2;
            d dVar = d.this;
            int i12 = 3;
            String str3 = "FileChannelClient";
            if (dVar.e.get()) {
                boolean z4 = t.f27213a;
                Log.println(3, "FileChannelClient", "send: file is sending");
                return;
            }
            boolean z7 = t.f27213a;
            Log.println(3, "FileChannelClient", "send: E ");
            AtomicBoolean atomicBoolean = dVar.e;
            atomicBoolean.set(true);
            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
            this.f27173g.write(b.b(1));
            byte[] bytes = str.getBytes();
            this.f27173g.write(b.b(bytes.length));
            this.f27173g.write(bytes);
            this.f27173g.write(b.b(i10 != 1 ? 0 : 1));
            this.f27173g.write(b.b((int) j10));
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArr = new byte[4096];
            long j11 = 0;
            while (true) {
                int i13 = bufferedInputStream.read(bArr);
                if (i13 == -1) {
                    i11 = i12;
                    str2 = str3;
                    break;
                }
                this.f27173g.write(bArr, 0, i13);
                String str4 = str3;
                j11 += (long) i13;
                if (j11 >= j10) {
                    str2 = str4;
                    i11 = 3;
                    break;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 - jCurrentTimeMillis > 200) {
                    Log.println(3, str4, "send file : " + b.a(j11) + "\\/" + b.a(j10));
                    str3 = str4;
                    jCurrentTimeMillis = jCurrentTimeMillis2;
                    i12 = 3;
                } else {
                    i12 = 3;
                    str3 = str4;
                }
            }
            Log.println(i11, str2, "send: success");
            this.f27173g.flush();
            this.f27172f.flush();
            fileInputStream.close();
            bufferedInputStream.close();
            atomicBoolean.set(false);
            Log.println(3, str2, "send: X ");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            this.f27174h = false;
            try {
                synchronized (this.b) {
                    Socket socket = new Socket(this.e, this.f27170a);
                    this.d = socket;
                    socket.setTcpNoDelay(true);
                    this.d.setSendBufferSize(1048576);
                    this.f27171c = new BufferedReader(new InputStreamReader(this.d.getInputStream(), StandardCharsets.UTF_8));
                    this.f27172f = this.d.getOutputStream();
                    this.f27173g = new BufferedOutputStream(this.f27172f);
                }
            } catch (IOException e) {
                d.this.d("Failed to create server socket: " + e.getMessage());
            }
            ExecutorService executorService = d.this.f27168c;
            if (executorService != null && !executorService.isShutdown() && !d.this.f27168c.isTerminated()) {
                d.this.f27168c.execute(new H1(this, 22));
            }
            while (!Thread.interrupted() && !this.f27174h) {
                try {
                    String str = "receiveBufferSize = " + this.d.getReceiveBufferSize();
                    boolean z4 = t.f27213a;
                    Log.println(3, "FileChannelClient", str);
                    c(this.f27171c);
                } catch (IOException e2) {
                    d.this.d(e2.getMessage());
                    Thread.currentThread().interrupt();
                }
            }
            boolean z7 = t.f27213a;
            Log.println(3, "FileChannelClient", "FileChannelServer thread exiting...");
            a();
        }
    }

    public d(i iVar, String str) {
        this.f27165a = iVar;
        this.f27168c = Executors.newSingleThreadExecutor();
        this.b = new LinkedBlockingQueue<>(3);
        this.e = new AtomicBoolean(false);
        this.f27169f = new AtomicBoolean(false);
        try {
            a aVar = new a(InetAddress.getByName(str));
            this.d = aVar;
            aVar.start();
        } catch (UnknownHostException unused) {
            d("Invalid IP address.");
        }
    }

    public final void d(String str) {
        String strG = N2.g("TCP Error: ", str);
        boolean z4 = t.f27213a;
        Log.println(5, "FileChannelClient", strG);
        b.a aVar = this.f27165a;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    public final void e(FileInputStream fileInputStream, String str, int i10, long j10) {
        try {
            boolean z4 = t.f27213a;
            Log.println(3, "FileChannelClient", "sendFile: fileName = " + str + ",mimeType = " + i10 + ",fileSize = " + j10);
            this.d.d(fileInputStream, str, i10, j10);
        } catch (IOException e) {
            d("sendFile: " + e.getMessage());
        }
    }

    public final void f(Context context, Uri uri, String str, int i10) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                e(fileInputStream, str, i10, parcelFileDescriptorOpenFileDescriptor.getStatSize());
                fileInputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
            } else {
                boolean z4 = t.f27213a;
                Log.println(3, "FileChannelClient", "sendFileUri: openFileDescriptor failed");
            }
        } catch (IOException e) {
            boolean z7 = t.f27213a;
            Log.println(3, "FileChannelClient", "sendFileUri: " + e);
        }
    }
}
