.class public Lc/c/a/x3/k0/t;
.super Lc/c/a/x3/g0;
.source ""


# static fields
.field public static final synthetic J0:I


# instance fields
.field public A0:I

.field public B0:I

.field public C0:I

.field public D0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public E0:I

.field public F0:Lc/c/a/a4/j;

.field public G0:Ljava/lang/String;

.field public H0:Lc/c/a/x3/k0/v;

.field public I0:Lc/c/a/a4/k;

.field public final X:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/c/a/x3/k0/v;",
            ">;"
        }
    .end annotation
.end field

.field public Y:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field public Z:Landroidx/recyclerview/widget/RecyclerView;

.field public a0:Lc/c/a/x3/k0/q;

.field public b0:Ljava/lang/String;

.field public c0:Z

.field public d0:Ljava/lang/String;

.field public e0:Ljava/lang/StringBuilder;

.field public f0:Ljava/lang/StringBuilder;

.field public final g0:Ljava/lang/String;

.field public final h0:Ljava/lang/String;

.field public final i0:Ljava/lang/String;

.field public final j0:Ljava/lang/String;

.field public k0:Lc/c/a/r3;

.field public l0:Lc/c/a/r3;

.field public m0:Lc/c/a/r3;

.field public n0:Landroid/widget/Button;

.field public o0:Landroid/widget/Button;

.field public p0:Landroid/widget/Button;

.field public q0:Landroid/widget/Button;

.field public r0:Landroid/widget/LinearLayout;

.field public s0:Landroid/widget/LinearLayout;

.field public t0:Landroid/widget/TextView;

.field public u0:Landroid/widget/TextView;

.field public v0:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

.field public w0:Z

.field public x0:Z

.field public y0:[I

.field public z0:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lc/c/a/x3/g0;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/x3/k0/t;->c0:Z

    const-string v1, "/sdcard"

    iput-object v1, p0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lc/c/a/x3/k0/t;->g0:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lc/c/a/x3/k0/t;->h0:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lc/c/a/x3/k0/t;->i0:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lc/c/a/x3/k0/t;->j0:Ljava/lang/String;

    iput-boolean v0, p0, Lc/c/a/x3/k0/t;->w0:Z

    const/4 v1, 0x1

    iput-boolean v1, p0, Lc/c/a/x3/k0/t;->x0:Z

    const/4 v1, 0x5

    new-array v1, v1, [I

    fill-array-data v1, :array_0

    iput-object v1, p0, Lc/c/a/x3/k0/t;->y0:[I

    iput v0, p0, Lc/c/a/x3/k0/t;->A0:I

    iput v0, p0, Lc/c/a/x3/k0/t;->B0:I

    iput v0, p0, Lc/c/a/x3/k0/t;->C0:I

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lc/c/a/x3/k0/t;->D0:Ljava/util/List;

    iput v0, p0, Lc/c/a/x3/k0/t;->E0:I

    return-void

    :array_0
    .array-data 4
        0x0
        0x1
        -0x1
        -0x1
        -0x1
    .end array-data
.end method


# virtual methods
.method public H0()V
    .locals 8

    invoke-super {p0}, Lc/c/a/x3/g0;->H0()V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/Activity;->getCacheDir()Ljava/io/File;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "/tmp/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/k0/t;->G0:Ljava/lang/String;

    iget-object v0, p0, Lc/c/a/x3/k0/t;->Y:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    invoke-static {v0}, Lb/s/j;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v2, "show_hide_files"

    const/4 v3, 0x0

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lc/c/a/x3/k0/t;->x0:Z

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lc/c/a/x3/k0/t;->e0:Ljava/lang/StringBuilder;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lc/c/a/x3/k0/t;->f0:Ljava/lang/StringBuilder;

    new-instance v0, Lc/c/a/r3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    invoke-direct {v0, v2}, Lc/c/a/r3;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lc/c/a/x3/k0/t;->k0:Lc/c/a/r3;

    iput-boolean v1, v0, Lc/c/a/r3;->h:Z

    new-instance v2, Landroid/os/Handler;

    new-instance v3, Lc/c/a/x3/k0/t$j;

    invoke-direct {v3, p0}, Lc/c/a/x3/k0/t$j;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    iput-object v2, v0, Lc/c/a/r3;->j:Landroid/os/Handler;

    iget-object v0, p0, Lc/c/a/x3/k0/t;->k0:Lc/c/a/r3;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "shell"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v2, Lc/c/a/x3/k0/h;

    invoke-direct {v2, p0}, Lc/c/a/x3/k0/h;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v4

    iget-wide v4, v4, Lcom/didjdk/adbhelper/MainActivity;->s:J

    invoke-virtual {v0, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v2, Lc/c/a/x3/k0/e;

    invoke-direct {v2, p0}, Lc/c/a/x3/k0/e;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v4

    iget-wide v4, v4, Lcom/didjdk/adbhelper/MainActivity;->s:J

    const-wide/16 v6, 0x2

    mul-long v4, v4, v6

    invoke-virtual {v0, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    new-instance v0, Lc/c/a/r3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    invoke-direct {v0, v2}, Lc/c/a/r3;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lc/c/a/x3/k0/t;->l0:Lc/c/a/r3;

    new-instance v2, Landroid/os/Handler;

    new-instance v4, Lc/c/a/x3/k0/l;

    invoke-direct {v4, p0}, Lc/c/a/x3/k0/l;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-direct {v2, v4}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    iput-object v2, v0, Lc/c/a/r3;->j:Landroid/os/Handler;

    new-instance v0, Lc/c/a/r3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    invoke-direct {v0, v2}, Lc/c/a/r3;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lc/c/a/x3/k0/t;->m0:Lc/c/a/r3;

    iput-boolean v1, v0, Lc/c/a/r3;->h:Z

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lc/c/a/x3/k0/d;

    invoke-direct {v1, p0}, Lc/c/a/x3/k0/d;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v2

    iget-wide v2, v2, Lcom/didjdk/adbhelper/MainActivity;->s:J

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    iget-object v0, p0, Lc/c/a/x3/k0/t;->m0:Lc/c/a/r3;

    new-instance v1, Landroid/os/Handler;

    new-instance v2, Lc/c/a/x3/k0/t$a;

    invoke-direct {v2, p0}, Lc/c/a/x3/k0/t$a;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    iput-object v1, v0, Lc/c/a/r3;->j:Landroid/os/Handler;

    return-void
.end method

.method public I0()V
    .locals 1

    iget-boolean v0, p0, Lc/c/a/x3/k0/t;->w0:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lc/c/a/x3/k0/t;->O0(Z)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lc/c/a/x3/k0/t;->M0()V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    check-cast v0, Lcom/didjdk/adbhelper/MainActivity;

    invoke-virtual {v0}, Lcom/didjdk/adbhelper/MainActivity;->x()V

    :goto_0
    return-void
.end method

.method public final J0()V
    .locals 3

    iget-object v0, p0, Lc/c/a/x3/k0/t;->D0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/c/a/x3/k0/v;

    iget-boolean v2, v1, Lc/c/a/x3/k0/v;->r:Z

    if-eqz v2, :cond_0

    iget-object v2, p0, Lc/c/a/x3/k0/t;->D0:Ljava/util/List;

    iget-object v1, v1, Lc/c/a/x3/k0/v;->l:Ljava/lang/String;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final K0(Lc/c/a/x3/k0/v;)V
    .locals 2

    iget-boolean v0, p1, Lc/c/a/x3/k0/v;->r:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p1, Lc/c/a/x3/k0/v;->r:Z

    iget p1, p0, Lc/c/a/x3/k0/t;->A0:I

    sub-int/2addr p1, v1

    goto :goto_0

    :cond_0
    iput-boolean v1, p1, Lc/c/a/x3/k0/v;->r:Z

    iget p1, p0, Lc/c/a/x3/k0/t;->A0:I

    add-int/2addr p1, v1

    :goto_0
    iput p1, p0, Lc/c/a/x3/k0/t;->A0:I

    iget-object p1, p0, Lc/c/a/x3/k0/t;->u0:Landroid/widget/TextView;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const v1, 0x7f11010b

    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lc/c/a/x3/k0/t;->A0:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const v1, 0x7f110083

    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final L0(Landroid/os/Message;)V
    .locals 10

    iget-object v0, p0, Lc/c/a/x3/k0/t;->f0:Ljava/lang/StringBuilder;

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lc/c/a/x3/k0/t;->f0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "echo $?"

    invoke-static {v0}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Lc/c/a/x3/k0/t;->g0:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, Lc/c/a/x3/k0/t;->g0:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    const/4 v1, 0x0

    const/4 v3, 0x1

    const-string v4, "0"

    if-eqz p1, :cond_3

    iget-object p1, p0, Lc/c/a/x3/k0/t;->f0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    iget-object v6, p0, Lc/c/a/x3/k0/t;->g0:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v5, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    const-string v5, "\n"

    invoke-virtual {p1, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    array-length v5, p1

    const/4 v6, 0x0

    :goto_0
    if-ge v6, v5, :cond_2

    aget-object v7, p1, v6

    iget-object v8, p0, Lc/c/a/x3/k0/t;->g0:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_1

    invoke-static {v4}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    iget-object v9, p0, Lc/c/a/x3/k0/t;->g0:Ljava/lang/String;

    invoke-static {v8, v9, v7}, Lc/a/a/a/a;->i(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_0

    iget v7, p0, Lc/c/a/x3/k0/t;->C0:I

    add-int/2addr v7, v3

    iput v7, p0, Lc/c/a/x3/k0/t;->C0:I

    :cond_0
    iget v7, p0, Lc/c/a/x3/k0/t;->B0:I

    sub-int/2addr v7, v3

    iput v7, p0, Lc/c/a/x3/k0/t;->B0:I

    iget-object v7, p0, Lc/c/a/x3/k0/t;->F0:Lc/c/a/a4/j;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const v9, 0x7f1100f1

    invoke-virtual {p0, v9}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v9, p0, Lc/c/a/x3/k0/t;->B0:I

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const v9, 0x7f110083

    invoke-virtual {p0, v9}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Lc/c/a/a4/j;->a(Ljava/lang/String;)V

    :cond_1
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_2
    iget p1, p0, Lc/c/a/x3/k0/t;->B0:I

    if-gtz p1, :cond_3

    iget-object p1, p0, Lc/c/a/x3/k0/t;->F0:Lc/c/a/a4/j;

    .line 1
    iget-object p1, p1, Lc/c/a/a4/j;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 2
    invoke-virtual {p0}, Lc/c/a/x3/k0/t;->N0()V

    iget p1, p0, Lc/c/a/x3/k0/t;->C0:I

    if-lez p1, :cond_3

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    iget v6, p0, Lc/c/a/x3/k0/t;->C0:I

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const v6, 0x7f110067

    invoke-virtual {p0, v6}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {p1, v5}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    iput v1, p0, Lc/c/a/x3/k0/t;->C0:I

    :cond_3
    iget-object p1, p0, Lc/c/a/x3/k0/t;->f0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    iget-object v6, p0, Lc/c/a/x3/k0/t;->h0:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v5, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    iget-object v5, p0, Lc/c/a/x3/k0/t;->h0:Ljava/lang/String;

    invoke-virtual {p1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    const v5, 0x7f1100c6

    if-eqz p1, :cond_5

    iget-object p1, p0, Lc/c/a/x3/k0/t;->f0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v4}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    iget-object v7, p0, Lc/c/a/x3/k0/t;->h0:Ljava/lang/String;

    invoke-static {v6, v7, p1}, Lc/a/a/a/a;->i(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_4

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    invoke-virtual {p0, v5}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v6

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const v6, 0x7f1100c8

    invoke-virtual {p0, v6}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v6

    :goto_1
    invoke-static {p1, v6}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, Lc/c/a/x3/k0/t;->N0()V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->f0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v6

    invoke-virtual {p1, v1, v6}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_5
    iget-object p1, p0, Lc/c/a/x3/k0/t;->f0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    iget-object v7, p0, Lc/c/a/x3/k0/t;->i0:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p1, v6, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    iget-object v6, p0, Lc/c/a/x3/k0/t;->i0:Ljava/lang/String;

    invoke-virtual {p1, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_8

    iget-object p1, p0, Lc/c/a/x3/k0/t;->f0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v6, p0, Lc/c/a/x3/k0/t;->i0:Ljava/lang/String;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v4}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v2, p0, Lc/c/a/x3/k0/t;->i0:Ljava/lang/String;

    invoke-static {v0, v2, p1}, Lc/a/a/a/a;->i(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_6

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    invoke-virtual {p0, v5}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    goto :goto_2

    :cond_6
    iget-object p1, p0, Lc/c/a/x3/k0/t;->I0:Lc/c/a/a4/k;

    .line 3
    iget-object p1, p1, Lc/c/a/a4/k;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 4
    new-instance p1, Ljava/io/File;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lc/c/a/x3/k0/t;->G0:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lc/c/a/x3/k0/t;->H0:Lc/c/a/x3/k0/v;

    iget-object v2, v2, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result p1

    if-eqz p1, :cond_7

    new-instance p1, Ljava/io/File;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getCacheDir()Ljava/io/File;

    move-result-object v0

    const-string v2, "tmp/"

    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v4, p0, Lc/c/a/x3/k0/t;->H0:Lc/c/a/x3/k0/v;

    iget-object v4, v4, Lc/c/a/x3/k0/v;->i:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {p1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    const-string v2, "adb.tool.fileprovider"

    .line 5
    invoke-static {v0, v2}, Landroidx/core/content/FileProvider;->a(Landroid/content/Context;Ljava/lang/String;)Landroidx/core/content/FileProvider$a;

    move-result-object v0

    invoke-interface {v0, p1}, Landroidx/core/content/FileProvider$a;->b(Ljava/io/File;)Landroid/net/Uri;

    move-result-object p1

    .line 6
    new-instance v0, Landroid/content/Intent;

    const-string v2, "android.intent.action.VIEW"

    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lc/c/a/x3/k0/t;->H0:Lc/c/a/x3/k0/v;

    iget-object v2, v2, Lc/c/a/x3/k0/v;->p:Ljava/lang/String;

    invoke-virtual {v0, p1, v2}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v0, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    :cond_7
    :goto_2
    iget-object p1, p0, Lc/c/a/x3/k0/t;->f0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    invoke-virtual {p1, v1, v0}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_8
    return-void
.end method

.method public final M0()V
    .locals 3

    iget-object v0, p0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "/"

    invoke-virtual {v0, v2}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v2

    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    invoke-virtual {p0}, Lc/c/a/x3/k0/t;->N0()V

    :cond_0
    return-void
.end method

.method public final N0()V
    .locals 6

    iget-object v0, p0, Lc/c/a/x3/k0/t;->Y:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    iget-boolean v0, p0, Lc/c/a/x3/k0/t;->c0:Z

    if-nez v0, :cond_0

    const-string v0, "-lL"

    goto :goto_0

    :cond_0
    const-string v0, "-l"

    :goto_0
    iget-boolean v1, p0, Lc/c/a/x3/k0/t;->x0:Z

    if-eqz v1, :cond_1

    const-string v1, "a"

    invoke-static {v0, v1}, Lc/a/a/a/a;->o(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "ls "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    const-string v2, "/"

    invoke-static {v1, v0, v2}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/k0/t;->b0:Ljava/lang/String;

    iget-object v0, p0, Lc/c/a/x3/k0/t;->k0:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Lc/c/a/x3/k0/t;->b0:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ";echo "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lc/c/a/x3/k0/t;->j0:Ljava/lang/String;

    invoke-static {v1, v3, v0}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    iget-object v0, p0, Lc/c/a/x3/k0/t;->t0:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    const-string v4, "\\"

    const-string v5, ""

    .line 1
    invoke-virtual {v3, v4, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v3

    .line 2
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    const/16 v1, 0x8

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/c/a/x3/k0/t;->n0:Landroid/widget/Button;

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setVisibility(I)V

    iget-object v0, p0, Lc/c/a/x3/k0/t;->q0:Landroid/widget/Button;

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setVisibility(I)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lc/c/a/x3/k0/t;->n0:Landroid/widget/Button;

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setVisibility(I)V

    iget-object v0, p0, Lc/c/a/x3/k0/t;->q0:Landroid/widget/Button;

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setVisibility(I)V

    :goto_1
    return-void
.end method

.method public O(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 1

    invoke-interface {p1}, Landroid/view/Menu;->clear()V

    const v0, 0x7f0d0008

    invoke-virtual {p2, v0, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    const v0, 0x7f0d0009

    invoke-virtual {p2, v0, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    const p2, 0x7f090169

    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p1

    iget-boolean p2, p0, Lc/c/a/x3/k0/t;->x0:Z

    invoke-interface {p1, p2}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    return-void
.end method

.method public O0(Z)V
    .locals 3

    iput-boolean p1, p0, Lc/c/a/x3/k0/t;->w0:Z

    iget-object v0, p0, Lc/c/a/x3/k0/t;->a0:Lc/c/a/x3/k0/q;

    .line 1
    iput-boolean p1, v0, Lc/c/a/x3/k0/q;->e:Z

    .line 2
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    .line 3
    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v0

    iget-object v0, v0, Lcom/didjdk/adbhelper/MainActivity;->G:Landroid/widget/LinearLayout;

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v1

    iget-object v1, v1, Lcom/didjdk/adbhelper/MainActivity;->F:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    invoke-virtual {p0, p1, v0, v1}, Lc/c/a/x3/k0/t;->P0(ZLandroid/view/View;Landroid/view/View;)V

    iget-boolean p1, p0, Lc/c/a/x3/k0/t;->w0:Z

    const/16 v0, 0x8

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    iget-object p1, p0, Lc/c/a/x3/k0/t;->s0:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->r0:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->Y:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {p1, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    goto :goto_2

    :cond_0
    iget-object p1, p0, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/c/a/x3/k0/v;

    iput-boolean v1, v2, Lc/c/a/x3/k0/v;->r:Z

    goto :goto_0

    .line 4
    :cond_1
    iget-object p1, p0, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/c/a/x3/k0/v;

    iput-boolean v1, v2, Lc/c/a/x3/k0/v;->r:Z

    goto :goto_1

    :cond_2
    iput v1, p0, Lc/c/a/x3/k0/t;->A0:I

    .line 5
    iget-object p1, p0, Lc/c/a/x3/k0/t;->s0:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->r0:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->Y:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    :goto_2
    return-void
.end method

.method public P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    const p3, 0x7f0c0049

    const/4 v0, 0x0

    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/k0/t;->z0:Landroid/view/View;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    check-cast p1, Lcom/didjdk/adbhelper/MainActivity;

    iget-object p1, p1, Lcom/didjdk/adbhelper/MainActivity;->F:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    iput-object p1, p0, Lc/c/a/x3/k0/t;->v0:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    new-instance p2, Lc/c/a/x3/k0/t$e;

    invoke-direct {p2, p0}, Lc/c/a/x3/k0/t$e;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p1, p2}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->z0:Landroid/view/View;

    const p2, 0x7f0901ce

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    iput-object p1, p0, Lc/c/a/x3/k0/t;->Y:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    new-instance p2, Lc/c/a/x3/k0/t$f;

    invoke-direct {p2, p0}, Lc/c/a/x3/k0/t$f;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p1, p2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$h;)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->z0:Landroid/view/View;

    const p2, 0x7f090153

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/LinearLayout;

    iput-object p1, p0, Lc/c/a/x3/k0/t;->r0:Landroid/widget/LinearLayout;

    iget-object p1, p0, Lc/c/a/x3/k0/t;->z0:Landroid/view/View;

    const p2, 0x7f090154

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/LinearLayout;

    iput-object p1, p0, Lc/c/a/x3/k0/t;->s0:Landroid/widget/LinearLayout;

    iget-object p1, p0, Lc/c/a/x3/k0/t;->z0:Landroid/view/View;

    const p2, 0x7f090287

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lc/c/a/x3/k0/t;->u0:Landroid/widget/TextView;

    iget-object p1, p0, Lc/c/a/x3/k0/t;->z0:Landroid/view/View;

    const p2, 0x7f090284

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lc/c/a/x3/k0/t;->t0:Landroid/widget/TextView;

    iget-object p2, p0, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->z0:Landroid/view/View;

    const p2, 0x7f0900da

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/x3/k0/m;

    invoke-direct {p2, p0}, Lc/c/a/x3/k0/m;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->z0:Landroid/view/View;

    const p2, 0x7f090066

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    iput-object p1, p0, Lc/c/a/x3/k0/t;->n0:Landroid/widget/Button;

    new-instance p2, Lc/c/a/x3/k0/f;

    invoke-direct {p2, p0}, Lc/c/a/x3/k0/f;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p1, p2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->z0:Landroid/view/View;

    const p2, 0x7f090061

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    iput-object p1, p0, Lc/c/a/x3/k0/t;->q0:Landroid/widget/Button;

    new-instance p2, Lc/c/a/x3/k0/i;

    invoke-direct {p2, p0}, Lc/c/a/x3/k0/i;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p1, p2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->q0:Landroid/widget/Button;

    const/16 p2, 0x8

    invoke-virtual {p1, p2}, Landroid/widget/Button;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->z0:Landroid/view/View;

    const p2, 0x7f090064

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    iput-object p1, p0, Lc/c/a/x3/k0/t;->o0:Landroid/widget/Button;

    new-instance p2, Lc/c/a/x3/k0/t$g;

    invoke-direct {p2, p0}, Lc/c/a/x3/k0/t$g;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p1, p2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->z0:Landroid/view/View;

    const p2, 0x7f090065

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    iput-object p1, p0, Lc/c/a/x3/k0/t;->p0:Landroid/widget/Button;

    new-instance p2, Lc/c/a/x3/k0/t$h;

    invoke-direct {p2, p0}, Lc/c/a/x3/k0/t$h;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p1, p2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const p2, 0x7f09005b

    invoke-virtual {p1, p2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/x3/k0/j;

    invoke-direct {p2, p0}, Lc/c/a/x3/k0/j;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const p2, 0x7f090059

    invoke-virtual {p1, p2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/x3/k0/k;

    invoke-direct {p2, p0}, Lc/c/a/x3/k0/k;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const p2, 0x7f09005a

    invoke-virtual {p1, p2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/x3/k0/g;

    invoke-direct {p2, p0}, Lc/c/a/x3/k0/g;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const p2, 0x7f09005c

    invoke-virtual {p1, p2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    new-instance p2, Lc/c/a/x3/k0/u;

    invoke-direct {p2, p0}, Lc/c/a/x3/k0/u;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 2
    iget-object p1, p0, Lc/c/a/x3/k0/t;->z0:Landroid/view/View;

    const p2, 0x7f0901cc

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    iput-object p1, p0, Lc/c/a/x3/k0/t;->Z:Landroidx/recyclerview/widget/RecyclerView;

    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p2

    invoke-direct {p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    iget-object p2, p0, Lc/c/a/x3/k0/t;->Z:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    new-instance p1, Lc/c/a/x3/k0/q;

    iget-object p2, p0, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    new-instance p3, Lc/c/a/x3/k0/t$i;

    invoke-direct {p3, p0}, Lc/c/a/x3/k0/t$i;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-direct {p1, p2, p3}, Lc/c/a/x3/k0/q;-><init>(Ljava/util/List;Lc/c/a/x3/k0/q$a;)V

    iput-object p1, p0, Lc/c/a/x3/k0/t;->a0:Lc/c/a/x3/k0/q;

    iget-object p2, p0, Lc/c/a/x3/k0/t;->Z:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->w0(Z)V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    invoke-static {p1}, Lb/s/j;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    const-string p2, "show_hide_files"

    invoke-interface {p1, p2, v0}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p1

    iput-boolean p1, p0, Lc/c/a/x3/k0/t;->x0:Z

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p1

    iget-object p1, p1, Lcom/didjdk/adbhelper/MainActivity;->H:Lc/c/a/m3;

    iget-object p1, p1, Lc/c/a/m3;->a:Ljava/util/List;

    const/4 p2, 0x3

    invoke-interface {p1, p2, p0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p1

    iget p1, p1, Lcom/didjdk/adbhelper/MainActivity;->z:I

    if-ne p1, p2, :cond_0

    invoke-virtual {p0}, Lc/c/a/x3/k0/t;->H0()V

    :cond_0
    iget-object p1, p0, Lc/c/a/x3/k0/t;->z0:Landroid/view/View;

    return-object p1
.end method

.method public P0(ZLandroid/view/View;Landroid/view/View;)V
    .locals 3

    iget-boolean v0, p0, Lc/c/a/x3/k0/t;->w0:Z

    const/4 v1, 0x0

    const/16 v2, 0x8

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p3, v2}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p2, v2}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p3, v1}, Landroid/view/View;->setVisibility(I)V

    :goto_0
    return-void
.end method

.method public final Q0(Z)V
    .locals 6

    sget-object v0, Ljava/util/Locale;->CHINA:Ljava/util/Locale;

    invoke-static {v0}, Ljava/text/Collator;->getInstance(Ljava/util/Locale;)Ljava/text/Collator;

    move-result-object v0

    iget-object v1, p0, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    new-instance v2, Lc/c/a/x3/k0/t$b;

    invoke-direct {v2, p0, v0}, Lc/c/a/x3/k0/t$b;-><init>(Lc/c/a/x3/k0/t;Ljava/text/Collator;)V

    invoke-static {v1, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    iget-object v1, p0, Lc/c/a/x3/k0/t;->y0:[I

    const/4 v2, 0x0

    aget v3, v1, v2

    aget v1, v1, v3

    if-eqz p1, :cond_0

    const/4 p1, 0x5

    new-array p1, p1, [I

    aput v3, p1, v2

    const/4 v4, 0x1

    const/4 v5, -0x1

    aput v5, p1, v4

    const/4 v4, 0x2

    aput v5, p1, v4

    const/4 v4, 0x3

    aput v5, p1, v4

    const/4 v4, 0x4

    aput v5, p1, v4

    iput-object p1, p0, Lc/c/a/x3/k0/t;->y0:[I

    neg-int v1, v1

    aput v1, p1, v3

    :cond_0
    iget-object p1, p0, Lc/c/a/x3/k0/t;->y0:[I

    aget p1, p1, v3

    iget-object v1, p0, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    new-instance v4, Lc/c/a/x3/k0/t$c;

    invoke-direct {v4, p0, v3, p1, v0}, Lc/c/a/x3/k0/t$c;-><init>(Lc/c/a/x3/k0/t;IILjava/text/Collator;)V

    invoke-static {v1, v4}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->X:Ljava/util/List;

    new-instance v0, Lc/c/a/x3/k0/t$d;

    invoke-direct {v0, p0}, Lc/c/a/x3/k0/t$d;-><init>(Lc/c/a/x3/k0/t;)V

    invoke-static {p1, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->a0:Lc/c/a/x3/k0/q;

    .line 1
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    .line 2
    iget-object p1, p0, Lc/c/a/x3/k0/t;->Z:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    iget-object p1, p0, Lc/c/a/x3/k0/t;->Y:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {p1, v2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    return-void
.end method

.method public Y(Landroid/view/MenuItem;)Z
    .locals 3

    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    const/4 v1, 0x1

    const v2, 0x7f090049

    if-eq v0, v2, :cond_1

    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    const/4 v2, 0x0

    packed-switch v0, :pswitch_data_0

    goto :goto_2

    :pswitch_0
    iget-object p1, p0, Lc/c/a/x3/k0/t;->y0:[I

    const/4 v0, 0x2

    aput v0, p1, v2

    goto :goto_0

    :pswitch_1
    iget-object p1, p0, Lc/c/a/x3/k0/t;->y0:[I

    const/4 v0, 0x3

    aput v0, p1, v2

    goto :goto_0

    :pswitch_2
    iget-object p1, p0, Lc/c/a/x3/k0/t;->y0:[I

    const/4 v0, 0x4

    aput v0, p1, v2

    goto :goto_0

    :pswitch_3
    iget-object p1, p0, Lc/c/a/x3/k0/t;->y0:[I

    aput v1, p1, v2

    :goto_0
    iget-object p1, p0, Lc/c/a/x3/k0/t;->Y:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {p1, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    invoke-virtual {p0, v1}, Lc/c/a/x3/k0/t;->Q0(Z)V

    goto :goto_2

    :pswitch_4
    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_0

    iput-boolean v2, p0, Lc/c/a/x3/k0/t;->x0:Z

    invoke-interface {p1, v2}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    goto :goto_1

    :cond_0
    iput-boolean v1, p0, Lc/c/a/x3/k0/t;->x0:Z

    invoke-interface {p1, v1}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    :goto_1
    invoke-virtual {p0}, Lc/c/a/x3/k0/t;->N0()V

    :cond_1
    :goto_2
    return v1

    nop

    :pswitch_data_0
    .packed-switch 0x7f090169
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
