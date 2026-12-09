.class public Lc/b/a/q/i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/q/d;
.implements Lc/b/a/q/c;


# instance fields
.field public final a:Lc/b/a/q/d;

.field public final b:Ljava/lang/Object;

.field public volatile c:Lc/b/a/q/c;

.field public volatile d:Lc/b/a/q/c;

.field public e:Lc/b/a/q/d$a;

.field public f:Lc/b/a/q/d$a;

.field public g:Z


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lc/b/a/q/d;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lc/b/a/q/d$a;->e:Lc/b/a/q/d$a;

    iput-object v0, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    iput-object v0, p0, Lc/b/a/q/i;->f:Lc/b/a/q/d$a;

    iput-object p1, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    iput-object p2, p0, Lc/b/a/q/i;->a:Lc/b/a/q/d;

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 2

    iget-object v0, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/b/a/q/i;->d:Lc/b/a/q/c;

    invoke-interface {v1}, Lc/b/a/q/c;->a()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lc/b/a/q/i;->c:Lc/b/a/q/c;

    invoke-interface {v1}, Lc/b/a/q/c;->a()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public b(Lc/b/a/q/c;)Z
    .locals 4

    iget-object v0, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    monitor-enter v0

    .line 1
    :try_start_0
    iget-object v1, p0, Lc/b/a/q/i;->a:Lc/b/a/q/d;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v1, p0}, Lc/b/a/q/d;->b(Lc/b/a/q/c;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    if-eqz v1, :cond_2

    .line 2
    iget-object v1, p0, Lc/b/a/q/i;->c:Lc/b/a/q/c;

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    sget-object v1, Lc/b/a/q/d$a;->f:Lc/b/a/q/d$a;

    if-eq p1, v1, :cond_2

    goto :goto_2

    :cond_2
    const/4 v2, 0x0

    :cond_3
    :goto_2
    monitor-exit v0

    return v2

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public c()Lc/b/a/q/d;
    .locals 2

    iget-object v0, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/b/a/q/i;->a:Lc/b/a/q/d;

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lc/b/a/q/d;->c()Lc/b/a/q/d;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, p0

    :goto_0
    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public clear()V
    .locals 2

    iget-object v0, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x0

    :try_start_0
    iput-boolean v1, p0, Lc/b/a/q/i;->g:Z

    sget-object v1, Lc/b/a/q/d$a;->e:Lc/b/a/q/d$a;

    iput-object v1, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    iput-object v1, p0, Lc/b/a/q/i;->f:Lc/b/a/q/d$a;

    iget-object v1, p0, Lc/b/a/q/i;->d:Lc/b/a/q/c;

    invoke-interface {v1}, Lc/b/a/q/c;->clear()V

    iget-object v1, p0, Lc/b/a/q/i;->c:Lc/b/a/q/c;

    invoke-interface {v1}, Lc/b/a/q/c;->clear()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public d(Lc/b/a/q/c;)V
    .locals 3

    sget-object v0, Lc/b/a/q/d$a;->g:Lc/b/a/q/d$a;

    iget-object v1, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lc/b/a/q/i;->c:Lc/b/a/q/c;

    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    iput-object v0, p0, Lc/b/a/q/i;->f:Lc/b/a/q/d$a;

    monitor-exit v1

    return-void

    :cond_0
    iput-object v0, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    iget-object p1, p0, Lc/b/a/q/i;->a:Lc/b/a/q/d;

    if-eqz p1, :cond_1

    invoke-interface {p1, p0}, Lc/b/a/q/d;->d(Lc/b/a/q/c;)V

    :cond_1
    monitor-exit v1

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public e()V
    .locals 3

    sget-object v0, Lc/b/a/q/d$a;->d:Lc/b/a/q/d$a;

    iget-object v1, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lc/b/a/q/i;->f:Lc/b/a/q/d$a;

    .line 1
    iget-boolean v2, v2, Lc/b/a/q/d$a;->b:Z

    if-nez v2, :cond_0

    .line 2
    iput-object v0, p0, Lc/b/a/q/i;->f:Lc/b/a/q/d$a;

    iget-object v2, p0, Lc/b/a/q/i;->d:Lc/b/a/q/c;

    invoke-interface {v2}, Lc/b/a/q/c;->e()V

    :cond_0
    iget-object v2, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    .line 3
    iget-boolean v2, v2, Lc/b/a/q/d$a;->b:Z

    if-nez v2, :cond_1

    .line 4
    iput-object v0, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    iget-object v0, p0, Lc/b/a/q/i;->c:Lc/b/a/q/c;

    invoke-interface {v0}, Lc/b/a/q/c;->e()V

    :cond_1
    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public f()V
    .locals 5

    sget-object v0, Lc/b/a/q/d$a;->c:Lc/b/a/q/d$a;

    iget-object v1, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    monitor-enter v1

    const/4 v2, 0x1

    :try_start_0
    iput-boolean v2, p0, Lc/b/a/q/i;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v2, 0x0

    :try_start_1
    iget-object v3, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    sget-object v4, Lc/b/a/q/d$a;->f:Lc/b/a/q/d$a;

    if-eq v3, v4, :cond_0

    iget-object v3, p0, Lc/b/a/q/i;->f:Lc/b/a/q/d$a;

    if-eq v3, v0, :cond_0

    iput-object v0, p0, Lc/b/a/q/i;->f:Lc/b/a/q/d$a;

    iget-object v3, p0, Lc/b/a/q/i;->d:Lc/b/a/q/c;

    invoke-interface {v3}, Lc/b/a/q/c;->f()V

    :cond_0
    iget-boolean v3, p0, Lc/b/a/q/i;->g:Z

    if-eqz v3, :cond_1

    iget-object v3, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    if-eq v3, v0, :cond_1

    iput-object v0, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    iget-object v0, p0, Lc/b/a/q/i;->c:Lc/b/a/q/c;

    invoke-interface {v0}, Lc/b/a/q/c;->f()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_1
    :try_start_2
    iput-boolean v2, p0, Lc/b/a/q/i;->g:Z

    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    iput-boolean v2, p0, Lc/b/a/q/i;->g:Z

    throw v0

    :catchall_1
    move-exception v0

    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0
.end method

.method public g(Lc/b/a/q/c;)V
    .locals 3

    sget-object v0, Lc/b/a/q/d$a;->f:Lc/b/a/q/d$a;

    iget-object v1, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lc/b/a/q/i;->d:Lc/b/a/q/c;

    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iput-object v0, p0, Lc/b/a/q/i;->f:Lc/b/a/q/d$a;

    monitor-exit v1

    return-void

    :cond_0
    iput-object v0, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    iget-object p1, p0, Lc/b/a/q/i;->a:Lc/b/a/q/d;

    if-eqz p1, :cond_1

    invoke-interface {p1, p0}, Lc/b/a/q/d;->g(Lc/b/a/q/c;)V

    :cond_1
    iget-object p1, p0, Lc/b/a/q/i;->f:Lc/b/a/q/d$a;

    .line 1
    iget-boolean p1, p1, Lc/b/a/q/d$a;->b:Z

    if-nez p1, :cond_2

    .line 2
    iget-object p1, p0, Lc/b/a/q/i;->d:Lc/b/a/q/c;

    invoke-interface {p1}, Lc/b/a/q/c;->clear()V

    :cond_2
    monitor-exit v1

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public h(Lc/b/a/q/c;)Z
    .locals 3

    instance-of v0, p1, Lc/b/a/q/i;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    check-cast p1, Lc/b/a/q/i;

    iget-object v0, p0, Lc/b/a/q/i;->c:Lc/b/a/q/c;

    if-nez v0, :cond_0

    iget-object v0, p1, Lc/b/a/q/i;->c:Lc/b/a/q/c;

    if-nez v0, :cond_2

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/b/a/q/i;->c:Lc/b/a/q/c;

    iget-object v2, p1, Lc/b/a/q/i;->c:Lc/b/a/q/c;

    invoke-interface {v0, v2}, Lc/b/a/q/c;->h(Lc/b/a/q/c;)Z

    move-result v0

    if-eqz v0, :cond_2

    :goto_0
    iget-object v0, p0, Lc/b/a/q/i;->d:Lc/b/a/q/c;

    if-nez v0, :cond_1

    iget-object p1, p1, Lc/b/a/q/i;->d:Lc/b/a/q/c;

    if-nez p1, :cond_2

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lc/b/a/q/i;->d:Lc/b/a/q/c;

    iget-object p1, p1, Lc/b/a/q/i;->d:Lc/b/a/q/c;

    invoke-interface {v0, p1}, Lc/b/a/q/c;->h(Lc/b/a/q/c;)Z

    move-result p1

    if-eqz p1, :cond_2

    :goto_1
    const/4 v1, 0x1

    :cond_2
    return v1
.end method

.method public i()Z
    .locals 3

    iget-object v0, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    sget-object v2, Lc/b/a/q/d$a;->f:Lc/b/a/q/d$a;

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public isRunning()Z
    .locals 3

    iget-object v0, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    sget-object v2, Lc/b/a/q/d$a;->c:Lc/b/a/q/d$a;

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public j()Z
    .locals 3

    iget-object v0, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    sget-object v2, Lc/b/a/q/d$a;->e:Lc/b/a/q/d$a;

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public k(Lc/b/a/q/c;)Z
    .locals 4

    iget-object v0, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    monitor-enter v0

    .line 1
    :try_start_0
    iget-object v1, p0, Lc/b/a/q/i;->a:Lc/b/a/q/d;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v1, p0}, Lc/b/a/q/d;->k(Lc/b/a/q/c;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    if-eqz v1, :cond_2

    .line 2
    iget-object v1, p0, Lc/b/a/q/i;->c:Lc/b/a/q/c;

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Lc/b/a/q/i;->a()Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    const/4 v2, 0x0

    :goto_2
    monitor-exit v0

    return v2

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public l(Lc/b/a/q/c;)Z
    .locals 4

    iget-object v0, p0, Lc/b/a/q/i;->b:Ljava/lang/Object;

    monitor-enter v0

    .line 1
    :try_start_0
    iget-object v1, p0, Lc/b/a/q/i;->a:Lc/b/a/q/d;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v1, p0}, Lc/b/a/q/d;->l(Lc/b/a/q/c;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    if-eqz v1, :cond_2

    .line 2
    iget-object v1, p0, Lc/b/a/q/i;->c:Lc/b/a/q/c;

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lc/b/a/q/i;->e:Lc/b/a/q/d$a;

    sget-object v1, Lc/b/a/q/d$a;->d:Lc/b/a/q/d$a;

    if-eq p1, v1, :cond_2

    goto :goto_2

    :cond_2
    const/4 v2, 0x0

    :goto_2
    monitor-exit v0

    return v2

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
