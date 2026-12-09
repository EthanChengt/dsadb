.class public Lc/b/a/n/e$a;
.super Landroid/content/BroadcastReceiver;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/n/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lc/b/a/n/e;


# direct methods
.method public constructor <init>(Lc/b/a/n/e;)V
    .locals 0

    iput-object p1, p0, Lc/b/a/n/e$a;->a:Lc/b/a/n/e;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    iget-object p2, p0, Lc/b/a/n/e$a;->a:Lc/b/a/n/e;

    iget-boolean v0, p2, Lc/b/a/n/e;->d:Z

    invoke-virtual {p2, p1}, Lc/b/a/n/e;->l(Landroid/content/Context;)Z

    move-result p1

    iput-boolean p1, p2, Lc/b/a/n/e;->d:Z

    iget-object p1, p0, Lc/b/a/n/e$a;->a:Lc/b/a/n/e;

    iget-boolean p1, p1, Lc/b/a/n/e;->d:Z

    if-eq v0, p1, :cond_4

    const-string p1, "ConnectivityMonitor"

    const/4 p2, 0x3

    invoke-static {p1, p2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result p1

    if-eqz p1, :cond_0

    const-string p1, "ConnectivityMonitor"

    const-string p2, "connectivity changed, isConnected: "

    invoke-static {p2}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    iget-object v0, p0, Lc/b/a/n/e$a;->a:Lc/b/a/n/e;

    iget-boolean v0, v0, Lc/b/a/n/e;->d:Z

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iget-object p1, p0, Lc/b/a/n/e$a;->a:Lc/b/a/n/e;

    iget-object p2, p1, Lc/b/a/n/e;->c:Lc/b/a/n/c$a;

    iget-boolean p1, p1, Lc/b/a/n/e;->d:Z

    check-cast p2, Lc/b/a/i$b;

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_4

    iget-object p1, p2, Lc/b/a/i$b;->b:Lc/b/a/i;

    monitor-enter p1

    :try_start_0
    iget-object p2, p2, Lc/b/a/i$b;->a:Lc/b/a/n/r;

    .line 2
    iget-object v0, p2, Lc/b/a/n/r;->a:Ljava/util/Set;

    invoke-static {v0}, Lc/b/a/s/j;->e(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/b/a/q/c;

    invoke-interface {v1}, Lc/b/a/q/c;->i()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-interface {v1}, Lc/b/a/q/c;->j()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-interface {v1}, Lc/b/a/q/c;->clear()V

    iget-boolean v2, p2, Lc/b/a/n/r;->c:Z

    if-nez v2, :cond_2

    invoke-interface {v1}, Lc/b/a/q/c;->f()V

    goto :goto_0

    :cond_2
    iget-object v2, p2, Lc/b/a/n/r;->b:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 3
    :cond_3
    monitor-exit p1

    goto :goto_1

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2

    :cond_4
    :goto_1
    return-void
.end method
