.class public Lc/c/a/p3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/RemoteActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/RemoteActivity;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    const-string v0, "127.0.0.1"

    const-wide/16 v1, 0x1f4

    :try_start_0
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V

    new-instance v1, Ljava/net/Socket;

    const/16 v2, 0x138d

    invoke-direct {v1, v0, v2}, Ljava/net/Socket;-><init>(Ljava/lang/String;I)V

    iget-object v3, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    invoke-virtual {v1}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    move-result-object v1

    .line 1
    iput-object v1, v3, Lcom/didjdk/adbhelper/RemoteActivity;->H:Ljava/io/InputStream;

    .line 2
    iget-object v1, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 3
    iget-object v1, v1, Lcom/didjdk/adbhelper/RemoteActivity;->H:Ljava/io/InputStream;

    const/4 v3, 0x1

    new-array v4, v3, [B

    .line 4
    invoke-virtual {v1, v4}, Ljava/io/InputStream;->read([B)I

    new-instance v1, Ljava/net/Socket;

    invoke-direct {v1, v0, v2}, Ljava/net/Socket;-><init>(Ljava/lang/String;I)V

    iget-object v0, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    invoke-virtual {v1}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v1

    .line 5
    iput-object v1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->I:Ljava/io/OutputStream;

    .line 6
    iget-object v0, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    new-instance v1, Lc/c/a/y3/j/a;

    .line 7
    iget-object v2, v0, Lcom/didjdk/adbhelper/RemoteActivity;->I:Ljava/io/OutputStream;

    .line 8
    invoke-direct {v1, v2}, Lc/c/a/y3/j/a;-><init>(Ljava/io/OutputStream;)V

    .line 9
    iput-object v1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->J:Lc/c/a/y3/j/a;

    .line 10
    iget-object v0, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    iget-boolean v1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->x:Z

    if-eqz v1, :cond_0

    .line 11
    iget-object v0, v0, Lcom/didjdk/adbhelper/RemoteActivity;->J:Lc/c/a/y3/j/a;

    .line 12
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x2

    new-array v1, v1, [B

    const/16 v2, 0xa

    const/4 v4, 0x0

    aput-byte v2, v1, v4

    int-to-byte v2, v4

    aput-byte v2, v1, v3

    invoke-virtual {v0, v1}, Lc/c/a/y3/j/a;->a([B)V

    .line 13
    :cond_0
    iget-object v0, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 14
    iget-object v1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->R:Lcom/didjdk/adbhelper/view/ControlView;

    .line 15
    iget-object v0, v0, Lcom/didjdk/adbhelper/RemoteActivity;->J:Lc/c/a/y3/j/a;

    .line 16
    invoke-virtual {v1, v0}, Lcom/didjdk/adbhelper/view/ControlView;->setMessageSender(Lc/c/a/y3/j/a;)V

    const/16 v0, 0x40

    new-array v0, v0, [B

    iget-object v1, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 17
    iget-object v1, v1, Lcom/didjdk/adbhelper/RemoteActivity;->H:Ljava/io/InputStream;

    .line 18
    invoke-virtual {v1, v0}, Ljava/io/InputStream;->read([B)I

    const/4 v0, 0x4

    new-array v0, v0, [B

    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v1

    iget-object v2, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 19
    iget-object v2, v2, Lcom/didjdk/adbhelper/RemoteActivity;->H:Ljava/io/InputStream;

    .line 20
    invoke-virtual {v2, v0}, Ljava/io/InputStream;->read([B)I

    iget-object v0, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v2

    .line 21
    iput v2, v0, Lcom/didjdk/adbhelper/RemoteActivity;->F:I

    .line 22
    iget-object v0, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v1

    .line 23
    iput v1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->G:I

    .line 24
    iget-object v0, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    new-instance v1, Lc/c/a/i1;

    invoke-direct {v1, p0}, Lc/c/a/i1;-><init>(Lc/c/a/p3;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    iget-object v0, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 25
    iget v1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->B:I

    const/16 v2, 0x15

    if-ge v1, v2, :cond_1

    .line 26
    iget v1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->F:I

    .line 27
    iget v2, v0, Lcom/didjdk/adbhelper/RemoteActivity;->G:I

    .line 28
    iget-object v3, v0, Lcom/didjdk/adbhelper/RemoteActivity;->Q:Landroid/view/SurfaceView;

    .line 29
    invoke-virtual {v0, v1, v2, v3}, Lcom/didjdk/adbhelper/RemoteActivity;->z(IILandroid/view/View;)V

    .line 30
    iget-object v0, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 31
    iget-object v1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->P:Lc/c/a/y3/h;

    .line 32
    iget-object v0, v0, Lcom/didjdk/adbhelper/RemoteActivity;->H:Ljava/io/InputStream;

    .line 33
    invoke-virtual {v1, v0}, Lc/c/a/y3/h;->c(Ljava/io/InputStream;)V

    goto :goto_1

    .line 34
    :cond_1
    iget v1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->F:I

    .line 35
    iget v2, v0, Lcom/didjdk/adbhelper/RemoteActivity;->G:I

    .line 36
    iget-object v3, v0, Lcom/didjdk/adbhelper/RemoteActivity;->Q:Landroid/view/SurfaceView;

    .line 37
    invoke-virtual {v0, v1, v2, v3}, Lcom/didjdk/adbhelper/RemoteActivity;->z(IILandroid/view/View;)V

    .line 38
    iget-object v0, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 39
    iget-object v1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->P:Lc/c/a/y3/h;

    .line 40
    iget v2, v0, Lcom/didjdk/adbhelper/RemoteActivity;->F:I

    .line 41
    iget v0, v0, Lcom/didjdk/adbhelper/RemoteActivity;->G:I

    .line 42
    invoke-virtual {v1, v2, v0}, Lc/c/a/y3/h;->b(II)V

    iget-object v0, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 43
    iget-object v1, v0, Lcom/didjdk/adbhelper/RemoteActivity;->P:Lc/c/a/y3/h;

    .line 44
    iget-object v0, v0, Lcom/didjdk/adbhelper/RemoteActivity;->H:Ljava/io/InputStream;

    .line 45
    invoke-virtual {v1, v0}, Lc/c/a/y3/h;->d(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    :goto_0
    iget-object v1, p0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    new-instance v2, Lc/c/a/k1;

    invoke-direct {v2, p0, v0}, Lc/c/a/k1;-><init>(Lc/c/a/p3;Ljava/lang/Exception;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :goto_1
    return-void
.end method
