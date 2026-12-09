.class public Lc/c/a/u3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/v3;


# direct methods
.method public constructor <init>(Lc/c/a/v3;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/u3;->b:Lc/c/a/v3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    :goto_0
    iget-object v0, p0, Lc/c/a/u3;->b:Lc/c/a/v3;

    .line 1
    iget-boolean v0, v0, Lc/c/a/v3;->j:Z

    if-nez v0, :cond_0

    const-wide/16 v0, 0xa

    .line 2
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    iget-object v0, p0, Lc/c/a/u3;->b:Lc/c/a/v3;

    invoke-static {v0}, Lc/c/a/v3;->b(Lc/c/a/v3;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/InterruptedException;->printStackTrace()V

    goto :goto_0

    :cond_0
    return-void
.end method
