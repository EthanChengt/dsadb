.class public abstract Lb/m/b/r;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/m/b/r$g;,
        Lb/m/b/r$f;,
        Lb/m/b/r$e;
    }
.end annotation


# instance fields
.field public A:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lb/m/b/r$g;",
            ">;"
        }
    .end annotation
.end field

.field public B:Lb/m/b/v;

.field public C:Ljava/lang/Runnable;

.field public final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lb/m/b/r$e;",
            ">;"
        }
    .end annotation
.end field

.field public b:Z

.field public final c:Lb/m/b/z;

.field public d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lb/m/b/a;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Lb/m/b/p;

.field public g:Landroidx/activity/OnBackPressedDispatcher;

.field public final h:Lb/a/b;

.field public final i:Ljava/util/concurrent/atomic/AtomicInteger;

.field public j:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Landroidx/fragment/app/Fragment;",
            "Ljava/util/HashSet<",
            "Lb/h/f/a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final k:Lb/m/b/h0$a;

.field public final l:Lb/m/b/q;

.field public m:I

.field public n:Lb/m/b/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/m/b/o<",
            "*>;"
        }
    .end annotation
.end field

.field public o:Lb/m/b/k;

.field public p:Landroidx/fragment/app/Fragment;

.field public q:Landroidx/fragment/app/Fragment;

.field public r:Lb/m/b/n;

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:Z

.field public w:Z

.field public x:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lb/m/b/a;",
            ">;"
        }
    .end annotation
.end field

.field public y:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public z:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    new-instance v0, Lb/m/b/z;

    invoke-direct {v0}, Lb/m/b/z;-><init>()V

    iput-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    new-instance v0, Lb/m/b/p;

    invoke-direct {v0, p0}, Lb/m/b/p;-><init>(Lb/m/b/r;)V

    iput-object v0, p0, Lb/m/b/r;->f:Lb/m/b/p;

    new-instance v0, Lb/m/b/r$a;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lb/m/b/r$a;-><init>(Lb/m/b/r;Z)V

    iput-object v0, p0, Lb/m/b/r;->h:Lb/a/b;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    iput-object v0, p0, Lb/m/b/r;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lb/m/b/r;->j:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v0, Lb/m/b/r$b;

    invoke-direct {v0, p0}, Lb/m/b/r$b;-><init>(Lb/m/b/r;)V

    iput-object v0, p0, Lb/m/b/r;->k:Lb/m/b/h0$a;

    new-instance v0, Lb/m/b/q;

    invoke-direct {v0, p0}, Lb/m/b/q;-><init>(Lb/m/b/r;)V

    iput-object v0, p0, Lb/m/b/r;->l:Lb/m/b/q;

    const/4 v0, -0x1

    iput v0, p0, Lb/m/b/r;->m:I

    new-instance v0, Lb/m/b/r$c;

    invoke-direct {v0, p0}, Lb/m/b/r$c;-><init>(Lb/m/b/r;)V

    iput-object v0, p0, Lb/m/b/r;->r:Lb/m/b/n;

    new-instance v0, Lb/m/b/r$d;

    invoke-direct {v0, p0}, Lb/m/b/r$d;-><init>(Lb/m/b/r;)V

    iput-object v0, p0, Lb/m/b/r;->C:Ljava/lang/Runnable;

    return-void
.end method

.method public static M(I)Z
    .locals 1

    const-string v0, "FragmentManager"

    invoke-static {v0, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method


# virtual methods
.method public final A(Z)V
    .locals 2

    iget-boolean v0, p0, Lb/m/b/r;->b:Z

    if-nez v0, :cond_6

    iget-object v0, p0, Lb/m/b/r;->n:Lb/m/b/o;

    if-nez v0, :cond_1

    iget-boolean p1, p0, Lb/m/b/r;->v:Z

    if-eqz p1, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "FragmentManager has been destroyed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "FragmentManager has not been attached to a host."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    iget-object v1, p0, Lb/m/b/r;->n:Lb/m/b/o;

    .line 1
    iget-object v1, v1, Lb/m/b/o;->d:Landroid/os/Handler;

    .line 2
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v1

    if-ne v0, v1, :cond_5

    if-nez p1, :cond_3

    .line 3
    invoke-virtual {p0}, Lb/m/b/r;->P()Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Can not perform this action after onSaveInstanceState"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 4
    :cond_3
    :goto_0
    iget-object p1, p0, Lb/m/b/r;->x:Ljava/util/ArrayList;

    if-nez p1, :cond_4

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lb/m/b/r;->x:Ljava/util/ArrayList;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lb/m/b/r;->y:Ljava/util/ArrayList;

    :cond_4
    const/4 p1, 0x1

    iput-boolean p1, p0, Lb/m/b/r;->b:Z

    const/4 p1, 0x0

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p0, v0, v0}, Lb/m/b/r;->E(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean p1, p0, Lb/m/b/r;->b:Z

    return-void

    :catchall_0
    move-exception v0

    iput-boolean p1, p0, Lb/m/b/r;->b:Z

    throw v0

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Must be called from main thread of fragment host"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "FragmentManager is already executing transactions"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public B(Z)Z
    .locals 9

    invoke-virtual {p0, p1}, Lb/m/b/r;->A(Z)V

    const/4 p1, 0x1

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Lb/m/b/r;->x:Ljava/util/ArrayList;

    iget-object v3, p0, Lb/m/b/r;->y:Ljava/util/ArrayList;

    .line 1
    iget-object v4, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    monitor-enter v4

    :try_start_0
    iget-object v5, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_0

    monitor-exit v4

    const/4 v7, 0x0

    goto :goto_2

    :cond_0
    iget-object v5, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v6, 0x0

    const/4 v7, 0x0

    :goto_1
    if-ge v6, v5, :cond_1

    iget-object v8, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lb/m/b/r$e;

    invoke-interface {v8, v2, v3}, Lb/m/b/r$e;->a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    move-result v8

    or-int/2addr v7, v8

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_1
    iget-object v2, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    iget-object v2, p0, Lb/m/b/r;->n:Lb/m/b/o;

    .line 2
    iget-object v2, v2, Lb/m/b/o;->d:Landroid/os/Handler;

    .line 3
    iget-object v3, p0, Lb/m/b/r;->C:Ljava/lang/Runnable;

    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :goto_2
    if-eqz v7, :cond_2

    .line 4
    iput-boolean p1, p0, Lb/m/b/r;->b:Z

    :try_start_1
    iget-object v1, p0, Lb/m/b/r;->x:Ljava/util/ArrayList;

    iget-object v2, p0, Lb/m/b/r;->y:Ljava/util/ArrayList;

    invoke-virtual {p0, v1, v2}, Lb/m/b/r;->Z(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {p0}, Lb/m/b/r;->f()V

    const/4 v1, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-virtual {p0}, Lb/m/b/r;->f()V

    throw p1

    :cond_2
    invoke-virtual {p0}, Lb/m/b/r;->k0()V

    invoke-virtual {p0}, Lb/m/b/r;->w()V

    iget-object p1, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {p1}, Lb/m/b/z;->b()V

    return v1

    :catchall_1
    move-exception p1

    .line 5
    :try_start_2
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_4

    :goto_3
    throw p1

    :goto_4
    goto :goto_3
.end method

.method public C(Lb/m/b/r$e;Z)V
    .locals 1

    if-eqz p2, :cond_1

    iget-object v0, p0, Lb/m/b/r;->n:Lb/m/b/o;

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lb/m/b/r;->v:Z

    if-eqz v0, :cond_1

    :cond_0
    return-void

    :cond_1
    invoke-virtual {p0, p2}, Lb/m/b/r;->A(Z)V

    iget-object p2, p0, Lb/m/b/r;->x:Ljava/util/ArrayList;

    iget-object v0, p0, Lb/m/b/r;->y:Ljava/util/ArrayList;

    check-cast p1, Lb/m/b/a;

    invoke-virtual {p1, p2, v0}, Lb/m/b/a;->a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    const/4 p1, 0x1

    iput-boolean p1, p0, Lb/m/b/r;->b:Z

    :try_start_0
    iget-object p1, p0, Lb/m/b/r;->x:Ljava/util/ArrayList;

    iget-object p2, p0, Lb/m/b/r;->y:Ljava/util/ArrayList;

    invoke-virtual {p0, p1, p2}, Lb/m/b/r;->Z(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0}, Lb/m/b/r;->f()V

    invoke-virtual {p0}, Lb/m/b/r;->k0()V

    invoke-virtual {p0}, Lb/m/b/r;->w()V

    iget-object p1, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {p1}, Lb/m/b/z;->b()V

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {p0}, Lb/m/b/r;->f()V

    throw p1
.end method

.method public final D(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lb/m/b/a;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;II)V"
        }
    .end annotation

    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move-object/from16 v9, p2

    move/from16 v10, p3

    move/from16 v11, p4

    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/m/b/a;

    iget-boolean v12, v0, Lb/m/b/a0;->p:Z

    iget-object v0, v7, Lb/m/b/r;->z:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, v7, Lb/m/b/r;->z:Ljava/util/ArrayList;

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    :goto_0
    iget-object v0, v7, Lb/m/b/r;->z:Ljava/util/ArrayList;

    iget-object v1, v7, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v1}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 1
    iget-object v0, v7, Lb/m/b/r;->q:Landroidx/fragment/app/Fragment;

    move v1, v10

    const/4 v2, 0x0

    :goto_1
    const/4 v15, 0x1

    if-ge v1, v11, :cond_11

    .line 2
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/m/b/a;

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    const/4 v6, 0x3

    if-nez v4, :cond_b

    iget-object v4, v7, Lb/m/b/r;->z:Ljava/util/ArrayList;

    const/4 v5, 0x0

    .line 3
    :goto_2
    iget-object v13, v3, Lb/m/b/a0;->a:Ljava/util/ArrayList;

    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v13

    if-ge v5, v13, :cond_e

    iget-object v13, v3, Lb/m/b/a0;->a:Ljava/util/ArrayList;

    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lb/m/b/a0$a;

    iget v14, v13, Lb/m/b/a0$a;->a:I

    if-eq v14, v15, :cond_a

    const/4 v15, 0x2

    const/16 v10, 0x9

    if-eq v14, v15, :cond_3

    if-eq v14, v6, :cond_2

    const/4 v15, 0x6

    if-eq v14, v15, :cond_2

    const/4 v15, 0x7

    if-eq v14, v15, :cond_a

    const/16 v15, 0x8

    if-eq v14, v15, :cond_1

    goto/16 :goto_6

    :cond_1
    iget-object v14, v3, Lb/m/b/a0;->a:Ljava/util/ArrayList;

    new-instance v15, Lb/m/b/a0$a;

    invoke-direct {v15, v10, v0}, Lb/m/b/a0$a;-><init>(ILandroidx/fragment/app/Fragment;)V

    invoke-virtual {v14, v5, v15}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    add-int/lit8 v5, v5, 0x1

    iget-object v0, v13, Lb/m/b/a0$a;->b:Landroidx/fragment/app/Fragment;

    goto/16 :goto_6

    :cond_2
    iget-object v14, v13, Lb/m/b/a0$a;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v13, v13, Lb/m/b/a0$a;->b:Landroidx/fragment/app/Fragment;

    if-ne v13, v0, :cond_8

    iget-object v0, v3, Lb/m/b/a0;->a:Ljava/util/ArrayList;

    new-instance v14, Lb/m/b/a0$a;

    invoke-direct {v14, v10, v13}, Lb/m/b/a0$a;-><init>(ILandroidx/fragment/app/Fragment;)V

    invoke-virtual {v0, v5, v14}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    add-int/lit8 v5, v5, 0x1

    const/4 v0, 0x0

    goto/16 :goto_6

    :cond_3
    iget-object v14, v13, Lb/m/b/a0$a;->b:Landroidx/fragment/app/Fragment;

    iget v15, v14, Landroidx/fragment/app/Fragment;->x:I

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v17

    const/16 v16, -0x1

    add-int/lit8 v17, v17, -0x1

    move/from16 v6, v17

    const/16 v17, 0x0

    :goto_3
    if-ltz v6, :cond_7

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v10, v18

    check-cast v10, Landroidx/fragment/app/Fragment;

    iget v9, v10, Landroidx/fragment/app/Fragment;->x:I

    if-ne v9, v15, :cond_6

    if-ne v10, v14, :cond_4

    move/from16 v18, v15

    const/16 v17, 0x1

    goto :goto_5

    :cond_4
    if-ne v10, v0, :cond_5

    iget-object v0, v3, Lb/m/b/a0;->a:Ljava/util/ArrayList;

    new-instance v9, Lb/m/b/a0$a;

    move/from16 v18, v15

    const/16 v15, 0x9

    invoke-direct {v9, v15, v10}, Lb/m/b/a0$a;-><init>(ILandroidx/fragment/app/Fragment;)V

    invoke-virtual {v0, v5, v9}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    add-int/lit8 v5, v5, 0x1

    const/4 v0, 0x0

    goto :goto_4

    :cond_5
    move/from16 v18, v15

    const/16 v15, 0x9

    :goto_4
    new-instance v9, Lb/m/b/a0$a;

    const/4 v15, 0x3

    invoke-direct {v9, v15, v10}, Lb/m/b/a0$a;-><init>(ILandroidx/fragment/app/Fragment;)V

    iget v15, v13, Lb/m/b/a0$a;->c:I

    iput v15, v9, Lb/m/b/a0$a;->c:I

    iget v15, v13, Lb/m/b/a0$a;->e:I

    iput v15, v9, Lb/m/b/a0$a;->e:I

    iget v15, v13, Lb/m/b/a0$a;->d:I

    iput v15, v9, Lb/m/b/a0$a;->d:I

    iget v15, v13, Lb/m/b/a0$a;->f:I

    iput v15, v9, Lb/m/b/a0$a;->f:I

    iget-object v15, v3, Lb/m/b/a0;->a:Ljava/util/ArrayList;

    invoke-virtual {v15, v5, v9}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    const/4 v9, 0x1

    add-int/2addr v5, v9

    goto :goto_5

    :cond_6
    move/from16 v18, v15

    :goto_5
    add-int/lit8 v6, v6, -0x1

    move-object/from16 v9, p2

    move/from16 v15, v18

    const/16 v10, 0x9

    goto :goto_3

    :cond_7
    if-eqz v17, :cond_9

    iget-object v6, v3, Lb/m/b/a0;->a:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    add-int/lit8 v5, v5, -0x1

    :cond_8
    :goto_6
    const/4 v6, 0x1

    goto :goto_7

    :cond_9
    const/4 v6, 0x1

    iput v6, v13, Lb/m/b/a0$a;->a:I

    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_a
    const/4 v6, 0x1

    iget-object v9, v13, Lb/m/b/a0$a;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_7
    add-int/2addr v5, v6

    move-object/from16 v9, p2

    move/from16 v10, p3

    const/4 v6, 0x3

    const/4 v15, 0x1

    goto/16 :goto_2

    :cond_b
    const/4 v6, 0x1

    .line 4
    iget-object v4, v7, Lb/m/b/r;->z:Ljava/util/ArrayList;

    .line 5
    iget-object v5, v3, Lb/m/b/a0;->a:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v5

    sub-int/2addr v5, v6

    :goto_8
    if-ltz v5, :cond_e

    iget-object v9, v3, Lb/m/b/a0;->a:Ljava/util/ArrayList;

    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lb/m/b/a0$a;

    iget v10, v9, Lb/m/b/a0$a;->a:I

    if-eq v10, v6, :cond_d

    const/4 v6, 0x3

    if-eq v10, v6, :cond_c

    packed-switch v10, :pswitch_data_0

    goto :goto_9

    :pswitch_0
    iget-object v10, v9, Lb/m/b/a0$a;->g:Lb/o/d$b;

    iput-object v10, v9, Lb/m/b/a0$a;->h:Lb/o/d$b;

    goto :goto_9

    :pswitch_1
    iget-object v0, v9, Lb/m/b/a0$a;->b:Landroidx/fragment/app/Fragment;

    goto :goto_9

    :pswitch_2
    const/4 v0, 0x0

    goto :goto_9

    :cond_c
    :pswitch_3
    iget-object v9, v9, Lb/m/b/a0$a;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_d
    const/4 v6, 0x3

    :pswitch_4
    iget-object v9, v9, Lb/m/b/a0$a;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :goto_9
    add-int/lit8 v5, v5, -0x1

    const/4 v6, 0x1

    goto :goto_8

    :cond_e
    if-nez v2, :cond_10

    .line 6
    iget-boolean v2, v3, Lb/m/b/a0;->g:Z

    if-eqz v2, :cond_f

    goto :goto_a

    :cond_f
    const/4 v2, 0x0

    goto :goto_b

    :cond_10
    :goto_a
    const/4 v2, 0x1

    :goto_b
    add-int/lit8 v1, v1, 0x1

    move-object/from16 v9, p2

    move/from16 v10, p3

    goto/16 :goto_1

    :cond_11
    iget-object v0, v7, Lb/m/b/r;->z:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    if-nez v12, :cond_12

    const/4 v5, 0x0

    iget-object v6, v7, Lb/m/b/r;->k:Lb/m/b/h0$a;

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    invoke-static/range {v0 .. v6}, Lb/m/b/h0;->o(Lb/m/b/r;Ljava/util/ArrayList;Ljava/util/ArrayList;IIZLb/m/b/h0$a;)V

    :cond_12
    move/from16 v0, p3

    :goto_c
    if-ge v0, v11, :cond_15

    .line 7
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/m/b/a;

    move-object/from16 v9, p2

    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_14

    const/4 v2, -0x1

    invoke-virtual {v1, v2}, Lb/m/b/a;->h(I)V

    add-int/lit8 v2, v11, -0x1

    if-ne v0, v2, :cond_13

    const/4 v2, 0x1

    goto :goto_d

    :cond_13
    const/4 v2, 0x0

    :goto_d
    invoke-virtual {v1, v2}, Lb/m/b/a;->l(Z)V

    goto :goto_e

    :cond_14
    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lb/m/b/a;->h(I)V

    invoke-virtual {v1}, Lb/m/b/a;->k()V

    :goto_e
    add-int/lit8 v0, v0, 0x1

    goto :goto_c

    :cond_15
    move-object/from16 v9, p2

    if-eqz v12, :cond_22

    .line 8
    new-instance v0, Lb/e/c;

    invoke-direct {v0}, Lb/e/c;-><init>()V

    invoke-virtual {v7, v0}, Lb/m/b/r;->a(Lb/e/c;)V

    add-int/lit8 v1, v11, -0x1

    move/from16 v10, p3

    move v2, v11

    :goto_f
    if-lt v1, v10, :cond_1f

    .line 9
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/m/b/a;

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    const/4 v5, 0x0

    .line 10
    :goto_10
    iget-object v6, v3, Lb/m/b/a0;->a:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v6

    if-ge v5, v6, :cond_17

    iget-object v6, v3, Lb/m/b/a0;->a:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lb/m/b/a0$a;

    invoke-static {v6}, Lb/m/b/a;->o(Lb/m/b/a0$a;)Z

    move-result v6

    if-eqz v6, :cond_16

    const/4 v5, 0x1

    goto :goto_11

    :cond_16
    add-int/lit8 v5, v5, 0x1

    goto :goto_10

    :cond_17
    const/4 v5, 0x0

    :goto_11
    if-eqz v5, :cond_18

    add-int/lit8 v5, v1, 0x1

    .line 11
    invoke-virtual {v3, v8, v5, v11}, Lb/m/b/a;->n(Ljava/util/ArrayList;II)Z

    move-result v5

    if-nez v5, :cond_18

    const/4 v5, 0x1

    goto :goto_12

    :cond_18
    const/4 v5, 0x0

    :goto_12
    if-eqz v5, :cond_1e

    iget-object v5, v7, Lb/m/b/r;->A:Ljava/util/ArrayList;

    if-nez v5, :cond_19

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    iput-object v5, v7, Lb/m/b/r;->A:Ljava/util/ArrayList;

    :cond_19
    new-instance v5, Lb/m/b/r$g;

    invoke-direct {v5, v3, v4}, Lb/m/b/r$g;-><init>(Lb/m/b/a;Z)V

    iget-object v6, v7, Lb/m/b/r;->A:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v6, 0x0

    .line 12
    :goto_13
    iget-object v13, v3, Lb/m/b/a0;->a:Ljava/util/ArrayList;

    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v13

    if-ge v6, v13, :cond_1b

    iget-object v13, v3, Lb/m/b/a0;->a:Ljava/util/ArrayList;

    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lb/m/b/a0$a;

    invoke-static {v13}, Lb/m/b/a;->o(Lb/m/b/a0$a;)Z

    move-result v14

    if-eqz v14, :cond_1a

    iget-object v13, v13, Lb/m/b/a0$a;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v13, v5}, Landroidx/fragment/app/Fragment;->A0(Landroidx/fragment/app/Fragment$c;)V

    :cond_1a
    add-int/lit8 v6, v6, 0x1

    goto :goto_13

    :cond_1b
    if-eqz v4, :cond_1c

    .line 13
    invoke-virtual {v3}, Lb/m/b/a;->k()V

    const/4 v4, 0x0

    goto :goto_14

    :cond_1c
    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Lb/m/b/a;->l(Z)V

    :goto_14
    add-int/lit8 v2, v2, -0x1

    if-eq v1, v2, :cond_1d

    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    invoke-virtual {v8, v2, v3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    :cond_1d
    invoke-virtual {v7, v0}, Lb/m/b/r;->a(Lb/e/c;)V

    goto :goto_15

    :cond_1e
    const/4 v4, 0x0

    :goto_15
    add-int/lit8 v1, v1, -0x1

    goto/16 :goto_f

    :cond_1f
    const/4 v4, 0x0

    .line 14
    iget v1, v0, Lb/e/c;->d:I

    const/4 v13, 0x0

    :goto_16
    if-ge v13, v1, :cond_21

    .line 15
    iget-object v3, v0, Lb/e/c;->c:[Ljava/lang/Object;

    aget-object v3, v3, v13

    .line 16
    check-cast v3, Landroidx/fragment/app/Fragment;

    iget-boolean v4, v3, Landroidx/fragment/app/Fragment;->l:Z

    if-nez v4, :cond_20

    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->r0()Landroid/view/View;

    move-result-object v4

    invoke-virtual {v4}, Landroid/view/View;->getAlpha()F

    move-result v5

    iput v5, v3, Landroidx/fragment/app/Fragment;->M:F

    const/4 v3, 0x0

    invoke-virtual {v4, v3}, Landroid/view/View;->setAlpha(F)V

    :cond_20
    add-int/lit8 v13, v13, 0x1

    goto :goto_16

    :cond_21
    move v4, v2

    goto :goto_17

    :cond_22
    move/from16 v10, p3

    move v4, v11

    :goto_17
    if-eq v4, v10, :cond_23

    if-eqz v12, :cond_23

    const/4 v5, 0x1

    .line 17
    iget-object v6, v7, Lb/m/b/r;->k:Lb/m/b/h0$a;

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    invoke-static/range {v0 .. v6}, Lb/m/b/h0;->o(Lb/m/b/r;Ljava/util/ArrayList;Ljava/util/ArrayList;IIZLb/m/b/h0$a;)V

    iget v0, v7, Lb/m/b/r;->m:I

    const/4 v1, 0x1

    invoke-virtual {v7, v0, v1}, Lb/m/b/r;->S(IZ)V

    :cond_23
    :goto_18
    if-ge v10, v11, :cond_25

    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/m/b/a;

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_24

    iget v1, v0, Lb/m/b/a;->s:I

    if-ltz v1, :cond_24

    const/4 v1, -0x1

    iput v1, v0, Lb/m/b/a;->s:I

    goto :goto_19

    :cond_24
    const/4 v1, -0x1

    .line 18
    :goto_19
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v10, v10, 0x1

    goto :goto_18

    :cond_25
    return-void

    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_3
        :pswitch_4
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final E(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lb/m/b/a;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lb/m/b/r;->A:Ljava/util/ArrayList;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    :goto_0
    const/4 v2, 0x0

    :goto_1
    if-ge v2, v0, :cond_6

    iget-object v3, p0, Lb/m/b/r;->A:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/m/b/r$g;

    const/4 v4, 0x1

    const/4 v5, -0x1

    if-eqz p1, :cond_1

    iget-boolean v6, v3, Lb/m/b/r$g;->a:Z

    if-nez v6, :cond_1

    iget-object v6, v3, Lb/m/b/r$g;->b:Lb/m/b/a;

    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v6

    if-eq v6, v5, :cond_1

    if-eqz p2, :cond_1

    invoke-virtual {p2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_1

    iget-object v5, p0, Lb/m/b/r;->A:Ljava/util/ArrayList;

    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    add-int/lit8 v2, v2, -0x1

    add-int/lit8 v0, v0, -0x1

    goto :goto_3

    .line 1
    :cond_1
    iget v6, v3, Lb/m/b/r$g;->c:I

    if-nez v6, :cond_2

    const/4 v6, 0x1

    goto :goto_2

    :cond_2
    const/4 v6, 0x0

    :goto_2
    if-nez v6, :cond_3

    if-eqz p1, :cond_5

    .line 2
    iget-object v6, v3, Lb/m/b/r$g;->b:Lb/m/b/a;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v7

    invoke-virtual {v6, p1, v1, v7}, Lb/m/b/a;->n(Ljava/util/ArrayList;II)Z

    move-result v6

    if-eqz v6, :cond_5

    :cond_3
    iget-object v6, p0, Lb/m/b/r;->A:Ljava/util/ArrayList;

    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    add-int/lit8 v2, v2, -0x1

    add-int/lit8 v0, v0, -0x1

    if-eqz p1, :cond_4

    iget-boolean v6, v3, Lb/m/b/r$g;->a:Z

    if-nez v6, :cond_4

    iget-object v6, v3, Lb/m/b/r$g;->b:Lb/m/b/a;

    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v6

    if-eq v6, v5, :cond_4

    if-eqz p2, :cond_4

    invoke-virtual {p2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-eqz v5, :cond_4

    .line 3
    :goto_3
    iget-object v5, v3, Lb/m/b/r$g;->b:Lb/m/b/a;

    iget-object v6, v5, Lb/m/b/a;->q:Lb/m/b/r;

    iget-boolean v3, v3, Lb/m/b/r$g;->a:Z

    invoke-virtual {v6, v5, v3, v1, v1}, Lb/m/b/r;->g(Lb/m/b/a;ZZZ)V

    goto :goto_4

    .line 4
    :cond_4
    invoke-virtual {v3}, Lb/m/b/r$g;->a()V

    :cond_5
    :goto_4
    add-int/2addr v2, v4

    goto :goto_1

    :cond_6
    return-void
.end method

.method public F(Ljava/lang/String;)Landroidx/fragment/app/Fragment;
    .locals 1

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0, p1}, Lb/m/b/z;->e(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object p1

    return-object p1
.end method

.method public G(I)Landroidx/fragment/app/Fragment;
    .locals 4

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    .line 1
    iget-object v1, v0, Lb/m/b/z;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    :cond_0
    add-int/lit8 v1, v1, -0x1

    if-ltz v1, :cond_1

    iget-object v2, v0, Lb/m/b/z;->a:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/Fragment;

    if-eqz v2, :cond_0

    iget v3, v2, Landroidx/fragment/app/Fragment;->w:I

    if-ne v3, p1, :cond_0

    goto :goto_0

    :cond_1
    iget-object v0, v0, Lb/m/b/z;->b:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/m/b/y;

    if-eqz v1, :cond_2

    .line 2
    iget-object v2, v1, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 3
    iget v1, v2, Landroidx/fragment/app/Fragment;->w:I

    if-ne v1, p1, :cond_2

    goto :goto_0

    :cond_3
    const/4 v2, 0x0

    :goto_0
    return-object v2
.end method

.method public H(Ljava/lang/String;)Landroidx/fragment/app/Fragment;
    .locals 4

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_1

    iget-object v1, v0, Lb/m/b/z;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    :cond_0
    add-int/lit8 v1, v1, -0x1

    if-ltz v1, :cond_1

    iget-object v2, v0, Lb/m/b/z;->a:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/Fragment;

    if-eqz v2, :cond_0

    iget-object v3, v2, Landroidx/fragment/app/Fragment;->y:Ljava/lang/String;

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    if-eqz p1, :cond_3

    iget-object v0, v0, Lb/m/b/z;->b:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/m/b/y;

    if-eqz v1, :cond_2

    .line 2
    iget-object v2, v1, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 3
    iget-object v1, v2, Landroidx/fragment/app/Fragment;->y:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_0

    :cond_3
    const/4 v2, 0x0

    :goto_0
    return-object v2
.end method

.method public I(Ljava/lang/String;)Landroidx/fragment/app/Fragment;
    .locals 3

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    .line 1
    iget-object v0, v0, Lb/m/b/z;->b:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/m/b/y;

    if-eqz v1, :cond_0

    .line 2
    iget-object v1, v1, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 3
    iget-object v2, v1, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    iget-object v1, v1, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v1, p1}, Lb/m/b/r;->I(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v1

    :goto_0
    if-eqz v1, :cond_0

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    return-object v1
.end method

.method public final J(Landroidx/fragment/app/Fragment;)Landroid/view/ViewGroup;
    .locals 2

    iget v0, p1, Landroidx/fragment/app/Fragment;->x:I

    const/4 v1, 0x0

    if-gtz v0, :cond_0

    return-object v1

    :cond_0
    iget-object v0, p0, Lb/m/b/r;->o:Lb/m/b/k;

    invoke-virtual {v0}, Lb/m/b/k;->e()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lb/m/b/r;->o:Lb/m/b/k;

    iget p1, p1, Landroidx/fragment/app/Fragment;->x:I

    invoke-virtual {v0, p1}, Lb/m/b/k;->b(I)Landroid/view/View;

    move-result-object p1

    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1

    check-cast p1, Landroid/view/ViewGroup;

    return-object p1

    :cond_1
    return-object v1
.end method

.method public K()Lb/m/b/n;
    .locals 1

    iget-object v0, p0, Lb/m/b/r;->p:Landroidx/fragment/app/Fragment;

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/fragment/app/Fragment;->s:Lb/m/b/r;

    invoke-virtual {v0}, Lb/m/b/r;->K()Lb/m/b/n;

    move-result-object v0

    return-object v0

    :cond_0
    iget-object v0, p0, Lb/m/b/r;->r:Lb/m/b/n;

    return-object v0
.end method

.method public L(Landroidx/fragment/app/Fragment;)V
    .locals 2

    const/4 v0, 0x2

    invoke-static {v0}, Lb/m/b/r;->M(I)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "hide: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "FragmentManager"

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->z:Z

    if-nez v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->z:Z

    iget-boolean v1, p1, Landroidx/fragment/app/Fragment;->L:Z

    xor-int/2addr v0, v1

    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->L:Z

    invoke-virtual {p0, p1}, Lb/m/b/r;->h0(Landroidx/fragment/app/Fragment;)V

    :cond_1
    return-void
.end method

.method public final N(Landroidx/fragment/app/Fragment;)Z
    .locals 5

    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->C:Z

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->D:Z

    if-nez v0, :cond_5

    :cond_0
    iget-object p1, p1, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    .line 1
    iget-object v0, p1, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0}, Lb/m/b/z;->f()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v3, 0x0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/fragment/app/Fragment;

    if-eqz v4, :cond_2

    invoke-virtual {p1, v4}, Lb/m/b/r;->N(Landroidx/fragment/app/Fragment;)Z

    move-result v3

    :cond_2
    if-eqz v3, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_3
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_4

    goto :goto_1

    :cond_4
    const/4 v1, 0x0

    :cond_5
    :goto_1
    return v1
.end method

.method public O(Landroidx/fragment/app/Fragment;)Z
    .locals 3

    const/4 v0, 0x1

    if-nez p1, :cond_0

    return v0

    :cond_0
    iget-object v1, p1, Landroidx/fragment/app/Fragment;->s:Lb/m/b/r;

    .line 1
    iget-object v2, v1, Lb/m/b/r;->q:Landroidx/fragment/app/Fragment;

    .line 2
    invoke-virtual {p1, v2}, Landroidx/fragment/app/Fragment;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, v1, Lb/m/b/r;->p:Landroidx/fragment/app/Fragment;

    invoke-virtual {p0, p1}, Lb/m/b/r;->O(Landroidx/fragment/app/Fragment;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public P()Z
    .locals 1

    iget-boolean v0, p0, Lb/m/b/r;->t:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lb/m/b/r;->u:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public Q(Landroidx/fragment/app/Fragment;)V
    .locals 3

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    iget-object v1, p1, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lb/m/b/z;->c(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Lb/m/b/y;

    iget-object v1, p0, Lb/m/b/r;->l:Lb/m/b/q;

    invoke-direct {v0, v1, p1}, Lb/m/b/y;-><init>(Lb/m/b/q;Landroidx/fragment/app/Fragment;)V

    iget-object v1, p0, Lb/m/b/r;->n:Lb/m/b/o;

    .line 1
    iget-object v1, v1, Lb/m/b/o;->c:Landroid/content/Context;

    .line 2
    invoke-virtual {v1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-virtual {v0, v1}, Lb/m/b/y;->a(Ljava/lang/ClassLoader;)V

    iget-object v1, p0, Lb/m/b/r;->c:Lb/m/b/z;

    .line 3
    iget-object v1, v1, Lb/m/b/z;->b:Ljava/util/HashMap;

    .line 4
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 5
    iget-object v2, v2, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x2

    .line 6
    iget v2, p0, Lb/m/b/r;->m:I

    .line 7
    iput v2, v0, Lb/m/b/y;->c:I

    .line 8
    invoke-static {v1}, Lb/m/b/r;->M(I)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Added fragment to active set "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "FragmentManager"

    invoke-static {v0, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    return-void
.end method

.method public R(Landroidx/fragment/app/Fragment;)V
    .locals 8

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    iget-object v1, p1, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lb/m/b/z;->c(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x3

    invoke-static {v0}, Lb/m/b/r;->M(I)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Ignoring moving "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " to state "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, p0, Lb/m/b/r;->m:I

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "since it is not added to "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "FragmentManager"

    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    return-void

    .line 1
    :cond_1
    iget v0, p0, Lb/m/b/r;->m:I

    invoke-virtual {p0, p1, v0}, Lb/m/b/r;->T(Landroidx/fragment/app/Fragment;I)V

    .line 2
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_8

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, p1, Landroidx/fragment/app/Fragment;->F:Landroid/view/ViewGroup;

    iget-object v4, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    const/4 v5, 0x0

    if-eqz v3, :cond_4

    if-nez v4, :cond_2

    goto :goto_0

    :cond_2
    iget-object v4, v0, Lb/m/b/z;->a:Ljava/util/ArrayList;

    invoke-virtual {v4, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v4

    :cond_3
    add-int/lit8 v4, v4, -0x1

    if-ltz v4, :cond_4

    iget-object v6, v0, Lb/m/b/z;->a:Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/fragment/app/Fragment;

    iget-object v7, v6, Landroidx/fragment/app/Fragment;->F:Landroid/view/ViewGroup;

    if-ne v7, v3, :cond_3

    iget-object v7, v6, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v7, :cond_3

    move-object v5, v6

    :cond_4
    :goto_0
    if-eqz v5, :cond_5

    .line 4
    iget-object v0, v5, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    iget-object v3, p1, Landroidx/fragment/app/Fragment;->F:Landroid/view/ViewGroup;

    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result v0

    iget-object v4, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result v4

    if-ge v4, v0, :cond_5

    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->removeViewAt(I)V

    iget-object v4, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v3, v4, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    :cond_5
    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->K:Z

    if-eqz v0, :cond_8

    iget-object v0, p1, Landroidx/fragment/app/Fragment;->F:Landroid/view/ViewGroup;

    if-eqz v0, :cond_8

    iget v0, p1, Landroidx/fragment/app/Fragment;->M:F

    const/4 v3, 0x0

    cmpl-float v4, v0, v3

    if-lez v4, :cond_6

    iget-object v4, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v4, v0}, Landroid/view/View;->setAlpha(F)V

    :cond_6
    iput v3, p1, Landroidx/fragment/app/Fragment;->M:F

    iput-boolean v2, p1, Landroidx/fragment/app/Fragment;->K:Z

    iget-object v0, p0, Lb/m/b/r;->n:Lb/m/b/o;

    .line 5
    iget-object v0, v0, Lb/m/b/o;->c:Landroid/content/Context;

    .line 6
    iget-object v3, p0, Lb/m/b/r;->o:Lb/m/b/k;

    invoke-static {v0, v3, p1, v1}, Lb/h/b/f;->B(Landroid/content/Context;Lb/m/b/k;Landroidx/fragment/app/Fragment;Z)Lb/m/b/i;

    move-result-object v0

    if-eqz v0, :cond_8

    iget-object v3, v0, Lb/m/b/i;->a:Landroid/view/animation/Animation;

    if-eqz v3, :cond_7

    iget-object v0, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v0, v3}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    goto :goto_1

    :cond_7
    iget-object v3, v0, Lb/m/b/i;->b:Landroid/animation/Animator;

    iget-object v4, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v3, v4}, Landroid/animation/Animator;->setTarget(Ljava/lang/Object;)V

    iget-object v0, v0, Lb/m/b/i;->b:Landroid/animation/Animator;

    invoke-virtual {v0}, Landroid/animation/Animator;->start()V

    :cond_8
    :goto_1
    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->L:Z

    if-eqz v0, :cond_10

    .line 7
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v0, :cond_e

    iget-object v0, p0, Lb/m/b/r;->n:Lb/m/b/o;

    .line 8
    iget-object v0, v0, Lb/m/b/o;->c:Landroid/content/Context;

    .line 9
    iget-object v3, p0, Lb/m/b/r;->o:Lb/m/b/k;

    iget-boolean v4, p1, Landroidx/fragment/app/Fragment;->z:Z

    xor-int/2addr v4, v1

    invoke-static {v0, v3, p1, v4}, Lb/h/b/f;->B(Landroid/content/Context;Lb/m/b/k;Landroidx/fragment/app/Fragment;Z)Lb/m/b/i;

    move-result-object v0

    if-eqz v0, :cond_b

    iget-object v3, v0, Lb/m/b/i;->b:Landroid/animation/Animator;

    if-eqz v3, :cond_b

    iget-object v4, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v3, v4}, Landroid/animation/Animator;->setTarget(Ljava/lang/Object;)V

    iget-boolean v3, p1, Landroidx/fragment/app/Fragment;->z:Z

    if-eqz v3, :cond_a

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->C()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-virtual {p1, v2}, Landroidx/fragment/app/Fragment;->x0(Z)V

    goto :goto_2

    :cond_9
    iget-object v3, p1, Landroidx/fragment/app/Fragment;->F:Landroid/view/ViewGroup;

    iget-object v4, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    iget-object v5, v0, Lb/m/b/i;->b:Landroid/animation/Animator;

    new-instance v6, Lb/m/b/s;

    invoke-direct {v6, p0, v3, v4, p1}, Lb/m/b/s;-><init>(Lb/m/b/r;Landroid/view/ViewGroup;Landroid/view/View;Landroidx/fragment/app/Fragment;)V

    invoke-virtual {v5, v6}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    goto :goto_2

    :cond_a
    iget-object v3, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    :goto_2
    iget-object v0, v0, Lb/m/b/i;->b:Landroid/animation/Animator;

    invoke-virtual {v0}, Landroid/animation/Animator;->start()V

    goto :goto_4

    :cond_b
    if-eqz v0, :cond_c

    iget-object v3, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    iget-object v4, v0, Lb/m/b/i;->a:Landroid/view/animation/Animation;

    invoke-virtual {v3, v4}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    iget-object v0, v0, Lb/m/b/i;->a:Landroid/view/animation/Animation;

    invoke-virtual {v0}, Landroid/view/animation/Animation;->start()V

    :cond_c
    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->z:Z

    if-eqz v0, :cond_d

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->C()Z

    move-result v0

    if-nez v0, :cond_d

    const/16 v0, 0x8

    goto :goto_3

    :cond_d
    const/4 v0, 0x0

    :goto_3
    iget-object v3, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->C()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-virtual {p1, v2}, Landroidx/fragment/app/Fragment;->x0(Z)V

    :cond_e
    :goto_4
    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->l:Z

    if-eqz v0, :cond_f

    invoke-virtual {p0, p1}, Lb/m/b/r;->N(Landroidx/fragment/app/Fragment;)Z

    move-result v0

    if-eqz v0, :cond_f

    iput-boolean v1, p0, Lb/m/b/r;->s:Z

    :cond_f
    iput-boolean v2, p1, Landroidx/fragment/app/Fragment;->L:Z

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->U()V

    :cond_10
    return-void
.end method

.method public S(IZ)V
    .locals 1

    iget-object v0, p0, Lb/m/b/r;->n:Lb/m/b/o;

    if-nez v0, :cond_1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "No activity"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    if-nez p2, :cond_2

    iget p2, p0, Lb/m/b/r;->m:I

    if-ne p1, p2, :cond_2

    return-void

    :cond_2
    iput p1, p0, Lb/m/b/r;->m:I

    iget-object p1, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {p1}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/fragment/app/Fragment;

    invoke-virtual {p0, p2}, Lb/m/b/r;->R(Landroidx/fragment/app/Fragment;)V

    goto :goto_1

    :cond_3
    iget-object p1, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {p1}, Lb/m/b/z;->f()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_4
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/fragment/app/Fragment;

    if-eqz p2, :cond_4

    iget-boolean v0, p2, Landroidx/fragment/app/Fragment;->K:Z

    if-nez v0, :cond_4

    invoke-virtual {p0, p2}, Lb/m/b/r;->R(Landroidx/fragment/app/Fragment;)V

    goto :goto_2

    :cond_5
    invoke-virtual {p0}, Lb/m/b/r;->j0()V

    iget-boolean p1, p0, Lb/m/b/r;->s:Z

    if-eqz p1, :cond_6

    iget-object p1, p0, Lb/m/b/r;->n:Lb/m/b/o;

    if-eqz p1, :cond_6

    iget p2, p0, Lb/m/b/r;->m:I

    const/4 v0, 0x4

    if-ne p2, v0, :cond_6

    invoke-virtual {p1}, Lb/m/b/o;->l()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lb/m/b/r;->s:Z

    :cond_6
    return-void
.end method

.method public T(Landroidx/fragment/app/Fragment;I)V
    .locals 13

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    iget-object v1, p1, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    .line 1
    iget-object v0, v0, Lb/m/b/z;->b:Ljava/util/HashMap;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/m/b/y;

    const/4 v1, 0x1

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lb/m/b/y;

    iget-object v2, p0, Lb/m/b/r;->l:Lb/m/b/q;

    invoke-direct {v0, v2, p1}, Lb/m/b/y;-><init>(Lb/m/b/q;Landroidx/fragment/app/Fragment;)V

    .line 3
    iput v1, v0, Lb/m/b/y;->c:I

    .line 4
    :cond_0
    iget v2, v0, Lb/m/b/y;->c:I

    iget-object v3, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-boolean v4, v3, Landroidx/fragment/app/Fragment;->n:Z

    const/4 v5, 0x2

    if-eqz v4, :cond_3

    iget-boolean v4, v3, Landroidx/fragment/app/Fragment;->o:Z

    if-eqz v4, :cond_1

    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    move-result v2

    goto :goto_0

    :cond_1
    if-ge v2, v5, :cond_2

    iget v3, v3, Landroidx/fragment/app/Fragment;->b:I

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v2

    goto :goto_0

    :cond_2
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    move-result v2

    :cond_3
    :goto_0
    iget-object v3, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-boolean v3, v3, Landroidx/fragment/app/Fragment;->l:Z

    if-nez v3, :cond_4

    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    move-result v2

    :cond_4
    iget-object v3, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-boolean v4, v3, Landroidx/fragment/app/Fragment;->m:Z

    const/4 v6, -0x1

    if-eqz v4, :cond_6

    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->D()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    move-result v2

    goto :goto_1

    :cond_5
    invoke-static {v2, v6}, Ljava/lang/Math;->min(II)I

    move-result v2

    :cond_6
    :goto_1
    iget-object v3, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-boolean v4, v3, Landroidx/fragment/app/Fragment;->H:Z

    const/4 v7, 0x3

    if-eqz v4, :cond_7

    iget v3, v3, Landroidx/fragment/app/Fragment;->b:I

    if-ge v3, v7, :cond_7

    invoke-static {v2, v5}, Ljava/lang/Math;->min(II)I

    move-result v2

    :cond_7
    iget-object v3, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v3, v3, Landroidx/fragment/app/Fragment;->P:Lb/o/d$b;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    const/4 v4, 0x4

    if-eq v3, v5, :cond_9

    if-eq v3, v7, :cond_8

    if-eq v3, v4, :cond_a

    invoke-static {v2, v6}, Ljava/lang/Math;->min(II)I

    move-result v2

    goto :goto_2

    :cond_8
    invoke-static {v2, v7}, Ljava/lang/Math;->min(II)I

    move-result v2

    goto :goto_2

    :cond_9
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    move-result v2

    .line 5
    :cond_a
    :goto_2
    invoke-static {p2, v2}, Ljava/lang/Math;->min(II)I

    move-result p2

    iget v2, p1, Landroidx/fragment/app/Fragment;->b:I

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-gt v2, p2, :cond_36

    if-ge v2, p2, :cond_b

    iget-object v2, p0, Lb/m/b/r;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_b

    invoke-virtual {p0, p1}, Lb/m/b/r;->e(Landroidx/fragment/app/Fragment;)V

    :cond_b
    iget v2, p1, Landroidx/fragment/app/Fragment;->b:I

    if-eq v2, v6, :cond_c

    if-eqz v2, :cond_15

    if-eq v2, v1, :cond_19

    if-eq v2, v5, :cond_2e

    if-eq v2, v7, :cond_32

    goto/16 :goto_20

    :cond_c
    if-le p2, v6, :cond_15

    invoke-static {v7}, Lb/m/b/r;->M(I)Z

    move-result v2

    if-eqz v2, :cond_d

    const-string v2, "FragmentManager"

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "moveto ATTACHED: "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v2, v8}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_d
    iget-object v2, p1, Landroidx/fragment/app/Fragment;->h:Landroidx/fragment/app/Fragment;

    if-eqz v2, :cond_10

    iget-object v8, v2, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {p0, v8}, Lb/m/b/r;->F(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v8

    invoke-virtual {v2, v8}, Landroidx/fragment/app/Fragment;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_f

    iget-object v2, p1, Landroidx/fragment/app/Fragment;->h:Landroidx/fragment/app/Fragment;

    iget v8, v2, Landroidx/fragment/app/Fragment;->b:I

    if-ge v8, v1, :cond_e

    invoke-virtual {p0, v2, v1}, Lb/m/b/r;->T(Landroidx/fragment/app/Fragment;I)V

    :cond_e
    iget-object v2, p1, Landroidx/fragment/app/Fragment;->h:Landroidx/fragment/app/Fragment;

    iget-object v2, v2, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    iput-object v2, p1, Landroidx/fragment/app/Fragment;->i:Ljava/lang/String;

    iput-object v3, p1, Landroidx/fragment/app/Fragment;->h:Landroidx/fragment/app/Fragment;

    goto :goto_3

    :cond_f
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Fragment "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " declared target fragment "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Landroidx/fragment/app/Fragment;->h:Landroidx/fragment/app/Fragment;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " that does not belong to this FragmentManager!"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_10
    :goto_3
    iget-object v2, p1, Landroidx/fragment/app/Fragment;->i:Ljava/lang/String;

    if-eqz v2, :cond_12

    .line 6
    iget-object v8, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v8, v2}, Lb/m/b/z;->e(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v2

    if-eqz v2, :cond_11

    .line 7
    iget v8, v2, Landroidx/fragment/app/Fragment;->b:I

    if-ge v8, v1, :cond_12

    invoke-virtual {p0, v2, v1}, Lb/m/b/r;->T(Landroidx/fragment/app/Fragment;I)V

    goto :goto_4

    :cond_11
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Fragment "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " declared target fragment "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Landroidx/fragment/app/Fragment;->i:Ljava/lang/String;

    const-string v1, " that does not belong to this FragmentManager!"

    invoke-static {v0, p1, v1}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_12
    :goto_4
    iget-object v2, p0, Lb/m/b/r;->n:Lb/m/b/o;

    iget-object v8, p0, Lb/m/b/r;->p:Landroidx/fragment/app/Fragment;

    .line 8
    iget-object v9, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iput-object v2, v9, Landroidx/fragment/app/Fragment;->t:Lb/m/b/o;

    iput-object v8, v9, Landroidx/fragment/app/Fragment;->v:Landroidx/fragment/app/Fragment;

    iput-object p0, v9, Landroidx/fragment/app/Fragment;->s:Lb/m/b/r;

    iget-object v8, v0, Lb/m/b/y;->a:Lb/m/b/q;

    .line 9
    iget-object v10, v2, Lb/m/b/o;->c:Landroid/content/Context;

    .line 10
    invoke-virtual {v8, v9, v10, v4}, Lb/m/b/q;->g(Landroidx/fragment/app/Fragment;Landroid/content/Context;Z)V

    iget-object v8, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 11
    iget-object v9, v8, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    iget-object v10, v8, Landroidx/fragment/app/Fragment;->t:Lb/m/b/o;

    new-instance v11, Lb/m/b/d;

    invoke-direct {v11, v8}, Lb/m/b/d;-><init>(Landroidx/fragment/app/Fragment;)V

    invoke-virtual {v9, v10, v11, v8}, Lb/m/b/r;->c(Lb/m/b/o;Lb/m/b/k;Landroidx/fragment/app/Fragment;)V

    iput v4, v8, Landroidx/fragment/app/Fragment;->b:I

    iput-boolean v4, v8, Landroidx/fragment/app/Fragment;->E:Z

    iget-object v9, v8, Landroidx/fragment/app/Fragment;->t:Lb/m/b/o;

    .line 12
    iget-object v9, v9, Lb/m/b/o;->c:Landroid/content/Context;

    .line 13
    invoke-virtual {v8, v9}, Landroidx/fragment/app/Fragment;->I(Landroid/content/Context;)V

    iget-boolean v9, v8, Landroidx/fragment/app/Fragment;->E:Z

    if-eqz v9, :cond_14

    .line 14
    iget-object v8, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v9, v8, Landroidx/fragment/app/Fragment;->v:Landroidx/fragment/app/Fragment;

    if-nez v9, :cond_13

    invoke-virtual {v2, v8}, Lb/m/b/o;->f(Landroidx/fragment/app/Fragment;)V

    goto :goto_5

    :cond_13
    invoke-virtual {v9}, Landroidx/fragment/app/Fragment;->J()V

    :goto_5
    iget-object v8, v0, Lb/m/b/y;->a:Lb/m/b/q;

    iget-object v9, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 15
    iget-object v2, v2, Lb/m/b/o;->c:Landroid/content/Context;

    .line 16
    invoke-virtual {v8, v9, v2, v4}, Lb/m/b/q;->b(Landroidx/fragment/app/Fragment;Landroid/content/Context;Z)V

    goto :goto_6

    .line 17
    :cond_14
    new-instance p1, Lb/m/b/o0;

    const-string p2, "Fragment "

    const-string v0, " did not call through to super.onAttach()"

    invoke-static {p2, v8, v0}, Lc/a/a/a/a;->n(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lb/m/b/o0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_15
    :goto_6
    if-lez p2, :cond_19

    .line 18
    invoke-static {v7}, Lb/m/b/r;->M(I)Z

    move-result v2

    if-eqz v2, :cond_16

    const-string v2, "moveto CREATED: "

    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v8, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    const-string v9, "FragmentManager"

    invoke-static {v2, v8, v9}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    :cond_16
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-boolean v8, v2, Landroidx/fragment/app/Fragment;->O:Z

    if-nez v8, :cond_18

    iget-object v8, v0, Lb/m/b/y;->a:Lb/m/b/q;

    iget-object v9, v2, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    invoke-virtual {v8, v2, v9, v4}, Lb/m/b/q;->h(Landroidx/fragment/app/Fragment;Landroid/os/Bundle;Z)V

    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v8, v2, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    .line 19
    iget-object v9, v2, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v9}, Lb/m/b/r;->U()V

    iput v1, v2, Landroidx/fragment/app/Fragment;->b:I

    iput-boolean v4, v2, Landroidx/fragment/app/Fragment;->E:Z

    iget-object v9, v2, Landroidx/fragment/app/Fragment;->T:Lb/u/b;

    invoke-virtual {v9, v8}, Lb/u/b;->a(Landroid/os/Bundle;)V

    invoke-virtual {v2, v8}, Landroidx/fragment/app/Fragment;->L(Landroid/os/Bundle;)V

    iput-boolean v1, v2, Landroidx/fragment/app/Fragment;->O:Z

    iget-boolean v8, v2, Landroidx/fragment/app/Fragment;->E:Z

    if-eqz v8, :cond_17

    iget-object v2, v2, Landroidx/fragment/app/Fragment;->Q:Lb/o/h;

    sget-object v8, Lb/o/d$a;->ON_CREATE:Lb/o/d$a;

    invoke-virtual {v2, v8}, Lb/o/h;->d(Lb/o/d$a;)V

    .line 20
    iget-object v2, v0, Lb/m/b/y;->a:Lb/m/b/q;

    iget-object v8, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v9, v8, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    invoke-virtual {v2, v8, v9, v4}, Lb/m/b/q;->c(Landroidx/fragment/app/Fragment;Landroid/os/Bundle;Z)V

    goto :goto_7

    .line 21
    :cond_17
    new-instance p1, Lb/m/b/o0;

    const-string p2, "Fragment "

    const-string v0, " did not call through to super.onCreate()"

    invoke-static {p2, v2, v0}, Lc/a/a/a/a;->n(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lb/m/b/o0;-><init>(Ljava/lang/String;)V

    throw p1

    .line 22
    :cond_18
    iget-object v8, v2, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    invoke-virtual {v2, v8}, Landroidx/fragment/app/Fragment;->s0(Landroid/os/Bundle;)V

    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iput v1, v2, Landroidx/fragment/app/Fragment;->b:I

    :cond_19
    :goto_7
    const/16 v2, 0x8

    const v8, 0x7f0900e5

    if-le p2, v6, :cond_1c

    .line 23
    iget-object v9, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-boolean v10, v9, Landroidx/fragment/app/Fragment;->n:Z

    if-eqz v10, :cond_1c

    iget-boolean v10, v9, Landroidx/fragment/app/Fragment;->o:Z

    if-eqz v10, :cond_1c

    iget-boolean v9, v9, Landroidx/fragment/app/Fragment;->q:Z

    if-nez v9, :cond_1c

    invoke-static {v7}, Lb/m/b/r;->M(I)Z

    move-result v9

    if-eqz v9, :cond_1a

    const-string v9, "moveto CREATE_VIEW: "

    invoke-static {v9}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    iget-object v10, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    const-string v11, "FragmentManager"

    invoke-static {v9, v10, v11}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    :cond_1a
    iget-object v9, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v10, v9, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    invoke-virtual {v9, v10}, Landroidx/fragment/app/Fragment;->m0(Landroid/os/Bundle;)Landroid/view/LayoutInflater;

    move-result-object v10

    iget-object v11, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v11, v11, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    invoke-virtual {v9, v10, v3, v11}, Landroidx/fragment/app/Fragment;->l0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V

    iget-object v9, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v9, v9, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v9, :cond_1c

    invoke-virtual {v9, v4}, Landroid/view/View;->setSaveFromParentEnabled(Z)V

    iget-object v9, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v10, v9, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v10, v8, v9}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    iget-object v9, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-boolean v10, v9, Landroidx/fragment/app/Fragment;->z:Z

    if-eqz v10, :cond_1b

    iget-object v9, v9, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v9, v2}, Landroid/view/View;->setVisibility(I)V

    :cond_1b
    iget-object v9, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v10, v9, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    iget-object v11, v9, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    invoke-virtual {v9, v10, v11}, Landroidx/fragment/app/Fragment;->j0(Landroid/view/View;Landroid/os/Bundle;)V

    iget-object v9, v0, Lb/m/b/y;->a:Lb/m/b/q;

    iget-object v10, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v11, v10, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    iget-object v12, v10, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    invoke-virtual {v9, v10, v11, v12, v4}, Lb/m/b/q;->m(Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;Z)V

    :cond_1c
    if-le p2, v1, :cond_2e

    .line 24
    iget-object v9, p0, Lb/m/b/r;->o:Lb/m/b/k;

    .line 25
    iget-object v10, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-boolean v10, v10, Landroidx/fragment/app/Fragment;->n:Z

    if-eqz v10, :cond_1d

    goto/16 :goto_b

    :cond_1d
    invoke-static {v7}, Lb/m/b/r;->M(I)Z

    move-result v10

    if-eqz v10, :cond_1e

    const-string v10, "moveto CREATE_VIEW: "

    invoke-static {v10}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    iget-object v11, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    const-string v12, "FragmentManager"

    invoke-static {v10, v11, v12}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    :cond_1e
    iget-object v10, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v11, v10, Landroidx/fragment/app/Fragment;->F:Landroid/view/ViewGroup;

    if-eqz v11, :cond_1f

    goto :goto_9

    :cond_1f
    iget v10, v10, Landroidx/fragment/app/Fragment;->x:I

    if-eqz v10, :cond_22

    if-eq v10, v6, :cond_21

    invoke-virtual {v9, v10}, Lb/m/b/k;->b(I)Landroid/view/View;

    move-result-object v6

    move-object v11, v6

    check-cast v11, Landroid/view/ViewGroup;

    if-nez v11, :cond_23

    iget-object v6, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-boolean v9, v6, Landroidx/fragment/app/Fragment;->p:Z

    if-eqz v9, :cond_20

    goto :goto_9

    :cond_20
    :try_start_0
    invoke-virtual {v6}, Landroidx/fragment/app/Fragment;->t()Landroid/content/res/Resources;

    move-result-object p1

    iget-object p2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget p2, p2, Landroidx/fragment/app/Fragment;->x:I

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_8

    :catch_0
    const-string p1, "unknown"

    :goto_8
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string v1, "No view found for id 0x"

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget v2, v2, Landroidx/fragment/app/Fragment;->x:I

    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " ("

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ") for fragment "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_21
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Cannot create fragment "

    invoke-static {p2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    iget-object v0, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " for a container view with no id"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_22
    move-object v11, v3

    :cond_23
    :goto_9
    iget-object v6, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iput-object v11, v6, Landroidx/fragment/app/Fragment;->F:Landroid/view/ViewGroup;

    iget-object v9, v6, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    invoke-virtual {v6, v9}, Landroidx/fragment/app/Fragment;->m0(Landroid/os/Bundle;)Landroid/view/LayoutInflater;

    move-result-object v9

    iget-object v10, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v10, v10, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    invoke-virtual {v6, v9, v11, v10}, Landroidx/fragment/app/Fragment;->l0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V

    iget-object v6, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v6, v6, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v6, :cond_27

    invoke-virtual {v6, v4}, Landroid/view/View;->setSaveFromParentEnabled(Z)V

    iget-object v6, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v9, v6, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v9, v8, v6}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    if-eqz v11, :cond_24

    iget-object v6, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v6, v6, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v11, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_24
    iget-object v6, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-boolean v8, v6, Landroidx/fragment/app/Fragment;->z:Z

    if-eqz v8, :cond_25

    iget-object v6, v6, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v6, v2}, Landroid/view/View;->setVisibility(I)V

    :cond_25
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v2, v2, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-static {v2}, Lb/h/j/m;->s(Landroid/view/View;)V

    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v6, v2, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    iget-object v8, v2, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    invoke-virtual {v2, v6, v8}, Landroidx/fragment/app/Fragment;->j0(Landroid/view/View;Landroid/os/Bundle;)V

    iget-object v2, v0, Lb/m/b/y;->a:Lb/m/b/q;

    iget-object v6, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v8, v6, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    iget-object v9, v6, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    invoke-virtual {v2, v6, v8, v9, v4}, Lb/m/b/q;->m(Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;Z)V

    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v6, v2, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    move-result v6

    if-nez v6, :cond_26

    iget-object v6, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v6, v6, Landroidx/fragment/app/Fragment;->F:Landroid/view/ViewGroup;

    if-eqz v6, :cond_26

    const/4 v6, 0x1

    goto :goto_a

    :cond_26
    const/4 v6, 0x0

    :goto_a
    iput-boolean v6, v2, Landroidx/fragment/app/Fragment;->K:Z

    .line 26
    :cond_27
    :goto_b
    invoke-static {v7}, Lb/m/b/r;->M(I)Z

    move-result v2

    if-eqz v2, :cond_28

    const-string v2, "moveto ACTIVITY_CREATED: "

    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v6, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    const-string v8, "FragmentManager"

    invoke-static {v2, v6, v8}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    :cond_28
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v6, v2, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    .line 27
    iget-object v8, v2, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v8}, Lb/m/b/r;->U()V

    iput v5, v2, Landroidx/fragment/app/Fragment;->b:I

    iput-boolean v4, v2, Landroidx/fragment/app/Fragment;->E:Z

    invoke-virtual {v2, v6}, Landroidx/fragment/app/Fragment;->F(Landroid/os/Bundle;)V

    iget-boolean v6, v2, Landroidx/fragment/app/Fragment;->E:Z

    if-eqz v6, :cond_2d

    iget-object v2, v2, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    .line 28
    iput-boolean v4, v2, Lb/m/b/r;->t:Z

    iput-boolean v4, v2, Lb/m/b/r;->u:Z

    invoke-virtual {v2, v5}, Lb/m/b/r;->v(I)V

    .line 29
    iget-object v2, v0, Lb/m/b/y;->a:Lb/m/b/q;

    iget-object v6, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v8, v6, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    invoke-virtual {v2, v6, v8, v4}, Lb/m/b/q;->a(Landroidx/fragment/app/Fragment;Landroid/os/Bundle;Z)V

    .line 30
    invoke-static {v7}, Lb/m/b/r;->M(I)Z

    move-result v2

    if-eqz v2, :cond_29

    const-string v2, "moveto RESTORE_VIEW_STATE: "

    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v6, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    const-string v8, "FragmentManager"

    invoke-static {v2, v6, v8}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    :cond_29
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v6, v2, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v6, :cond_2c

    .line 31
    iget-object v8, v2, Landroidx/fragment/app/Fragment;->d:Landroid/util/SparseArray;

    if-eqz v8, :cond_2a

    invoke-virtual {v6, v8}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    iput-object v3, v2, Landroidx/fragment/app/Fragment;->d:Landroid/util/SparseArray;

    :cond_2a
    iput-boolean v4, v2, Landroidx/fragment/app/Fragment;->E:Z

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->k0()V

    iget-boolean v6, v2, Landroidx/fragment/app/Fragment;->E:Z

    if-eqz v6, :cond_2b

    iget-object v6, v2, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v6, :cond_2c

    iget-object v2, v2, Landroidx/fragment/app/Fragment;->R:Lb/m/b/n0;

    sget-object v6, Lb/o/d$a;->ON_CREATE:Lb/o/d$a;

    .line 32
    iget-object v2, v2, Lb/m/b/n0;->b:Lb/o/h;

    invoke-virtual {v2, v6}, Lb/o/h;->d(Lb/o/d$a;)V

    goto :goto_c

    .line 33
    :cond_2b
    new-instance p1, Lb/m/b/o0;

    const-string p2, "Fragment "

    const-string v0, " did not call through to super.onViewStateRestored()"

    invoke-static {p2, v2, v0}, Lc/a/a/a/a;->n(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lb/m/b/o0;-><init>(Ljava/lang/String;)V

    throw p1

    .line 34
    :cond_2c
    :goto_c
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iput-object v3, v2, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    goto :goto_d

    .line 35
    :cond_2d
    new-instance p1, Lb/m/b/o0;

    const-string p2, "Fragment "

    const-string v0, " did not call through to super.onActivityCreated()"

    invoke-static {p2, v2, v0}, Lc/a/a/a/a;->n(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lb/m/b/o0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2e
    :goto_d
    if-le p2, v5, :cond_32

    .line 36
    invoke-static {v7}, Lb/m/b/r;->M(I)Z

    move-result v2

    if-eqz v2, :cond_2f

    const-string v2, "moveto STARTED: "

    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v5, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    const-string v6, "FragmentManager"

    invoke-static {v2, v5, v6}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    :cond_2f
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 37
    iget-object v5, v2, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v5}, Lb/m/b/r;->U()V

    iget-object v5, v2, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v5, v1}, Lb/m/b/r;->B(Z)Z

    iput v7, v2, Landroidx/fragment/app/Fragment;->b:I

    iput-boolean v4, v2, Landroidx/fragment/app/Fragment;->E:Z

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->h0()V

    iget-boolean v5, v2, Landroidx/fragment/app/Fragment;->E:Z

    if-eqz v5, :cond_31

    iget-object v5, v2, Landroidx/fragment/app/Fragment;->Q:Lb/o/h;

    sget-object v6, Lb/o/d$a;->ON_START:Lb/o/d$a;

    invoke-virtual {v5, v6}, Lb/o/h;->d(Lb/o/d$a;)V

    iget-object v5, v2, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v5, :cond_30

    iget-object v5, v2, Landroidx/fragment/app/Fragment;->R:Lb/m/b/n0;

    .line 38
    iget-object v5, v5, Lb/m/b/n0;->b:Lb/o/h;

    invoke-virtual {v5, v6}, Lb/o/h;->d(Lb/o/d$a;)V

    .line 39
    :cond_30
    iget-object v2, v2, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    .line 40
    iput-boolean v4, v2, Lb/m/b/r;->t:Z

    iput-boolean v4, v2, Lb/m/b/r;->u:Z

    invoke-virtual {v2, v7}, Lb/m/b/r;->v(I)V

    .line 41
    iget-object v2, v0, Lb/m/b/y;->a:Lb/m/b/q;

    iget-object v5, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v2, v5, v4}, Lb/m/b/q;->k(Landroidx/fragment/app/Fragment;Z)V

    goto :goto_e

    .line 42
    :cond_31
    new-instance p1, Lb/m/b/o0;

    const-string p2, "Fragment "

    const-string v0, " did not call through to super.onStart()"

    invoke-static {p2, v2, v0}, Lc/a/a/a/a;->n(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lb/m/b/o0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_32
    :goto_e
    if-le p2, v7, :cond_68

    .line 43
    invoke-static {v7}, Lb/m/b/r;->M(I)Z

    move-result v2

    if-eqz v2, :cond_33

    const-string v2, "moveto RESUMED: "

    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v5, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    const-string v6, "FragmentManager"

    invoke-static {v2, v5, v6}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    :cond_33
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 44
    iget-object v5, v2, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v5}, Lb/m/b/r;->U()V

    iget-object v5, v2, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v5, v1}, Lb/m/b/r;->B(Z)Z

    const/4 v1, 0x4

    iput v1, v2, Landroidx/fragment/app/Fragment;->b:I

    iput-boolean v4, v2, Landroidx/fragment/app/Fragment;->E:Z

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->f0()V

    iget-boolean v1, v2, Landroidx/fragment/app/Fragment;->E:Z

    if-eqz v1, :cond_35

    iget-object v1, v2, Landroidx/fragment/app/Fragment;->Q:Lb/o/h;

    sget-object v5, Lb/o/d$a;->ON_RESUME:Lb/o/d$a;

    invoke-virtual {v1, v5}, Lb/o/h;->d(Lb/o/d$a;)V

    iget-object v1, v2, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v1, :cond_34

    iget-object v1, v2, Landroidx/fragment/app/Fragment;->R:Lb/m/b/n0;

    .line 45
    iget-object v1, v1, Lb/m/b/n0;->b:Lb/o/h;

    invoke-virtual {v1, v5}, Lb/o/h;->d(Lb/o/d$a;)V

    .line 46
    :cond_34
    iget-object v1, v2, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    .line 47
    iput-boolean v4, v1, Lb/m/b/r;->t:Z

    iput-boolean v4, v1, Lb/m/b/r;->u:Z

    const/4 v2, 0x4

    invoke-virtual {v1, v2}, Lb/m/b/r;->v(I)V

    .line 48
    iget-object v1, v0, Lb/m/b/y;->a:Lb/m/b/q;

    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v1, v2, v4}, Lb/m/b/q;->i(Landroidx/fragment/app/Fragment;Z)V

    iget-object v0, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iput-object v3, v0, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    iput-object v3, v0, Landroidx/fragment/app/Fragment;->d:Landroid/util/SparseArray;

    goto/16 :goto_20

    .line 49
    :cond_35
    new-instance p1, Lb/m/b/o0;

    const-string p2, "Fragment "

    const-string v0, " did not call through to super.onResume()"

    invoke-static {p2, v2, v0}, Lc/a/a/a/a;->n(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lb/m/b/o0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_36
    if-le v2, p2, :cond_68

    if-eqz v2, :cond_61

    if-eq v2, v1, :cond_4a

    if-eq v2, v5, :cond_3f

    if-eq v2, v7, :cond_3b

    const/4 v8, 0x4

    if-eq v2, v8, :cond_37

    goto/16 :goto_20

    :cond_37
    if-ge p2, v8, :cond_3b

    .line 50
    invoke-static {v7}, Lb/m/b/r;->M(I)Z

    move-result v2

    if-eqz v2, :cond_38

    const-string v2, "movefrom RESUMED: "

    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v8, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    const-string v9, "FragmentManager"

    invoke-static {v2, v8, v9}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    :cond_38
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 51
    iget-object v8, v2, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    .line 52
    invoke-virtual {v8, v7}, Lb/m/b/r;->v(I)V

    .line 53
    iget-object v8, v2, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v8, :cond_39

    iget-object v8, v2, Landroidx/fragment/app/Fragment;->R:Lb/m/b/n0;

    sget-object v9, Lb/o/d$a;->ON_PAUSE:Lb/o/d$a;

    .line 54
    iget-object v8, v8, Lb/m/b/n0;->b:Lb/o/h;

    invoke-virtual {v8, v9}, Lb/o/h;->d(Lb/o/d$a;)V

    .line 55
    :cond_39
    iget-object v8, v2, Landroidx/fragment/app/Fragment;->Q:Lb/o/h;

    sget-object v9, Lb/o/d$a;->ON_PAUSE:Lb/o/d$a;

    invoke-virtual {v8, v9}, Lb/o/h;->d(Lb/o/d$a;)V

    iput v7, v2, Landroidx/fragment/app/Fragment;->b:I

    iput-boolean v4, v2, Landroidx/fragment/app/Fragment;->E:Z

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->a0()V

    iget-boolean v8, v2, Landroidx/fragment/app/Fragment;->E:Z

    if-eqz v8, :cond_3a

    .line 56
    iget-object v2, v0, Lb/m/b/y;->a:Lb/m/b/q;

    iget-object v8, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v2, v8, v4}, Lb/m/b/q;->f(Landroidx/fragment/app/Fragment;Z)V

    goto :goto_f

    .line 57
    :cond_3a
    new-instance p1, Lb/m/b/o0;

    const-string p2, "Fragment "

    const-string v0, " did not call through to super.onPause()"

    invoke-static {p2, v2, v0}, Lc/a/a/a/a;->n(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lb/m/b/o0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3b
    :goto_f
    if-ge p2, v7, :cond_3f

    .line 58
    invoke-static {v7}, Lb/m/b/r;->M(I)Z

    move-result v2

    if-eqz v2, :cond_3c

    const-string v2, "movefrom STARTED: "

    invoke-static {v2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v8, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    const-string v9, "FragmentManager"

    invoke-static {v2, v8, v9}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    :cond_3c
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 59
    iget-object v8, v2, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    .line 60
    iput-boolean v1, v8, Lb/m/b/r;->u:Z

    invoke-virtual {v8, v5}, Lb/m/b/r;->v(I)V

    .line 61
    iget-object v8, v2, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v8, :cond_3d

    iget-object v8, v2, Landroidx/fragment/app/Fragment;->R:Lb/m/b/n0;

    sget-object v9, Lb/o/d$a;->ON_STOP:Lb/o/d$a;

    .line 62
    iget-object v8, v8, Lb/m/b/n0;->b:Lb/o/h;

    invoke-virtual {v8, v9}, Lb/o/h;->d(Lb/o/d$a;)V

    .line 63
    :cond_3d
    iget-object v8, v2, Landroidx/fragment/app/Fragment;->Q:Lb/o/h;

    sget-object v9, Lb/o/d$a;->ON_STOP:Lb/o/d$a;

    invoke-virtual {v8, v9}, Lb/o/h;->d(Lb/o/d$a;)V

    iput v5, v2, Landroidx/fragment/app/Fragment;->b:I

    iput-boolean v4, v2, Landroidx/fragment/app/Fragment;->E:Z

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->i0()V

    iget-boolean v8, v2, Landroidx/fragment/app/Fragment;->E:Z

    if-eqz v8, :cond_3e

    .line 64
    iget-object v2, v0, Lb/m/b/y;->a:Lb/m/b/q;

    iget-object v8, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v2, v8, v4}, Lb/m/b/q;->l(Landroidx/fragment/app/Fragment;Z)V

    goto :goto_10

    .line 65
    :cond_3e
    new-instance p1, Lb/m/b/o0;

    const-string p2, "Fragment "

    const-string v0, " did not call through to super.onStop()"

    invoke-static {p2, v2, v0}, Lc/a/a/a/a;->n(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lb/m/b/o0;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3f
    :goto_10
    if-ge p2, v5, :cond_4a

    .line 66
    invoke-static {v7}, Lb/m/b/r;->M(I)Z

    move-result v2

    if-eqz v2, :cond_40

    const-string v2, "FragmentManager"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "movefrom ACTIVITY_CREATED: "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v2, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_40
    iget-object v2, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v2, :cond_41

    iget-object v2, p0, Lb/m/b/r;->n:Lb/m/b/o;

    invoke-virtual {v2, p1}, Lb/m/b/o;->j(Landroidx/fragment/app/Fragment;)Z

    move-result v2

    if-eqz v2, :cond_41

    iget-object v2, p1, Landroidx/fragment/app/Fragment;->d:Landroid/util/SparseArray;

    if-nez v2, :cond_41

    invoke-virtual {v0}, Lb/m/b/y;->b()V

    :cond_41
    iget-object v2, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v2, :cond_48

    iget-object v5, p1, Landroidx/fragment/app/Fragment;->F:Landroid/view/ViewGroup;

    if-eqz v5, :cond_48

    invoke-virtual {v5, v2}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    iget-object v2, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->clearAnimation()V

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->E()Z

    move-result v2

    if-nez v2, :cond_48

    iget v2, p0, Lb/m/b/r;->m:I

    const/4 v5, 0x0

    if-le v2, v6, :cond_42

    iget-boolean v2, p0, Lb/m/b/r;->v:Z

    if-nez v2, :cond_42

    iget-object v2, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    move-result v2

    if-nez v2, :cond_42

    iget v2, p1, Landroidx/fragment/app/Fragment;->M:F

    cmpl-float v2, v2, v5

    if-ltz v2, :cond_42

    iget-object v2, p0, Lb/m/b/r;->n:Lb/m/b/o;

    .line 67
    iget-object v2, v2, Lb/m/b/o;->c:Landroid/content/Context;

    .line 68
    iget-object v3, p0, Lb/m/b/r;->o:Lb/m/b/k;

    invoke-static {v2, v3, p1, v4}, Lb/h/b/f;->B(Landroid/content/Context;Lb/m/b/k;Landroidx/fragment/app/Fragment;Z)Lb/m/b/i;

    move-result-object v3

    :cond_42
    iput v5, p1, Landroidx/fragment/app/Fragment;->M:F

    iget-object v2, p1, Landroidx/fragment/app/Fragment;->F:Landroid/view/ViewGroup;

    iget-object v4, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v3, :cond_47

    invoke-virtual {p1, p2}, Landroidx/fragment/app/Fragment;->B0(I)V

    iget-object v5, p0, Lb/m/b/r;->k:Lb/m/b/h0$a;

    .line 69
    iget-object v8, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    iget-object v7, p1, Landroidx/fragment/app/Fragment;->F:Landroid/view/ViewGroup;

    invoke-virtual {v7, v8}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    new-instance v11, Lb/h/f/a;

    invoke-direct {v11}, Lb/h/f/a;-><init>()V

    new-instance v6, Lb/m/b/f;

    invoke-direct {v6, p1}, Lb/m/b/f;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 70
    monitor-enter v11

    .line 71
    :catch_1
    :goto_11
    :try_start_1
    iget-boolean v9, v11, Lb/h/f/a;->c:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v9, :cond_43

    :try_start_2
    invoke-virtual {v11}, Ljava/lang/Object;->wait()V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_11

    .line 72
    :cond_43
    :try_start_3
    iget-object v9, v11, Lb/h/f/a;->b:Lb/h/f/a$a;

    if-ne v9, v6, :cond_44

    goto :goto_12

    :cond_44
    iput-object v6, v11, Lb/h/f/a;->b:Lb/h/f/a$a;

    iget-boolean v9, v11, Lb/h/f/a;->a:Z

    if-eqz v9, :cond_45

    monitor-exit v11
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-virtual {v6}, Lb/m/b/f;->a()V

    goto :goto_13

    :cond_45
    :goto_12
    :try_start_4
    monitor-exit v11
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 73
    :goto_13
    move-object v10, v5

    check-cast v10, Lb/m/b/r$b;

    invoke-virtual {v10, p1, v11}, Lb/m/b/r$b;->b(Landroidx/fragment/app/Fragment;Lb/h/f/a;)V

    iget-object v5, v3, Lb/m/b/i;->a:Landroid/view/animation/Animation;

    if-eqz v5, :cond_46

    new-instance v5, Lb/m/b/j;

    iget-object v3, v3, Lb/m/b/i;->a:Landroid/view/animation/Animation;

    invoke-direct {v5, v3, v7, v8}, Lb/m/b/j;-><init>(Landroid/view/animation/Animation;Landroid/view/ViewGroup;Landroid/view/View;)V

    iget-object v3, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {p1, v3}, Landroidx/fragment/app/Fragment;->t0(Landroid/view/View;)V

    new-instance v3, Lb/m/b/g;

    invoke-direct {v3, v7, p1, v10, v11}, Lb/m/b/g;-><init>(Landroid/view/ViewGroup;Landroidx/fragment/app/Fragment;Lb/m/b/h0$a;Lb/h/f/a;)V

    invoke-virtual {v5, v3}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    iget-object v3, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v3, v5}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    goto :goto_14

    :cond_46
    iget-object v3, v3, Lb/m/b/i;->b:Landroid/animation/Animator;

    invoke-virtual {p1, v3}, Landroidx/fragment/app/Fragment;->u0(Landroid/animation/Animator;)V

    new-instance v5, Lb/m/b/h;

    move-object v6, v5

    move-object v9, p1

    invoke-direct/range {v6 .. v11}, Lb/m/b/h;-><init>(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/fragment/app/Fragment;Lb/m/b/h0$a;Lb/h/f/a;)V

    invoke-virtual {v3, v5}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    iget-object v5, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v3, v5}, Landroid/animation/Animator;->setTarget(Ljava/lang/Object;)V

    invoke-virtual {v3}, Landroid/animation/Animator;->start()V

    goto :goto_14

    :catchall_0
    move-exception p1

    .line 74
    :try_start_5
    monitor-exit v11
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1

    .line 75
    :cond_47
    :goto_14
    invoke-virtual {v2, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    iget-object v3, p1, Landroidx/fragment/app/Fragment;->F:Landroid/view/ViewGroup;

    if-eq v2, v3, :cond_48

    return-void

    :cond_48
    iget-object v2, p0, Lb/m/b/r;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_49

    invoke-virtual {p0, p1}, Lb/m/b/r;->h(Landroidx/fragment/app/Fragment;)V

    goto :goto_15

    :cond_49
    invoke-virtual {p1, p2}, Landroidx/fragment/app/Fragment;->B0(I)V

    :cond_4a
    :goto_15
    if-ge p2, v1, :cond_61

    iget-boolean v2, p1, Landroidx/fragment/app/Fragment;->m:Z

    if-eqz v2, :cond_4b

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->D()Z

    move-result v2

    if-nez v2, :cond_4b

    const/4 v2, 0x1

    goto :goto_16

    :cond_4b
    const/4 v2, 0x0

    :goto_16
    if-nez v2, :cond_4d

    iget-object v2, p0, Lb/m/b/r;->B:Lb/m/b/v;

    invoke-virtual {v2, p1}, Lb/m/b/v;->b(Landroidx/fragment/app/Fragment;)Z

    move-result v2

    if-eqz v2, :cond_4c

    goto :goto_17

    :cond_4c
    iget-object v2, p1, Landroidx/fragment/app/Fragment;->i:Ljava/lang/String;

    if-eqz v2, :cond_53

    .line 76
    iget-object v3, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v3, v2}, Lb/m/b/z;->e(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v2

    if-eqz v2, :cond_53

    .line 77
    iget-boolean v3, v2, Landroidx/fragment/app/Fragment;->B:Z

    if-eqz v3, :cond_53

    .line 78
    iput-object v2, p1, Landroidx/fragment/app/Fragment;->h:Landroidx/fragment/app/Fragment;

    goto :goto_19

    .line 79
    :cond_4d
    :goto_17
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 80
    iget-object v3, p0, Lb/m/b/r;->c:Lb/m/b/z;

    iget-object v4, v2, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v3, v4}, Lb/m/b/z;->c(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_4e

    goto :goto_19

    :cond_4e
    const/4 v3, 0x2

    invoke-static {v3}, Lb/m/b/r;->M(I)Z

    move-result v3

    if-eqz v3, :cond_4f

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Removed fragment from active set "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "FragmentManager"

    invoke-static {v4, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_4f
    iget-object v3, p0, Lb/m/b/r;->c:Lb/m/b/z;

    .line 81
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    iget-object v4, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 83
    iget-object v5, v3, Lb/m/b/z;->b:Ljava/util/HashMap;

    invoke-virtual {v5}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_50
    :goto_18
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_51

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lb/m/b/y;

    if-eqz v6, :cond_50

    .line 84
    iget-object v6, v6, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 85
    iget-object v7, v4, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    iget-object v8, v6, Landroidx/fragment/app/Fragment;->i:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_50

    iput-object v4, v6, Landroidx/fragment/app/Fragment;->h:Landroidx/fragment/app/Fragment;

    const/4 v7, 0x0

    iput-object v7, v6, Landroidx/fragment/app/Fragment;->i:Ljava/lang/String;

    goto :goto_18

    :cond_51
    const/4 v5, 0x0

    iget-object v6, v3, Lb/m/b/z;->b:Ljava/util/HashMap;

    iget-object v7, v4, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v6, v7, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v4, Landroidx/fragment/app/Fragment;->i:Ljava/lang/String;

    if-eqz v5, :cond_52

    invoke-virtual {v3, v5}, Lb/m/b/z;->e(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v3

    iput-object v3, v4, Landroidx/fragment/app/Fragment;->h:Landroidx/fragment/app/Fragment;

    .line 86
    :cond_52
    invoke-virtual {p0, v2}, Lb/m/b/r;->a0(Landroidx/fragment/app/Fragment;)V

    .line 87
    :cond_53
    :goto_19
    iget-object v2, p0, Lb/m/b/r;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_54

    invoke-virtual {p1, p2}, Landroidx/fragment/app/Fragment;->B0(I)V

    const/4 p2, 0x1

    goto/16 :goto_1e

    :cond_54
    iget-object v2, p0, Lb/m/b/r;->n:Lb/m/b/o;

    iget-object v3, p0, Lb/m/b/r;->B:Lb/m/b/v;

    const/4 v4, 0x3

    .line 88
    invoke-static {v4}, Lb/m/b/r;->M(I)Z

    move-result v4

    const-string v5, "FragmentManager"

    if-eqz v4, :cond_55

    const-string v4, "movefrom CREATED: "

    invoke-static {v4}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v6, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    invoke-static {v4, v6, v5}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    :cond_55
    iget-object v4, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-boolean v6, v4, Landroidx/fragment/app/Fragment;->m:Z

    if-eqz v6, :cond_56

    invoke-virtual {v4}, Landroidx/fragment/app/Fragment;->D()Z

    move-result v4

    if-nez v4, :cond_56

    const/4 v4, 0x1

    goto :goto_1a

    :cond_56
    const/4 v4, 0x0

    :goto_1a
    if-nez v4, :cond_58

    iget-object v6, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v3, v6}, Lb/m/b/v;->b(Landroidx/fragment/app/Fragment;)Z

    move-result v6

    if-eqz v6, :cond_57

    goto :goto_1b

    :cond_57
    const/4 v6, 0x0

    goto :goto_1c

    :cond_58
    :goto_1b
    const/4 v6, 0x1

    :goto_1c
    if-eqz v6, :cond_60

    instance-of v6, v2, Lb/o/u;

    if-eqz v6, :cond_59

    .line 89
    iget-boolean v2, v3, Lb/m/b/v;->f:Z

    goto :goto_1d

    .line 90
    :cond_59
    iget-object v2, v2, Lb/m/b/o;->c:Landroid/content/Context;

    .line 91
    instance-of v6, v2, Landroid/app/Activity;

    if-eqz v6, :cond_5a

    check-cast v2, Landroid/app/Activity;

    invoke-virtual {v2}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v2

    xor-int/2addr v2, v1

    goto :goto_1d

    :cond_5a
    const/4 v2, 0x1

    :goto_1d
    if-nez v4, :cond_5b

    if-eqz v2, :cond_5e

    :cond_5b
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 92
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v4, 0x3

    invoke-static {v4}, Lb/m/b/r;->M(I)Z

    move-result v4

    if-eqz v4, :cond_5c

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Clearing non-config state for "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v5, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_5c
    iget-object v4, v3, Lb/m/b/v;->c:Ljava/util/HashMap;

    iget-object v5, v2, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/m/b/v;

    if-eqz v4, :cond_5d

    invoke-virtual {v4}, Lb/m/b/v;->a()V

    iget-object v4, v3, Lb/m/b/v;->c:Ljava/util/HashMap;

    iget-object v5, v2, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5d
    iget-object v4, v3, Lb/m/b/v;->d:Ljava/util/HashMap;

    iget-object v5, v2, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/o/t;

    if-eqz v4, :cond_5e

    invoke-virtual {v4}, Lb/o/t;->a()V

    iget-object v3, v3, Lb/m/b/v;->d:Ljava/util/HashMap;

    iget-object v2, v2, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    :cond_5e
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 94
    iget-object v3, v2, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v3}, Lb/m/b/r;->n()V

    iget-object v3, v2, Landroidx/fragment/app/Fragment;->Q:Lb/o/h;

    sget-object v4, Lb/o/d$a;->ON_DESTROY:Lb/o/d$a;

    invoke-virtual {v3, v4}, Lb/o/h;->d(Lb/o/d$a;)V

    const/4 v3, 0x0

    iput v3, v2, Landroidx/fragment/app/Fragment;->b:I

    iput-boolean v3, v2, Landroidx/fragment/app/Fragment;->E:Z

    iput-boolean v3, v2, Landroidx/fragment/app/Fragment;->O:Z

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->Q()V

    iget-boolean v4, v2, Landroidx/fragment/app/Fragment;->E:Z

    if-eqz v4, :cond_5f

    .line 95
    iget-object v2, v0, Lb/m/b/y;->a:Lb/m/b/q;

    iget-object v4, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v2, v4, v3}, Lb/m/b/q;->d(Landroidx/fragment/app/Fragment;Z)V

    goto :goto_1e

    .line 96
    :cond_5f
    new-instance p1, Lb/m/b/o0;

    const-string p2, "Fragment "

    const-string v0, " did not call through to super.onDestroy()"

    invoke-static {p2, v2, v0}, Lc/a/a/a/a;->n(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lb/m/b/o0;-><init>(Ljava/lang/String;)V

    throw p1

    .line 97
    :cond_60
    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    const/4 v3, 0x0

    iput v3, v2, Landroidx/fragment/app/Fragment;->b:I

    :cond_61
    :goto_1e
    if-gez p2, :cond_68

    .line 98
    iget-object v2, p0, Lb/m/b/r;->B:Lb/m/b/v;

    const/4 v3, 0x3

    .line 99
    invoke-static {v3}, Lb/m/b/r;->M(I)Z

    move-result v3

    const-string v4, "FragmentManager"

    if-eqz v3, :cond_62

    const-string v3, "movefrom ATTACHED: "

    invoke-static {v3}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v5, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    invoke-static {v3, v5, v4}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    :cond_62
    iget-object v3, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    const/4 v5, -0x1

    .line 100
    iput v5, v3, Landroidx/fragment/app/Fragment;->b:I

    const/4 v5, 0x0

    iput-boolean v5, v3, Landroidx/fragment/app/Fragment;->E:Z

    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->S()V

    const/4 v5, 0x0

    iput-object v5, v3, Landroidx/fragment/app/Fragment;->N:Landroid/view/LayoutInflater;

    iget-boolean v5, v3, Landroidx/fragment/app/Fragment;->E:Z

    if-eqz v5, :cond_67

    iget-object v5, v3, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    .line 101
    iget-boolean v6, v5, Lb/m/b/r;->v:Z

    if-nez v6, :cond_63

    .line 102
    invoke-virtual {v5}, Lb/m/b/r;->n()V

    new-instance v5, Lb/m/b/t;

    invoke-direct {v5}, Lb/m/b/t;-><init>()V

    iput-object v5, v3, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    .line 103
    :cond_63
    iget-object v3, v0, Lb/m/b/y;->a:Lb/m/b/q;

    iget-object v5, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    const/4 v6, 0x0

    invoke-virtual {v3, v5, v6}, Lb/m/b/q;->e(Landroidx/fragment/app/Fragment;Z)V

    iget-object v3, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    const/4 v5, -0x1

    iput v5, v3, Landroidx/fragment/app/Fragment;->b:I

    const/4 v5, 0x0

    iput-object v5, v3, Landroidx/fragment/app/Fragment;->t:Lb/m/b/o;

    iput-object v5, v3, Landroidx/fragment/app/Fragment;->v:Landroidx/fragment/app/Fragment;

    iput-object v5, v3, Landroidx/fragment/app/Fragment;->s:Lb/m/b/r;

    iget-boolean v5, v3, Landroidx/fragment/app/Fragment;->m:Z

    if-eqz v5, :cond_64

    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->D()Z

    move-result v3

    if-nez v3, :cond_64

    goto :goto_1f

    :cond_64
    const/4 v1, 0x0

    :goto_1f
    if-nez v1, :cond_65

    iget-object v1, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v2, v1}, Lb/m/b/v;->b(Landroidx/fragment/app/Fragment;)Z

    move-result v1

    if-eqz v1, :cond_68

    :cond_65
    const/4 v1, 0x3

    invoke-static {v1}, Lb/m/b/r;->M(I)Z

    move-result v1

    if-eqz v1, :cond_66

    const-string v1, "initState called for fragment: "

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    invoke-static {v1, v2, v4}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    :cond_66
    iget-object v0, v0, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 104
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->A()V

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    const/4 v1, 0x0

    iput-boolean v1, v0, Landroidx/fragment/app/Fragment;->l:Z

    iput-boolean v1, v0, Landroidx/fragment/app/Fragment;->m:Z

    iput-boolean v1, v0, Landroidx/fragment/app/Fragment;->n:Z

    iput-boolean v1, v0, Landroidx/fragment/app/Fragment;->o:Z

    iput-boolean v1, v0, Landroidx/fragment/app/Fragment;->p:Z

    iput v1, v0, Landroidx/fragment/app/Fragment;->r:I

    const/4 v2, 0x0

    iput-object v2, v0, Landroidx/fragment/app/Fragment;->s:Lb/m/b/r;

    new-instance v3, Lb/m/b/t;

    invoke-direct {v3}, Lb/m/b/t;-><init>()V

    iput-object v3, v0, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    iput-object v2, v0, Landroidx/fragment/app/Fragment;->t:Lb/m/b/o;

    iput v1, v0, Landroidx/fragment/app/Fragment;->w:I

    iput v1, v0, Landroidx/fragment/app/Fragment;->x:I

    iput-object v2, v0, Landroidx/fragment/app/Fragment;->y:Ljava/lang/String;

    iput-boolean v1, v0, Landroidx/fragment/app/Fragment;->z:Z

    iput-boolean v1, v0, Landroidx/fragment/app/Fragment;->A:Z

    goto :goto_20

    .line 105
    :cond_67
    new-instance p1, Lb/m/b/o0;

    const-string p2, "Fragment "

    const-string v0, " did not call through to super.onDetach()"

    invoke-static {p2, v3, v0}, Lc/a/a/a/a;->n(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lb/m/b/o0;-><init>(Ljava/lang/String;)V

    throw p1

    .line 106
    :cond_68
    :goto_20
    iget v0, p1, Landroidx/fragment/app/Fragment;->b:I

    if-eq v0, p2, :cond_6a

    const/4 v0, 0x3

    invoke-static {v0}, Lb/m/b/r;->M(I)Z

    move-result v0

    if-eqz v0, :cond_69

    const-string v0, "FragmentManager"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "moveToState: Fragment state for "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " not updated inline; expected state "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " found "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p1, Landroidx/fragment/app/Fragment;->b:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_69
    iput p2, p1, Landroidx/fragment/app/Fragment;->b:I

    :cond_6a
    return-void
.end method

.method public U()V
    .locals 2

    iget-object v0, p0, Lb/m/b/r;->n:Lb/m/b/o;

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lb/m/b/r;->t:Z

    iput-boolean v0, p0, Lb/m/b/r;->u:Z

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/Fragment;

    if-eqz v1, :cond_1

    .line 1
    iget-object v1, v1, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v1}, Lb/m/b/r;->U()V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public V(Landroidx/fragment/app/Fragment;)V
    .locals 1

    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->H:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lb/m/b/r;->b:Z

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lb/m/b/r;->w:Z

    return-void

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->H:Z

    iget v0, p0, Lb/m/b/r;->m:I

    invoke-virtual {p0, p1, v0}, Lb/m/b/r;->T(Landroidx/fragment/app/Fragment;I)V

    :cond_1
    return-void
.end method

.method public W()Z
    .locals 8

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lb/m/b/r;->B(Z)Z

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lb/m/b/r;->A(Z)V

    iget-object v1, p0, Lb/m/b/r;->q:Landroidx/fragment/app/Fragment;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->j()Lb/m/b/r;

    move-result-object v1

    invoke-virtual {v1}, Lb/m/b/r;->W()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v3, p0, Lb/m/b/r;->x:Ljava/util/ArrayList;

    iget-object v4, p0, Lb/m/b/r;->y:Ljava/util/ArrayList;

    const/4 v5, 0x0

    const/4 v6, -0x1

    const/4 v7, 0x0

    move-object v2, p0

    invoke-virtual/range {v2 .. v7}, Lb/m/b/r;->X(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;II)Z

    move-result v1

    if-eqz v1, :cond_1

    iput-boolean v0, p0, Lb/m/b/r;->b:Z

    :try_start_0
    iget-object v0, p0, Lb/m/b/r;->x:Ljava/util/ArrayList;

    iget-object v2, p0, Lb/m/b/r;->y:Ljava/util/ArrayList;

    invoke-virtual {p0, v0, v2}, Lb/m/b/r;->Z(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0}, Lb/m/b/r;->f()V

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, Lb/m/b/r;->f()V

    throw v0

    :cond_1
    :goto_0
    invoke-virtual {p0}, Lb/m/b/r;->k0()V

    invoke-virtual {p0}, Lb/m/b/r;->w()V

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0}, Lb/m/b/z;->b()V

    move v0, v1

    :goto_1
    return v0
.end method

.method public X(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;II)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lb/m/b/a;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/String;",
            "II)Z"
        }
    .end annotation

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v1, p0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    return v2

    :cond_0
    const/4 v3, 0x1

    if-nez p3, :cond_2

    if-gez p4, :cond_2

    and-int/lit8 v4, p5, 0x1

    if-nez v4, :cond_2

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result p3

    sub-int/2addr p3, v3

    if-gez p3, :cond_1

    return v2

    :cond_1
    iget-object p4, p0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    invoke-virtual {p4, p3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :cond_2
    const/4 v4, -0x1

    if-nez p3, :cond_3

    if-ltz p4, :cond_b

    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    sub-int/2addr v1, v3

    :goto_0
    if-ltz v1, :cond_6

    iget-object v5, p0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lb/m/b/a;

    if-eqz p3, :cond_4

    .line 1
    iget-object v6, v5, Lb/m/b/a0;->i:Ljava/lang/String;

    .line 2
    invoke-virtual {p3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    goto :goto_1

    :cond_4
    if-ltz p4, :cond_5

    iget v5, v5, Lb/m/b/a;->s:I

    if-ne p4, v5, :cond_5

    goto :goto_1

    :cond_5
    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_6
    :goto_1
    if-gez v1, :cond_7

    return v2

    :cond_7
    and-int/2addr p5, v3

    if-eqz p5, :cond_a

    :cond_8
    :goto_2
    add-int/2addr v1, v4

    if-ltz v1, :cond_a

    iget-object p5, p0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    invoke-virtual {p5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Lb/m/b/a;

    if-eqz p3, :cond_9

    .line 3
    iget-object v5, p5, Lb/m/b/a0;->i:Ljava/lang/String;

    .line 4
    invoke-virtual {p3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8

    :cond_9
    if-ltz p4, :cond_a

    iget p5, p5, Lb/m/b/a;->s:I

    if-ne p4, p5, :cond_a

    goto :goto_2

    :cond_a
    move v4, v1

    :cond_b
    iget-object p3, p0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    move-result p3

    sub-int/2addr p3, v3

    if-ne v4, p3, :cond_c

    return v2

    :cond_c
    iget-object p3, p0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    move-result p3

    sub-int/2addr p3, v3

    :goto_3
    if-le p3, v4, :cond_d

    iget-object p4, p0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    invoke-virtual {p4, p3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object p4

    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 p3, p3, -0x1

    goto :goto_3

    :cond_d
    :goto_4
    return v3
.end method

.method public Y(Landroidx/fragment/app/Fragment;)V
    .locals 3

    const/4 v0, 0x2

    invoke-static {v0}, Lb/m/b/r;->M(I)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "remove: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " nesting="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p1, Landroidx/fragment/app/Fragment;->r:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "FragmentManager"

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->D()Z

    move-result v0

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    iget-boolean v2, p1, Landroidx/fragment/app/Fragment;->A:Z

    if-eqz v2, :cond_1

    if-eqz v0, :cond_3

    :cond_1
    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0, p1}, Lb/m/b/z;->h(Landroidx/fragment/app/Fragment;)V

    invoke-virtual {p0, p1}, Lb/m/b/r;->N(Landroidx/fragment/app/Fragment;)Z

    move-result v0

    if-eqz v0, :cond_2

    iput-boolean v1, p0, Lb/m/b/r;->s:Z

    :cond_2
    iput-boolean v1, p1, Landroidx/fragment/app/Fragment;->m:Z

    invoke-virtual {p0, p1}, Lb/m/b/r;->h0(Landroidx/fragment/app/Fragment;)V

    :cond_3
    return-void
.end method

.method public final Z(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lb/m/b/a;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ne v0, v1, :cond_6

    invoke-virtual {p0, p1, p2}, Lb/m/b/r;->E(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v1, v0, :cond_4

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/m/b/a;

    iget-boolean v3, v3, Lb/m/b/a0;->p:Z

    if-nez v3, :cond_3

    if-eq v2, v1, :cond_1

    invoke-virtual {p0, p1, p2, v2, v1}, Lb/m/b/r;->D(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V

    :cond_1
    add-int/lit8 v2, v1, 0x1

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_2

    :goto_1
    if-ge v2, v0, :cond_2

    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/m/b/a;

    iget-boolean v3, v3, Lb/m/b/a0;->p:Z

    if-nez v3, :cond_2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    invoke-virtual {p0, p1, p2, v1, v2}, Lb/m/b/r;->D(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V

    add-int/lit8 v1, v2, -0x1

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_4
    if-eq v2, v0, :cond_5

    invoke-virtual {p0, p1, p2, v2, v0}, Lb/m/b/r;->D(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V

    :cond_5
    return-void

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Internal error with the back stack records"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    goto :goto_3

    :goto_2
    throw p1

    :goto_3
    goto :goto_2
.end method

.method public final a(Lb/e/c;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb/e/c<",
            "Landroidx/fragment/app/Fragment;",
            ">;)V"
        }
    .end annotation

    iget v0, p0, Lb/m/b/r;->m:I

    const/4 v1, 0x1

    if-ge v0, v1, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x3

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    iget-object v1, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v1}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/Fragment;

    iget v3, v2, Landroidx/fragment/app/Fragment;->b:I

    if-ge v3, v0, :cond_1

    invoke-virtual {p0, v2, v0}, Lb/m/b/r;->T(Landroidx/fragment/app/Fragment;I)V

    iget-object v3, v2, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v3, :cond_1

    iget-boolean v3, v2, Landroidx/fragment/app/Fragment;->z:Z

    if-nez v3, :cond_1

    iget-boolean v3, v2, Landroidx/fragment/app/Fragment;->K:Z

    if-eqz v3, :cond_1

    invoke-virtual {p1, v2}, Lb/e/c;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    return-void
.end method

.method public a0(Landroidx/fragment/app/Fragment;)V
    .locals 4

    invoke-virtual {p0}, Lb/m/b/r;->P()Z

    move-result v0

    const-string v1, "FragmentManager"

    const/4 v2, 0x2

    if-eqz v0, :cond_1

    invoke-static {v2}, Lb/m/b/r;->M(I)Z

    move-result p1

    if-eqz p1, :cond_0

    const-string p1, "Ignoring removeRetainedFragment as the state is already saved"

    invoke-static {v1, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    return-void

    :cond_1
    iget-object v0, p0, Lb/m/b/r;->B:Lb/m/b/v;

    .line 1
    iget-object v0, v0, Lb/m/b/v;->b:Ljava/util/HashMap;

    iget-object v3, p1, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_3

    .line 2
    invoke-static {v2}, Lb/m/b/r;->M(I)Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Updating retained Fragments: Removed "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    return-void
.end method

.method public b(Landroidx/fragment/app/Fragment;)V
    .locals 2

    const/4 v0, 0x2

    invoke-static {v0}, Lb/m/b/r;->M(I)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "add: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "FragmentManager"

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    invoke-virtual {p0, p1}, Lb/m/b/r;->Q(Landroidx/fragment/app/Fragment;)V

    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->A:Z

    if-nez v0, :cond_2

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0, p1}, Lb/m/b/z;->a(Landroidx/fragment/app/Fragment;)V

    const/4 v0, 0x0

    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->m:Z

    iget-object v1, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-nez v1, :cond_1

    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->L:Z

    :cond_1
    invoke-virtual {p0, p1}, Lb/m/b/r;->N(Landroidx/fragment/app/Fragment;)Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    iput-boolean p1, p0, Lb/m/b/r;->s:Z

    :cond_2
    return-void
.end method

.method public b0(Landroid/os/Parcelable;)V
    .locals 18

    move-object/from16 v0, p0

    if-nez p1, :cond_0

    return-void

    :cond_0
    move-object/from16 v1, p1

    check-cast v1, Lb/m/b/u;

    iget-object v2, v1, Lb/m/b/u;->b:Ljava/util/ArrayList;

    if-nez v2, :cond_1

    return-void

    :cond_1
    iget-object v2, v0, Lb/m/b/r;->c:Lb/m/b/z;

    .line 1
    iget-object v2, v2, Lb/m/b/z;->b:Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    .line 2
    iget-object v2, v1, Lb/m/b/u;->b:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const-string v4, "): "

    const/4 v5, 0x2

    const-string v6, "FragmentManager"

    if-eqz v3, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/m/b/x;

    if-eqz v3, :cond_2

    iget-object v7, v0, Lb/m/b/r;->B:Lb/m/b/v;

    iget-object v8, v3, Lb/m/b/x;->c:Ljava/lang/String;

    .line 3
    iget-object v7, v7, Lb/m/b/v;->b:Ljava/util/HashMap;

    invoke-virtual {v7, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/fragment/app/Fragment;

    if-eqz v7, :cond_4

    .line 4
    invoke-static {v5}, Lb/m/b/r;->M(I)Z

    move-result v8

    if-eqz v8, :cond_3

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "restoreSaveState: re-attaching retained "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v6, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    new-instance v8, Lb/m/b/y;

    iget-object v9, v0, Lb/m/b/r;->l:Lb/m/b/q;

    invoke-direct {v8, v9, v7, v3}, Lb/m/b/y;-><init>(Lb/m/b/q;Landroidx/fragment/app/Fragment;Lb/m/b/x;)V

    goto :goto_1

    :cond_4
    new-instance v8, Lb/m/b/y;

    iget-object v7, v0, Lb/m/b/r;->l:Lb/m/b/q;

    iget-object v9, v0, Lb/m/b/r;->n:Lb/m/b/o;

    .line 5
    iget-object v9, v9, Lb/m/b/o;->c:Landroid/content/Context;

    .line 6
    invoke-virtual {v9}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v9

    invoke-virtual/range {p0 .. p0}, Lb/m/b/r;->K()Lb/m/b/n;

    move-result-object v10

    invoke-direct {v8, v7, v9, v10, v3}, Lb/m/b/y;-><init>(Lb/m/b/q;Ljava/lang/ClassLoader;Lb/m/b/n;Lb/m/b/x;)V

    .line 7
    :goto_1
    iget-object v3, v8, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 8
    iput-object v0, v3, Landroidx/fragment/app/Fragment;->s:Lb/m/b/r;

    invoke-static {v5}, Lb/m/b/r;->M(I)Z

    move-result v5

    if-eqz v5, :cond_5

    const-string v5, "restoreSaveState: active ("

    invoke-static {v5}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    iget-object v7, v3, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v6, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_5
    iget-object v3, v0, Lb/m/b/r;->n:Lb/m/b/o;

    .line 9
    iget-object v3, v3, Lb/m/b/o;->c:Landroid/content/Context;

    .line 10
    invoke-virtual {v3}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v3

    invoke-virtual {v8, v3}, Lb/m/b/y;->a(Ljava/lang/ClassLoader;)V

    iget-object v3, v0, Lb/m/b/r;->c:Lb/m/b/z;

    .line 11
    iget-object v3, v3, Lb/m/b/z;->b:Ljava/util/HashMap;

    .line 12
    iget-object v4, v8, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 13
    iget-object v4, v4, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v3, v4, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    iget v3, v0, Lb/m/b/r;->m:I

    .line 15
    iput v3, v8, Lb/m/b/y;->c:I

    goto/16 :goto_0

    .line 16
    :cond_6
    iget-object v2, v0, Lb/m/b/r;->B:Lb/m/b/v;

    .line 17
    iget-object v2, v2, Lb/m/b/v;->b:Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v2

    .line 18
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_7
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v7, 0x1

    if-eqz v3, :cond_9

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/Fragment;

    iget-object v8, v0, Lb/m/b/r;->c:Lb/m/b/z;

    iget-object v9, v3, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v8, v9}, Lb/m/b/z;->c(Ljava/lang/String;)Z

    move-result v8

    if-nez v8, :cond_7

    invoke-static {v5}, Lb/m/b/r;->M(I)Z

    move-result v8

    if-eqz v8, :cond_8

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "Discarding retained Fragment "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v9, " that was not found in the set of active Fragments "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v9, v1, Lb/m/b/u;->b:Ljava/util/ArrayList;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v6, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_8
    invoke-virtual {v0, v3, v7}, Lb/m/b/r;->T(Landroidx/fragment/app/Fragment;I)V

    iput-boolean v7, v3, Landroidx/fragment/app/Fragment;->m:Z

    const/4 v7, -0x1

    invoke-virtual {v0, v3, v7}, Lb/m/b/r;->T(Landroidx/fragment/app/Fragment;I)V

    goto :goto_2

    :cond_9
    iget-object v2, v0, Lb/m/b/r;->c:Lb/m/b/z;

    iget-object v3, v1, Lb/m/b/u;->c:Ljava/util/ArrayList;

    .line 19
    iget-object v8, v2, Lb/m/b/z;->a:Ljava/util/ArrayList;

    invoke-virtual {v8}, Ljava/util/ArrayList;->clear()V

    if-eqz v3, :cond_c

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v2, v8}, Lb/m/b/z;->e(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v9

    if-eqz v9, :cond_b

    invoke-static {v5}, Lb/m/b/r;->M(I)Z

    move-result v10

    if-eqz v10, :cond_a

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "restoreSaveState: added ("

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v6, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_a
    invoke-virtual {v2, v9}, Lb/m/b/z;->a(Landroidx/fragment/app/Fragment;)V

    goto :goto_3

    :cond_b
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "No instantiated fragment for ("

    const-string v3, ")"

    invoke-static {v2, v8, v3}, Lc/a/a/a/a;->p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 20
    :cond_c
    iget-object v2, v1, Lb/m/b/u;->d:[Lb/m/b/b;

    if-eqz v2, :cond_11

    new-instance v2, Ljava/util/ArrayList;

    iget-object v3, v1, Lb/m/b/u;->d:[Lb/m/b/b;

    array-length v3, v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v2, v0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_4
    iget-object v8, v1, Lb/m/b/u;->d:[Lb/m/b/b;

    array-length v9, v8

    if-ge v3, v9, :cond_12

    aget-object v8, v8, v3

    .line 21
    invoke-static {v8}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v9, Lb/m/b/a;

    invoke-direct {v9, v0}, Lb/m/b/a;-><init>(Lb/m/b/r;)V

    const/4 v10, 0x0

    const/4 v11, 0x0

    :goto_5
    iget-object v12, v8, Lb/m/b/b;->b:[I

    array-length v13, v12

    if-ge v10, v13, :cond_f

    new-instance v13, Lb/m/b/a0$a;

    invoke-direct {v13}, Lb/m/b/a0$a;-><init>()V

    add-int/lit8 v14, v10, 0x1

    aget v10, v12, v10

    iput v10, v13, Lb/m/b/a0$a;->a:I

    invoke-static {v5}, Lb/m/b/r;->M(I)Z

    move-result v10

    if-eqz v10, :cond_d

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "Instantiate "

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v12, " op #"

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v12, " base fragment #"

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v12, v8, Lb/m/b/b;->b:[I

    aget v12, v12, v14

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v6, v10}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_d
    iget-object v10, v8, Lb/m/b/b;->c:Ljava/util/ArrayList;

    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    if-eqz v10, :cond_e

    .line 22
    iget-object v12, v0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v12, v10}, Lb/m/b/z;->e(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v10

    goto :goto_6

    :cond_e
    const/4 v10, 0x0

    .line 23
    :goto_6
    iput-object v10, v13, Lb/m/b/a0$a;->b:Landroidx/fragment/app/Fragment;

    invoke-static {}, Lb/o/d$b;->values()[Lb/o/d$b;

    move-result-object v10

    iget-object v12, v8, Lb/m/b/b;->d:[I

    aget v12, v12, v11

    aget-object v10, v10, v12

    iput-object v10, v13, Lb/m/b/a0$a;->g:Lb/o/d$b;

    invoke-static {}, Lb/o/d$b;->values()[Lb/o/d$b;

    move-result-object v10

    iget-object v12, v8, Lb/m/b/b;->e:[I

    aget v12, v12, v11

    aget-object v10, v10, v12

    iput-object v10, v13, Lb/m/b/a0$a;->h:Lb/o/d$b;

    iget-object v10, v8, Lb/m/b/b;->b:[I

    add-int/lit8 v12, v14, 0x1

    aget v14, v10, v14

    iput v14, v13, Lb/m/b/a0$a;->c:I

    add-int/lit8 v15, v12, 0x1

    aget v12, v10, v12

    iput v12, v13, Lb/m/b/a0$a;->d:I

    add-int/lit8 v16, v15, 0x1

    aget v15, v10, v15

    iput v15, v13, Lb/m/b/a0$a;->e:I

    add-int/lit8 v17, v16, 0x1

    aget v10, v10, v16

    iput v10, v13, Lb/m/b/a0$a;->f:I

    iput v14, v9, Lb/m/b/a0;->b:I

    iput v12, v9, Lb/m/b/a0;->c:I

    iput v15, v9, Lb/m/b/a0;->d:I

    iput v10, v9, Lb/m/b/a0;->e:I

    invoke-virtual {v9, v13}, Lb/m/b/a0;->b(Lb/m/b/a0$a;)V

    add-int/lit8 v11, v11, 0x1

    move/from16 v10, v17

    goto/16 :goto_5

    :cond_f
    iget v10, v8, Lb/m/b/b;->f:I

    iput v10, v9, Lb/m/b/a0;->f:I

    iget-object v10, v8, Lb/m/b/b;->g:Ljava/lang/String;

    iput-object v10, v9, Lb/m/b/a0;->i:Ljava/lang/String;

    iget v10, v8, Lb/m/b/b;->h:I

    iput v10, v9, Lb/m/b/a;->s:I

    iput-boolean v7, v9, Lb/m/b/a0;->g:Z

    iget v10, v8, Lb/m/b/b;->i:I

    iput v10, v9, Lb/m/b/a0;->j:I

    iget-object v10, v8, Lb/m/b/b;->j:Ljava/lang/CharSequence;

    iput-object v10, v9, Lb/m/b/a0;->k:Ljava/lang/CharSequence;

    iget v10, v8, Lb/m/b/b;->k:I

    iput v10, v9, Lb/m/b/a0;->l:I

    iget-object v10, v8, Lb/m/b/b;->l:Ljava/lang/CharSequence;

    iput-object v10, v9, Lb/m/b/a0;->m:Ljava/lang/CharSequence;

    iget-object v10, v8, Lb/m/b/b;->m:Ljava/util/ArrayList;

    iput-object v10, v9, Lb/m/b/a0;->n:Ljava/util/ArrayList;

    iget-object v10, v8, Lb/m/b/b;->n:Ljava/util/ArrayList;

    iput-object v10, v9, Lb/m/b/a0;->o:Ljava/util/ArrayList;

    iget-boolean v8, v8, Lb/m/b/b;->o:Z

    iput-boolean v8, v9, Lb/m/b/a0;->p:Z

    invoke-virtual {v9, v7}, Lb/m/b/a;->h(I)V

    .line 24
    invoke-static {v5}, Lb/m/b/r;->M(I)Z

    move-result v8

    if-eqz v8, :cond_10

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "restoreAllState: back stack #"

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, " (index "

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v10, v9, Lb/m/b/a;->s:I

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v6, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v8, Lb/h/i/a;

    invoke-direct {v8, v6}, Lb/h/i/a;-><init>(Ljava/lang/String;)V

    new-instance v10, Ljava/io/PrintWriter;

    invoke-direct {v10, v8}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    const-string v8, "  "

    invoke-virtual {v9, v8, v10, v2}, Lb/m/b/a;->j(Ljava/lang/String;Ljava/io/PrintWriter;Z)V

    invoke-virtual {v10}, Ljava/io/PrintWriter;->close()V

    :cond_10
    iget-object v8, v0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_4

    :cond_11
    const/4 v2, 0x0

    iput-object v2, v0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    :cond_12
    iget-object v2, v0, Lb/m/b/r;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    iget v3, v1, Lb/m/b/u;->e:I

    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    iget-object v1, v1, Lb/m/b/u;->f:Ljava/lang/String;

    if-eqz v1, :cond_13

    .line 25
    iget-object v2, v0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v2, v1}, Lb/m/b/z;->e(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v1

    .line 26
    iput-object v1, v0, Lb/m/b/r;->q:Landroidx/fragment/app/Fragment;

    invoke-virtual {v0, v1}, Lb/m/b/r;->s(Landroidx/fragment/app/Fragment;)V

    :cond_13
    return-void
.end method

.method public c(Lb/m/b/o;Lb/m/b/k;Landroidx/fragment/app/Fragment;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb/m/b/o<",
            "*>;",
            "Lb/m/b/k;",
            "Landroidx/fragment/app/Fragment;",
            ")V"
        }
    .end annotation

    iget-object v0, p0, Lb/m/b/r;->n:Lb/m/b/o;

    if-nez v0, :cond_b

    iput-object p1, p0, Lb/m/b/r;->n:Lb/m/b/o;

    iput-object p2, p0, Lb/m/b/r;->o:Lb/m/b/k;

    iput-object p3, p0, Lb/m/b/r;->p:Landroidx/fragment/app/Fragment;

    if-eqz p3, :cond_0

    invoke-virtual {p0}, Lb/m/b/r;->k0()V

    :cond_0
    instance-of p2, p1, Lb/a/c;

    if-eqz p2, :cond_3

    move-object p2, p1

    check-cast p2, Lb/a/c;

    invoke-interface {p2}, Lb/a/c;->c()Landroidx/activity/OnBackPressedDispatcher;

    move-result-object v0

    iput-object v0, p0, Lb/m/b/r;->g:Landroidx/activity/OnBackPressedDispatcher;

    if-eqz p3, :cond_1

    move-object p2, p3

    :cond_1
    iget-object v1, p0, Lb/m/b/r;->h:Lb/a/b;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p2}, Lb/o/g;->a()Lb/o/d;

    move-result-object p2

    move-object v2, p2

    check-cast v2, Lb/o/h;

    .line 2
    iget-object v2, v2, Lb/o/h;->b:Lb/o/d$b;

    .line 3
    sget-object v3, Lb/o/d$b;->b:Lb/o/d$b;

    if-ne v2, v3, :cond_2

    goto :goto_0

    :cond_2
    new-instance v2, Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;

    invoke-direct {v2, v0, p2, v1}, Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;-><init>(Landroidx/activity/OnBackPressedDispatcher;Lb/o/d;Lb/a/b;)V

    .line 4
    iget-object p2, v1, Lb/a/b;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p2, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    :goto_0
    if-eqz p3, :cond_5

    .line 5
    iget-object p1, p3, Landroidx/fragment/app/Fragment;->s:Lb/m/b/r;

    .line 6
    iget-object p1, p1, Lb/m/b/r;->B:Lb/m/b/v;

    .line 7
    iget-object p2, p1, Lb/m/b/v;->c:Ljava/util/HashMap;

    iget-object v0, p3, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lb/m/b/v;

    if-nez p2, :cond_4

    new-instance p2, Lb/m/b/v;

    iget-boolean v0, p1, Lb/m/b/v;->e:Z

    invoke-direct {p2, v0}, Lb/m/b/v;-><init>(Z)V

    iget-object p1, p1, Lb/m/b/v;->c:Ljava/util/HashMap;

    iget-object p3, p3, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {p1, p3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    :cond_4
    iput-object p2, p0, Lb/m/b/r;->B:Lb/m/b/v;

    goto :goto_3

    :cond_5
    instance-of p2, p1, Lb/o/u;

    if-eqz p2, :cond_a

    check-cast p1, Lb/o/u;

    invoke-interface {p1}, Lb/o/u;->g()Lb/o/t;

    move-result-object p1

    .line 9
    sget-object p2, Lb/m/b/v;->g:Lb/o/q;

    const-class p3, Lb/m/b/v;

    .line 10
    invoke-virtual {p3}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_9

    const-string v1, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-static {v1, v0}, Lc/a/a/a/a;->o(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 11
    iget-object v1, p1, Lb/o/t;->a:Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/o/p;

    .line 12
    invoke-virtual {p3, v1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    instance-of p1, p2, Lb/o/s;

    if-eqz p1, :cond_8

    check-cast p2, Lb/o/s;

    goto :goto_2

    :cond_6
    instance-of v1, p2, Lb/o/r;

    if-eqz v1, :cond_7

    check-cast p2, Lb/o/r;

    invoke-virtual {p2, v0, p3}, Lb/o/r;->a(Ljava/lang/String;Ljava/lang/Class;)Lb/o/p;

    move-result-object p2

    goto :goto_1

    :cond_7
    check-cast p2, Lb/m/b/v$a;

    invoke-virtual {p2, p3}, Lb/m/b/v$a;->a(Ljava/lang/Class;)Lb/o/p;

    move-result-object p2

    :goto_1
    move-object v1, p2

    .line 13
    iget-object p1, p1, Lb/o/t;->a:Ljava/util/HashMap;

    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lb/o/p;

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Lb/o/p;->a()V

    .line 14
    :cond_8
    :goto_2
    check-cast v1, Lb/m/b/v;

    .line 15
    iput-object v1, p0, Lb/m/b/r;->B:Lb/m/b/v;

    goto :goto_3

    .line 16
    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Local and anonymous classes can not be ViewModels"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 17
    :cond_a
    new-instance p1, Lb/m/b/v;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Lb/m/b/v;-><init>(Z)V

    iput-object p1, p0, Lb/m/b/r;->B:Lb/m/b/v;

    :goto_3
    return-void

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Already attached"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public c0()Landroid/os/Parcelable;
    .locals 11

    .line 1
    iget-object v0, p0, Lb/m/b/r;->A:Ljava/util/ArrayList;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    :goto_0
    iget-object v0, p0, Lb/m/b/r;->A:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/m/b/r;->A:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/m/b/r$g;

    invoke-virtual {v0}, Lb/m/b/r$g;->a()V

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p0}, Lb/m/b/r;->y()V

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lb/m/b/r;->B(Z)Z

    iput-boolean v0, p0, Lb/m/b/r;->t:Z

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/ArrayList;

    iget-object v3, v0, Lb/m/b/z;->b:Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v0, v0, Lb/m/b/z;->b:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x2

    if-eqz v3, :cond_c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb/m/b/y;

    if-eqz v3, :cond_1

    .line 4
    iget-object v6, v3, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 5
    new-instance v7, Lb/m/b/x;

    invoke-direct {v7, v6}, Lb/m/b/x;-><init>(Landroidx/fragment/app/Fragment;)V

    iget-object v8, v3, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget v9, v8, Landroidx/fragment/app/Fragment;->b:I

    const/4 v10, -0x1

    if-le v9, v10, :cond_a

    iget-object v9, v7, Lb/m/b/x;->n:Landroid/os/Bundle;

    if-nez v9, :cond_a

    .line 6
    new-instance v8, Landroid/os/Bundle;

    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    iget-object v9, v3, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 7
    invoke-virtual {v9, v8}, Landroidx/fragment/app/Fragment;->g0(Landroid/os/Bundle;)V

    iget-object v10, v9, Landroidx/fragment/app/Fragment;->T:Lb/u/b;

    invoke-virtual {v10, v8}, Lb/u/b;->b(Landroid/os/Bundle;)V

    iget-object v9, v9, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v9}, Lb/m/b/r;->c0()Landroid/os/Parcelable;

    move-result-object v9

    if-eqz v9, :cond_2

    const-string v10, "android:support:fragments"

    invoke-virtual {v8, v10, v9}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 8
    :cond_2
    iget-object v9, v3, Lb/m/b/y;->a:Lb/m/b/q;

    iget-object v10, v3, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v9, v10, v8, v1}, Lb/m/b/q;->j(Landroidx/fragment/app/Fragment;Landroid/os/Bundle;Z)V

    invoke-virtual {v8}, Landroid/os/Bundle;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_3

    goto :goto_2

    :cond_3
    move-object v4, v8

    :goto_2
    iget-object v8, v3, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v8, v8, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v8, :cond_4

    invoke-virtual {v3}, Lb/m/b/y;->b()V

    :cond_4
    iget-object v8, v3, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v8, v8, Landroidx/fragment/app/Fragment;->d:Landroid/util/SparseArray;

    if-eqz v8, :cond_6

    if-nez v4, :cond_5

    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    :cond_5
    iget-object v8, v3, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v8, v8, Landroidx/fragment/app/Fragment;->d:Landroid/util/SparseArray;

    const-string v9, "android:view_state"

    invoke-virtual {v4, v9, v8}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    :cond_6
    iget-object v8, v3, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-boolean v8, v8, Landroidx/fragment/app/Fragment;->I:Z

    if-nez v8, :cond_8

    if-nez v4, :cond_7

    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    :cond_7
    iget-object v8, v3, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-boolean v8, v8, Landroidx/fragment/app/Fragment;->I:Z

    const-string v9, "android:user_visible_hint"

    invoke-virtual {v4, v9, v8}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 9
    :cond_8
    iput-object v4, v7, Lb/m/b/x;->n:Landroid/os/Bundle;

    iget-object v8, v3, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v8, v8, Landroidx/fragment/app/Fragment;->i:Ljava/lang/String;

    if-eqz v8, :cond_b

    if-nez v4, :cond_9

    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    iput-object v4, v7, Lb/m/b/x;->n:Landroid/os/Bundle;

    :cond_9
    iget-object v4, v7, Lb/m/b/x;->n:Landroid/os/Bundle;

    iget-object v8, v3, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget-object v8, v8, Landroidx/fragment/app/Fragment;->i:Ljava/lang/String;

    const-string v9, "android:target_state"

    invoke-virtual {v4, v9, v8}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v3, v3, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    iget v3, v3, Landroidx/fragment/app/Fragment;->j:I

    if-eqz v3, :cond_b

    iget-object v4, v7, Lb/m/b/x;->n:Landroid/os/Bundle;

    const-string v8, "android:target_req_state"

    invoke-virtual {v4, v8, v3}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    goto :goto_3

    :cond_a
    iget-object v3, v8, Landroidx/fragment/app/Fragment;->c:Landroid/os/Bundle;

    iput-object v3, v7, Lb/m/b/x;->n:Landroid/os/Bundle;

    .line 10
    :cond_b
    :goto_3
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v5}, Lb/m/b/r;->M(I)Z

    move-result v3

    if-eqz v3, :cond_1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Saved state of "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ": "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v7, Lb/m/b/x;->n:Landroid/os/Bundle;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "FragmentManager"

    invoke-static {v4, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_1

    .line 11
    :cond_c
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-static {v5}, Lb/m/b/r;->M(I)Z

    move-result v0

    if-eqz v0, :cond_d

    const-string v0, "FragmentManager"

    const-string v1, "saveAllState: no fragments!"

    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_d
    return-object v4

    :cond_e
    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    .line 12
    iget-object v3, v0, Lb/m/b/z;->a:Ljava/util/ArrayList;

    monitor-enter v3

    :try_start_0
    iget-object v6, v0, Lb/m/b/z;->a:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_f

    monitor-exit v3

    move-object v6, v4

    goto :goto_5

    :cond_f
    new-instance v6, Ljava/util/ArrayList;

    iget-object v7, v0, Lb/m/b/z;->a:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v0, v0, Lb/m/b/z;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_10
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_11

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/fragment/app/Fragment;

    iget-object v8, v7, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v5}, Lb/m/b/r;->M(I)Z

    move-result v8

    if-eqz v8, :cond_10

    const-string v8, "FragmentManager"

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "saveAllState: adding fragment ("

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v10, v7, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "): "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v8, v7}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_4

    :cond_11
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    :goto_5
    iget-object v0, p0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    if-eqz v0, :cond_13

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_13

    new-array v4, v0, [Lb/m/b/b;

    :goto_6
    if-ge v1, v0, :cond_13

    new-instance v3, Lb/m/b/b;

    iget-object v7, p0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lb/m/b/a;

    invoke-direct {v3, v7}, Lb/m/b/b;-><init>(Lb/m/b/a;)V

    aput-object v3, v4, v1

    invoke-static {v5}, Lb/m/b/r;->M(I)Z

    move-result v3

    if-eqz v3, :cond_12

    const-string v3, "FragmentManager"

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "saveAllState: adding back stack #"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v8, ": "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v8, p0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v3, v7}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_12
    add-int/lit8 v1, v1, 0x1

    goto :goto_6

    :cond_13
    new-instance v0, Lb/m/b/u;

    invoke-direct {v0}, Lb/m/b/u;-><init>()V

    iput-object v2, v0, Lb/m/b/u;->b:Ljava/util/ArrayList;

    iput-object v6, v0, Lb/m/b/u;->c:Ljava/util/ArrayList;

    iput-object v4, v0, Lb/m/b/u;->d:[Lb/m/b/b;

    iget-object v1, p0, Lb/m/b/r;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v1

    iput v1, v0, Lb/m/b/u;->e:I

    iget-object v1, p0, Lb/m/b/r;->q:Landroidx/fragment/app/Fragment;

    if-eqz v1, :cond_14

    iget-object v1, v1, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    iput-object v1, v0, Lb/m/b/u;->f:Ljava/lang/String;

    :cond_14
    return-object v0

    :catchall_0
    move-exception v0

    .line 14
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_8

    :goto_7
    throw v0

    :goto_8
    goto :goto_7
.end method

.method public d(Landroidx/fragment/app/Fragment;)V
    .locals 4

    const/4 v0, 0x2

    invoke-static {v0}, Lb/m/b/r;->M(I)Z

    move-result v1

    const-string v2, "FragmentManager"

    if-eqz v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "attach: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iget-boolean v1, p1, Landroidx/fragment/app/Fragment;->A:Z

    if-eqz v1, :cond_2

    const/4 v1, 0x0

    iput-boolean v1, p1, Landroidx/fragment/app/Fragment;->A:Z

    iget-boolean v1, p1, Landroidx/fragment/app/Fragment;->l:Z

    if-nez v1, :cond_2

    iget-object v1, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v1, p1}, Lb/m/b/z;->a(Landroidx/fragment/app/Fragment;)V

    invoke-static {v0}, Lb/m/b/r;->M(I)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "add from attach: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    invoke-virtual {p0, p1}, Lb/m/b/r;->N(Landroidx/fragment/app/Fragment;)Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    iput-boolean p1, p0, Lb/m/b/r;->s:Z

    :cond_2
    return-void
.end method

.method public d0()V
    .locals 5

    iget-object v0, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lb/m/b/r;->A:Ljava/util/ArrayList;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-object v4, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-ne v4, v3, :cond_1

    const/4 v2, 0x1

    :cond_1
    if-nez v1, :cond_2

    if-eqz v2, :cond_3

    :cond_2
    iget-object v1, p0, Lb/m/b/r;->n:Lb/m/b/o;

    .line 1
    iget-object v1, v1, Lb/m/b/o;->d:Landroid/os/Handler;

    .line 2
    iget-object v2, p0, Lb/m/b/r;->C:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v1, p0, Lb/m/b/r;->n:Lb/m/b/o;

    .line 3
    iget-object v1, v1, Lb/m/b/o;->d:Landroid/os/Handler;

    .line 4
    iget-object v2, p0, Lb/m/b/r;->C:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    invoke-virtual {p0}, Lb/m/b/r;->k0()V

    :cond_3
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final e(Landroidx/fragment/app/Fragment;)V
    .locals 5

    iget-object v0, p0, Lb/m/b/r;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashSet;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb/h/f/a;

    .line 1
    monitor-enter v2

    :try_start_0
    iget-boolean v3, v2, Lb/h/f/a;->a:Z

    if-eqz v3, :cond_0

    monitor-exit v2

    goto :goto_0

    :cond_0
    const/4 v3, 0x1

    iput-boolean v3, v2, Lb/h/f/a;->a:Z

    iput-boolean v3, v2, Lb/h/f/a;->c:Z

    iget-object v3, v2, Lb/h/f/a;->b:Lb/h/f/a$a;

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    const/4 v4, 0x0

    if-eqz v3, :cond_1

    check-cast v3, Lb/m/b/f;

    :try_start_1
    invoke-virtual {v3}, Lb/m/b/f;->a()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    monitor-enter v2

    :try_start_2
    iput-boolean v4, v2, Lb/h/f/a;->c:Z

    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V

    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw p1

    :cond_1
    :goto_1
    monitor-enter v2

    :try_start_4
    iput-boolean v4, v2, Lb/h/f/a;->c:Z

    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V

    monitor-exit v2

    goto :goto_0

    :catchall_2
    move-exception p1

    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    throw p1

    :catchall_3
    move-exception p1

    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    throw p1

    .line 2
    :cond_2
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    invoke-virtual {p0, p1}, Lb/m/b/r;->h(Landroidx/fragment/app/Fragment;)V

    iget-object v0, p0, Lb/m/b/r;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    return-void
.end method

.method public e0(Landroidx/fragment/app/Fragment;Z)V
    .locals 1

    invoke-virtual {p0, p1}, Lb/m/b/r;->J(Landroidx/fragment/app/Fragment;)Landroid/view/ViewGroup;

    move-result-object p1

    if-eqz p1, :cond_0

    instance-of v0, p1, Lb/m/b/l;

    if-eqz v0, :cond_0

    check-cast p1, Lb/m/b/l;

    xor-int/lit8 p2, p2, 0x1

    invoke-virtual {p1, p2}, Lb/m/b/l;->setDrawDisappearingViewsLast(Z)V

    :cond_0
    return-void
.end method

.method public final f()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb/m/b/r;->b:Z

    iget-object v0, p0, Lb/m/b/r;->y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, Lb/m/b/r;->x:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    return-void
.end method

.method public f0(Landroidx/fragment/app/Fragment;Lb/o/d$b;)V
    .locals 2

    iget-object v0, p1, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lb/m/b/r;->F(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p1, Landroidx/fragment/app/Fragment;->t:Lb/m/b/o;

    if-eqz v0, :cond_0

    iget-object v0, p1, Landroidx/fragment/app/Fragment;->s:Lb/m/b/r;

    if-ne v0, p0, :cond_1

    :cond_0
    iput-object p2, p1, Landroidx/fragment/app/Fragment;->P:Lb/o/d$b;

    return-void

    :cond_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Fragment "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " is not an active fragment of FragmentManager "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public g(Lb/m/b/a;ZZZ)V
    .locals 8

    if-eqz p2, :cond_0

    invoke-virtual {p1, p4}, Lb/m/b/a;->l(Z)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lb/m/b/a;->k()V

    :goto_0
    new-instance v1, Ljava/util/ArrayList;

    const/4 v7, 0x1

    invoke-direct {v1, v7}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz p3, :cond_1

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x1

    iget-object v6, p0, Lb/m/b/r;->k:Lb/m/b/h0$a;

    move-object v0, p0

    invoke-static/range {v0 .. v6}, Lb/m/b/h0;->o(Lb/m/b/r;Ljava/util/ArrayList;Ljava/util/ArrayList;IIZLb/m/b/h0$a;)V

    :cond_1
    if-eqz p4, :cond_2

    iget p2, p0, Lb/m/b/r;->m:I

    invoke-virtual {p0, p2, v7}, Lb/m/b/r;->S(IZ)V

    :cond_2
    iget-object p2, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {p2}, Lb/m/b/z;->f()Ljava/util/List;

    move-result-object p2

    check-cast p2, Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_3
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_6

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroidx/fragment/app/Fragment;

    if-eqz p3, :cond_3

    iget-object v0, p3, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v0, :cond_3

    iget-boolean v0, p3, Landroidx/fragment/app/Fragment;->K:Z

    if-eqz v0, :cond_3

    iget v0, p3, Landroidx/fragment/app/Fragment;->x:I

    invoke-virtual {p1, v0}, Lb/m/b/a;->m(I)Z

    move-result v0

    if-eqz v0, :cond_3

    iget v0, p3, Landroidx/fragment/app/Fragment;->M:F

    const/4 v1, 0x0

    cmpl-float v2, v0, v1

    if-lez v2, :cond_4

    iget-object v2, p3, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    invoke-virtual {v2, v0}, Landroid/view/View;->setAlpha(F)V

    :cond_4
    if-eqz p4, :cond_5

    iput v1, p3, Landroidx/fragment/app/Fragment;->M:F

    goto :goto_1

    :cond_5
    const/high16 v0, -0x40800000    # -1.0f

    iput v0, p3, Landroidx/fragment/app/Fragment;->M:F

    const/4 v0, 0x0

    iput-boolean v0, p3, Landroidx/fragment/app/Fragment;->K:Z

    goto :goto_1

    :cond_6
    return-void
.end method

.method public g0(Landroidx/fragment/app/Fragment;)V
    .locals 3

    if-eqz p1, :cond_1

    iget-object v0, p1, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lb/m/b/r;->F(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p1, Landroidx/fragment/app/Fragment;->t:Lb/m/b/o;

    if-eqz v0, :cond_1

    iget-object v0, p1, Landroidx/fragment/app/Fragment;->s:Lb/m/b/r;

    if-ne v0, p0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Fragment "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " is not an active fragment of FragmentManager "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    iget-object v0, p0, Lb/m/b/r;->q:Landroidx/fragment/app/Fragment;

    iput-object p1, p0, Lb/m/b/r;->q:Landroidx/fragment/app/Fragment;

    invoke-virtual {p0, v0}, Lb/m/b/r;->s(Landroidx/fragment/app/Fragment;)V

    iget-object p1, p0, Lb/m/b/r;->q:Landroidx/fragment/app/Fragment;

    invoke-virtual {p0, p1}, Lb/m/b/r;->s(Landroidx/fragment/app/Fragment;)V

    return-void
.end method

.method public final h(Landroidx/fragment/app/Fragment;)V
    .locals 5

    .line 1
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    const/4 v1, 0x1

    .line 2
    invoke-virtual {v0, v1}, Lb/m/b/r;->v(I)V

    .line 3
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    if-eqz v0, :cond_0

    iget-object v0, p1, Landroidx/fragment/app/Fragment;->R:Lb/m/b/n0;

    sget-object v2, Lb/o/d$a;->ON_DESTROY:Lb/o/d$a;

    .line 4
    iget-object v0, v0, Lb/m/b/n0;->b:Lb/o/h;

    invoke-virtual {v0, v2}, Lb/o/h;->d(Lb/o/d$a;)V

    .line 5
    :cond_0
    iput v1, p1, Landroidx/fragment/app/Fragment;->b:I

    const/4 v0, 0x0

    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->E:Z

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->R()V

    iget-boolean v1, p1, Landroidx/fragment/app/Fragment;->E:Z

    if-eqz v1, :cond_2

    invoke-static {p1}, Lb/p/a/a;->b(Lb/o/g;)Lb/p/a/a;

    move-result-object v1

    check-cast v1, Lb/p/a/b;

    .line 6
    iget-object v1, v1, Lb/p/a/b;->b:Lb/p/a/b$b;

    .line 7
    iget-object v2, v1, Lb/p/a/b$b;->b:Lb/e/i;

    invoke-virtual {v2}, Lb/e/i;->i()I

    move-result v2

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    iget-object v4, v1, Lb/p/a/b$b;->b:Lb/e/i;

    invoke-virtual {v4, v3}, Lb/e/i;->j(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/p/a/b$a;

    .line 8
    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 9
    :cond_1
    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->q:Z

    .line 10
    iget-object v1, p0, Lb/m/b/r;->l:Lb/m/b/q;

    invoke-virtual {v1, p1, v0}, Lb/m/b/q;->n(Landroidx/fragment/app/Fragment;Z)V

    const/4 v1, 0x0

    iput-object v1, p1, Landroidx/fragment/app/Fragment;->F:Landroid/view/ViewGroup;

    iput-object v1, p1, Landroidx/fragment/app/Fragment;->G:Landroid/view/View;

    iput-object v1, p1, Landroidx/fragment/app/Fragment;->R:Lb/m/b/n0;

    iget-object v2, p1, Landroidx/fragment/app/Fragment;->S:Lb/o/l;

    invoke-virtual {v2, v1}, Lb/o/l;->g(Ljava/lang/Object;)V

    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->o:Z

    return-void

    .line 11
    :cond_2
    new-instance v0, Lb/m/b/o0;

    const-string v1, "Fragment "

    const-string v2, " did not call through to super.onDestroyView()"

    invoke-static {v1, p1, v2}, Lc/a/a/a/a;->n(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lb/m/b/o0;-><init>(Ljava/lang/String;)V

    goto :goto_2

    :goto_1
    throw v0

    :goto_2
    goto :goto_1
.end method

.method public final h0(Landroidx/fragment/app/Fragment;)V
    .locals 3

    invoke-virtual {p0, p1}, Lb/m/b/r;->J(Landroidx/fragment/app/Fragment;)Landroid/view/ViewGroup;

    move-result-object v0

    if-eqz v0, :cond_1

    const v1, 0x7f09029b

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getTag(I)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_0

    invoke-virtual {v0, v1, p1}, Landroid/view/ViewGroup;->setTag(ILjava/lang/Object;)V

    :cond_0
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/Fragment;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->q()I

    move-result p1

    invoke-virtual {v0, p1}, Landroidx/fragment/app/Fragment;->z0(I)V

    :cond_1
    return-void
.end method

.method public i(Landroidx/fragment/app/Fragment;)V
    .locals 4

    const/4 v0, 0x2

    invoke-static {v0}, Lb/m/b/r;->M(I)Z

    move-result v1

    const-string v2, "FragmentManager"

    if-eqz v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "detach: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iget-boolean v1, p1, Landroidx/fragment/app/Fragment;->A:Z

    if-nez v1, :cond_3

    const/4 v1, 0x1

    iput-boolean v1, p1, Landroidx/fragment/app/Fragment;->A:Z

    iget-boolean v3, p1, Landroidx/fragment/app/Fragment;->l:Z

    if-eqz v3, :cond_3

    invoke-static {v0}, Lb/m/b/r;->M(I)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "remove from detach: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0, p1}, Lb/m/b/z;->h(Landroidx/fragment/app/Fragment;)V

    invoke-virtual {p0, p1}, Lb/m/b/r;->N(Landroidx/fragment/app/Fragment;)Z

    move-result v0

    if-eqz v0, :cond_2

    iput-boolean v1, p0, Lb/m/b/r;->s:Z

    :cond_2
    invoke-virtual {p0, p1}, Lb/m/b/r;->h0(Landroidx/fragment/app/Fragment;)V

    :cond_3
    return-void
.end method

.method public i0(Landroidx/fragment/app/Fragment;)V
    .locals 2

    const/4 v0, 0x2

    invoke-static {v0}, Lb/m/b/r;->M(I)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "show: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "FragmentManager"

    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->z:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->z:Z

    iget-boolean v0, p1, Landroidx/fragment/app/Fragment;->L:Z

    xor-int/lit8 v0, v0, 0x1

    iput-boolean v0, p1, Landroidx/fragment/app/Fragment;->L:Z

    :cond_1
    return-void
.end method

.method public j(Landroid/content/res/Configuration;)V
    .locals 2

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/Fragment;

    if-eqz v1, :cond_0

    .line 1
    invoke-virtual {v1, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    iget-object v1, v1, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v1, p1}, Lb/m/b/r;->j(Landroid/content/res/Configuration;)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final j0()V
    .locals 2

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0}, Lb/m/b/z;->f()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/Fragment;

    if-eqz v1, :cond_0

    invoke-virtual {p0, v1}, Lb/m/b/r;->V(Landroidx/fragment/app/Fragment;)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public k(Landroid/view/MenuItem;)Z
    .locals 5

    iget v0, p0, Lb/m/b/r;->m:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ge v0, v2, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/Fragment;

    if-eqz v3, :cond_1

    .line 1
    iget-boolean v4, v3, Landroidx/fragment/app/Fragment;->z:Z

    if-nez v4, :cond_3

    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->K()Z

    move-result v4

    if-eqz v4, :cond_2

    :goto_0
    const/4 v3, 0x1

    goto :goto_1

    :cond_2
    iget-object v3, v3, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v3, p1}, Lb/m/b/r;->k(Landroid/view/MenuItem;)Z

    move-result v3

    if-eqz v3, :cond_3

    goto :goto_0

    :cond_3
    const/4 v3, 0x0

    :goto_1
    if-eqz v3, :cond_1

    return v2

    :cond_4
    return v1
.end method

.method public final k0()V
    .locals 4

    iget-object v0, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_0

    iget-object v1, p0, Lb/m/b/r;->h:Lb/a/b;

    .line 1
    iput-boolean v2, v1, Lb/a/b;->a:Z

    .line 2
    monitor-exit v0

    return-void

    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Lb/m/b/r;->h:Lb/a/b;

    .line 3
    iget-object v1, p0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    if-lez v1, :cond_2

    .line 4
    iget-object v1, p0, Lb/m/b/r;->p:Landroidx/fragment/app/Fragment;

    invoke-virtual {p0, v1}, Lb/m/b/r;->O(Landroidx/fragment/app/Fragment;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    .line 5
    :goto_1
    iput-boolean v2, v0, Lb/a/b;->a:Z

    return-void

    :catchall_0
    move-exception v1

    .line 6
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public l()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb/m/b/r;->t:Z

    iput-boolean v0, p0, Lb/m/b/r;->u:Z

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lb/m/b/r;->v(I)V

    return-void
.end method

.method public m(Landroid/view/Menu;Landroid/view/MenuInflater;)Z
    .locals 8

    iget v0, p0, Lb/m/b/r;->m:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ge v0, v2, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    iget-object v3, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v3}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v4, 0x0

    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/fragment/app/Fragment;

    if-eqz v5, :cond_1

    .line 1
    iget-boolean v6, v5, Landroidx/fragment/app/Fragment;->z:Z

    if-nez v6, :cond_3

    iget-boolean v6, v5, Landroidx/fragment/app/Fragment;->C:Z

    if-eqz v6, :cond_2

    iget-boolean v6, v5, Landroidx/fragment/app/Fragment;->D:Z

    if-eqz v6, :cond_2

    invoke-virtual {v5, p1, p2}, Landroidx/fragment/app/Fragment;->O(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    const/4 v6, 0x1

    goto :goto_1

    :cond_2
    const/4 v6, 0x0

    :goto_1
    iget-object v7, v5, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v7, p1, p2}, Lb/m/b/r;->m(Landroid/view/Menu;Landroid/view/MenuInflater;)Z

    move-result v7

    or-int/2addr v6, v7

    goto :goto_2

    :cond_3
    const/4 v6, 0x0

    :goto_2
    if-eqz v6, :cond_1

    if-nez v0, :cond_4

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :cond_4
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v4, 0x1

    goto :goto_0

    :cond_5
    iget-object p1, p0, Lb/m/b/r;->e:Ljava/util/ArrayList;

    if-eqz p1, :cond_8

    :goto_3
    iget-object p1, p0, Lb/m/b/r;->e:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-ge v1, p1, :cond_8

    iget-object p1, p0, Lb/m/b/r;->e:Ljava/util/ArrayList;

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/fragment/app/Fragment;

    if-eqz v0, :cond_6

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_7

    .line 3
    :cond_6
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    .line 4
    :cond_8
    iput-object v0, p0, Lb/m/b/r;->e:Ljava/util/ArrayList;

    return v4
.end method

.method public n()V
    .locals 3

    const/4 v0, 0x1

    iput-boolean v0, p0, Lb/m/b/r;->v:Z

    invoke-virtual {p0, v0}, Lb/m/b/r;->B(Z)Z

    invoke-virtual {p0}, Lb/m/b/r;->y()V

    const/4 v0, -0x1

    invoke-virtual {p0, v0}, Lb/m/b/r;->v(I)V

    const/4 v0, 0x0

    iput-object v0, p0, Lb/m/b/r;->n:Lb/m/b/o;

    iput-object v0, p0, Lb/m/b/r;->o:Lb/m/b/k;

    iput-object v0, p0, Lb/m/b/r;->p:Landroidx/fragment/app/Fragment;

    iget-object v1, p0, Lb/m/b/r;->g:Landroidx/activity/OnBackPressedDispatcher;

    if-eqz v1, :cond_1

    iget-object v1, p0, Lb/m/b/r;->h:Lb/a/b;

    .line 1
    iget-object v1, v1, Lb/a/b;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb/a/a;

    invoke-interface {v2}, Lb/a/a;->cancel()V

    goto :goto_0

    .line 2
    :cond_0
    iput-object v0, p0, Lb/m/b/r;->g:Landroidx/activity/OnBackPressedDispatcher;

    :cond_1
    return-void
.end method

.method public o()V
    .locals 2

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/Fragment;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->n0()V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public p(Z)V
    .locals 2

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/Fragment;

    if-eqz v1, :cond_0

    .line 1
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->X()V

    iget-object v1, v1, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v1, p1}, Lb/m/b/r;->p(Z)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public q(Landroid/view/MenuItem;)Z
    .locals 5

    iget v0, p0, Lb/m/b/r;->m:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ge v0, v2, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/Fragment;

    if-eqz v3, :cond_1

    .line 1
    iget-boolean v4, v3, Landroidx/fragment/app/Fragment;->z:Z

    if-nez v4, :cond_3

    iget-boolean v4, v3, Landroidx/fragment/app/Fragment;->C:Z

    if-eqz v4, :cond_2

    iget-boolean v4, v3, Landroidx/fragment/app/Fragment;->D:Z

    if-eqz v4, :cond_2

    invoke-virtual {v3, p1}, Landroidx/fragment/app/Fragment;->Y(Landroid/view/MenuItem;)Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_0

    :cond_2
    iget-object v3, v3, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v3, p1}, Lb/m/b/r;->q(Landroid/view/MenuItem;)Z

    move-result v3

    if-eqz v3, :cond_3

    :goto_0
    const/4 v3, 0x1

    goto :goto_1

    :cond_3
    const/4 v3, 0x0

    :goto_1
    if-eqz v3, :cond_1

    return v2

    :cond_4
    return v1
.end method

.method public r(Landroid/view/Menu;)V
    .locals 3

    iget v0, p0, Lb/m/b/r;->m:I

    const/4 v1, 0x1

    if-ge v0, v1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/Fragment;

    if-eqz v1, :cond_1

    .line 1
    iget-boolean v2, v1, Landroidx/fragment/app/Fragment;->z:Z

    if-nez v2, :cond_1

    iget-boolean v2, v1, Landroidx/fragment/app/Fragment;->C:Z

    if-eqz v2, :cond_2

    iget-boolean v2, v1, Landroidx/fragment/app/Fragment;->D:Z

    if-eqz v2, :cond_2

    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->Z()V

    :cond_2
    iget-object v1, v1, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v1, p1}, Lb/m/b/r;->r(Landroid/view/Menu;)V

    goto :goto_0

    :cond_3
    return-void
.end method

.method public final s(Landroidx/fragment/app/Fragment;)V
    .locals 2

    if-eqz p1, :cond_1

    iget-object v0, p1, Landroidx/fragment/app/Fragment;->f:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lb/m/b/r;->F(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 1
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->s:Lb/m/b/r;

    invoke-virtual {v0, p1}, Lb/m/b/r;->O(Landroidx/fragment/app/Fragment;)Z

    move-result v0

    iget-object v1, p1, Landroidx/fragment/app/Fragment;->k:Ljava/lang/Boolean;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eq v1, v0, :cond_1

    :cond_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p1, Landroidx/fragment/app/Fragment;->k:Ljava/lang/Boolean;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->d0()V

    iget-object p1, p1, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    .line 2
    invoke-virtual {p1}, Lb/m/b/r;->k0()V

    iget-object v0, p1, Lb/m/b/r;->q:Landroidx/fragment/app/Fragment;

    invoke-virtual {p1, v0}, Lb/m/b/r;->s(Landroidx/fragment/app/Fragment;)V

    :cond_1
    return-void
.end method

.method public t(Z)V
    .locals 2

    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/Fragment;

    if-eqz v1, :cond_0

    .line 1
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->b0()V

    iget-object v1, v1, Landroidx/fragment/app/Fragment;->u:Lb/m/b/r;

    invoke-virtual {v1, p1}, Lb/m/b/r;->t(Z)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0x80

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "FragmentManager{"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " in "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lb/m/b/r;->p:Landroidx/fragment/app/Fragment;

    const-string v2, "}"

    const-string v3, "{"

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lb/m/b/r;->p:Landroidx/fragment/app/Fragment;

    :goto_0
    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_0
    iget-object v1, p0, Lb/m/b/r;->n:Lb/m/b/o;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lb/m/b/r;->n:Lb/m/b/o;

    goto :goto_0

    :cond_1
    const-string v1, "null"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1
    const-string v1, "}}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u(Landroid/view/Menu;)Z
    .locals 4

    iget v0, p0, Lb/m/b/r;->m:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ge v0, v1, :cond_0

    return v2

    :cond_0
    iget-object v0, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v0}, Lb/m/b/z;->g()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/Fragment;

    if-eqz v3, :cond_1

    invoke-virtual {v3, p1}, Landroidx/fragment/app/Fragment;->o0(Landroid/view/Menu;)Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v2, 0x1

    goto :goto_0

    :cond_2
    return v2
.end method

.method public final v(I)V
    .locals 3

    const/4 v0, 0x1

    const/4 v1, 0x0

    :try_start_0
    iput-boolean v0, p0, Lb/m/b/r;->b:Z

    iget-object v2, p0, Lb/m/b/r;->c:Lb/m/b/z;

    invoke-virtual {v2, p1}, Lb/m/b/z;->d(I)V

    invoke-virtual {p0, p1, v1}, Lb/m/b/r;->S(IZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v1, p0, Lb/m/b/r;->b:Z

    invoke-virtual {p0, v0}, Lb/m/b/r;->B(Z)Z

    return-void

    :catchall_0
    move-exception p1

    iput-boolean v1, p0, Lb/m/b/r;->b:Z

    throw p1
.end method

.method public final w()V
    .locals 1

    iget-boolean v0, p0, Lb/m/b/r;->w:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb/m/b/r;->w:Z

    invoke-virtual {p0}, Lb/m/b/r;->j0()V

    :cond_0
    return-void
.end method

.method public x(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 5

    const-string v0, "    "

    invoke-static {p1, v0}, Lc/a/a/a/a;->o(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lb/m/b/r;->c:Lb/m/b/z;

    .line 1
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "    "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v1, Lb/m/b/z;->b:Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_1

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v3, "Active Fragments:"

    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-object v3, v1, Lb/m/b/z;->b:Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/m/b/y;

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    if-eqz v4, :cond_0

    .line 2
    iget-object v4, v4, Lb/m/b/y;->b:Landroidx/fragment/app/Fragment;

    .line 3
    invoke-virtual {p3, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    invoke-virtual {v4, v2, p2, p3, p4}, Landroidx/fragment/app/Fragment;->e(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const-string v4, "null"

    invoke-virtual {p3, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    iget-object p2, v1, Lb/m/b/z;->a:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    const/4 p4, 0x0

    if-lez p2, :cond_2

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v2, "Added Fragments:"

    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    const/4 v2, 0x0

    :goto_1
    if-ge v2, p2, :cond_2

    iget-object v3, v1, Lb/m/b/z;->a:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/Fragment;

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v4, "  #"

    invoke-virtual {p3, v4}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(I)V

    const-string v4, ": "

    invoke-virtual {p3, v4}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    .line 4
    :cond_2
    iget-object p2, p0, Lb/m/b/r;->e:Ljava/util/ArrayList;

    if-eqz p2, :cond_3

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_3

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v1, "Fragments Created Menus:"

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    const/4 v1, 0x0

    :goto_2
    if-ge v1, p2, :cond_3

    iget-object v2, p0, Lb/m/b/r;->e:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/Fragment;

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v3, "  #"

    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(I)V

    const-string v3, ": "

    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_3
    iget-object p2, p0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_4

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v1, "Back Stack:"

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    const/4 v1, 0x0

    :goto_3
    if-ge v1, p2, :cond_4

    iget-object v2, p0, Lb/m/b/r;->d:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb/m/b/a;

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v3, "  #"

    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(I)V

    const-string v3, ": "

    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {v2}, Lb/m/b/a;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    const/4 v3, 0x1

    .line 5
    invoke-virtual {v2, v0, p3, v3}, Lb/m/b/a;->j(Ljava/lang/String;Ljava/io/PrintWriter;Z)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    .line 6
    :cond_4
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Back Stack Index: "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lb/m/b/r;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    iget-object p2, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    monitor-enter p2

    :try_start_0
    iget-object v0, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_5

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v1, "Pending Actions:"

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    :goto_4
    if-ge p4, v0, :cond_5

    iget-object v1, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    invoke-virtual {v1, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/m/b/r$e;

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string v2, "  #"

    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {p3, p4}, Ljava/io/PrintWriter;->print(I)V

    const-string v2, ": "

    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    add-int/lit8 p4, p4, 0x1

    goto :goto_4

    :cond_5
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p2, "FragmentManager misc state:"

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p2, "  mHost="

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-object p2, p0, Lb/m/b/r;->n:Lb/m/b/o;

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p2, "  mContainer="

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-object p2, p0, Lb/m/b/r;->o:Lb/m/b/k;

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    iget-object p2, p0, Lb/m/b/r;->p:Landroidx/fragment/app/Fragment;

    if-eqz p2, :cond_6

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p2, "  mParent="

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-object p2, p0, Lb/m/b/r;->p:Landroidx/fragment/app/Fragment;

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    :cond_6
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p2, "  mCurState="

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget p2, p0, Lb/m/b/r;->m:I

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(I)V

    const-string p2, " mStateSaved="

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean p2, p0, Lb/m/b/r;->t:Z

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Z)V

    const-string p2, " mStopped="

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean p2, p0, Lb/m/b/r;->u:Z

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Z)V

    const-string p2, " mDestroyed="

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean p2, p0, Lb/m/b/r;->v:Z

    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Z)V

    iget-boolean p2, p0, Lb/m/b/r;->s:Z

    if-eqz p2, :cond_7

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    const-string p1, "  mNeedMenuInvalidate="

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    iget-boolean p1, p0, Lb/m/b/r;->s:Z

    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->println(Z)V

    :cond_7
    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_6

    :goto_5
    throw p1

    :goto_6
    goto :goto_5
.end method

.method public final y()V
    .locals 3

    iget-object v0, p0, Lb/m/b/r;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/m/b/r;->j:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/Fragment;

    invoke-virtual {p0, v1}, Lb/m/b/r;->e(Landroidx/fragment/app/Fragment;)V

    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->x()I

    move-result v2

    invoke-virtual {p0, v1, v2}, Lb/m/b/r;->T(Landroidx/fragment/app/Fragment;I)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public z(Lb/m/b/r$e;Z)V
    .locals 2

    if-nez p2, :cond_3

    iget-object v0, p0, Lb/m/b/r;->n:Lb/m/b/o;

    if-nez v0, :cond_1

    iget-boolean p1, p0, Lb/m/b/r;->v:Z

    if-eqz p1, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "FragmentManager has been destroyed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "FragmentManager has not been attached to a host."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 1
    :cond_1
    invoke-virtual {p0}, Lb/m/b/r;->P()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Can not perform this action after onSaveInstanceState"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 2
    :cond_3
    :goto_0
    iget-object v0, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lb/m/b/r;->n:Lb/m/b/o;

    if-nez v1, :cond_5

    if-eqz p2, :cond_4

    monitor-exit v0

    return-void

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Activity has been destroyed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    iget-object p2, p0, Lb/m/b/r;->a:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Lb/m/b/r;->d0()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
