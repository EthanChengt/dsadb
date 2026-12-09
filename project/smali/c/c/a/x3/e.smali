.class public final synthetic Lc/c/a/x3/e;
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

    iput-object p1, p0, Lc/c/a/x3/e;->b:Lc/c/a/x3/f0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/c/a/x3/e;->b:Lc/c/a/x3/f0;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "echo \'"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v0, Lc/c/a/x3/f0;->e0:Ljava/lang/String;

    const-string v3, "\'$?\'|\'$(whoami)@$(getprop ro.build.product):$(pwd)"

    invoke-static {v1, v2, v3}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 3
    iget-object v0, v0, Lc/c/a/x3/f0;->c0:Lc/c/a/r3;

    invoke-virtual {v0, v1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    return-void
.end method
