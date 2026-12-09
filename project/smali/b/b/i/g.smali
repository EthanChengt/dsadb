.class public Lb/b/i/g;
.super Landroid/widget/CheckBox;
.source ""

# interfaces
.implements Lb/h/k/e;
.implements Lb/h/j/l;


# instance fields
.field public final b:Lb/b/i/i;

.field public final c:Lb/b/i/e;

.field public final d:Lb/b/i/y;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const v0, 0x7f04007a

    invoke-direct {p0, p1, p2, v0}, Lb/b/i/g;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    invoke-static {p1}, Lb/b/i/u0;->a(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Landroid/widget/CheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p1, Lb/b/i/i;

    invoke-direct {p1, p0}, Lb/b/i/i;-><init>(Landroid/widget/CompoundButton;)V

    iput-object p1, p0, Lb/b/i/g;->b:Lb/b/i/i;

    invoke-virtual {p1, p2, p3}, Lb/b/i/i;->b(Landroid/util/AttributeSet;I)V

    new-instance p1, Lb/b/i/e;

    invoke-direct {p1, p0}, Lb/b/i/e;-><init>(Landroid/view/View;)V

    iput-object p1, p0, Lb/b/i/g;->c:Lb/b/i/e;

    invoke-virtual {p1, p2, p3}, Lb/b/i/e;->d(Landroid/util/AttributeSet;I)V

    new-instance p1, Lb/b/i/y;

    invoke-direct {p1, p0}, Lb/b/i/y;-><init>(Landroid/widget/TextView;)V

    iput-object p1, p0, Lb/b/i/g;->d:Lb/b/i/y;

    invoke-virtual {p1, p2, p3}, Lb/b/i/y;->e(Landroid/util/AttributeSet;I)V

    return-void
.end method


# virtual methods
.method public drawableStateChanged()V
    .locals 1

    invoke-super {p0}, Landroid/widget/CheckBox;->drawableStateChanged()V

    iget-object v0, p0, Lb/b/i/g;->c:Lb/b/i/e;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb/b/i/e;->a()V

    :cond_0
    iget-object v0, p0, Lb/b/i/g;->d:Lb/b/i/y;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lb/b/i/y;->b()V

    :cond_1
    return-void
.end method

.method public getCompoundPaddingLeft()I
    .locals 2

    invoke-super {p0}, Landroid/widget/CheckBox;->getCompoundPaddingLeft()I

    move-result v0

    iget-object v1, p0, Lb/b/i/g;->b:Lb/b/i/i;

    return v0
.end method

.method public getSupportBackgroundTintList()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lb/b/i/g;->c:Lb/b/i/e;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb/b/i/e;->b()Landroid/content/res/ColorStateList;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getSupportBackgroundTintMode()Landroid/graphics/PorterDuff$Mode;
    .locals 1

    iget-object v0, p0, Lb/b/i/g;->c:Lb/b/i/e;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb/b/i/e;->c()Landroid/graphics/PorterDuff$Mode;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getSupportButtonTintList()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Lb/b/i/g;->b:Lb/b/i/i;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lb/b/i/i;->b:Landroid/content/res/ColorStateList;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getSupportButtonTintMode()Landroid/graphics/PorterDuff$Mode;
    .locals 1

    iget-object v0, p0, Lb/b/i/g;->b:Lb/b/i/i;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lb/b/i/i;->c:Landroid/graphics/PorterDuff$Mode;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object p1, p0, Lb/b/i/g;->c:Lb/b/i/e;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lb/b/i/e;->e()V

    :cond_0
    return-void
.end method

.method public setBackgroundResource(I)V
    .locals 1

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setBackgroundResource(I)V

    iget-object v0, p0, Lb/b/i/g;->c:Lb/b/i/e;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lb/b/i/e;->f(I)V

    :cond_0
    return-void
.end method

.method public setButtonDrawable(I)V
    .locals 1

    invoke-virtual {p0}, Landroid/widget/CheckBox;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lb/b/d/a/a;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p0, p1}, Lb/b/i/g;->setButtonDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setButtonDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setButtonDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object p1, p0, Lb/b/i/g;->b:Lb/b/i/i;

    if-eqz p1, :cond_1

    .line 1
    iget-boolean v0, p1, Lb/b/i/i;->f:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p1, Lb/b/i/i;->f:Z

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p1, Lb/b/i/i;->f:Z

    invoke-virtual {p1}, Lb/b/i/i;->a()V

    :cond_1
    :goto_0
    return-void
.end method

.method public setSupportBackgroundTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lb/b/i/g;->c:Lb/b/i/e;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lb/b/i/e;->h(Landroid/content/res/ColorStateList;)V

    :cond_0
    return-void
.end method

.method public setSupportBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    iget-object v0, p0, Lb/b/i/g;->c:Lb/b/i/e;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lb/b/i/e;->i(Landroid/graphics/PorterDuff$Mode;)V

    :cond_0
    return-void
.end method

.method public setSupportButtonTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    iget-object v0, p0, Lb/b/i/g;->b:Lb/b/i/i;

    if-eqz v0, :cond_0

    .line 1
    iput-object p1, v0, Lb/b/i/i;->b:Landroid/content/res/ColorStateList;

    const/4 p1, 0x1

    iput-boolean p1, v0, Lb/b/i/i;->d:Z

    invoke-virtual {v0}, Lb/b/i/i;->a()V

    :cond_0
    return-void
.end method

.method public setSupportButtonTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    iget-object v0, p0, Lb/b/i/g;->b:Lb/b/i/i;

    if-eqz v0, :cond_0

    .line 1
    iput-object p1, v0, Lb/b/i/i;->c:Landroid/graphics/PorterDuff$Mode;

    const/4 p1, 0x1

    iput-boolean p1, v0, Lb/b/i/i;->e:Z

    invoke-virtual {v0}, Lb/b/i/i;->a()V

    :cond_0
    return-void
.end method
