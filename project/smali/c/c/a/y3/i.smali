.class public Lc/c/a/y3/i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/y3/h;


# direct methods
.method public constructor <init>(Lc/c/a/y3/h;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/y3/i;->b:Lc/c/a/y3/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 9

    :cond_0
    :goto_0
    iget-object v0, p0, Lc/c/a/y3/i;->b:Lc/c/a/y3/h;

    .line 1
    iget-boolean v0, v0, Lc/c/a/y3/h;->b:Z

    if-nez v0, :cond_3

    .line 2
    new-instance v0, Landroid/media/MediaCodec$BufferInfo;

    invoke-direct {v0}, Landroid/media/MediaCodec$BufferInfo;-><init>()V

    :try_start_0
    iget-object v1, p0, Lc/c/a/y3/i;->b:Lc/c/a/y3/h;

    .line 3
    iget-object v1, v1, Lc/c/a/y3/h;->f:Landroid/media/MediaCodec;

    const-wide/16 v2, -0x1

    .line 4
    invoke-virtual {v1, v0, v2, v3}, Landroid/media/MediaCodec;->dequeueOutputBuffer(Landroid/media/MediaCodec$BufferInfo;J)I

    move-result v1

    if-ltz v1, :cond_0

    iget-object v2, p0, Lc/c/a/y3/i;->b:Lc/c/a/y3/h;

    .line 5
    iget-object v3, v2, Lc/c/a/y3/h;->i:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 6
    iget-boolean v3, v3, Lcom/didjdk/adbhelper/RemoteActivity;->y:Z

    const/4 v4, 0x0

    if-nez v3, :cond_2

    iget-wide v5, v0, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 7
    iget-wide v7, v2, Lc/c/a/y3/h;->d:J

    cmp-long v0, v5, v7

    if-ltz v0, :cond_1

    goto :goto_1

    .line 8
    :cond_1
    iget-object v0, v2, Lc/c/a/y3/h;->f:Landroid/media/MediaCodec;

    .line 9
    invoke-virtual {v0, v1, v4}, Landroid/media/MediaCodec;->releaseOutputBuffer(IZ)V

    goto :goto_0

    .line 10
    :cond_2
    :goto_1
    iput-boolean v4, v2, Lc/c/a/y3/h;->c:Z

    .line 11
    iget-object v0, v2, Lc/c/a/y3/h;->f:Landroid/media/MediaCodec;

    const/4 v2, 0x1

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaCodec;->releaseOutputBuffer(IZ)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    iget-object v1, p0, Lc/c/a/y3/i;->b:Lc/c/a/y3/h;

    .line 13
    iget-object v1, v1, Lc/c/a/y3/h;->i:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 14
    new-instance v2, Lc/c/a/y3/b;

    invoke-direct {v2, p0, v0}, Lc/c/a/y3/b;-><init>(Lc/c/a/y3/i;Ljava/lang/Exception;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    goto :goto_0

    :cond_3
    return-void
.end method
