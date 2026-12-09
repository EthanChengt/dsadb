.class public final synthetic Lc/c/a/x3/l0/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/x3/l0/l;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/l0/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/l0/f;->b:Lc/c/a/x3/l0/l;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    iget-object v0, p0, Lc/c/a/x3/l0/f;->b:Lc/c/a/x3/l0/l;

    .line 1
    iget-object v1, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/c/a/x3/l0/k;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v6, v0, Lc/c/a/x3/l0/l;->f0:Lc/c/a/x3/i0/q;

    iget-object v6, v6, Lc/c/a/x3/i0/q;->x0:Lc/c/a/x3/i0/p;

    iget-object v6, v6, Lc/c/a/x3/i0/p;->h:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "/"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v2, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    const-string v7, ".png"

    invoke-static {v5, v6, v7}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v2, Lc/c/a/x3/l0/k;->a:Ljava/lang/String;

    new-instance v5, Ljava/io/File;

    iget-object v6, v2, Lc/c/a/x3/l0/k;->a:Ljava/lang/String;

    invoke-direct {v5, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    move-result v5

    iput-boolean v5, v2, Lc/c/a/x3/l0/k;->g:Z

    iget-object v5, v0, Lc/c/a/x3/l0/l;->f0:Lc/c/a/x3/i0/q;

    iget-object v5, v5, Lc/c/a/x3/i0/q;->x0:Lc/c/a/x3/i0/p;

    iget-object v5, v5, Lc/c/a/x3/i0/p;->r:Ljava/util/Map;

    iget-object v6, v2, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    const-string v6, " "

    if-eqz v5, :cond_0

    const/4 v7, 0x2

    .line 2
    :try_start_0
    invoke-virtual {v5, v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v8

    aget-object v3, v8, v3

    invoke-static {v3}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result v3

    iput-boolean v3, v2, Lc/c/a/x3/l0/k;->n:Z

    invoke-virtual {v5, v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v3

    aget-object v3, v3, v4

    iput-object v3, v2, Lc/c/a/x3/l0/k;->d:Ljava/lang/String;

    iput-boolean v4, v2, Lc/c/a/x3/l0/k;->m:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    nop

    goto :goto_0

    :cond_0
    iget-object v3, v2, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    iput-object v3, v2, Lc/c/a/x3/l0/k;->d:Ljava/lang/String;

    goto :goto_0

    .line 3
    :cond_1
    iget-object v1, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    sget-object v2, Lc/c/a/x3/l0/e;->b:Lc/c/a/x3/l0/e;

    invoke-static {v1, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    const/4 v1, 0x0

    :goto_1
    iget-object v2, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    sub-int/2addr v2, v4

    if-ge v1, v2, :cond_5

    iget-object v2, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/c/a/x3/l0/k;

    iget-object v5, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    add-int/lit8 v6, v1, 0x1

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lc/c/a/x3/l0/k;

    iget-object v5, v5, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    iget-object v6, v2, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    iget-object v5, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lc/c/a/x3/l0/k;

    iput-boolean v4, v5, Lc/c/a/x3/l0/k;->l:Z

    new-instance v5, Lc/c/a/x3/l0/k;

    invoke-direct {v5, v2}, Lc/c/a/x3/l0/k;-><init>(Lc/c/a/x3/l0/k;)V

    iget-object v6, v2, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    iput-object v6, v5, Lc/c/a/x3/l0/k;->b:Ljava/lang/String;

    iput v1, v5, Lc/c/a/x3/l0/k;->j:I

    const/4 v6, 0x1

    :goto_2
    iget-object v7, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    add-int v8, v1, v6

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc/c/a/x3/l0/k;

    iget-object v7, v7, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    iget-object v9, v2, Lc/c/a/x3/l0/k;->c:Ljava/lang/String;

    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    iget-object v7, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc/c/a/x3/l0/k;

    iput-boolean v4, v7, Lc/c/a/x3/l0/k;->l:Z

    iget v7, v5, Lc/c/a/x3/l0/k;->i:I

    add-int/2addr v7, v4

    iput v7, v5, Lc/c/a/x3/l0/k;->i:I

    iget v7, v5, Lc/c/a/x3/l0/k;->h:I

    iget-object v9, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lc/c/a/x3/l0/k;

    iget v9, v9, Lc/c/a/x3/l0/k;->h:I

    add-int/2addr v7, v9

    iput v7, v5, Lc/c/a/x3/l0/k;->h:I

    iget-object v7, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v7

    sub-int/2addr v7, v4

    if-ge v8, v7, :cond_2

    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_2
    iget v2, v5, Lc/c/a/x3/l0/k;->h:I

    invoke-static {v2}, Lc/c/a/x3/l0/k;->a(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v5, Lc/c/a/x3/l0/k;->e:Ljava/lang/String;

    iget-object v2, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    invoke-virtual {v2, v1, v5}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    goto :goto_3

    :cond_3
    move v8, v1

    :goto_3
    iget-object v2, v0, Lc/c/a/x3/l0/l;->Z:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/c/a/x3/l0/k;

    iget-boolean v2, v1, Lc/c/a/x3/l0/k;->m:Z

    if-eqz v2, :cond_4

    iget-object v2, v0, Lc/c/a/x3/l0/l;->a0:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_4
    add-int/lit8 v1, v8, 0x1

    goto/16 :goto_1

    :cond_5
    iget-object v1, v0, Lc/c/a/x3/l0/l;->a0:Ljava/util/ArrayList;

    sget-object v2, Lc/c/a/x3/l0/g;->b:Lc/c/a/x3/l0/g;

    invoke-static {v1, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    iget-object v1, v0, Lc/c/a/x3/l0/l;->a0:Ljava/util/ArrayList;

    new-instance v2, Lc/c/a/x3/l0/k;

    invoke-direct {v2}, Lc/c/a/x3/l0/k;-><init>()V

    invoke-virtual {v1, v3, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    iget-object v1, v0, Lc/c/a/x3/l0/l;->d0:Lc/c/a/x3/l0/j;

    .line 4
    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    .line 5
    iget-object v0, v0, Lc/c/a/x3/l0/l;->e0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {v0, v3}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    return-void
.end method
