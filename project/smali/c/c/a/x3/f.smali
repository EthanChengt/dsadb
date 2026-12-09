.class public final synthetic Lc/c/a/x3/f;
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

    iput-object p1, p0, Lc/c/a/x3/f;->b:Lc/c/a/x3/f0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/c/a/x3/f;->b:Lc/c/a/x3/f0;

    .line 1
    iget-object v1, v0, Lc/c/a/x3/f0;->c0:Lc/c/a/r3;

    const-string v2, "echo "

    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v0, v0, Lc/c/a/x3/f0;->e0:Ljava/lang/String;

    invoke-static {v2, v0, v1}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    return-void
.end method
