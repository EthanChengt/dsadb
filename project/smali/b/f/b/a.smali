.class public Lb/f/b/a;
.super Lb/f/b/b;
.source ""


# instance fields
.field public g:I

.field public h:I

.field public i:Lb/f/a/h/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0, p1}, Lb/f/b/b;-><init>(Landroid/content/Context;)V

    const/16 p1, 0x8

    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method


# virtual methods
.method public b(Landroid/util/AttributeSet;)V
    .locals 0

    const/4 p1, 0x0

    invoke-super {p0, p1}, Lb/f/b/b;->b(Landroid/util/AttributeSet;)V

    new-instance p1, Lb/f/a/h/a;

    invoke-direct {p1}, Lb/f/a/h/a;-><init>()V

    iput-object p1, p0, Lb/f/b/a;->i:Lb/f/a/h/a;

    .line 1
    iput-object p1, p0, Lb/f/b/b;->e:Lb/f/a/h/h;

    invoke-virtual {p0}, Lb/f/b/b;->f()V

    return-void
.end method

.method public getType()I
    .locals 1

    iget v0, p0, Lb/f/b/a;->g:I

    return v0
.end method

.method public setAllowsGoneWidget(Z)V
    .locals 1

    iget-object v0, p0, Lb/f/b/a;->i:Lb/f/a/h/a;

    .line 1
    iput-boolean p1, v0, Lb/f/a/h/a;->m0:Z

    return-void
.end method

.method public setType(I)V
    .locals 4

    iput p1, p0, Lb/f/b/a;->g:I

    iput p1, p0, Lb/f/b/a;->h:I

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Configuration;->getLayoutDirection()I

    move-result p1

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ne v1, p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    const/4 v2, 0x6

    const/4 v3, 0x5

    if-eqz p1, :cond_2

    iget p1, p0, Lb/f/b/a;->g:I

    if-ne p1, v3, :cond_1

    :goto_1
    iput v1, p0, Lb/f/b/a;->h:I

    goto :goto_3

    :cond_1
    if-ne p1, v2, :cond_4

    goto :goto_2

    :cond_2
    iget p1, p0, Lb/f/b/a;->g:I

    if-ne p1, v3, :cond_3

    :goto_2
    iput v0, p0, Lb/f/b/a;->h:I

    goto :goto_3

    :cond_3
    if-ne p1, v2, :cond_4

    goto :goto_1

    :cond_4
    :goto_3
    iget-object p1, p0, Lb/f/b/a;->i:Lb/f/a/h/a;

    iget v0, p0, Lb/f/b/a;->h:I

    .line 1
    iput v0, p1, Lb/f/a/h/a;->k0:I

    return-void
.end method
