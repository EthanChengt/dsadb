.class public Lb/b/i/v;
.super Lb/b/i/h0;
.source ""


# instance fields
.field public final synthetic k:Lb/b/i/w$d;

.field public final synthetic l:Lb/b/i/w;


# direct methods
.method public constructor <init>(Lb/b/i/w;Landroid/view/View;Lb/b/i/w$d;)V
    .locals 0

    iput-object p1, p0, Lb/b/i/v;->l:Lb/b/i/w;

    iput-object p3, p0, Lb/b/i/v;->k:Lb/b/i/w$d;

    invoke-direct {p0, p2}, Lb/b/i/h0;-><init>(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public b()Lb/b/h/i/p;
    .locals 1

    iget-object v0, p0, Lb/b/i/v;->k:Lb/b/i/w$d;

    return-object v0
.end method

.method public c()Z
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SyntheticAccessor"
        }
    .end annotation

    iget-object v0, p0, Lb/b/i/v;->l:Lb/b/i/w;

    invoke-virtual {v0}, Lb/b/i/w;->getInternalPopup()Lb/b/i/w$f;

    move-result-object v0

    invoke-interface {v0}, Lb/b/i/w$f;->b()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/b/i/v;->l:Lb/b/i/w;

    invoke-virtual {v0}, Lb/b/i/w;->b()V

    :cond_0
    const/4 v0, 0x1

    return v0
.end method
