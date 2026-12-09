.class public final synthetic Lc/c/a/x3/k0/l;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Lc/c/a/x3/k0/t;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/k0/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/k0/l;->a:Lc/c/a/x3/k0/t;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 1

    iget-object v0, p0, Lc/c/a/x3/k0/l;->a:Lc/c/a/x3/k0/t;

    .line 1
    invoke-virtual {v0, p1}, Lc/c/a/x3/k0/t;->L0(Landroid/os/Message;)V

    const/4 p1, 0x0

    return p1
.end method
