.class public final Lc/d/a/a/m/o;
.super Lb/m/b/c;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        ">",
        "Lb/m/b/c;"
    }
.end annotation


# static fields
.field public static final synthetic z0:I


# instance fields
.field public final j0:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Lc/d/a/a/m/q<",
            "-TS;>;>;"
        }
    .end annotation
.end field

.field public final k0:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Landroid/view/View$OnClickListener;",
            ">;"
        }
    .end annotation
.end field

.field public final l0:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Landroid/content/DialogInterface$OnCancelListener;",
            ">;"
        }
    .end annotation
.end field

.field public final m0:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Landroid/content/DialogInterface$OnDismissListener;",
            ">;"
        }
    .end annotation
.end field

.field public n0:I

.field public o0:Lc/d/a/a/m/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/a/a/m/d<",
            "TS;>;"
        }
    .end annotation
.end field

.field public p0:Lc/d/a/a/m/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/a/a/m/x<",
            "TS;>;"
        }
    .end annotation
.end field

.field public q0:Lc/d/a/a/m/a;

.field public r0:Lc/d/a/a/m/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/a/a/m/g<",
            "TS;>;"
        }
    .end annotation
.end field

.field public s0:I

.field public t0:Ljava/lang/CharSequence;

.field public u0:Z

.field public v0:Landroid/widget/TextView;

.field public w0:Lcom/google/android/material/internal/CheckableImageButton;

.field public x0:Lc/d/a/a/x/g;

.field public y0:Landroid/widget/Button;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lb/m/b/c;-><init>()V

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lc/d/a/a/m/o;->j0:Ljava/util/LinkedHashSet;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lc/d/a/a/m/o;->k0:Ljava/util/LinkedHashSet;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lc/d/a/a/m/o;->l0:Ljava/util/LinkedHashSet;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lc/d/a/a/m/o;->m0:Ljava/util/LinkedHashSet;

    return-void
.end method

.method public static J0(Landroid/content/Context;)I
    .locals 4

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    const v0, 0x7f0700ca

    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result v0

    invoke-static {}, Lc/d/a/a/m/s;->p()Lc/d/a/a/m/s;

    move-result-object v1

    iget v1, v1, Lc/d/a/a/m/s;->f:I

    const v2, 0x7f0700d0

    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    const v3, 0x7f0700de

    invoke-virtual {p0, v3}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p0

    mul-int/lit8 v0, v0, 0x2

    mul-int v2, v2, v1

    add-int/2addr v2, v0

    add-int/lit8 v1, v1, -0x1

    mul-int v1, v1, p0

    add-int/2addr v1, v2

    return v1
.end method

.method public static K0(Landroid/content/Context;)Z
    .locals 4

    const-class v0, Lc/d/a/a/m/g;

    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    const v1, 0x7f0401e3

    invoke-static {p0, v1, v0}, Lc/d/a/a/a;->v(Landroid/content/Context;ILjava/lang/String;)I

    move-result v0

    const/4 v1, 0x1

    new-array v1, v1, [I

    const v2, 0x101020d

    const/4 v3, 0x0

    aput v2, v1, v3

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object p0

    invoke-virtual {p0, v3, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    return v0
.end method


# virtual methods
.method public final H0(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 8

    new-instance p1, Landroid/app/Dialog;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->q0()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->q0()Landroid/content/Context;

    move-result-object v1

    .line 1
    iget v2, p0, Lc/d/a/a/m/o;->n0:I

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lc/d/a/a/m/o;->o0:Lc/d/a/a/m/d;

    invoke-interface {v2, v1}, Lc/d/a/a/m/d;->c(Landroid/content/Context;)I

    move-result v2

    .line 2
    :goto_0
    invoke-direct {p1, v0, v2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lc/d/a/a/m/o;->K0(Landroid/content/Context;)Z

    move-result v1

    iput-boolean v1, p0, Lc/d/a/a/m/o;->u0:Z

    const v1, 0x7f0400b6

    const-class v2, Lc/d/a/a/m/o;

    invoke-virtual {v2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lc/d/a/a/a;->v(Landroid/content/Context;ILjava/lang/String;)I

    move-result v1

    new-instance v2, Lc/d/a/a/x/g;

    const/4 v3, 0x0

    const v4, 0x7f0401e3

    const v5, 0x7f12029a

    .line 3
    new-instance v6, Lc/d/a/a/x/a;

    const/4 v7, 0x0

    int-to-float v7, v7

    invoke-direct {v6, v7}, Lc/d/a/a/x/a;-><init>(F)V

    invoke-static {v0, v3, v4, v5, v6}, Lc/d/a/a/x/j;->b(Landroid/content/Context;Landroid/util/AttributeSet;IILc/d/a/a/x/c;)Lc/d/a/a/x/j$b;

    move-result-object v3

    .line 4
    invoke-virtual {v3}, Lc/d/a/a/x/j$b;->a()Lc/d/a/a/x/j;

    move-result-object v3

    invoke-direct {v2, v3}, Lc/d/a/a/x/g;-><init>(Lc/d/a/a/x/j;)V

    .line 5
    iput-object v2, p0, Lc/d/a/a/m/o;->x0:Lc/d/a/a/x/g;

    .line 6
    iget-object v3, v2, Lc/d/a/a/x/g;->b:Lc/d/a/a/x/g$b;

    new-instance v4, Lc/d/a/a/o/a;

    invoke-direct {v4, v0}, Lc/d/a/a/o/a;-><init>(Landroid/content/Context;)V

    iput-object v4, v3, Lc/d/a/a/x/g$b;->b:Lc/d/a/a/o/a;

    invoke-virtual {v2}, Lc/d/a/a/x/g;->y()V

    .line 7
    iget-object v0, p0, Lc/d/a/a/m/o;->x0:Lc/d/a/a/x/g;

    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/d/a/a/x/g;->p(Landroid/content/res/ColorStateList;)V

    iget-object v0, p0, Lc/d/a/a/m/o;->x0:Lc/d/a/a/x/g;

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    invoke-static {v1}, Lb/h/j/m;->i(Landroid/view/View;)F

    move-result v1

    invoke-virtual {v0, v1}, Lc/d/a/a/x/g;->o(F)V

    return-object p1
.end method

.method public final L(Landroid/os/Bundle;)V
    .locals 1

    invoke-super {p0, p1}, Lb/m/b/c;->L(Landroid/os/Bundle;)V

    if-nez p1, :cond_0

    .line 1
    iget-object p1, p0, Landroidx/fragment/app/Fragment;->g:Landroid/os/Bundle;

    :cond_0
    const-string v0, "OVERRIDE_THEME_RES_ID"

    .line 2
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lc/d/a/a/m/o;->n0:I

    const-string v0, "DATE_SELECTOR_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lc/d/a/a/m/d;

    iput-object v0, p0, Lc/d/a/a/m/o;->o0:Lc/d/a/a/m/d;

    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lc/d/a/a/m/a;

    iput-object v0, p0, Lc/d/a/a/m/o;->q0:Lc/d/a/a/m/a;

    const-string v0, "TITLE_TEXT_RES_ID_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lc/d/a/a/m/o;->s0:I

    const-string v0, "TITLE_TEXT_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, p0, Lc/d/a/a/m/o;->t0:Ljava/lang/CharSequence;

    return-void
.end method

.method public final L0()V
    .locals 6

    iget-object v0, p0, Lc/d/a/a/m/o;->o0:Lc/d/a/a/m/d;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->q0()Landroid/content/Context;

    move-result-object v1

    .line 1
    iget v2, p0, Lc/d/a/a/m/o;->n0:I

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lc/d/a/a/m/o;->o0:Lc/d/a/a/m/d;

    invoke-interface {v2, v1}, Lc/d/a/a/m/d;->c(Landroid/content/Context;)I

    move-result v2

    .line 2
    :goto_0
    iget-object v1, p0, Lc/d/a/a/m/o;->q0:Lc/d/a/a/m/a;

    .line 3
    new-instance v3, Lc/d/a/a/m/g;

    invoke-direct {v3}, Lc/d/a/a/m/g;-><init>()V

    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    const-string v5, "THEME_RES_ID_KEY"

    invoke-virtual {v4, v5, v2}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    const-string v2, "GRID_SELECTOR_KEY"

    invoke-virtual {v4, v2, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    invoke-virtual {v4, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 4
    iget-object v1, v1, Lc/d/a/a/m/a;->d:Lc/d/a/a/m/s;

    const-string v2, "CURRENT_MONTH_KEY"

    .line 5
    invoke-virtual {v4, v2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    invoke-virtual {v3, v4}, Landroidx/fragment/app/Fragment;->v0(Landroid/os/Bundle;)V

    .line 6
    iput-object v3, p0, Lc/d/a/a/m/o;->r0:Lc/d/a/a/m/g;

    iget-object v1, p0, Lc/d/a/a/m/o;->w0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v1}, Lcom/google/android/material/internal/CheckableImageButton;->isChecked()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lc/d/a/a/m/o;->o0:Lc/d/a/a/m/d;

    iget-object v2, p0, Lc/d/a/a/m/o;->q0:Lc/d/a/a/m/a;

    .line 7
    new-instance v3, Lc/d/a/a/m/r;

    invoke-direct {v3}, Lc/d/a/a/m/r;-><init>()V

    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    const-string v5, "DATE_SELECTOR_KEY"

    invoke-virtual {v4, v5, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    invoke-virtual {v4, v0, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    invoke-virtual {v3, v4}, Landroidx/fragment/app/Fragment;->v0(Landroid/os/Bundle;)V

    goto :goto_1

    .line 8
    :cond_1
    iget-object v3, p0, Lc/d/a/a/m/o;->r0:Lc/d/a/a/m/g;

    :goto_1
    iput-object v3, p0, Lc/d/a/a/m/o;->p0:Lc/d/a/a/m/x;

    invoke-virtual {p0}, Lc/d/a/a/m/o;->M0()V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->j()Lb/m/b/r;

    move-result-object v0

    .line 9
    new-instance v1, Lb/m/b/a;

    invoke-direct {v1, v0}, Lb/m/b/a;-><init>(Lb/m/b/r;)V

    const v0, 0x7f090183

    .line 10
    iget-object v2, p0, Lc/d/a/a/m/o;->p0:Lc/d/a/a/m/x;

    invoke-virtual {v1, v0, v2}, Lb/m/b/a0;->f(ILandroidx/fragment/app/Fragment;)Lb/m/b/a0;

    .line 11
    iget-boolean v0, v1, Lb/m/b/a0;->g:Z

    if-nez v0, :cond_2

    const/4 v0, 0x0

    iput-boolean v0, v1, Lb/m/b/a0;->h:Z

    .line 12
    iget-object v2, v1, Lb/m/b/a;->q:Lb/m/b/r;

    invoke-virtual {v2, v1, v0}, Lb/m/b/r;->C(Lb/m/b/r$e;Z)V

    .line 13
    iget-object v0, p0, Lc/d/a/a/m/o;->p0:Lc/d/a/a/m/x;

    new-instance v1, Lc/d/a/a/m/o$c;

    invoke-direct {v1, p0}, Lc/d/a/a/m/o$c;-><init>(Lc/d/a/a/m/o;)V

    .line 14
    iget-object v0, v0, Lc/d/a/a/m/x;->V:Ljava/util/LinkedHashSet;

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashSet;->add(Ljava/lang/Object;)Z

    return-void

    .line 15
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "This transaction is already being added to the back stack"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final M0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lc/d/a/a/m/o;->o0:Lc/d/a/a/m/d;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v1

    invoke-interface {v0, v1}, Lc/d/a/a/m/d;->b(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lc/d/a/a/m/o;->v0:Landroid/widget/TextView;

    const v2, 0x7f110096

    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setContentDescription(Ljava/lang/CharSequence;)V

    iget-object v1, p0, Lc/d/a/a/m/o;->v0:Landroid/widget/TextView;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final N0(Lcom/google/android/material/internal/CheckableImageButton;)V
    .locals 1

    iget-object v0, p0, Lc/d/a/a/m/o;->w0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Lcom/google/android/material/internal/CheckableImageButton;->isChecked()Z

    move-result v0

    invoke-virtual {p1}, Landroid/widget/ImageButton;->getContext()Landroid/content/Context;

    move-result-object p1

    if-eqz v0, :cond_0

    const v0, 0x7f1100af

    goto :goto_0

    :cond_0
    const v0, 0x7f1100b1

    :goto_0
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lc/d/a/a/m/o;->w0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0, p1}, Landroid/widget/ImageButton;->setContentDescription(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 6

    iget-boolean p3, p0, Lc/d/a/a/m/o;->u0:Z

    if-eqz p3, :cond_0

    const p3, 0x7f0c0077

    goto :goto_0

    :cond_0
    const p3, 0x7f0c0076

    :goto_0
    invoke-virtual {p1, p3, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    iget-boolean p3, p0, Lc/d/a/a/m/o;->u0:Z

    const v0, 0x7f090183

    if-eqz p3, :cond_1

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-static {p2}, Lc/d/a/a/m/o;->J0(Landroid/content/Context;)I

    move-result v1

    const/4 v2, -0x2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p3, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_1

    :cond_1
    const p3, 0x7f090184

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-static {p2}, Lc/d/a/a/m/o;->J0(Landroid/content/Context;)I

    move-result v2

    const/4 v3, -0x1

    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p3, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->q0()Landroid/content/Context;

    move-result-object p3

    .line 1
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const v1, 0x7f0700e1

    invoke-virtual {p3, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    const v2, 0x7f0700e2

    invoke-virtual {p3, v2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result v2

    add-int/2addr v2, v1

    const v1, 0x7f0700e0

    invoke-virtual {p3, v1}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result v1

    add-int/2addr v1, v2

    const v2, 0x7f0700d1

    invoke-virtual {p3, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    sget v4, Lc/d/a/a/m/t;->f:I

    const v5, 0x7f0700cc

    invoke-virtual {p3, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v5

    mul-int v5, v5, v4

    add-int/2addr v4, v3

    const v3, 0x7f0700df

    invoke-virtual {p3, v3}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result v3

    mul-int v3, v3, v4

    add-int/2addr v3, v5

    const v4, 0x7f0700c9

    invoke-virtual {p3, v4}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p3

    add-int/2addr v1, v2

    add-int/2addr v1, v3

    add-int/2addr v1, p3

    .line 2
    invoke-virtual {v0, v1}, Landroid/view/View;->setMinimumHeight(I)V

    :goto_1
    const p3, 0x7f09018e

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    iput-object p3, p0, Lc/d/a/a/m/o;->v0:Landroid/widget/TextView;

    .line 3
    sget-object v0, Lb/h/j/m;->a:Ljava/util/WeakHashMap;

    const/4 v0, 0x1

    invoke-virtual {p3, v0}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    const p3, 0x7f090190

    .line 4
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Lcom/google/android/material/internal/CheckableImageButton;

    iput-object p3, p0, Lc/d/a/a/m/o;->w0:Lcom/google/android/material/internal/CheckableImageButton;

    const p3, 0x7f090194

    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    iget-object v1, p0, Lc/d/a/a/m/o;->t0:Ljava/lang/CharSequence;

    if-eqz v1, :cond_2

    invoke-virtual {p3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_2

    :cond_2
    iget v1, p0, Lc/d/a/a/m/o;->s0:I

    invoke-virtual {p3, v1}, Landroid/widget/TextView;->setText(I)V

    .line 5
    :goto_2
    iget-object p3, p0, Lc/d/a/a/m/o;->w0:Lcom/google/android/material/internal/CheckableImageButton;

    const-string v1, "TOGGLE_BUTTON_TAG"

    invoke-virtual {p3, v1}, Landroid/widget/ImageButton;->setTag(Ljava/lang/Object;)V

    iget-object p3, p0, Lc/d/a/a/m/o;->w0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 6
    new-instance v1, Landroid/graphics/drawable/StateListDrawable;

    invoke-direct {v1}, Landroid/graphics/drawable/StateListDrawable;-><init>()V

    new-array v2, v0, [I

    const v3, 0x10100a0

    const/4 v4, 0x0

    aput v3, v2, v4

    const v3, 0x7f080094

    invoke-static {p2, v3}, Lb/b/d/a/a;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    new-array v2, v4, [I

    const v3, 0x7f080096

    invoke-static {p2, v3}, Lb/b/d/a/a;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    invoke-virtual {v1, v2, p2}, Landroid/graphics/drawable/StateListDrawable;->addState([ILandroid/graphics/drawable/Drawable;)V

    .line 7
    invoke-virtual {p3, v1}, Lb/b/i/l;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object p2, p0, Lc/d/a/a/m/o;->w0:Lcom/google/android/material/internal/CheckableImageButton;

    const/4 p3, 0x0

    invoke-static {p2, p3}, Lb/h/j/m;->t(Landroid/view/View;Lb/h/j/a;)V

    iget-object p2, p0, Lc/d/a/a/m/o;->w0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {p0, p2}, Lc/d/a/a/m/o;->N0(Lcom/google/android/material/internal/CheckableImageButton;)V

    iget-object p2, p0, Lc/d/a/a/m/o;->w0:Lcom/google/android/material/internal/CheckableImageButton;

    new-instance p3, Lc/d/a/a/m/p;

    invoke-direct {p3, p0}, Lc/d/a/a/m/p;-><init>(Lc/d/a/a/m/o;)V

    invoke-virtual {p2, p3}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p2, 0x7f09008e

    .line 8
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/Button;

    iput-object p2, p0, Lc/d/a/a/m/o;->y0:Landroid/widget/Button;

    iget-object p2, p0, Lc/d/a/a/m/o;->o0:Lc/d/a/a/m/d;

    invoke-interface {p2}, Lc/d/a/a/m/d;->f()Z

    move-result p2

    if-eqz p2, :cond_3

    iget-object p2, p0, Lc/d/a/a/m/o;->y0:Landroid/widget/Button;

    invoke-virtual {p2, v0}, Landroid/widget/Button;->setEnabled(Z)V

    goto :goto_3

    :cond_3
    iget-object p2, p0, Lc/d/a/a/m/o;->y0:Landroid/widget/Button;

    invoke-virtual {p2, v4}, Landroid/widget/Button;->setEnabled(Z)V

    :goto_3
    iget-object p2, p0, Lc/d/a/a/m/o;->y0:Landroid/widget/Button;

    const-string p3, "CONFIRM_BUTTON_TAG"

    invoke-virtual {p2, p3}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    iget-object p2, p0, Lc/d/a/a/m/o;->y0:Landroid/widget/Button;

    new-instance p3, Lc/d/a/a/m/o$a;

    invoke-direct {p3, p0}, Lc/d/a/a/m/o$a;-><init>(Lc/d/a/a/m/o;)V

    invoke-virtual {p2, p3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p2, 0x7f09006e

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/Button;

    const-string p3, "CANCEL_BUTTON_TAG"

    invoke-virtual {p2, p3}, Landroid/widget/Button;->setTag(Ljava/lang/Object;)V

    new-instance p3, Lc/d/a/a/m/o$b;

    invoke-direct {p3, p0}, Lc/d/a/a/m/o$b;-><init>(Lc/d/a/a/m/o;)V

    invoke-virtual {p2, p3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object p1
.end method

.method public final g0(Landroid/os/Bundle;)V
    .locals 10

    invoke-super {p0, p1}, Lb/m/b/c;->g0(Landroid/os/Bundle;)V

    iget v0, p0, Lc/d/a/a/m/o;->n0:I

    const-string v1, "OVERRIDE_THEME_RES_ID"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    iget-object v0, p0, Lc/d/a/a/m/o;->o0:Lc/d/a/a/m/d;

    const-string v1, "DATE_SELECTOR_KEY"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    new-instance v0, Lc/d/a/a/m/a$b;

    iget-object v1, p0, Lc/d/a/a/m/o;->q0:Lc/d/a/a/m/a;

    invoke-direct {v0, v1}, Lc/d/a/a/m/a$b;-><init>(Lc/d/a/a/m/a;)V

    iget-object v1, p0, Lc/d/a/a/m/o;->r0:Lc/d/a/a/m/g;

    .line 1
    iget-object v1, v1, Lc/d/a/a/m/g;->Z:Lc/d/a/a/m/s;

    if-eqz v1, :cond_0

    .line 2
    iget-wide v1, v1, Lc/d/a/a/m/s;->h:J

    .line 3
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    iput-object v1, v0, Lc/d/a/a/m/a$b;->c:Ljava/lang/Long;

    .line 4
    :cond_0
    iget-object v1, v0, Lc/d/a/a/m/a$b;->c:Ljava/lang/Long;

    if-nez v1, :cond_2

    .line 5
    invoke-static {}, Lc/d/a/a/m/s;->p()Lc/d/a/a/m/s;

    move-result-object v1

    iget-wide v1, v1, Lc/d/a/a/m/s;->h:J

    .line 6
    iget-wide v3, v0, Lc/d/a/a/m/a$b;->a:J

    cmp-long v5, v3, v1

    if-gtz v5, :cond_1

    iget-wide v5, v0, Lc/d/a/a/m/a$b;->b:J

    cmp-long v7, v1, v5

    if-gtz v7, :cond_1

    goto :goto_0

    :cond_1
    move-wide v1, v3

    :goto_0
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    iput-object v1, v0, Lc/d/a/a/m/a$b;->c:Ljava/lang/Long;

    :cond_2
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    iget-object v2, v0, Lc/d/a/a/m/a$b;->d:Lc/d/a/a/m/a$c;

    const-string v3, "DEEP_COPY_VALIDATOR_KEY"

    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    new-instance v2, Lc/d/a/a/m/a;

    iget-wide v4, v0, Lc/d/a/a/m/a$b;->a:J

    invoke-static {v4, v5}, Lc/d/a/a/m/s;->l(J)Lc/d/a/a/m/s;

    move-result-object v5

    iget-wide v6, v0, Lc/d/a/a/m/a$b;->b:J

    invoke-static {v6, v7}, Lc/d/a/a/m/s;->l(J)Lc/d/a/a/m/s;

    move-result-object v6

    iget-object v0, v0, Lc/d/a/a/m/a$b;->c:Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    invoke-static {v7, v8}, Lc/d/a/a/m/s;->l(J)Lc/d/a/a/m/s;

    move-result-object v7

    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Lc/d/a/a/m/a$c;

    const/4 v9, 0x0

    move-object v4, v2

    invoke-direct/range {v4 .. v9}, Lc/d/a/a/m/a;-><init>(Lc/d/a/a/m/s;Lc/d/a/a/m/s;Lc/d/a/a/m/s;Lc/d/a/a/m/a$c;Lc/d/a/a/m/a$a;)V

    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    .line 7
    invoke-virtual {p1, v0, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    iget v0, p0, Lc/d/a/a/m/o;->s0:I

    const-string v1, "TITLE_TEXT_RES_ID_KEY"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    iget-object v0, p0, Lc/d/a/a/m/o;->t0:Ljava/lang/CharSequence;

    const-string v1, "TITLE_TEXT_KEY"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    return-void
.end method

.method public h0()V
    .locals 9

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    .line 2
    iget-object v0, p0, Lb/m/b/c;->f0:Landroid/app/Dialog;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, p0, Lb/m/b/c;->g0:Z

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 3
    :cond_0
    invoke-virtual {p0}, Lb/m/b/c;->I0()Landroid/app/Dialog;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    iget-boolean v1, p0, Lc/d/a/a/m/o;->u0:Z

    if-eqz v1, :cond_1

    const/4 v1, -0x1

    invoke-virtual {v0, v1, v1}, Landroid/view/Window;->setLayout(II)V

    iget-object v1, p0, Lc/d/a/a/m/o;->x0:Lc/d/a/a/x/g;

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_0

    :cond_1
    const/4 v1, -0x2

    invoke-virtual {v0, v1, v1}, Landroid/view/Window;->setLayout(II)V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->t()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f0700d2

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result v8

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1, v8, v8, v8, v8}, Landroid/graphics/Rect;-><init>(IIII)V

    new-instance v2, Landroid/graphics/drawable/InsetDrawable;

    iget-object v4, p0, Lc/d/a/a/m/o;->x0:Lc/d/a/a/x/g;

    move-object v3, v2

    move v5, v8

    move v6, v8

    move v7, v8

    invoke-direct/range {v3 .. v8}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    invoke-virtual {v0, v2}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    new-instance v2, Lc/d/a/a/n/a;

    invoke-virtual {p0}, Lb/m/b/c;->I0()Landroid/app/Dialog;

    move-result-object v3

    invoke-direct {v2, v3, v1}, Lc/d/a/a/n/a;-><init>(Landroid/app/Dialog;Landroid/graphics/Rect;)V

    invoke-virtual {v0, v2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    :goto_0
    invoke-virtual {p0}, Lc/d/a/a/m/o;->L0()V

    return-void
.end method

.method public i0()V
    .locals 1

    iget-object v0, p0, Lc/d/a/a/m/o;->p0:Lc/d/a/a/m/x;

    .line 1
    iget-object v0, v0, Lc/d/a/a/m/x;->V:Ljava/util/LinkedHashSet;

    invoke-virtual {v0}, Ljava/util/LinkedHashSet;->clear()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    .line 3
    iget-object v0, p0, Lb/m/b/c;->f0:Landroid/app/Dialog;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Dialog;->hide()V

    :cond_0
    return-void
.end method

.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 2

    iget-object v0, p0, Lc/d/a/a/m/o;->l0:Ljava/util/LinkedHashSet;

    invoke-virtual {v0}, Ljava/util/LinkedHashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/DialogInterface$OnCancelListener;

    invoke-interface {v1, p1}, Landroid/content/DialogInterface$OnCancelListener;->onCancel(Landroid/content/DialogInterface;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 2

    iget-object v0, p0, Lc/d/a/a/m/o;->m0:Ljava/util/LinkedHashSet;

    invoke-virtual {v0}, Ljava/util/LinkedHashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/DialogInterface$OnDismissListener;

    invoke-interface {v1, p1}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    goto :goto_0

    .line 1
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    .line 2
    check-cast v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    :cond_1
    invoke-super {p0, p1}, Lb/m/b/c;->onDismiss(Landroid/content/DialogInterface;)V

    return-void
.end method
