.class public Lc/b/a/i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/ComponentCallbacks2;
.implements Lc/b/a/n/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/i$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/content/ComponentCallbacks2;",
        "Lc/b/a/n/m;",
        "Ljava/lang/Object<",
        "Lc/b/a/h<",
        "Landroid/graphics/drawable/Drawable;",
        ">;>;"
    }
.end annotation


# static fields
.field public static final l:Lc/b/a/q/f;


# instance fields
.field public final b:Lc/b/a/b;

.field public final c:Landroid/content/Context;

.field public final d:Lc/b/a/n/l;

.field public final e:Lc/b/a/n/r;

.field public final f:Lc/b/a/n/q;

.field public final g:Lc/b/a/n/t;

.field public final h:Ljava/lang/Runnable;

.field public final i:Lc/b/a/n/c;

.field public final j:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lc/b/a/q/e<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public k:Lc/b/a/q/f;


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    const-class v0, Landroid/graphics/Bitmap;

    .line 1
    new-instance v1, Lc/b/a/q/f;

    invoke-direct {v1}, Lc/b/a/q/f;-><init>()V

    invoke-virtual {v1, v0}, Lc/b/a/q/a;->c(Ljava/lang/Class;)Lc/b/a/q/a;

    move-result-object v0

    check-cast v0, Lc/b/a/q/f;

    const/4 v1, 0x1

    .line 2
    iput-boolean v1, v0, Lc/b/a/q/a;->u:Z

    .line 3
    sput-object v0, Lc/b/a/i;->l:Lc/b/a/q/f;

    const-class v0, Lc/b/a/m/w/g/c;

    .line 4
    new-instance v2, Lc/b/a/q/f;

    invoke-direct {v2}, Lc/b/a/q/f;-><init>()V

    invoke-virtual {v2, v0}, Lc/b/a/q/a;->c(Ljava/lang/Class;)Lc/b/a/q/a;

    move-result-object v0

    check-cast v0, Lc/b/a/q/f;

    .line 5
    iput-boolean v1, v0, Lc/b/a/q/a;->u:Z

    .line 6
    sget-object v0, Lc/b/a/m/u/k;->b:Lc/b/a/m/u/k;

    invoke-static {v0}, Lc/b/a/q/f;->r(Lc/b/a/m/u/k;)Lc/b/a/q/f;

    move-result-object v0

    sget-object v2, Lc/b/a/f;->e:Lc/b/a/f;

    invoke-virtual {v0, v2}, Lc/b/a/q/a;->j(Lc/b/a/f;)Lc/b/a/q/a;

    move-result-object v0

    check-cast v0, Lc/b/a/q/f;

    invoke-virtual {v0, v1}, Lc/b/a/q/a;->n(Z)Lc/b/a/q/a;

    move-result-object v0

    check-cast v0, Lc/b/a/q/f;

    return-void
.end method

.method public constructor <init>(Lc/b/a/b;Lc/b/a/n/l;Lc/b/a/n/q;Landroid/content/Context;)V
    .locals 5

    new-instance v0, Lc/b/a/n/r;

    invoke-direct {v0}, Lc/b/a/n/r;-><init>()V

    .line 1
    iget-object v1, p1, Lc/b/a/b;->h:Lc/b/a/n/d;

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v2, Lc/b/a/n/t;

    invoke-direct {v2}, Lc/b/a/n/t;-><init>()V

    iput-object v2, p0, Lc/b/a/i;->g:Lc/b/a/n/t;

    new-instance v2, Lc/b/a/i$a;

    invoke-direct {v2, p0}, Lc/b/a/i$a;-><init>(Lc/b/a/i;)V

    iput-object v2, p0, Lc/b/a/i;->h:Ljava/lang/Runnable;

    iput-object p1, p0, Lc/b/a/i;->b:Lc/b/a/b;

    iput-object p2, p0, Lc/b/a/i;->d:Lc/b/a/n/l;

    iput-object p3, p0, Lc/b/a/i;->f:Lc/b/a/n/q;

    iput-object v0, p0, Lc/b/a/i;->e:Lc/b/a/n/r;

    iput-object p4, p0, Lc/b/a/i;->c:Landroid/content/Context;

    invoke-virtual {p4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p3

    new-instance p4, Lc/b/a/i$b;

    invoke-direct {p4, p0, v0}, Lc/b/a/i$b;-><init>(Lc/b/a/i;Lc/b/a/n/r;)V

    check-cast v1, Lc/b/a/n/f;

    .line 3
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "android.permission.ACCESS_NETWORK_STATE"

    invoke-static {p3, v0}, Lb/h/c/a;->a(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v3, 0x3

    const-string v4, "ConnectivityMonitor"

    invoke-static {v4, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v3

    if-eqz v3, :cond_2

    if-eqz v0, :cond_1

    const-string v3, "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor"

    goto :goto_1

    :cond_1
    const-string v3, "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor"

    :goto_1
    invoke-static {v4, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    if-eqz v0, :cond_3

    new-instance v0, Lc/b/a/n/e;

    invoke-direct {v0, p3, p4}, Lc/b/a/n/e;-><init>(Landroid/content/Context;Lc/b/a/n/c$a;)V

    goto :goto_2

    :cond_3
    new-instance v0, Lc/b/a/n/n;

    invoke-direct {v0}, Lc/b/a/n/n;-><init>()V

    .line 4
    :goto_2
    iput-object v0, p0, Lc/b/a/i;->i:Lc/b/a/n/c;

    invoke-static {}, Lc/b/a/s/j;->h()Z

    move-result p3

    if-eqz p3, :cond_4

    .line 5
    invoke-static {}, Lc/b/a/s/j;->f()Landroid/os/Handler;

    move-result-object p3

    invoke-virtual {p3, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_3

    .line 6
    :cond_4
    invoke-interface {p2, p0}, Lc/b/a/n/l;->a(Lc/b/a/n/m;)V

    :goto_3
    invoke-interface {p2, v0}, Lc/b/a/n/l;->a(Lc/b/a/n/m;)V

    new-instance p2, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 7
    iget-object p3, p1, Lc/b/a/b;->d:Lc/b/a/d;

    .line 8
    iget-object p3, p3, Lc/b/a/d;->e:Ljava/util/List;

    .line 9
    invoke-direct {p2, p3}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    iput-object p2, p0, Lc/b/a/i;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    iget-object p2, p1, Lc/b/a/b;->d:Lc/b/a/d;

    .line 11
    monitor-enter p2

    :try_start_0
    iget-object p3, p2, Lc/b/a/d;->j:Lc/b/a/q/f;

    if-nez p3, :cond_5

    iget-object p3, p2, Lc/b/a/d;->d:Lc/b/a/b$a;

    check-cast p3, Lc/b/a/c$a;

    .line 12
    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p3, Lc/b/a/q/f;

    invoke-direct {p3}, Lc/b/a/q/f;-><init>()V

    .line 13
    iput-boolean v1, p3, Lc/b/a/q/a;->u:Z

    .line 14
    iput-object p3, p2, Lc/b/a/d;->j:Lc/b/a/q/f;

    :cond_5
    iget-object p3, p2, Lc/b/a/d;->j:Lc/b/a/q/f;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    monitor-exit p2

    .line 15
    monitor-enter p0

    :try_start_1
    invoke-virtual {p3}, Lc/b/a/q/a;->b()Lc/b/a/q/a;

    move-result-object p2

    check-cast p2, Lc/b/a/q/f;

    .line 16
    iget-boolean p3, p2, Lc/b/a/q/a;->u:Z

    if-eqz p3, :cond_7

    iget-boolean p3, p2, Lc/b/a/q/a;->w:Z

    if-eqz p3, :cond_6

    goto :goto_4

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "You cannot auto lock an already locked options object, try clone() first"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    :goto_4
    iput-boolean v1, p2, Lc/b/a/q/a;->w:Z

    .line 17
    iput-boolean v1, p2, Lc/b/a/q/a;->u:Z

    .line 18
    iput-object p2, p0, Lc/b/a/i;->k:Lc/b/a/q/f;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p0

    .line 19
    iget-object p2, p1, Lc/b/a/b;->i:Ljava/util/List;

    monitor-enter p2

    :try_start_2
    iget-object p3, p1, Lc/b/a/b;->i:Ljava/util/List;

    invoke-interface {p3, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_8

    iget-object p1, p1, Lc/b/a/b;->i:Ljava/util/List;

    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    monitor-exit p2

    return-void

    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p3, "Cannot register already registered manager"

    invoke-direct {p1, p3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_0
    move-exception p1

    monitor-exit p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    :catchall_1
    move-exception p1

    .line 20
    monitor-exit p0

    throw p1

    :catchall_2
    move-exception p1

    .line 21
    monitor-exit p2

    throw p1
.end method


# virtual methods
.method public declared-synchronized e()V
    .locals 1

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, Lc/b/a/i;->p()V

    iget-object v0, p0, Lc/b/a/i;->g:Lc/b/a/n/t;

    invoke-virtual {v0}, Lc/b/a/n/t;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized i()V
    .locals 1

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, Lc/b/a/i;->q()V

    iget-object v0, p0, Lc/b/a/i;->g:Lc/b/a/n/t;

    invoke-virtual {v0}, Lc/b/a/n/t;->i()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized k()V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/b/a/i;->g:Lc/b/a/n/t;

    invoke-virtual {v0}, Lc/b/a/n/t;->k()V

    iget-object v0, p0, Lc/b/a/i;->g:Lc/b/a/n/t;

    .line 1
    iget-object v0, v0, Lc/b/a/n/t;->b:Ljava/util/Set;

    invoke-static {v0}, Lc/b/a/s/j;->e(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/b/a/q/j/h;

    invoke-virtual {p0, v1}, Lc/b/a/i;->m(Lc/b/a/q/j/h;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/b/a/i;->g:Lc/b/a/n/t;

    .line 3
    iget-object v0, v0, Lc/b/a/n/t;->b:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 4
    iget-object v0, p0, Lc/b/a/i;->e:Lc/b/a/n/r;

    .line 5
    iget-object v1, v0, Lc/b/a/n/r;->a:Ljava/util/Set;

    invoke-static {v1}, Lc/b/a/s/j;->e(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/b/a/q/c;

    invoke-virtual {v0, v2}, Lc/b/a/n/r;->a(Lc/b/a/q/c;)Z

    goto :goto_1

    :cond_1
    iget-object v0, v0, Lc/b/a/n/r;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    iget-object v0, p0, Lc/b/a/i;->d:Lc/b/a/n/l;

    invoke-interface {v0, p0}, Lc/b/a/n/l;->b(Lc/b/a/n/m;)V

    iget-object v0, p0, Lc/b/a/i;->d:Lc/b/a/n/l;

    iget-object v1, p0, Lc/b/a/i;->i:Lc/b/a/n/c;

    invoke-interface {v0, v1}, Lc/b/a/n/l;->b(Lc/b/a/n/m;)V

    iget-object v0, p0, Lc/b/a/i;->h:Ljava/lang/Runnable;

    .line 7
    invoke-static {}, Lc/b/a/s/j;->f()Landroid/os/Handler;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    iget-object v0, p0, Lc/b/a/i;->b:Lc/b/a/b;

    .line 9
    iget-object v1, v0, Lc/b/a/b;->i:Ljava/util/List;

    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v2, v0, Lc/b/a/b;->i:Ljava/util/List;

    invoke-interface {v2, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v0, v0, Lc/b/a/b;->i:Ljava/util/List;

    invoke-interface {v0, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    monitor-exit p0

    return-void

    .line 11
    :cond_2
    :try_start_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Cannot unregister not yet registered manager"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v0

    monitor-exit p0

    goto :goto_3

    :goto_2
    throw v0

    :goto_3
    goto :goto_2
.end method

.method public l()Lc/b/a/h;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/b/a/h<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    const-class v0, Landroid/graphics/drawable/Drawable;

    .line 1
    new-instance v1, Lc/b/a/h;

    iget-object v2, p0, Lc/b/a/i;->b:Lc/b/a/b;

    iget-object v3, p0, Lc/b/a/i;->c:Landroid/content/Context;

    invoke-direct {v1, v2, p0, v0, v3}, Lc/b/a/h;-><init>(Lc/b/a/b;Lc/b/a/i;Ljava/lang/Class;Landroid/content/Context;)V

    return-object v1
.end method

.method public m(Lc/b/a/q/j/h;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/q/j/h<",
            "*>;)V"
        }
    .end annotation

    if-nez p1, :cond_0

    return-void

    .line 1
    :cond_0
    invoke-virtual {p0, p1}, Lc/b/a/i;->r(Lc/b/a/q/j/h;)Z

    move-result v0

    invoke-interface {p1}, Lc/b/a/q/j/h;->f()Lc/b/a/q/c;

    move-result-object v1

    if-nez v0, :cond_3

    iget-object v0, p0, Lc/b/a/i;->b:Lc/b/a/b;

    .line 2
    iget-object v2, v0, Lc/b/a/b;->i:Ljava/util/List;

    monitor-enter v2

    :try_start_0
    iget-object v0, v0, Lc/b/a/b;->i:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/b/a/i;

    invoke-virtual {v3, p1}, Lc/b/a/i;->r(Lc/b/a/q/j/h;)Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v0, 0x1

    monitor-exit v2

    goto :goto_0

    :cond_2
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_3

    if-eqz v1, :cond_3

    const/4 v0, 0x0

    .line 3
    invoke-interface {p1, v0}, Lc/b/a/q/j/h;->j(Lc/b/a/q/c;)V

    invoke-interface {v1}, Lc/b/a/q/c;->clear()V

    goto :goto_1

    :catchall_0
    move-exception p1

    .line 4
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_3
    :goto_1
    return-void
.end method

.method public n(Ljava/io/File;)Lc/b/a/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            ")",
            "Lc/b/a/h<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0}, Lc/b/a/i;->l()Lc/b/a/h;

    move-result-object v0

    .line 1
    invoke-virtual {v0, p1}, Lc/b/a/h;->y(Ljava/lang/Object;)Lc/b/a/h;

    move-result-object p1

    return-object p1
.end method

.method public o(Ljava/lang/Integer;)Lc/b/a/h;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Integer;",
            ")",
            "Lc/b/a/h<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0}, Lc/b/a/i;->l()Lc/b/a/h;

    move-result-object v0

    .line 1
    invoke-virtual {v0, p1}, Lc/b/a/h;->y(Ljava/lang/Object;)Lc/b/a/h;

    move-result-object p1

    iget-object v0, v0, Lc/b/a/h;->B:Landroid/content/Context;

    .line 2
    sget v1, Lc/b/a/r/a;->d:I

    .line 3
    sget-object v1, Lc/b/a/r/b;->a:Ljava/util/concurrent/ConcurrentMap;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Lc/b/a/r/b;->a:Ljava/util/concurrent/ConcurrentMap;

    invoke-interface {v2, v1}, Ljava/util/concurrent/ConcurrentMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/b/a/m/m;

    if-nez v2, :cond_1

    .line 4
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v2
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    const-string v3, "Cannot resolve info for"

    invoke-static {v3}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "AppVersionSignature"

    invoke-static {v4, v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_0

    .line 5
    iget v2, v2, Landroid/content/pm/PackageInfo;->versionCode:I

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_0
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    .line 6
    :goto_1
    new-instance v3, Lc/b/a/r/d;

    invoke-direct {v3, v2}, Lc/b/a/r/d;-><init>(Ljava/lang/Object;)V

    .line 7
    sget-object v2, Lc/b/a/r/b;->a:Ljava/util/concurrent/ConcurrentMap;

    invoke-interface {v2, v1, v3}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lc/b/a/m/m;

    if-nez v2, :cond_1

    move-object v2, v3

    .line 8
    :cond_1
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    new-instance v1, Lc/b/a/r/a;

    invoke-direct {v1, v0, v2}, Lc/b/a/r/a;-><init>(ILc/b/a/m/m;)V

    .line 9
    new-instance v0, Lc/b/a/q/f;

    invoke-direct {v0}, Lc/b/a/q/f;-><init>()V

    invoke-virtual {v0, v1}, Lc/b/a/q/a;->m(Lc/b/a/m/m;)Lc/b/a/q/a;

    move-result-object v0

    check-cast v0, Lc/b/a/q/f;

    .line 10
    invoke-virtual {p1, v0}, Lc/b/a/h;->s(Lc/b/a/q/a;)Lc/b/a/h;

    move-result-object p1

    return-object p1
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    return-void
.end method

.method public onLowMemory()V
    .locals 0

    return-void
.end method

.method public onTrimMemory(I)V
    .locals 1

    const/16 v0, 0x3c

    return-void
.end method

.method public declared-synchronized p()V
    .locals 4

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/b/a/i;->e:Lc/b/a/n/r;

    const/4 v1, 0x1

    .line 1
    iput-boolean v1, v0, Lc/b/a/n/r;->c:Z

    iget-object v1, v0, Lc/b/a/n/r;->a:Ljava/util/Set;

    invoke-static {v1}, Lc/b/a/s/j;->e(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/b/a/q/c;

    invoke-interface {v2}, Lc/b/a/q/c;->isRunning()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Lc/b/a/q/c;->e()V

    iget-object v3, v0, Lc/b/a/n/r;->b:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 2
    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    goto :goto_2

    :goto_1
    throw v0

    :goto_2
    goto :goto_1
.end method

.method public declared-synchronized q()V
    .locals 4

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/b/a/i;->e:Lc/b/a/n/r;

    const/4 v1, 0x0

    .line 1
    iput-boolean v1, v0, Lc/b/a/n/r;->c:Z

    iget-object v1, v0, Lc/b/a/n/r;->a:Ljava/util/Set;

    invoke-static {v1}, Lc/b/a/s/j;->e(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/b/a/q/c;

    invoke-interface {v2}, Lc/b/a/q/c;->i()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-interface {v2}, Lc/b/a/q/c;->isRunning()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-interface {v2}, Lc/b/a/q/c;->f()V

    goto :goto_0

    :cond_1
    iget-object v0, v0, Lc/b/a/n/r;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    goto :goto_2

    :goto_1
    throw v0

    :goto_2
    goto :goto_1
.end method

.method public declared-synchronized r(Lc/b/a/q/j/h;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/q/j/h<",
            "*>;)Z"
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    invoke-interface {p1}, Lc/b/a/q/j/h;->f()Lc/b/a/q/c;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    monitor-exit p0

    return v1

    :cond_0
    :try_start_1
    iget-object v2, p0, Lc/b/a/i;->e:Lc/b/a/n/r;

    invoke-virtual {v2, v0}, Lc/b/a/n/r;->a(Lc/b/a/q/c;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/b/a/i;->g:Lc/b/a/n/t;

    .line 1
    iget-object v0, v0, Lc/b/a/n/t;->b:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, v0}, Lc/b/a/q/j/h;->j(Lc/b/a/q/c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return v1

    :cond_1
    const/4 p1, 0x0

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized toString()Ljava/lang/String;
    .locals 2

    monitor-enter p0

    :try_start_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "{tracker="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/b/a/i;->e:Lc/b/a/n/r;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", treeNode="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/b/a/i;->f:Lc/b/a/n/q;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method
