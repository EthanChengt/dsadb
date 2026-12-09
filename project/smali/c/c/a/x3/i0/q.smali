.class public Lc/c/a/x3/i0/q;
.super Lc/c/a/x3/g0;
.source ""


# static fields
.field public static final synthetic y0:I


# instance fields
.field public X:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc/c/a/x3/i0/u;",
            ">;"
        }
    .end annotation
.end field

.field public Y:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc/c/a/x3/i0/u;",
            ">;"
        }
    .end annotation
.end field

.field public Z:Landroid/view/View;

.field public a0:Landroidx/recyclerview/widget/RecyclerView;

.field public b0:Lc/c/a/x3/i0/o;

.field public c0:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

.field public d0:Lc/c/a/a4/j;

.field public e0:Lc/c/a/a4/h;

.field public f0:Landroid/widget/ProgressBar;

.field public g0:Landroid/widget/ProgressBar;

.field public h0:I

.field public final i0:[Z

.field public j0:Lc/c/a/r3;

.field public k0:Ljava/lang/StringBuilder;

.field public l0:Lc/c/a/x3/i0/u;

.field public final m0:Ljava/lang/String;

.field public final n0:Ljava/lang/String;

.field public final o0:Ljava/lang/String;

.field public final p0:Ljava/lang/String;

.field public final q0:Ljava/lang/String;

.field public final r0:Ljava/lang/String;

.field public final s0:Ljava/lang/String;

.field public final t0:Ljava/lang/String;

.field public final u0:Ljava/lang/String;

.field public final v0:[Ljava/lang/String;

.field public w0:Landroid/view/Menu;

.field public x0:Lc/c/a/x3/i0/p;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/c/a/x3/g0;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    const/4 v0, 0x4

    new-array v0, v0, [Z

    fill-array-data v0, :array_0

    iput-object v0, p0, Lc/c/a/x3/i0/q;->i0:[Z

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/q;->m0:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/q;->n0:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/q;->o0:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/q;->p0:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/q;->q0:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/q;->r0:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/q;->s0:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/q;->t0:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/q;->u0:Ljava/lang/String;

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/String;

    iput-object v0, p0, Lc/c/a/x3/i0/q;->v0:[Ljava/lang/String;

    return-void

    nop

    :array_0
    .array-data 1
        0x1t
        0x1t
        0x1t
        0x1t
    .end array-data
.end method


# virtual methods
.method public H0()V
    .locals 3

    invoke-super {p0}, Lc/c/a/x3/g0;->H0()V

    iget-object v0, p0, Lc/c/a/x3/i0/q;->x0:Lc/c/a/x3/i0/p;

    if-nez v0, :cond_0

    new-instance v0, Lc/c/a/x3/i0/p;

    invoke-direct {v0, p0}, Lc/c/a/x3/i0/p;-><init>(Lc/c/a/x3/i0/q;)V

    iput-object v0, p0, Lc/c/a/x3/i0/q;->x0:Lc/c/a/x3/i0/p;

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lc/c/a/x3/i0/q;->k0:Ljava/lang/StringBuilder;

    new-instance v0, Lc/c/a/r3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/r3;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lc/c/a/x3/i0/q;->j0:Lc/c/a/r3;

    new-instance v1, Landroid/os/Handler;

    new-instance v2, Lc/c/a/x3/i0/h;

    invoke-direct {v2, p0}, Lc/c/a/x3/i0/h;-><init>(Lc/c/a/x3/i0/q;)V

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    iput-object v1, v0, Lc/c/a/r3;->j:Landroid/os/Handler;

    return-void
.end method

.method public I0()V
    .locals 1

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v0

    invoke-virtual {v0}, Lcom/didjdk/adbhelper/MainActivity;->x()V

    return-void
.end method

.method public J0(Z)V
    .locals 5

    iget-object v0, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, Lc/c/a/x3/i0/q;->i0:[Z

    const/4 v1, 0x0

    aget-boolean v2, v0, v1

    const/4 v3, 0x2

    if-eqz v2, :cond_1

    aget-boolean v0, v0, v3

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/c/a/x3/i0/u;

    iget-boolean v4, v2, Lc/c/a/x3/i0/u;->g:Z

    if-eqz v4, :cond_0

    iget-boolean v4, v2, Lc/c/a/x3/i0/u;->f:Z

    if-eqz v4, :cond_0

    iget-object v4, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lc/c/a/x3/i0/q;->i0:[Z

    aget-boolean v1, v0, v1

    const/4 v2, 0x3

    if-eqz v1, :cond_3

    aget-boolean v0, v0, v2

    if-eqz v0, :cond_3

    iget-object v0, p0, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/c/a/x3/i0/u;

    iget-boolean v4, v1, Lc/c/a/x3/i0/u;->g:Z

    if-eqz v4, :cond_2

    iget-boolean v4, v1, Lc/c/a/x3/i0/u;->f:Z

    if-nez v4, :cond_2

    iget-object v4, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    iget-object v0, p0, Lc/c/a/x3/i0/q;->i0:[Z

    const/4 v1, 0x1

    aget-boolean v4, v0, v1

    if-eqz v4, :cond_5

    aget-boolean v0, v0, v3

    if-eqz v0, :cond_5

    iget-object v0, p0, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/c/a/x3/i0/u;

    iget-boolean v4, v3, Lc/c/a/x3/i0/u;->g:Z

    if-nez v4, :cond_4

    iget-boolean v4, v3, Lc/c/a/x3/i0/u;->f:Z

    if-eqz v4, :cond_4

    iget-object v4, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    iget-object v0, p0, Lc/c/a/x3/i0/q;->i0:[Z

    aget-boolean v1, v0, v1

    if-eqz v1, :cond_7

    aget-boolean v0, v0, v2

    if-eqz v0, :cond_7

    iget-object v0, p0, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/c/a/x3/i0/u;

    iget-boolean v2, v1, Lc/c/a/x3/i0/u;->g:Z

    if-nez v2, :cond_6

    iget-boolean v2, v1, Lc/c/a/x3/i0/u;->f:Z

    if-nez v2, :cond_6

    iget-object v2, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_7
    invoke-virtual {p0, p1}, Lc/c/a/x3/i0/q;->N0(Z)V

    return-void
.end method

.method public K0(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/c/a/x3/i0/u;

    iget-object v2, v1, Lc/c/a/x3/i0/u;->c:Ljava/lang/String;

    invoke-virtual {v2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_1

    iget-object v2, v1, Lc/c/a/x3/i0/u;->d:Ljava/lang/String;

    invoke-virtual {v2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_0

    :cond_1
    iget-object v2, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lc/c/a/x3/i0/q;->N0(Z)V

    return-void
.end method

.method public final L0(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V
    .locals 3

    new-instance v0, Lc/c/a/a4/h;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lc/c/a/x3/i0/q;->e0:Lc/c/a/a4/h;

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    .line 1
    iget-object v2, v0, Lc/c/a/a4/h;->b:Landroid/widget/TextView;

    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, v0, Lc/c/a/a4/h;->b:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_0
    if-eqz p2, :cond_1

    .line 2
    iget-object p1, p0, Lc/c/a/x3/i0/q;->e0:Lc/c/a/a4/h;

    .line 3
    iget-object v0, p1, Lc/c/a/a4/h;->c:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p1, Lc/c/a/a4/h;->c:Landroid/widget/TextView;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    :cond_1
    iget-object p1, p0, Lc/c/a/x3/i0/q;->e0:Lc/c/a/a4/h;

    const p2, 0x7f1100bf

    invoke-virtual {p0, p2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lc/c/a/a4/h;->c(Ljava/lang/String;)V

    if-eqz p3, :cond_2

    iget-object p1, p0, Lc/c/a/x3/i0/q;->e0:Lc/c/a/a4/h;

    const p2, 0x7f110035

    invoke-virtual {p0, p2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lc/c/a/a4/h;->b(Ljava/lang/String;)V

    iget-object p1, p0, Lc/c/a/x3/i0/q;->e0:Lc/c/a/a4/h;

    iget-object p1, p1, Lc/c/a/a4/h;->e:Landroid/widget/Button;

    invoke-virtual {p1, p3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_2
    iget-object p1, p0, Lc/c/a/x3/i0/q;->e0:Lc/c/a/a4/h;

    .line 5
    iget-object p1, p1, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void
.end method

.method public final M0(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, Lc/c/a/x3/i0/q;->e0:Lc/c/a/a4/h;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 2
    :cond_0
    new-instance v0, Lc/c/a/a4/j;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/a4/j;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lc/c/a/x3/i0/q;->d0:Lc/c/a/a4/j;

    .line 3
    iget-object v1, v0, Lc/c/a/a4/j;->c:Landroid/widget/TextView;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, v0, Lc/c/a/a4/j;->c:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    iget-object p1, p0, Lc/c/a/x3/i0/q;->d0:Lc/c/a/a4/j;

    .line 5
    iget-object p1, p1, Lc/c/a/a4/j;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void
.end method

.method public N0(Z)V
    .locals 3

    iget-object v0, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    sget-object v1, Lc/c/a/x3/i0/m;->b:Lc/c/a/x3/i0/m;

    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    iget v0, p0, Lc/c/a/x3/i0/q;->h0:I

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    sget-object v1, Lc/c/a/x3/i0/f;->b:Lc/c/a/x3/i0/f;

    goto :goto_0

    :cond_1
    sget-object v0, Ljava/util/Locale;->CHINA:Ljava/util/Locale;

    invoke-static {v0}, Ljava/text/Collator;->getInstance(Ljava/util/Locale;)Ljava/text/Collator;

    move-result-object v0

    iget-object v1, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    new-instance v2, Lc/c/a/x3/i0/n;

    invoke-direct {v2, v0}, Lc/c/a/x3/i0/n;-><init>(Ljava/text/Collator;)V

    invoke-static {v1, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    sget-object v1, Lc/c/a/x3/i0/j;->b:Lc/c/a/x3/i0/j;

    :goto_0
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    :goto_1
    iget-object v0, p0, Lc/c/a/x3/i0/q;->b0:Lc/c/a/x3/i0/o;

    .line 1
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    if-eqz p1, :cond_3

    .line 2
    iget-object p1, p0, Lc/c/a/x3/i0/q;->a0:Landroidx/recyclerview/widget/RecyclerView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    :cond_3
    return-void
.end method

.method public O(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 3

    iput-object p1, p0, Lc/c/a/x3/i0/q;->w0:Landroid/view/Menu;

    invoke-interface {p1}, Landroid/view/Menu;->clear()V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lb/s/m;->J(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_0

    const v0, 0x7f0d0003

    invoke-virtual {p2, v0, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    :cond_0
    const v0, 0x7f0d0001

    invoke-virtual {p2, v0, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    const v0, 0x7f0d0004

    invoke-virtual {p2, v0, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    const v0, 0x7f0d0002

    invoke-virtual {p2, v0, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    iget p2, p0, Lc/c/a/x3/i0/q;->h0:I

    const/4 v0, 0x1

    if-nez p2, :cond_1

    const p2, 0x7f09015b

    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p2

    invoke-interface {p2, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    :cond_1
    iget p2, p0, Lc/c/a/x3/i0/q;->h0:I

    if-ne p2, v0, :cond_2

    const p2, 0x7f090159

    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p2

    invoke-interface {p2, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    :cond_2
    iget p2, p0, Lc/c/a/x3/i0/q;->h0:I

    const/4 v1, 0x2

    if-ne p2, v1, :cond_3

    const p2, 0x7f090162

    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p2

    invoke-interface {p2, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    :cond_3
    iget-object p2, p0, Lc/c/a/x3/i0/q;->i0:[Z

    const/4 v2, 0x0

    aget-boolean p2, p2, v2

    if-eqz p2, :cond_4

    const p2, 0x7f090160

    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p2

    invoke-interface {p2, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    :cond_4
    iget-object p2, p0, Lc/c/a/x3/i0/q;->i0:[Z

    aget-boolean p2, p2, v0

    if-eqz p2, :cond_5

    const p2, 0x7f090161

    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p2

    invoke-interface {p2, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    :cond_5
    iget-object p2, p0, Lc/c/a/x3/i0/q;->i0:[Z

    aget-boolean p2, p2, v1

    if-eqz p2, :cond_6

    const p2, 0x7f09015f

    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p2

    invoke-interface {p2, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    :cond_6
    iget-object p2, p0, Lc/c/a/x3/i0/q;->i0:[Z

    const/4 v1, 0x3

    aget-boolean p2, p2, v1

    if-eqz p2, :cond_7

    const p2, 0x7f09015e

    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p1

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    :cond_7
    return-void
.end method

.method public P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    const p3, 0x7f0c0046

    const/4 v0, 0x0

    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/i0/q;->Z:Landroid/view/View;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const p2, 0x7f0900c3

    invoke-virtual {p1, p2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    iput-object p1, p0, Lc/c/a/x3/i0/q;->c0:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    new-instance p2, Lc/c/a/x3/i0/g;

    invoke-direct {p2, p0}, Lc/c/a/x3/i0/g;-><init>(Lc/c/a/x3/i0/q;)V

    invoke-virtual {p1, p2}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/i0/q;->Z:Landroid/view/View;

    const p2, 0x7f0901c1

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ProgressBar;

    iput-object p1, p0, Lc/c/a/x3/i0/q;->f0:Landroid/widget/ProgressBar;

    iget-object p1, p0, Lc/c/a/x3/i0/q;->Z:Landroid/view/View;

    const p2, 0x7f0901c2

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ProgressBar;

    iput-object p1, p0, Lc/c/a/x3/i0/q;->g0:Landroid/widget/ProgressBar;

    iget-object p1, p0, Lc/c/a/x3/i0/q;->Z:Landroid/view/View;

    const p2, 0x7f0901cd

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    iput-object p1, p0, Lc/c/a/x3/i0/q;->a0:Landroidx/recyclerview/widget/RecyclerView;

    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p2

    invoke-direct {p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    iget-object p2, p0, Lc/c/a/x3/i0/q;->a0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    new-instance p1, Lc/c/a/x3/i0/o;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p2

    iget-object p3, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    new-instance v1, Lc/c/a/x3/i0/q$a;

    invoke-direct {v1, p0}, Lc/c/a/x3/i0/q$a;-><init>(Lc/c/a/x3/i0/q;)V

    invoke-direct {p1, p2, p3, v1}, Lc/c/a/x3/i0/o;-><init>(Landroid/content/Context;Ljava/util/List;Lc/c/a/x3/i0/o$a;)V

    iput-object p1, p0, Lc/c/a/x3/i0/q;->b0:Lc/c/a/x3/i0/o;

    iget-object p2, p0, Lc/c/a/x3/i0/q;->a0:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->w0(Z)V

    iget-object p1, p0, Lc/c/a/x3/i0/q;->g0:Landroid/widget/ProgressBar;

    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setVisibility(I)V

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p1

    iget-object p1, p1, Lcom/didjdk/adbhelper/MainActivity;->H:Lc/c/a/m3;

    iget-object p1, p1, Lc/c/a/m3;->a:Ljava/util/List;

    const/4 p2, 0x4

    invoke-interface {p1, p2, p0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p1

    iget p1, p1, Lcom/didjdk/adbhelper/MainActivity;->z:I

    if-ne p1, p2, :cond_0

    invoke-virtual {p0}, Lc/c/a/x3/i0/q;->H0()V

    :cond_0
    iget-object p1, p0, Lc/c/a/x3/i0/q;->Z:Landroid/view/View;

    return-object p1
.end method

.method public Q()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    return-void
.end method

.method public R()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    return-void
.end method

.method public Y(Landroid/view/MenuItem;)Z
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NonConstantResourceId"
        }
    .end annotation

    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    const v1, 0x7f0901e4

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    packed-switch v0, :pswitch_data_0

    goto/16 :goto_3

    :pswitch_0
    invoke-interface {p1, v3}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    iput v1, p0, Lc/c/a/x3/i0/q;->h0:I

    goto/16 :goto_2

    :pswitch_1
    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result v0

    xor-int/2addr v0, v3

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    iget-object v0, p0, Lc/c/a/x3/i0/q;->i0:[Z

    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result p1

    aput-boolean p1, v0, v3

    goto :goto_0

    :pswitch_2
    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result v0

    xor-int/2addr v0, v3

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    iget-object v0, p0, Lc/c/a/x3/i0/q;->i0:[Z

    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result p1

    aput-boolean p1, v0, v2

    invoke-virtual {p0, v3}, Lc/c/a/x3/i0/q;->J0(Z)V

    goto/16 :goto_3

    :pswitch_3
    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result v0

    xor-int/2addr v0, v3

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    iget-object v0, p0, Lc/c/a/x3/i0/q;->i0:[Z

    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result p1

    aput-boolean p1, v0, v1

    goto :goto_0

    :pswitch_4
    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result v0

    xor-int/2addr v0, v3

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    iget-object v0, p0, Lc/c/a/x3/i0/q;->i0:[Z

    const/4 v1, 0x3

    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result p1

    aput-boolean p1, v0, v1

    :goto_0
    invoke-virtual {p0, v2}, Lc/c/a/x3/i0/q;->J0(Z)V

    goto/16 :goto_3

    :pswitch_5
    iget-object p1, p0, Lc/c/a/x3/i0/q;->j0:Lc/c/a/r3;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "shell cmd package list packages -u 2>&1;echo "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/c/a/x3/i0/q;->t0:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "shell cmd package list packages 2>&1;echo "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/c/a/x3/i0/q;->s0:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    const-string p1, "\u8bf7\u7a0d\u5019..."

    invoke-virtual {p0, p1}, Lc/c/a/x3/i0/q;->M0(Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_6
    iget-object p1, p0, Lc/c/a/x3/i0/q;->w0:Landroid/view/Menu;

    const v0, 0x7f09015a

    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p1

    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lc/c/a/x3/i0/q;->x0:Lc/c/a/x3/i0/p;

    if-eqz p1, :cond_4

    iget-boolean p1, p1, Lc/c/a/x3/i0/p;->s:Z

    if-eqz p1, :cond_4

    iget-object p1, p0, Lc/c/a/x3/i0/q;->g0:Landroid/widget/ProgressBar;

    invoke-virtual {p1, v2}, Landroid/widget/ProgressBar;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    iget-object p1, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    goto :goto_1

    :cond_0
    iget-object p1, p0, Lc/c/a/x3/i0/q;->x0:Lc/c/a/x3/i0/p;

    .line 1
    iget-boolean v0, p1, Lc/c/a/x3/i0/p;->s:Z

    if-eqz v0, :cond_4

    iput v2, p1, Lc/c/a/x3/i0/p;->p:I

    iput-boolean v2, p1, Lc/c/a/x3/i0/p;->o:Z

    iput v2, p1, Lc/c/a/x3/i0/p;->q:I

    iget-object v0, p1, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object v0, v0, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p1, Lc/c/a/x3/i0/p;->j:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p1, Lc/c/a/x3/i0/p;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ";echo "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p1, Lc/c/a/x3/i0/p;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object p1, p1, Lc/c/a/x3/i0/p;->l:Lc/c/a/r3;

    invoke-virtual {p1, v0}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    goto/16 :goto_3

    .line 2
    :pswitch_7
    invoke-interface {p1, v3}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    iput v2, p0, Lc/c/a/x3/i0/q;->h0:I

    goto :goto_2

    :pswitch_8
    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lc/c/a/x3/i0/q;->x0:Lc/c/a/x3/i0/p;

    if-eqz v0, :cond_4

    iget-boolean v0, v0, Lc/c/a/x3/i0/p;->s:Z

    if-eqz v0, :cond_4

    iget-object v0, p0, Lc/c/a/x3/i0/q;->g0:Landroid/widget/ProgressBar;

    invoke-virtual {v0, v2}, Landroid/widget/ProgressBar;->setVisibility(I)V

    invoke-interface {p1, v3}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    iget-object p1, p0, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    iget-object p1, p0, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    iget-object p1, p0, Lc/c/a/x3/i0/q;->b0:Lc/c/a/x3/i0/o;

    .line 3
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    .line 4
    :goto_1
    iget-object p1, p0, Lc/c/a/x3/i0/q;->x0:Lc/c/a/x3/i0/p;

    iget-object v0, p0, Lc/c/a/x3/i0/q;->j0:Lc/c/a/r3;

    invoke-virtual {p1, v0}, Lc/c/a/x3/i0/p;->c(Lc/c/a/r3;)V

    goto :goto_3

    :cond_1
    invoke-interface {p1, v2}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    goto :goto_3

    :pswitch_9
    invoke-interface {p1, v3}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    iput v3, p0, Lc/c/a/x3/i0/q;->h0:I

    :goto_2
    invoke-virtual {p0, v3}, Lc/c/a/x3/i0/q;->N0(Z)V

    goto :goto_3

    :cond_2
    iget-object v0, p0, Lc/c/a/x3/i0/q;->w0:Landroid/view/Menu;

    if-eqz v0, :cond_3

    const v1, 0x7f090158

    invoke-interface {v0, v1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v0

    invoke-interface {v0, v2}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    iget-object v0, p0, Lc/c/a/x3/i0/q;->w0:Landroid/view/Menu;

    const v1, 0x7f090157

    invoke-interface {v0, v1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v0

    invoke-interface {v0, v2}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    :cond_3
    invoke-interface {p1}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/widget/SearchView;

    invoke-virtual {v0, v2}, Landroidx/appcompat/widget/SearchView;->setIconified(Z)V

    new-instance v1, Lc/c/a/x3/i0/q$b;

    invoke-direct {v1, p0}, Lc/c/a/x3/i0/q$b;-><init>(Lc/c/a/x3/i0/q;)V

    invoke-interface {p1, v1}, Landroid/view/MenuItem;->setOnActionExpandListener(Landroid/view/MenuItem$OnActionExpandListener;)Landroid/view/MenuItem;

    new-instance p1, Lc/c/a/x3/i0/q$c;

    invoke-direct {p1, p0}, Lc/c/a/x3/i0/q$c;-><init>(Lc/c/a/x3/i0/q;)V

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/SearchView;->setOnQueryTextListener(Landroidx/appcompat/widget/SearchView$m;)V

    :cond_4
    :goto_3
    return v3

    nop

    :pswitch_data_0
    .packed-switch 0x7f090159
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public i0()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    return-void
.end method
