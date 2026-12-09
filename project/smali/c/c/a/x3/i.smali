.class public final synthetic Lc/c/a/x3/i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/x3/f0;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/f0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/i;->b:Lc/c/a/x3/f0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/c/a/x3/i;->b:Lc/c/a/x3/f0;

    const/4 v1, 0x0

    .line 1
    iput-boolean v1, v0, Lc/c/a/x3/f0;->h0:Z

    iget-boolean v1, v0, Lc/c/a/x3/f0;->f0:Z

    if-nez v1, :cond_0

    const-string v1, "echo "

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, v0, Lc/c/a/x3/f0;->e0:Ljava/lang/String;

    const-string v3, "$(whoami)@$(getprop ro.build.product):$(pwd)"

    invoke-static {v1, v2, v3}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 2
    iget-object v0, v0, Lc/c/a/x3/f0;->c0:Lc/c/a/r3;

    invoke-virtual {v0, v1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    :cond_0
    return-void
.end method
