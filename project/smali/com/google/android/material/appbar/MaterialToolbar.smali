.class public Lcom/google/android/material/appbar/MaterialToolbar;
.super Landroidx/appcompat/widget/Toolbar;
.source ""


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    const v0, 0x7f1202c3

    const v1, 0x7f0402bc

    .line 1
    invoke-static {p1, p2, v1, v0}, Lc/d/a/a/r/n;->d(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, v1}, Landroidx/appcompat/widget/Toolbar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object p1

    .line 2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    if-eqz p2, :cond_0

    instance-of v0, p2, Landroid/graphics/drawable/ColorDrawable;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    new-instance v0, Lc/d/a/a/x/g;

    invoke-direct {v0}, Lc/d/a/a/x/g;-><init>()V

    if-eqz p2, :cond_1

    check-cast p2, Landroid/graphics/drawable/ColorDrawable;

    invoke-virtual {p2}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    move-result p2

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    :goto_0
    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    invoke-virtual {v0, p2}, Lc/d/a/a/x/g;->p(Landroid/content/res/ColorStateList;)V

    .line 3
    iget-object p2, v0, Lc/d/a/a/x/g;->b:Lc/d/a/a/x/g$b;

    new-instance v1, Lc/d/a/a/o/a;

    invoke-direct {v1, p1}, Lc/d/a/a/o/a;-><init>(Landroid/content/Context;)V

    iput-object v1, p2, Lc/d/a/a/x/g$b;->b:Lc/d/a/a/o/a;

    invoke-virtual {v0}, Lc/d/a/a/x/g;->y()V

    .line 4
    invoke-static {p0}, Lb/h/j/m;->i(Landroid/view/View;)F

    move-result p1

    invoke-virtual {v0, p1}, Lc/d/a/a/x/g;->o(F)V

    .line 5
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :goto_1
    return-void
.end method


# virtual methods
.method public onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v1, v0, Lc/d/a/a/x/g;

    if-eqz v1, :cond_0

    check-cast v0, Lc/d/a/a/x/g;

    invoke-static {p0, v0}, Lc/d/a/a/a;->x(Landroid/view/View;Lc/d/a/a/x/g;)V

    :cond_0
    return-void
.end method

.method public setElevation(F)V
    .locals 0

    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setElevation(F)V

    invoke-static {p0, p1}, Lc/d/a/a/a;->w(Landroid/view/View;F)V

    return-void
.end method
