.class public Lc/b/a/h;
.super Lc/b/a/q/a;
.source ""

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TranscodeType:",
        "Ljava/lang/Object;",
        ">",
        "Lc/b/a/q/a<",
        "Lc/b/a/h<",
        "TTranscodeType;>;>;",
        "Ljava/lang/Cloneable;",
        "Ljava/lang/Object<",
        "Lc/b/a/h<",
        "TTranscodeType;>;>;"
    }
.end annotation


# instance fields
.field public final B:Landroid/content/Context;

.field public final C:Lc/b/a/i;

.field public final D:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TTranscodeType;>;"
        }
    .end annotation
.end field

.field public final E:Lc/b/a/d;

.field public F:Lc/b/a/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/j<",
            "*-TTranscodeType;>;"
        }
    .end annotation
.end field

.field public G:Ljava/lang/Object;

.field public H:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/b/a/q/e<",
            "TTranscodeType;>;>;"
        }
    .end annotation
.end field

.field public I:Lc/b/a/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/h<",
            "TTranscodeType;>;"
        }
    .end annotation
.end field

.field public J:Lc/b/a/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/h<",
            "TTranscodeType;>;"
        }
    .end annotation
.end field

.field public K:Z

.field public L:Z

.field public M:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/b/a/q/f;

    invoke-direct {v0}, Lc/b/a/q/f;-><init>()V

    sget-object v1, Lc/b/a/m/u/k;->b:Lc/b/a/m/u/k;

    invoke-virtual {v0, v1}, Lc/b/a/q/a;->d(Lc/b/a/m/u/k;)Lc/b/a/q/a;

    move-result-object v0

    check-cast v0, Lc/b/a/q/f;

    sget-object v1, Lc/b/a/f;->e:Lc/b/a/f;

    invoke-virtual {v0, v1}, Lc/b/a/q/a;->j(Lc/b/a/f;)Lc/b/a/q/a;

    move-result-object v0

    check-cast v0, Lc/b/a/q/f;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lc/b/a/q/a;->n(Z)Lc/b/a/q/a;

    move-result-object v0

    check-cast v0, Lc/b/a/q/f;

    return-void
.end method

.method public constructor <init>(Lc/b/a/b;Lc/b/a/i;Ljava/lang/Class;Landroid/content/Context;)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/b;",
            "Lc/b/a/i;",
            "Ljava/lang/Class<",
            "TTranscodeType;>;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Lc/b/a/q/a;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/b/a/h;->K:Z

    iput-object p2, p0, Lc/b/a/h;->C:Lc/b/a/i;

    iput-object p3, p0, Lc/b/a/h;->D:Ljava/lang/Class;

    iput-object p4, p0, Lc/b/a/h;->B:Landroid/content/Context;

    .line 1
    iget-object p4, p2, Lc/b/a/i;->b:Lc/b/a/b;

    .line 2
    iget-object p4, p4, Lc/b/a/b;->d:Lc/b/a/d;

    .line 3
    iget-object v0, p4, Lc/b/a/d;->f:Ljava/util/Map;

    invoke-interface {v0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/b/a/j;

    if-nez v0, :cond_1

    iget-object p4, p4, Lc/b/a/d;->f:Ljava/util/Map;

    invoke-interface {p4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p4

    invoke-interface {p4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p4

    :cond_0
    :goto_0
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Class;

    invoke-virtual {v2, p3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/b/a/j;

    goto :goto_0

    :cond_1
    if-nez v0, :cond_2

    sget-object v0, Lc/b/a/d;->k:Lc/b/a/j;

    .line 4
    :cond_2
    iput-object v0, p0, Lc/b/a/h;->F:Lc/b/a/j;

    .line 5
    iget-object p1, p1, Lc/b/a/b;->d:Lc/b/a/d;

    .line 6
    iput-object p1, p0, Lc/b/a/h;->E:Lc/b/a/d;

    .line 7
    iget-object p1, p2, Lc/b/a/i;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 8
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lc/b/a/q/e;

    invoke-virtual {p0, p3}, Lc/b/a/h;->r(Lc/b/a/q/e;)Lc/b/a/h;

    goto :goto_1

    .line 9
    :cond_3
    monitor-enter p2

    :try_start_0
    iget-object p1, p2, Lc/b/a/i;->k:Lc/b/a/q/f;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    .line 10
    invoke-virtual {p0, p1}, Lc/b/a/h;->s(Lc/b/a/q/a;)Lc/b/a/h;

    return-void

    :catchall_0
    move-exception p1

    .line 11
    monitor-exit p2

    goto :goto_3

    :goto_2
    throw p1

    :goto_3
    goto :goto_2
.end method


# virtual methods
.method public bridge synthetic a(Lc/b/a/q/a;)Lc/b/a/q/a;
    .locals 0

    invoke-virtual {p0, p1}, Lc/b/a/h;->s(Lc/b/a/q/a;)Lc/b/a/h;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic b()Lc/b/a/q/a;
    .locals 1

    invoke-virtual {p0}, Lc/b/a/h;->u()Lc/b/a/h;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lc/b/a/h;->u()Lc/b/a/h;

    move-result-object v0

    return-object v0
.end method

.method public r(Lc/b/a/q/e;)Lc/b/a/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/q/e<",
            "TTranscodeType;>;)",
            "Lc/b/a/h<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lc/b/a/q/a;->w:Z

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lc/b/a/h;->u()Lc/b/a/h;

    move-result-object v0

    invoke-virtual {v0, p1}, Lc/b/a/h;->r(Lc/b/a/q/e;)Lc/b/a/h;

    move-result-object p1

    return-object p1

    :cond_0
    if-eqz p1, :cond_2

    iget-object v0, p0, Lc/b/a/h;->H:Ljava/util/List;

    if-nez v0, :cond_1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/b/a/h;->H:Ljava/util/List;

    :cond_1
    iget-object v0, p0, Lc/b/a/h;->H:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    invoke-virtual {p0}, Lc/b/a/q/a;->k()Lc/b/a/q/a;

    return-object p0
.end method

.method public s(Lc/b/a/q/a;)Lc/b/a/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/q/a<",
            "*>;)",
            "Lc/b/a/h<",
            "TTranscodeType;>;"
        }
    .end annotation

    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-super {p0, p1}, Lc/b/a/q/a;->a(Lc/b/a/q/a;)Lc/b/a/q/a;

    move-result-object p1

    check-cast p1, Lc/b/a/h;

    return-object p1
.end method

.method public final t(Ljava/lang/Object;Lc/b/a/q/j/h;Lc/b/a/q/e;Lc/b/a/q/d;Lc/b/a/j;Lc/b/a/f;IILc/b/a/q/a;Ljava/util/concurrent/Executor;)Lc/b/a/q/c;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lc/b/a/q/j/h<",
            "TTranscodeType;>;",
            "Lc/b/a/q/e<",
            "TTranscodeType;>;",
            "Lc/b/a/q/d;",
            "Lc/b/a/j<",
            "*-TTranscodeType;>;",
            "Lc/b/a/f;",
            "II",
            "Lc/b/a/q/a<",
            "*>;",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Lc/b/a/q/c;"
        }
    .end annotation

    move-object/from16 v11, p0

    move-object/from16 v12, p1

    move-object/from16 v13, p9

    iget-object v0, v11, Lc/b/a/h;->J:Lc/b/a/h;

    if-eqz v0, :cond_0

    new-instance v0, Lc/b/a/q/b;

    move-object/from16 v1, p4

    invoke-direct {v0, v12, v1}, Lc/b/a/q/b;-><init>(Ljava/lang/Object;Lc/b/a/q/d;)V

    move-object v5, v0

    move-object v14, v5

    goto :goto_0

    :cond_0
    move-object/from16 v1, p4

    const/4 v0, 0x0

    move-object v14, v0

    move-object v5, v1

    .line 1
    :goto_0
    iget-object v0, v11, Lc/b/a/h;->I:Lc/b/a/h;

    if-eqz v0, :cond_5

    iget-boolean v1, v11, Lc/b/a/h;->M:Z

    if-nez v1, :cond_4

    iget-object v1, v0, Lc/b/a/h;->F:Lc/b/a/j;

    iget-boolean v2, v0, Lc/b/a/h;->K:Z

    if-eqz v2, :cond_1

    move-object/from16 v15, p5

    goto :goto_1

    :cond_1
    move-object v15, v1

    .line 2
    :goto_1
    iget v0, v0, Lc/b/a/q/a;->b:I

    const/16 v1, 0x8

    invoke-static {v0, v1}, Lc/b/a/q/a;->f(II)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 3
    iget-object v0, v11, Lc/b/a/h;->I:Lc/b/a/h;

    .line 4
    iget-object v0, v0, Lc/b/a/q/a;->e:Lc/b/a/f;

    move-object/from16 v7, p6

    goto :goto_2

    :cond_2
    move-object/from16 v7, p6

    .line 5
    invoke-virtual {v11, v7}, Lc/b/a/h;->v(Lc/b/a/f;)Lc/b/a/f;

    move-result-object v0

    :goto_2
    move-object/from16 v16, v0

    iget-object v0, v11, Lc/b/a/h;->I:Lc/b/a/h;

    .line 6
    iget v1, v0, Lc/b/a/q/a;->l:I

    .line 7
    iget v0, v0, Lc/b/a/q/a;->k:I

    .line 8
    invoke-static/range {p7 .. p8}, Lc/b/a/s/j;->j(II)Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, v11, Lc/b/a/h;->I:Lc/b/a/h;

    .line 9
    iget v3, v2, Lc/b/a/q/a;->l:I

    iget v2, v2, Lc/b/a/q/a;->k:I

    invoke-static {v3, v2}, Lc/b/a/s/j;->j(II)Z

    move-result v2

    if-nez v2, :cond_3

    .line 10
    iget v0, v13, Lc/b/a/q/a;->l:I

    .line 11
    iget v1, v13, Lc/b/a/q/a;->k:I

    move/from16 v17, v0

    move/from16 v18, v1

    goto :goto_3

    :cond_3
    move/from16 v18, v0

    move/from16 v17, v1

    .line 12
    :goto_3
    new-instance v10, Lc/b/a/q/i;

    invoke-direct {v10, v12, v5}, Lc/b/a/q/i;-><init>(Ljava/lang/Object;Lc/b/a/q/d;)V

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p9

    move-object v5, v10

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 p4, v10

    move-object/from16 v10, p10

    invoke-virtual/range {v0 .. v10}, Lc/b/a/h;->z(Ljava/lang/Object;Lc/b/a/q/j/h;Lc/b/a/q/e;Lc/b/a/q/a;Lc/b/a/q/d;Lc/b/a/j;Lc/b/a/f;IILjava/util/concurrent/Executor;)Lc/b/a/q/c;

    move-result-object v10

    const/4 v0, 0x1

    iput-boolean v0, v11, Lc/b/a/h;->M:Z

    iget-object v9, v11, Lc/b/a/h;->I:Lc/b/a/h;

    move-object v0, v9

    move-object/from16 v4, p4

    move-object v5, v15

    move-object/from16 v6, v16

    move/from16 v7, v17

    move/from16 v8, v18

    move-object v15, v10

    move-object/from16 v10, p10

    invoke-virtual/range {v0 .. v10}, Lc/b/a/h;->t(Ljava/lang/Object;Lc/b/a/q/j/h;Lc/b/a/q/e;Lc/b/a/q/d;Lc/b/a/j;Lc/b/a/f;IILc/b/a/q/a;Ljava/util/concurrent/Executor;)Lc/b/a/q/c;

    move-result-object v0

    const/4 v1, 0x0

    iput-boolean v1, v11, Lc/b/a/h;->M:Z

    move-object/from16 v1, p4

    .line 13
    iput-object v15, v1, Lc/b/a/q/i;->c:Lc/b/a/q/c;

    iput-object v0, v1, Lc/b/a/q/i;->d:Lc/b/a/q/c;

    move-object v15, v1

    goto :goto_4

    .line 14
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    move-object/from16 v7, p6

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p9

    move-object/from16 v6, p5

    move/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 v10, p10

    invoke-virtual/range {v0 .. v10}, Lc/b/a/h;->z(Ljava/lang/Object;Lc/b/a/q/j/h;Lc/b/a/q/e;Lc/b/a/q/a;Lc/b/a/q/d;Lc/b/a/j;Lc/b/a/f;IILjava/util/concurrent/Executor;)Lc/b/a/q/c;

    move-result-object v10

    move-object v15, v10

    :goto_4
    if-nez v14, :cond_6

    return-object v15

    .line 15
    :cond_6
    iget-object v0, v11, Lc/b/a/h;->J:Lc/b/a/h;

    .line 16
    iget v1, v0, Lc/b/a/q/a;->l:I

    .line 17
    iget v0, v0, Lc/b/a/q/a;->k:I

    .line 18
    invoke-static/range {p7 .. p8}, Lc/b/a/s/j;->j(II)Z

    move-result v2

    if-eqz v2, :cond_7

    iget-object v2, v11, Lc/b/a/h;->J:Lc/b/a/h;

    .line 19
    iget v3, v2, Lc/b/a/q/a;->l:I

    iget v2, v2, Lc/b/a/q/a;->k:I

    invoke-static {v3, v2}, Lc/b/a/s/j;->j(II)Z

    move-result v2

    if-nez v2, :cond_7

    .line 20
    iget v0, v13, Lc/b/a/q/a;->l:I

    .line 21
    iget v1, v13, Lc/b/a/q/a;->k:I

    move v7, v0

    move v8, v1

    goto :goto_5

    :cond_7
    move v8, v0

    move v7, v1

    .line 22
    :goto_5
    iget-object v9, v11, Lc/b/a/h;->J:Lc/b/a/h;

    iget-object v5, v9, Lc/b/a/h;->F:Lc/b/a/j;

    .line 23
    iget-object v6, v9, Lc/b/a/q/a;->e:Lc/b/a/f;

    move-object v0, v9

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object v4, v14

    move-object/from16 v10, p10

    .line 24
    invoke-virtual/range {v0 .. v10}, Lc/b/a/h;->t(Ljava/lang/Object;Lc/b/a/q/j/h;Lc/b/a/q/e;Lc/b/a/q/d;Lc/b/a/j;Lc/b/a/f;IILc/b/a/q/a;Ljava/util/concurrent/Executor;)Lc/b/a/q/c;

    move-result-object v0

    .line 25
    iput-object v15, v14, Lc/b/a/q/b;->c:Lc/b/a/q/c;

    iput-object v0, v14, Lc/b/a/q/b;->d:Lc/b/a/q/c;

    return-object v14
.end method

.method public u()Lc/b/a/h;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/b/a/h<",
            "TTranscodeType;>;"
        }
    .end annotation

    invoke-super {p0}, Lc/b/a/q/a;->b()Lc/b/a/q/a;

    move-result-object v0

    check-cast v0, Lc/b/a/h;

    iget-object v1, v0, Lc/b/a/h;->F:Lc/b/a/j;

    invoke-virtual {v1}, Lc/b/a/j;->a()Lc/b/a/j;

    move-result-object v1

    iput-object v1, v0, Lc/b/a/h;->F:Lc/b/a/j;

    iget-object v1, v0, Lc/b/a/h;->H:Ljava/util/List;

    if-eqz v1, :cond_0

    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, v0, Lc/b/a/h;->H:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lc/b/a/h;->H:Ljava/util/List;

    :cond_0
    iget-object v1, v0, Lc/b/a/h;->I:Lc/b/a/h;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lc/b/a/h;->u()Lc/b/a/h;

    move-result-object v1

    iput-object v1, v0, Lc/b/a/h;->I:Lc/b/a/h;

    :cond_1
    iget-object v1, v0, Lc/b/a/h;->J:Lc/b/a/h;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lc/b/a/h;->u()Lc/b/a/h;

    move-result-object v1

    iput-object v1, v0, Lc/b/a/h;->J:Lc/b/a/h;

    :cond_2
    return-object v0
.end method

.method public final v(Lc/b/a/f;)Lc/b/a/f;
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p1, :cond_2

    const/4 v0, 0x1

    if-eq p1, v0, :cond_2

    const/4 v0, 0x2

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    if-ne p1, v0, :cond_0

    sget-object p1, Lc/b/a/f;->d:Lc/b/a/f;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "unknown priority: "

    invoke-static {v0}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 1
    iget-object v1, p0, Lc/b/a/q/a;->e:Lc/b/a/f;

    .line 2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    sget-object p1, Lc/b/a/f;->c:Lc/b/a/f;

    return-object p1

    :cond_2
    sget-object p1, Lc/b/a/f;->b:Lc/b/a/f;

    return-object p1
.end method

.method public final w(Lc/b/a/q/j/h;Lc/b/a/q/e;Lc/b/a/q/a;Ljava/util/concurrent/Executor;)Lc/b/a/q/j/h;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Y::",
            "Lc/b/a/q/j/h<",
            "TTranscodeType;>;>(TY;",
            "Lc/b/a/q/e<",
            "TTranscodeType;>;",
            "Lc/b/a/q/a<",
            "*>;",
            "Ljava/util/concurrent/Executor;",
            ")TY;"
        }
    .end annotation

    move-object v12, p0

    move-object v0, p1

    move-object/from16 v13, p3

    const-string v1, "Argument must not be null"

    .line 1
    invoke-static {p1, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-boolean v1, v12, Lc/b/a/h;->L:Z

    if-eqz v1, :cond_5

    .line 3
    new-instance v2, Ljava/lang/Object;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iget-object v6, v12, Lc/b/a/h;->F:Lc/b/a/j;

    .line 4
    iget-object v7, v13, Lc/b/a/q/a;->e:Lc/b/a/f;

    .line 5
    iget v8, v13, Lc/b/a/q/a;->l:I

    .line 6
    iget v9, v13, Lc/b/a/q/a;->k:I

    const/4 v5, 0x0

    move-object v1, p0

    move-object v3, p1

    move-object/from16 v4, p2

    move-object/from16 v10, p3

    move-object/from16 v11, p4

    .line 7
    invoke-virtual/range {v1 .. v11}, Lc/b/a/h;->t(Ljava/lang/Object;Lc/b/a/q/j/h;Lc/b/a/q/e;Lc/b/a/q/d;Lc/b/a/j;Lc/b/a/f;IILc/b/a/q/a;Ljava/util/concurrent/Executor;)Lc/b/a/q/c;

    move-result-object v1

    .line 8
    invoke-interface {p1}, Lc/b/a/q/j/h;->f()Lc/b/a/q/c;

    move-result-object v2

    invoke-interface {v1, v2}, Lc/b/a/q/c;->h(Lc/b/a/q/c;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 9
    iget-boolean v3, v13, Lc/b/a/q/a;->j:Z

    if-nez v3, :cond_0

    .line 10
    invoke-interface {v2}, Lc/b/a/q/c;->i()Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    if-nez v3, :cond_2

    const-string v1, "Argument must not be null"

    .line 11
    invoke-static {v2, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    invoke-interface {v2}, Lc/b/a/q/c;->isRunning()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-interface {v2}, Lc/b/a/q/c;->f()V

    :cond_1
    return-object v0

    :cond_2
    iget-object v2, v12, Lc/b/a/h;->C:Lc/b/a/i;

    invoke-virtual {v2, p1}, Lc/b/a/i;->m(Lc/b/a/q/j/h;)V

    invoke-interface {p1, v1}, Lc/b/a/q/j/h;->j(Lc/b/a/q/c;)V

    iget-object v2, v12, Lc/b/a/h;->C:Lc/b/a/i;

    .line 13
    monitor-enter v2

    :try_start_0
    iget-object v3, v2, Lc/b/a/i;->g:Lc/b/a/n/t;

    .line 14
    iget-object v3, v3, Lc/b/a/n/t;->b:Ljava/util/Set;

    invoke-interface {v3, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 15
    iget-object v3, v2, Lc/b/a/i;->e:Lc/b/a/n/r;

    .line 16
    iget-object v4, v3, Lc/b/a/n/r;->a:Ljava/util/Set;

    invoke-interface {v4, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iget-boolean v4, v3, Lc/b/a/n/r;->c:Z

    if-nez v4, :cond_3

    invoke-interface {v1}, Lc/b/a/q/c;->f()V

    goto :goto_1

    :cond_3
    invoke-interface {v1}, Lc/b/a/q/c;->clear()V

    const/4 v4, 0x2

    const-string v5, "RequestTracker"

    invoke-static {v5, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v4

    if-eqz v4, :cond_4

    const-string v4, "Paused, delaying request"

    invoke-static {v5, v4}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_4
    iget-object v3, v3, Lc/b/a/n/r;->b:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    :goto_1
    monitor-exit v2

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit v2

    throw v0

    .line 18
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "You must call #load() before calling #into()"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public x(Landroid/widget/ImageView;)Lc/b/a/q/j/i;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/ImageView;",
            ")",
            "Lc/b/a/q/j/i<",
            "Landroid/widget/ImageView;",
            "TTranscodeType;>;"
        }
    .end annotation

    invoke-static {}, Lc/b/a/s/j;->a()V

    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget v0, p0, Lc/b/a/q/a;->b:I

    const/16 v1, 0x800

    invoke-static {v0, v1}, Lc/b/a/q/a;->f(II)Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    iget-boolean v0, p0, Lc/b/a/q/a;->o:Z

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {p1}, Landroid/widget/ImageView;->getScaleType()Landroid/widget/ImageView$ScaleType;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v0, Lc/b/a/h$a;->a:[I

    invoke-virtual {p1}, Landroid/widget/ImageView;->getScaleType()Landroid/widget/ImageView$ScaleType;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/ImageView$ScaleType;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    packed-switch v0, :pswitch_data_0

    goto :goto_1

    .line 5
    :pswitch_0
    invoke-virtual {p0}, Lc/b/a/h;->u()Lc/b/a/h;

    move-result-object v0

    .line 6
    sget-object v2, Lc/b/a/m/w/c/l;->b:Lc/b/a/m/w/c/l;

    new-instance v3, Lc/b/a/m/w/c/j;

    invoke-direct {v3}, Lc/b/a/m/w/c/j;-><init>()V

    goto :goto_0

    .line 7
    :pswitch_1
    invoke-virtual {p0}, Lc/b/a/h;->u()Lc/b/a/h;

    move-result-object v0

    .line 8
    sget-object v2, Lc/b/a/m/w/c/l;->a:Lc/b/a/m/w/c/l;

    new-instance v3, Lc/b/a/m/w/c/q;

    invoke-direct {v3}, Lc/b/a/m/w/c/q;-><init>()V

    .line 9
    invoke-virtual {v0, v2, v3}, Lc/b/a/q/a;->g(Lc/b/a/m/w/c/l;Lc/b/a/m/s;)Lc/b/a/q/a;

    move-result-object v0

    iput-boolean v1, v0, Lc/b/a/q/a;->z:Z

    goto :goto_2

    .line 10
    :pswitch_2
    invoke-virtual {p0}, Lc/b/a/h;->u()Lc/b/a/h;

    move-result-object v0

    .line 11
    sget-object v2, Lc/b/a/m/w/c/l;->b:Lc/b/a/m/w/c/l;

    new-instance v3, Lc/b/a/m/w/c/j;

    invoke-direct {v3}, Lc/b/a/m/w/c/j;-><init>()V

    .line 12
    :goto_0
    invoke-virtual {v0, v2, v3}, Lc/b/a/q/a;->g(Lc/b/a/m/w/c/l;Lc/b/a/m/s;)Lc/b/a/q/a;

    move-result-object v0

    iput-boolean v1, v0, Lc/b/a/q/a;->z:Z

    goto :goto_2

    .line 13
    :pswitch_3
    invoke-virtual {p0}, Lc/b/a/h;->u()Lc/b/a/h;

    move-result-object v0

    .line 14
    sget-object v1, Lc/b/a/m/w/c/l;->c:Lc/b/a/m/w/c/l;

    new-instance v2, Lc/b/a/m/w/c/i;

    invoke-direct {v2}, Lc/b/a/m/w/c/i;-><init>()V

    invoke-virtual {v0, v1, v2}, Lc/b/a/q/a;->g(Lc/b/a/m/w/c/l;Lc/b/a/m/s;)Lc/b/a/q/a;

    move-result-object v0

    goto :goto_2

    :cond_0
    :goto_1
    move-object v0, p0

    .line 15
    :goto_2
    iget-object v1, p0, Lc/b/a/h;->E:Lc/b/a/d;

    iget-object v2, p0, Lc/b/a/h;->D:Ljava/lang/Class;

    .line 16
    iget-object v1, v1, Lc/b/a/d;->c:Lc/b/a/q/j/f;

    .line 17
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-class v1, Landroid/graphics/Bitmap;

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance v1, Lc/b/a/q/j/b;

    invoke-direct {v1, p1}, Lc/b/a/q/j/b;-><init>(Landroid/widget/ImageView;)V

    goto :goto_3

    :cond_1
    const-class v1, Landroid/graphics/drawable/Drawable;

    invoke-virtual {v1, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance v1, Lc/b/a/q/j/d;

    invoke-direct {v1, p1}, Lc/b/a/q/j/d;-><init>(Landroid/widget/ImageView;)V

    :goto_3
    const/4 p1, 0x0

    .line 18
    sget-object v2, Lc/b/a/s/e;->a:Ljava/util/concurrent/Executor;

    invoke-virtual {p0, v1, p1, v0, v2}, Lc/b/a/h;->w(Lc/b/a/q/j/h;Lc/b/a/q/e;Lc/b/a/q/a;Ljava/util/concurrent/Executor;)Lc/b/a/q/j/h;

    return-object v1

    .line 19
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unhandled class: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", try .as*(Class).transcode(ResourceTranscoder)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final y(Ljava/lang/Object;)Lc/b/a/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lc/b/a/h<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lc/b/a/q/a;->w:Z

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lc/b/a/h;->u()Lc/b/a/h;

    move-result-object v0

    invoke-virtual {v0, p1}, Lc/b/a/h;->y(Ljava/lang/Object;)Lc/b/a/h;

    move-result-object p1

    return-object p1

    :cond_0
    iput-object p1, p0, Lc/b/a/h;->G:Ljava/lang/Object;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/b/a/h;->L:Z

    invoke-virtual {p0}, Lc/b/a/q/a;->k()Lc/b/a/q/a;

    return-object p0
.end method

.method public final z(Ljava/lang/Object;Lc/b/a/q/j/h;Lc/b/a/q/e;Lc/b/a/q/a;Lc/b/a/q/d;Lc/b/a/j;Lc/b/a/f;IILjava/util/concurrent/Executor;)Lc/b/a/q/c;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lc/b/a/q/j/h<",
            "TTranscodeType;>;",
            "Lc/b/a/q/e<",
            "TTranscodeType;>;",
            "Lc/b/a/q/a<",
            "*>;",
            "Lc/b/a/q/d;",
            "Lc/b/a/j<",
            "*-TTranscodeType;>;",
            "Lc/b/a/f;",
            "II",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Lc/b/a/q/c;"
        }
    .end annotation

    move-object/from16 v0, p0

    iget-object v2, v0, Lc/b/a/h;->B:Landroid/content/Context;

    iget-object v3, v0, Lc/b/a/h;->E:Lc/b/a/d;

    iget-object v5, v0, Lc/b/a/h;->G:Ljava/lang/Object;

    iget-object v6, v0, Lc/b/a/h;->D:Ljava/lang/Class;

    iget-object v13, v0, Lc/b/a/h;->H:Ljava/util/List;

    .line 1
    iget-object v15, v3, Lc/b/a/d;->g:Lc/b/a/m/u/l;

    .line 2
    invoke-static/range {p6 .. p6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v16, Lc/b/a/q/k/a;->b:Lc/b/a/q/k/c;

    .line 3
    new-instance v18, Lc/b/a/q/h;

    move-object/from16 v1, v18

    move-object/from16 v4, p1

    move-object/from16 v7, p4

    move/from16 v8, p8

    move/from16 v9, p9

    move-object/from16 v10, p7

    move-object/from16 v11, p2

    move-object/from16 v12, p3

    move-object/from16 v14, p5

    move-object/from16 v17, p10

    invoke-direct/range {v1 .. v17}, Lc/b/a/q/h;-><init>(Landroid/content/Context;Lc/b/a/d;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;Lc/b/a/q/a;IILc/b/a/f;Lc/b/a/q/j/h;Lc/b/a/q/e;Ljava/util/List;Lc/b/a/q/d;Lc/b/a/m/u/l;Lc/b/a/q/k/c;Ljava/util/concurrent/Executor;)V

    return-object v18
.end method
