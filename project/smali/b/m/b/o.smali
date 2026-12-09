.class public abstract Lb/m/b/o;
.super Lb/m/b/k;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lb/m/b/k;"
    }
.end annotation


# instance fields
.field public final b:Landroid/app/Activity;

.field public final c:Landroid/content/Context;

.field public final d:Landroid/os/Handler;

.field public final e:Lb/m/b/r;


# direct methods
.method public constructor <init>(Lb/m/b/e;)V
    .locals 2

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 1
    invoke-direct {p0}, Lb/m/b/k;-><init>()V

    new-instance v1, Lb/m/b/t;

    invoke-direct {v1}, Lb/m/b/t;-><init>()V

    iput-object v1, p0, Lb/m/b/o;->e:Lb/m/b/r;

    iput-object p1, p0, Lb/m/b/o;->b:Landroid/app/Activity;

    const-string v1, "context == null"

    invoke-static {p1, v1}, Lb/h/b/f;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lb/m/b/o;->c:Landroid/content/Context;

    const-string p1, "handler == null"

    invoke-static {v0, p1}, Lb/h/b/f;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v0, p0, Lb/m/b/o;->d:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public abstract f(Landroidx/fragment/app/Fragment;)V
.end method

.method public abstract h()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation
.end method

.method public abstract i()Landroid/view/LayoutInflater;
.end method

.method public abstract j(Landroidx/fragment/app/Fragment;)Z
.end method

.method public abstract k(Landroidx/fragment/app/Fragment;Landroid/content/Intent;ILandroid/os/Bundle;)V
    .param p2    # Landroid/content/Intent;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param
.end method

.method public abstract l()V
.end method
