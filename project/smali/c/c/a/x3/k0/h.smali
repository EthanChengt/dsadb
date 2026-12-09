.class public final synthetic Lc/c/a/x3/k0/h;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/x3/k0/t;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/k0/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/k0/h;->b:Lc/c/a/x3/k0/t;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/c/a/x3/k0/h;->b:Lc/c/a/x3/k0/t;

    .line 1
    iget-object v0, v0, Lc/c/a/x3/k0/t;->k0:Lc/c/a/r3;

    const-string v1, ""

    invoke-virtual {v0, v1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    return-void
.end method
