.class public Lc/d/a/a/m/o$c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/a/a/m/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/d/a/a/m/o;->L0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/a/a/m/w<",
        "TS;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/a/a/m/o;


# direct methods
.method public constructor <init>(Lc/d/a/a/m/o;)V
    .locals 0

    iput-object p1, p0, Lc/d/a/a/m/o$c;->a:Lc/d/a/a/m/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation

    iget-object p1, p0, Lc/d/a/a/m/o$c;->a:Lc/d/a/a/m/o;

    .line 1
    sget v0, Lc/d/a/a/m/o;->z0:I

    invoke-virtual {p1}, Lc/d/a/a/m/o;->M0()V

    .line 2
    iget-object p1, p0, Lc/d/a/a/m/o$c;->a:Lc/d/a/a/m/o;

    .line 3
    iget-object p1, p1, Lc/d/a/a/m/o;->o0:Lc/d/a/a/m/d;

    .line 4
    invoke-interface {p1}, Lc/d/a/a/m/d;->f()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lc/d/a/a/m/o$c;->a:Lc/d/a/a/m/o;

    .line 5
    iget-object p1, p1, Lc/d/a/a/m/o;->y0:Landroid/widget/Button;

    const/4 v0, 0x1

    goto :goto_0

    .line 6
    :cond_0
    iget-object p1, p0, Lc/d/a/a/m/o$c;->a:Lc/d/a/a/m/o;

    .line 7
    iget-object p1, p1, Lc/d/a/a/m/o;->y0:Landroid/widget/Button;

    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-virtual {p1, v0}, Landroid/widget/Button;->setEnabled(Z)V

    return-void
.end method
