package ob;

import A.I;
import A.N2;
import A.W;
import A.X;
import android.util.Base64;
import android.util.Log;
import dc.RunnableC2236a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public static final String d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f27204a;
    public final C3107a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f27205c;

    public abstract class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f27206a = new Object();
        public PrintWriter b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Socket f27207c;

        public a() {
        }

        public abstract Socket a();

        public void b() {
            try {
                synchronized (this.f27206a) {
                    try {
                        Socket socket = this.f27207c;
                        if (socket != null) {
                            socket.close();
                            this.f27207c = null;
                            this.b = null;
                            ExecutorService executorService = r.this.f27204a;
                            if (executorService != null && !executorService.isShutdown() && !r.this.f27204a.isTerminated()) {
                                r rVar = r.this;
                                rVar.f27204a.execute(new RunnableC2236a(rVar.b, 5));
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (IOException e) {
                r rVar2 = r.this;
                String strH = X.h(e, new StringBuilder("Failed to close rawSocket: "));
                String str = r.d;
                rVar2.a(strH);
            }
        }

        public abstract boolean c();

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            String str = r.d;
            boolean z4 = t.f27213a;
            Log.println(3, str, "Listening thread started...");
            Socket socketA = a();
            Log.println(3, str, "TCP connection established.");
            synchronized (this.f27206a) {
                try {
                    if (this.f27207c != null) {
                        Log.println(6, str, "Socket already existed and will be replaced.");
                    }
                    this.f27207c = socketA;
                    if (socketA == null) {
                        return;
                    }
                    try {
                        OutputStream outputStream = this.f27207c.getOutputStream();
                        Charset charset = StandardCharsets.UTF_8;
                        this.b = new PrintWriter((Writer) new OutputStreamWriter(outputStream, charset), true);
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f27207c.getInputStream(), charset));
                        Log.println(3, str, "Execute onTCPConnected");
                        if (!r.this.f27204a.isShutdown()) {
                            r.this.f27204a.execute(new com.xiaomi.microfilm.vlog.vv.s(this, 8));
                        }
                        while (!Thread.interrupted()) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null || line.length() < 2) {
                                    break;
                                }
                                String strSubstring = line.substring(0, 2);
                                try {
                                    String str2 = new String(Base64.decode(line.substring(2), 2));
                                    if (!r.this.f27204a.isShutdown() && !r.this.f27204a.isTerminated()) {
                                        r.this.f27204a.execute(new I(4, this, strSubstring, str2));
                                    }
                                } catch (Exception e) {
                                    com.android.camera.log.Log.w(r.d, W.d(e, "run: "), new Object[0]);
                                }
                            } catch (IOException e2) {
                                synchronized (this.f27206a) {
                                    try {
                                        if (this.f27207c == null) {
                                            Log.println(3, r.d, "run: this is expected");
                                        } else {
                                            r.this.a("Failed to read from rawSocket: " + e2.getMessage());
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                        Log.println(3, r.d, "Receiving thread exiting...");
                        b();
                    } catch (IOException e4) {
                        r.this.a("Failed to open IO on rawSocket: " + e4.getMessage());
                    }
                } finally {
                }
            }
        }
    }

    public class b extends a {
        public final InetAddress e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f27208f;

        public b(InetAddress inetAddress) {
            super();
            this.e = inetAddress;
            this.f27208f = 8888;
        }

        @Override // ob.r.a
        public final Socket a() {
            String str = r.d;
            StringBuilder sb2 = new StringBuilder("Connecting to [");
            InetAddress inetAddress = this.e;
            sb2.append(t.a(inetAddress.getHostAddress()));
            sb2.append("]:");
            int i10 = this.f27208f;
            sb2.append(t.a(Integer.valueOf(i10)));
            Log.println(3, str, sb2.toString());
            try {
                Socket socket = new Socket(inetAddress, i10);
                socket.setTcpNoDelay(true);
                return socket;
            } catch (IOException e) {
                r.this.a(X.h(e, new StringBuilder("Failed to connect: ")));
                return null;
            }
        }

        @Override // ob.r.a
        public final boolean c() {
            return false;
        }
    }

    public class c extends a {
        public ServerSocket e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final InetAddress f27210f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f27211g;

        public c(InetAddress inetAddress) {
            super();
            this.f27210f = inetAddress;
            this.f27211g = 8888;
        }

        @Override // ob.r.a
        public final Socket a() {
            ServerSocket serverSocket;
            IOException e;
            Log.println(3, r.d, t.a("Listening on [" + this.f27210f.getHostAddress() + "]:" + this.f27211g));
            int i10 = 0;
            ServerSocket serverSocket2 = null;
            while (true) {
                if (i10 >= 10) {
                    break;
                }
                try {
                    serverSocket = new ServerSocket();
                } catch (IOException e2) {
                    serverSocket = serverSocket2;
                    e = e2;
                }
                try {
                    serverSocket.setReuseAddress(true);
                    serverSocket.bind(new InetSocketAddress(this.f27211g));
                    serverSocket2 = serverSocket;
                    break;
                } catch (IOException e4) {
                    e = e4;
                    com.android.camera.log.Log.d(r.d, X.h(e, new StringBuilder("connect: ")), new Object[0]);
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                    i10++;
                    serverSocket2 = serverSocket;
                }
                i10++;
                serverSocket2 = serverSocket;
            }
            if (serverSocket2 == null) {
                r.this.a("Failed to create server socket: retry 10 times");
                return null;
            }
            synchronized (this.f27206a) {
                try {
                    if (this.e != null) {
                        Log.println(6, r.d, "Server rawSocket was already listening and new will be opened.");
                    }
                    this.e = serverSocket2;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            try {
                return serverSocket2.accept();
            } catch (IOException e7) {
                r.this.a("Failed to receive connection: " + e7.getMessage());
                return null;
            }
        }

        @Override // ob.r.a
        public final void b() {
            com.android.camera.log.Log.d(r.d, "TCPSocketServer disconnect", new Object[0]);
            try {
                synchronized (this.f27206a) {
                    try {
                        ServerSocket serverSocket = this.e;
                        if (serverSocket != null) {
                            serverSocket.close();
                            this.e = null;
                        }
                    } finally {
                    }
                }
            } catch (IOException e) {
                r.this.a("Failed to close server socket: " + e.getMessage());
            }
            super.b();
        }

        @Override // ob.r.a
        public final boolean c() {
            return true;
        }
    }

    static {
        boolean z4 = t.f27213a;
        d = "CAM_TCP_TCPChannelClient";
    }

    public r(ExecutorService executorService, C3107a c3107a, String str) {
        this.f27204a = executorService;
        this.b = c3107a;
        try {
            InetAddress byName = InetAddress.getByName(str);
            if (byName.isAnyLocalAddress()) {
                this.f27205c = new c(byName);
            } else {
                this.f27205c = new b(byName);
            }
            this.f27205c.start();
        } catch (UnknownHostException unused) {
            a("Invalid IP address.");
        }
    }

    public final void a(String str) {
        String strG = N2.g("TCP Error: ", str);
        boolean z4 = t.f27213a;
        Log.println(3, d, strG);
        this.b.d("TCP connection error: " + str);
    }
}
