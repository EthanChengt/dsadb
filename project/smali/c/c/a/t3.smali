.class public Lc/c/a/t3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/v3;


# direct methods
.method public constructor <init>(Lc/c/a/v3;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/t3;->b:Lc/c/a/v3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    :try_start_0
    iget-object v0, p0, Lc/c/a/t3;->b:Lc/c/a/v3;

    new-instance v1, Ljava/net/ServerSocket;

    const/16 v2, 0x1390

    invoke-direct {v1, v2}, Ljava/net/ServerSocket;-><init>(I)V

    .line 1
    iput-object v1, v0, Lc/c/a/v3;->e:Ljava/net/ServerSocket;

    .line 2
    iget-object v0, p0, Lc/c/a/t3;->b:Lc/c/a/v3;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Lc/c/a/s3;

    invoke-direct {v2, v0}, Lc/c/a/s3;-><init>(Lc/c/a/v3;)V

    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 4
    iget-object v0, p0, Lc/c/a/t3;->b:Lc/c/a/v3;

    .line 5
    iget-object v0, v0, Lc/c/a/v3;->e:Ljava/net/ServerSocket;

    .line 6
    invoke-virtual {v0}, Ljava/net/ServerSocket;->accept()Ljava/net/Socket;

    move-result-object v0

    iget-object v1, p0, Lc/c/a/t3;->b:Lc/c/a/v3;

    invoke-virtual {v0}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    move-result-object v2

    .line 7
    iput-object v2, v1, Lc/c/a/v3;->f:Ljava/io/InputStream;

    .line 8
    iget-object v1, p0, Lc/c/a/t3;->b:Lc/c/a/v3;

    invoke-virtual {v0}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v0

    .line 9
    iput-object v0, v1, Lc/c/a/v3;->g:Ljava/io/OutputStream;

    .line 10
    iget-object v0, p0, Lc/c/a/t3;->b:Lc/c/a/v3;

    .line 11
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Lc/c/a/u3;

    invoke-direct {v2, v0}, Lc/c/a/u3;-><init>(Lc/c/a/v3;)V

    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 12
    :cond_0
    :goto_0
    iget-object v0, p0, Lc/c/a/t3;->b:Lc/c/a/v3;

    .line 13
    iget-boolean v0, v0, Lc/c/a/v3;->j:Z

    if-nez v0, :cond_1

    const-wide/16 v0, 0xa

    .line 14
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    iget-object v0, p0, Lc/c/a/t3;->b:Lc/c/a/v3;

    .line 15
    iget-object v0, v0, Lc/c/a/v3;->f:Ljava/io/InputStream;

    .line 16
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    move-result v0

    if-lez v0, :cond_0

    iget-object v0, p0, Lc/c/a/t3;->b:Lc/c/a/v3;

    invoke-static {v0}, Lc/c/a/v3;->a(Lc/c/a/v3;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v0

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    :cond_1
    return-void
.end method
