package ob;

import A.N2;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import ob.b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends b {
    public final ExecutorService b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f27177c;

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ServerSocket f27178a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public PrintWriter f27179c;
        public BufferedInputStream d;
        public Socket e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ByteArrayOutputStream f27180f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final InetAddress f27181g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f27183i = false;
        public final Object b = new Object();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f27182h = 5000;

        public a(InetAddress inetAddress) {
            this.f27181g = inetAddress;
        }

        public final void a() {
            try {
                synchronized (this.b) {
                    try {
                        this.f27183i = true;
                        BufferedInputStream bufferedInputStream = this.d;
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                            this.d = null;
                        }
                        Socket socket = this.e;
                        if (socket != null) {
                            socket.close();
                            this.e = null;
                        }
                        PrintWriter printWriter = this.f27179c;
                        if (printWriter != null) {
                            printWriter.flush();
                            this.f27179c.close();
                            this.f27179c = null;
                        }
                        ByteArrayOutputStream byteArrayOutputStream = this.f27180f;
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.flush();
                            this.f27180f.close();
                            this.f27180f = null;
                        }
                        ServerSocket serverSocket = this.f27178a;
                        if (serverSocket != null) {
                            serverSocket.close();
                            this.f27178a = null;
                        }
                        b.a aVar = f.this.f27165a;
                        if (aVar != null) {
                            aVar.e();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (IOException e) {
                f.this.d("Failed to close rawSocket: " + e.getMessage());
            }
        }

        public final void b(BufferedInputStream bufferedInputStream) throws n, IOException {
            synchronized (this.b) {
                try {
                } catch (Throwable th2) {
                    throw th2;
                }
                if (bufferedInputStream == null) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                f.this.getClass();
                int iC = b.c(bufferedInputStream);
                if (iC == 1) {
                    f.this.getClass();
                    int iC2 = b.c(bufferedInputStream);
                    String str = null;
                    if (iC2 != 0 && iC2 < 4096 && iC2 >= 0) {
                        byte[] bArr = new byte[iC2];
                        if (bufferedInputStream.read(bArr) == -1) {
                            boolean z4 = t.f27213a;
                            Log.println(5, "FileChannel", "readFileName -1");
                        }
                        str = new String(bArr);
                    }
                    if (str == null) {
                        bufferedInputStream.close();
                        JSONObject jSONObject = new JSONObject();
                        f.this.getClass();
                        try {
                            jSONObject.put("type", (Object) 1);
                            c(jSONObject.toString());
                            throw new n("read file name error");
                        } catch (JSONException e) {
                            throw new s(e.toString());
                        }
                    }
                    f.this.getClass();
                    int iC3 = b.c(bufferedInputStream);
                    f.this.getClass();
                    int iC4 = b.c(bufferedInputStream);
                    boolean z7 = t.f27213a;
                    Log.println(3, "FileChannelServer", "receive: fileName = " + str + ",mimeType = " + iC3 + ",fileSize = " + iC4);
                    this.f27180f = new ByteArrayOutputStream();
                    byte[] bArr2 = new byte[4096];
                    long j10 = 0;
                    while (true) {
                        int i10 = bufferedInputStream.read(bArr2);
                        if (i10 == -1) {
                            break;
                        }
                        this.f27180f.write(bArr2, 0, i10);
                        j10 += (long) i10;
                        long j11 = iC4;
                        if (j10 >= j11) {
                            break;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (jCurrentTimeMillis2 - jCurrentTimeMillis > 200) {
                            Log.println(3, "FileChannelServer", "receive: " + b.a(j10) + "\\/" + b.a(j11));
                            jCurrentTimeMillis = jCurrentTimeMillis2;
                        }
                    }
                    byte[] byteArray = this.f27180f.toByteArray();
                    Log.println(3, "FileChannelServer", "receive: success");
                    f.this.f27165a.d(iC3, str, byteArray);
                    ByteArrayOutputStream byteArrayOutputStream = this.f27180f;
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    f.this.getClass();
                    try {
                        jSONObject2.put("type", (Object) 2);
                        c(jSONObject2.toString());
                    } catch (JSONException e2) {
                        throw new s(e2.toString());
                    }
                    throw th2;
                }
                boolean z10 = t.f27213a;
                Log.println(3, "FileChannelServer", "receive: version = " + iC);
                bufferedInputStream.close();
                JSONObject jSONObject3 = new JSONObject();
                f.this.getClass();
                try {
                    jSONObject3.put("type", (Object) 1);
                    c(jSONObject3.toString());
                } catch (JSONException e4) {
                    throw new s(e4.toString());
                }
            }
        }

        public final void c(String str) {
            a aVar = f.this.f27177c;
            if (aVar != null) {
                aVar.getClass();
                boolean z4 = t.f27213a;
                Log.println(3, "FileChannelServer", "Send: " + str);
                synchronized (aVar.b) {
                    try {
                        PrintWriter printWriter = aVar.f27179c;
                        if (printWriter == null) {
                            f.this.d("Sending data on closed socket.");
                        } else {
                            printWriter.write(str + "\n");
                            aVar.f27179c.flush();
                        }
                    } finally {
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            int i10 = 0;
            this.f27183i = false;
            try {
                Log.println(3, "FileChannelServer", t.a("Listening on [" + this.f27181g.getHostAddress() + "]:" + this.f27182h));
                synchronized (this.b) {
                    ServerSocket serverSocket = new ServerSocket();
                    this.f27178a = serverSocket;
                    serverSocket.setReuseAddress(true);
                    this.f27178a.setReceiveBufferSize(1048576);
                    this.f27178a.bind(new InetSocketAddress(this.f27182h));
                    this.e = this.f27178a.accept();
                    this.f27179c = new PrintWriter((Writer) new OutputStreamWriter(this.e.getOutputStream(), StandardCharsets.UTF_8), true);
                    this.d = new BufferedInputStream(this.e.getInputStream());
                }
            } catch (IOException e) {
                f.this.d("Failed to create server socket: " + e.getMessage());
            }
            ExecutorService executorService = f.this.b;
            if (executorService != null && !executorService.isShutdown() && !f.this.b.isTerminated()) {
                f.this.b.execute(new e(this, i10));
            }
            while (!Thread.interrupted() && !this.f27183i) {
                try {
                    String str = "receiveBufferSize = " + this.f27178a.getReceiveBufferSize();
                    boolean z4 = t.f27213a;
                    Log.println(3, "FileChannelServer", str);
                    b(this.d);
                } catch (IOException | n e2) {
                    f.this.d("receive thread error: " + e2.getMessage());
                    Thread.currentThread().interrupt();
                }
            }
            boolean z7 = t.f27213a;
            Log.println(3, "FileChannelServer", "FileChannelServer thread exiting...");
            a();
        }
    }

    public f(h hVar) {
        this.f27165a = hVar;
        try {
            a aVar = new a(InetAddress.getByName("0.0.0.0"));
            this.f27177c = aVar;
            aVar.start();
        } catch (UnknownHostException unused) {
            d("Invalid IP address.");
        }
    }

    public final void d(String str) {
        String strG = N2.g("TCP Error: ", str);
        boolean z4 = t.f27213a;
        Log.println(5, "FileChannelServer", strG);
        b.a aVar = this.f27165a;
        if (aVar != null) {
            aVar.a(str);
        }
    }
}
