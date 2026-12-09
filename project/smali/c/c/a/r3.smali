.class public Lc/c/a/r3;
.super Ljava/lang/Thread;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public b:Ljava/io/DataOutputStream;

.field public c:Ljava/io/DataInputStream;

.field public d:Ljava/io/DataInputStream;

.field public e:Ljava/lang/Process;

.field public f:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Byte;",
            ">;"
        }
    .end annotation
.end field

.field public g:Z

.field public h:Z

.field public i:Landroid/content/Context;

.field public j:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/c/a/r3;->f:Ljava/util/ArrayList;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/r3;->g:Z

    iput-boolean v0, p0, Lc/c/a/r3;->h:Z

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lc/c/a/r3;->j:Landroid/os/Handler;

    iput-object p1, p0, Lc/c/a/r3;->i:Landroid/content/Context;

    :try_start_0
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object p1

    const-string v0, "/system/bin/sh"

    invoke-virtual {p1, v0}, Ljava/lang/Runtime;->exec(Ljava/lang/String;)Ljava/lang/Process;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/r3;->e:Ljava/lang/Process;

    new-instance p1, Ljava/io/DataOutputStream;

    iget-object v0, p0, Lc/c/a/r3;->e:Ljava/lang/Process;

    invoke-virtual {v0}, Ljava/lang/Process;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    iput-object p1, p0, Lc/c/a/r3;->b:Ljava/io/DataOutputStream;

    new-instance p1, Ljava/io/DataInputStream;

    iget-object v0, p0, Lc/c/a/r3;->e:Ljava/lang/Process;

    invoke-virtual {v0}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    iput-object p1, p0, Lc/c/a/r3;->c:Ljava/io/DataInputStream;

    new-instance p1, Ljava/io/DataInputStream;

    iget-object v0, p0, Lc/c/a/r3;->e:Ljava/lang/Process;

    invoke-virtual {v0}, Ljava/lang/Process;->getErrorStream()Ljava/io/InputStream;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    iput-object p1, p0, Lc/c/a/r3;->d:Ljava/io/DataInputStream;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :goto_0
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    invoke-virtual {p0}, Lc/c/a/r3;->e()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Z)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/c/a/r3;->f:Ljava/util/ArrayList;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/r3;->g:Z

    iput-boolean v0, p0, Lc/c/a/r3;->h:Z

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lc/c/a/r3;->j:Landroid/os/Handler;

    iput-object p1, p0, Lc/c/a/r3;->i:Landroid/content/Context;

    :try_start_0
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object p1

    const-string v0, "/system/bin/sh"

    invoke-virtual {p1, v0}, Ljava/lang/Runtime;->exec(Ljava/lang/String;)Ljava/lang/Process;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/r3;->e:Ljava/lang/Process;

    new-instance p1, Ljava/io/DataOutputStream;

    iget-object v0, p0, Lc/c/a/r3;->e:Ljava/lang/Process;

    invoke-virtual {v0}, Ljava/lang/Process;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    iput-object p1, p0, Lc/c/a/r3;->b:Ljava/io/DataOutputStream;

    new-instance p1, Ljava/io/DataInputStream;

    iget-object v0, p0, Lc/c/a/r3;->e:Ljava/lang/Process;

    invoke-virtual {v0}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    iput-object p1, p0, Lc/c/a/r3;->c:Ljava/io/DataInputStream;

    new-instance p1, Ljava/io/DataInputStream;

    iget-object v0, p0, Lc/c/a/r3;->e:Ljava/lang/Process;

    invoke-virtual {v0}, Ljava/lang/Process;->getErrorStream()Ljava/io/InputStream;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    iput-object p1, p0, Lc/c/a/r3;->d:Ljava/io/DataInputStream;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :goto_0
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    if-eqz p2, :cond_0

    invoke-virtual {p0}, Lc/c/a/r3;->e()V

    :cond_0
    return-void
.end method


# virtual methods
.method public native a()V
.end method

.method public final native b()V
.end method

.method public native c(Ljava/lang/String;)V
.end method

.method public native d()V
.end method

.method public native e()V
.end method

.method public native run()V
.end method
