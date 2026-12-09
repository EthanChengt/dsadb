.class public final synthetic Lc/c/a/x3/l0/h;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/x3/l0/l;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/l0/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/l0/h;->b:Lc/c/a/x3/l0/l;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/c/a/x3/l0/h;->b:Lc/c/a/x3/l0/l;

    .line 1
    :goto_0
    iget-object v1, v0, Lc/c/a/x3/l0/l;->f0:Lc/c/a/x3/i0/q;

    iget-object v1, v1, Lc/c/a/x3/i0/q;->x0:Lc/c/a/x3/i0/p;

    iget-boolean v1, v1, Lc/c/a/x3/i0/p;->s:Z

    if-nez v1, :cond_0

    const-wide/16 v1, 0x64

    :try_start_0
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/InterruptedException;->printStackTrace()V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    new-instance v2, Lc/c/a/x3/l0/f;

    invoke-direct {v2, v0}, Lc/c/a/x3/l0/f;-><init>(Lc/c/a/x3/l0/l;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
