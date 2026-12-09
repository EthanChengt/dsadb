.class public Lc/c/a/y3/h$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/y3/h;->d(Ljava/io/InputStream;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ljava/io/InputStream;

.field public final synthetic c:Lc/c/a/y3/h;


# direct methods
.method public constructor <init>(Lc/c/a/y3/h;Ljava/io/InputStream;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/y3/h$a;->c:Lc/c/a/y3/h;

    iput-object p2, p0, Lc/c/a/y3/h$a;->b:Ljava/io/InputStream;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    :cond_0
    :goto_0
    :try_start_0
    iget-object v0, p0, Lc/c/a/y3/h$a;->c:Lc/c/a/y3/h;

    .line 1
    iget-boolean v1, v0, Lc/c/a/y3/h;->b:Z

    if-nez v1, :cond_2

    const/16 v0, 0xc

    new-array v0, v0, [B

    .line 2
    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v1

    const-wide/16 v2, 0xa

    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V

    iget-object v2, p0, Lc/c/a/y3/h$a;->b:Ljava/io/InputStream;

    invoke-virtual {v2}, Ljava/io/InputStream;->available()I

    move-result v2

    if-lez v2, :cond_0

    iget-object v2, p0, Lc/c/a/y3/h$a;->b:Ljava/io/InputStream;

    invoke-virtual {v2, v0}, Ljava/io/InputStream;->read([B)I

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getLong()J

    move-result-wide v2

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v0

    new-array v1, v0, [B

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v0, :cond_1

    iget-object v5, p0, Lc/c/a/y3/h$a;->b:Ljava/io/InputStream;

    sub-int v6, v0, v4

    invoke-virtual {v5, v1, v4, v6}, Ljava/io/InputStream;->read([BII)I

    move-result v5

    add-int/2addr v4, v5

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lc/c/a/y3/h$a;->c:Lc/c/a/y3/h;

    invoke-static {v0, v1, v2, v3}, Lc/c/a/y3/h;->a(Lc/c/a/y3/h;[BJ)V

    goto :goto_0

    .line 3
    :cond_2
    iget-object v0, v0, Lc/c/a/y3/h;->e:Ljava/io/BufferedOutputStream;

    if-eqz v0, :cond_3

    .line 4
    invoke-virtual {v0}, Ljava/io/BufferedOutputStream;->close()V

    :cond_3
    iget-object v0, p0, Lc/c/a/y3/h$a;->b:Ljava/io/InputStream;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception v0

    goto :goto_2

    :catch_1
    move-exception v0

    :goto_2
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    iget-object v1, p0, Lc/c/a/y3/h$a;->c:Lc/c/a/y3/h;

    .line 5
    iget-object v1, v1, Lc/c/a/y3/h;->i:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 6
    new-instance v2, Lc/c/a/y3/a;

    invoke-direct {v2, p0, v0}, Lc/c/a/y3/a;-><init>(Lc/c/a/y3/h$a;Ljava/lang/Exception;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_4
    :goto_3
    return-void
.end method
