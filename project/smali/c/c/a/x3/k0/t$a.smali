.class public Lc/c/a/x3/k0/t$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/x3/k0/t;->H0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lc/c/a/x3/k0/t;


# direct methods
.method public constructor <init>(Lc/c/a/x3/k0/t;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/x3/k0/t$a;->a:Lc/c/a/x3/k0/t;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 2

    iget-object v0, p0, Lc/c/a/x3/k0/t$a;->a:Lc/c/a/x3/k0/t;

    .line 1
    sget v1, Lc/c/a/x3/k0/t;->J0:I

    invoke-virtual {v0, p1}, Lc/c/a/x3/k0/t;->L0(Landroid/os/Message;)V

    const/4 p1, 0x0

    return p1
.end method
