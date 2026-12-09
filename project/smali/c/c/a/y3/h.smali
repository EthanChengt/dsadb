.class public Lc/c/a/y3/h;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:Z

.field public b:Z

.field public c:Z

.field public d:J

.field public e:Ljava/io/BufferedOutputStream;

.field public f:Landroid/media/MediaCodec;

.field public g:Landroid/media/MediaFormat;

.field public h:Landroid/view/SurfaceView;

.field public i:Lcom/didjdk/adbhelper/RemoteActivity;

.field public j:Ljava/lang/Thread;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/RemoteActivity;Landroid/view/SurfaceView;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/y3/h;->a:Z

    iput-boolean v0, p0, Lc/c/a/y3/h;->b:Z

    iput-boolean v0, p0, Lc/c/a/y3/h;->c:Z

    iput-object p1, p0, Lc/c/a/y3/h;->i:Lcom/didjdk/adbhelper/RemoteActivity;

    iput-object p2, p0, Lc/c/a/y3/h;->h:Landroid/view/SurfaceView;

    return-void
.end method

.method public static a(Lc/c/a/y3/h;[BJ)V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lc/c/a/y3/h;->c:Z

    if-nez v0, :cond_0

    iput-wide p2, p0, Lc/c/a/y3/h;->d:J

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/c/a/y3/h;->c:Z

    .line 2
    :cond_0
    iget-boolean v0, p0, Lc/c/a/y3/h;->a:Z

    if-eqz v0, :cond_1

    :try_start_0
    iget-object v0, p0, Lc/c/a/y3/h;->e:Ljava/io/BufferedOutputStream;

    invoke-virtual {v0, p1}, Ljava/io/BufferedOutputStream;->write([B)V

    iget-object v0, p0, Lc/c/a/y3/h;->e:Ljava/io/BufferedOutputStream;

    invoke-virtual {v0}, Ljava/io/BufferedOutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    .line 3
    :cond_1
    :goto_0
    :try_start_1
    iget-object v0, p0, Lc/c/a/y3/h;->f:Landroid/media/MediaCodec;

    const-wide/16 v1, -0x1

    invoke-virtual {v0, v1, v2}, Landroid/media/MediaCodec;->dequeueInputBuffer(J)I

    move-result v4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x15

    if-lt v0, v3, :cond_2

    iget-object v0, p0, Lc/c/a/y3/h;->f:Landroid/media/MediaCodec;

    invoke-virtual {v0, v4}, Landroid/media/MediaCodec;->getInputBuffer(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lc/c/a/y3/h;->f:Landroid/media/MediaCodec;

    invoke-virtual {v0}, Landroid/media/MediaCodec;->getInputBuffers()[Ljava/nio/ByteBuffer;

    move-result-object v0

    aget-object v0, v0, v4

    :goto_1
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    cmp-long v0, p2, v1

    if-nez v0, :cond_3

    iget-object v3, p0, Lc/c/a/y3/h;->f:Landroid/media/MediaCodec;

    const/4 v5, 0x0

    array-length v6, p1

    const/4 v9, 0x2

    move-wide v7, p2

    invoke-virtual/range {v3 .. v9}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V

    goto :goto_2

    :cond_3
    iget-object v3, p0, Lc/c/a/y3/h;->f:Landroid/media/MediaCodec;

    const/4 v5, 0x0

    array-length v6, p1

    const/4 v9, 0x0

    move-wide v7, p2

    invoke-virtual/range {v3 .. v9}, Landroid/media/MediaCodec;->queueInputBuffer(IIIJI)V

    :goto_2
    const/4 p2, 0x4

    aget-byte p0, p1, p2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    iget-object p2, p0, Lc/c/a/y3/h;->i:Lcom/didjdk/adbhelper/RemoteActivity;

    new-instance p3, Lc/c/a/y3/d;

    invoke-direct {p3, p0, p1}, Lc/c/a/y3/d;-><init>(Lc/c/a/y3/h;Ljava/lang/Exception;)V

    invoke-virtual {p2, p3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :goto_3
    return-void
.end method


# virtual methods
.method public b(II)V
    .locals 3

    const-string v0, "video/avc"

    :try_start_0
    invoke-static {v0}, Landroid/media/MediaCodec;->createDecoderByType(Ljava/lang/String;)Landroid/media/MediaCodec;

    move-result-object v1

    iput-object v1, p0, Lc/c/a/y3/h;->f:Landroid/media/MediaCodec;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    invoke-virtual {v1}, Ljava/io/IOException;->printStackTrace()V

    :goto_0
    invoke-static {v0, p1, p2}, Landroid/media/MediaFormat;->createVideoFormat(Ljava/lang/String;II)Landroid/media/MediaFormat;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/y3/h;->g:Landroid/media/MediaFormat;

    mul-int p1, p1, p2

    const-string p2, "max-input-size"

    invoke-virtual {v0, p2, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    iget-object p1, p0, Lc/c/a/y3/h;->g:Landroid/media/MediaFormat;

    const/16 p2, 0x3c

    const-string v0, "frame-rate"

    invoke-virtual {p1, v0, p2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    iget-object p1, p0, Lc/c/a/y3/h;->g:Landroid/media/MediaFormat;

    const p2, 0x7f000789

    const-string v0, "color-format"

    invoke-virtual {p1, v0, p2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    iget-object p1, p0, Lc/c/a/y3/h;->g:Landroid/media/MediaFormat;

    const/16 p2, 0xa

    const-string v0, "i-frame-interval"

    invoke-virtual {p1, v0, p2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    iget-object p1, p0, Lc/c/a/y3/h;->g:Landroid/media/MediaFormat;

    const-wide/32 v0, 0x186a0

    const-string p2, "repeat-previous-frame-after"

    invoke-virtual {p1, p2, v0, v1}, Landroid/media/MediaFormat;->setLong(Ljava/lang/String;J)V

    iget-object p1, p0, Lc/c/a/y3/h;->f:Landroid/media/MediaCodec;

    iget-object p2, p0, Lc/c/a/y3/h;->g:Landroid/media/MediaFormat;

    iget-object v0, p0, Lc/c/a/y3/h;->h:Landroid/view/SurfaceView;

    invoke-virtual {v0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-virtual {p1, p2, v0, v1, v2}, Landroid/media/MediaCodec;->configure(Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V

    iget-object p1, p0, Lc/c/a/y3/h;->f:Landroid/media/MediaCodec;

    invoke-virtual {p1}, Landroid/media/MediaCodec;->start()V

    return-void
.end method

.method public c(Ljava/io/InputStream;)V
    .locals 2

    iget-object v0, p0, Lc/c/a/y3/h;->i:Lcom/didjdk/adbhelper/RemoteActivity;

    new-instance v1, Lc/c/a/y3/e;

    invoke-direct {v1, p0}, Lc/c/a/y3/e;-><init>(Lc/c/a/y3/h;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 1
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lc/c/a/y3/g;

    invoke-direct {v1, p0}, Lc/c/a/y3/g;-><init>(Lc/c/a/y3/h;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v0, p0, Lc/c/a/y3/h;->j:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 2
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lc/c/a/y3/c;

    invoke-direct {v1, p0, p1}, Lc/c/a/y3/c;-><init>(Lc/c/a/y3/h;Ljava/io/InputStream;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public d(Ljava/io/InputStream;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lc/c/a/y3/i;

    invoke-direct {v1, p0}, Lc/c/a/y3/i;-><init>(Lc/c/a/y3/h;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 2
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lc/c/a/y3/h$a;

    invoke-direct {v1, p0, p1}, Lc/c/a/y3/h$a;-><init>(Lc/c/a/y3/h;Ljava/io/InputStream;)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method
