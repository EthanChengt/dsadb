.class public Lc/b/a/n/p;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/n/p$b;
    }
.end annotation


# static fields
.field public static final g:Lc/b/a/n/p$b;


# instance fields
.field public volatile a:Lc/b/a/i;

.field public final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/app/FragmentManager;",
            "Lc/b/a/n/o;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lb/m/b/r;",
            "Lc/b/a/n/s;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Landroid/os/Handler;

.field public final e:Lc/b/a/n/p$b;

.field public final f:Lc/b/a/n/k;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/b/a/n/p$a;

    invoke-direct {v0}, Lc/b/a/n/p$a;-><init>()V

    sput-object v0, Lc/b/a/n/p;->g:Lc/b/a/n/p$b;

    return-void
.end method

.method public constructor <init>(Lc/b/a/n/p$b;Lc/b/a/e;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lc/b/a/n/p;->b:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lc/b/a/n/p;->c:Ljava/util/Map;

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, Lc/b/a/n/p;->g:Lc/b/a/n/p$b;

    :goto_0
    iput-object p1, p0, Lc/b/a/n/p;->e:Lc/b/a/n/p$b;

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object p1, p0, Lc/b/a/n/p;->d:Landroid/os/Handler;

    .line 1
    sget-boolean p1, Lc/b/a/m/w/c/r;->h:Z

    if-eqz p1, :cond_3

    sget-boolean p1, Lc/b/a/m/w/c/r;->g:Z

    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    const-class p1, Lc/b/a/c$d;

    .line 2
    iget-object p2, p2, Lc/b/a/e;->a:Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 3
    new-instance p1, Lc/b/a/n/i;

    invoke-direct {p1}, Lc/b/a/n/i;-><init>()V

    goto :goto_2

    :cond_2
    new-instance p1, Lc/b/a/n/j;

    invoke-direct {p1}, Lc/b/a/n/j;-><init>()V

    goto :goto_2

    :cond_3
    :goto_1
    new-instance p1, Lc/b/a/n/g;

    invoke-direct {p1}, Lc/b/a/n/g;-><init>()V

    .line 4
    :goto_2
    iput-object p1, p0, Lc/b/a/n/p;->f:Lc/b/a/n/k;

    return-void
.end method

.method public static a(Landroid/content/Context;)Landroid/app/Activity;
    .locals 1

    instance-of v0, p0, Landroid/app/Activity;

    if-eqz v0, :cond_0

    check-cast p0, Landroid/app/Activity;

    return-object p0

    :cond_0
    instance-of v0, p0, Landroid/content/ContextWrapper;

    if-eqz v0, :cond_1

    check-cast p0, Landroid/content/ContextWrapper;

    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, Lc/b/a/n/p;->a(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static f(Landroid/content/Context;)Z
    .locals 0

    invoke-static {p0}, Lc/b/a/n/p;->a(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method


# virtual methods
.method public b(Landroid/content/Context;)Lc/b/a/i;
    .locals 6

    if-eqz p1, :cond_a

    invoke-static {}, Lc/b/a/s/j;->i()Z

    move-result v0

    if-eqz v0, :cond_7

    instance-of v0, p1, Landroid/app/Application;

    if-nez v0, :cond_7

    instance-of v0, p1, Lb/m/b/e;

    if-eqz v0, :cond_0

    check-cast p1, Lb/m/b/e;

    invoke-virtual {p0, p1}, Lc/b/a/n/p;->c(Lb/m/b/e;)Lc/b/a/i;

    move-result-object p1

    return-object p1

    :cond_0
    instance-of v0, p1, Landroid/app/Activity;

    if-eqz v0, :cond_6

    check-cast p1, Landroid/app/Activity;

    .line 1
    invoke-static {}, Lc/b/a/s/j;->h()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p0, p1}, Lc/b/a/n/p;->b(Landroid/content/Context;)Lc/b/a/i;

    move-result-object p1

    goto :goto_0

    :cond_1
    instance-of v0, p1, Lb/m/b/e;

    if-eqz v0, :cond_2

    check-cast p1, Lb/m/b/e;

    invoke-virtual {p0, p1}, Lc/b/a/n/p;->c(Lb/m/b/e;)Lc/b/a/i;

    move-result-object p1

    goto :goto_0

    .line 2
    :cond_2
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-nez v0, :cond_5

    .line 3
    iget-object v0, p0, Lc/b/a/n/p;->f:Lc/b/a/n/k;

    invoke-interface {v0, p1}, Lc/b/a/n/k;->a(Landroid/app/Activity;)V

    invoke-virtual {p1}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p1}, Lc/b/a/n/p;->f(Landroid/content/Context;)Z

    move-result v2

    .line 4
    invoke-virtual {p0, v0, v1}, Lc/b/a/n/p;->d(Landroid/app/FragmentManager;Landroid/app/Fragment;)Lc/b/a/n/o;

    move-result-object v0

    .line 5
    iget-object v1, v0, Lc/b/a/n/o;->e:Lc/b/a/i;

    if-nez v1, :cond_4

    .line 6
    invoke-static {p1}, Lc/b/a/b;->b(Landroid/content/Context;)Lc/b/a/b;

    move-result-object v1

    iget-object v3, p0, Lc/b/a/n/p;->e:Lc/b/a/n/p$b;

    .line 7
    iget-object v4, v0, Lc/b/a/n/o;->b:Lc/b/a/n/a;

    .line 8
    iget-object v5, v0, Lc/b/a/n/o;->c:Lc/b/a/n/q;

    .line 9
    check-cast v3, Lc/b/a/n/p$a;

    .line 10
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Lc/b/a/i;

    invoke-direct {v3, v1, v4, v5, p1}, Lc/b/a/i;-><init>(Lc/b/a/b;Lc/b/a/n/l;Lc/b/a/n/q;Landroid/content/Context;)V

    if-eqz v2, :cond_3

    .line 11
    invoke-virtual {v3}, Lc/b/a/i;->i()V

    .line 12
    :cond_3
    iput-object v3, v0, Lc/b/a/n/o;->e:Lc/b/a/i;

    move-object p1, v3

    goto :goto_0

    :cond_4
    move-object p1, v1

    :goto_0
    return-object p1

    .line 13
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "You cannot start a load for a destroyed activity"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 14
    :cond_6
    instance-of v0, p1, Landroid/content/ContextWrapper;

    if-eqz v0, :cond_7

    move-object v0, p1

    check-cast v0, Landroid/content/ContextWrapper;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p0, p1}, Lc/b/a/n/p;->b(Landroid/content/Context;)Lc/b/a/i;

    move-result-object p1

    return-object p1

    .line 15
    :cond_7
    iget-object v0, p0, Lc/b/a/n/p;->a:Lc/b/a/i;

    if-nez v0, :cond_9

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/b/a/n/p;->a:Lc/b/a/i;

    if-nez v0, :cond_8

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lc/b/a/b;->b(Landroid/content/Context;)Lc/b/a/b;

    move-result-object v0

    iget-object v1, p0, Lc/b/a/n/p;->e:Lc/b/a/n/p$b;

    new-instance v2, Lc/b/a/n/b;

    invoke-direct {v2}, Lc/b/a/n/b;-><init>()V

    new-instance v3, Lc/b/a/n/h;

    invoke-direct {v3}, Lc/b/a/n/h;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    check-cast v1, Lc/b/a/n/p$a;

    .line 16
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lc/b/a/i;

    invoke-direct {v1, v0, v2, v3, p1}, Lc/b/a/i;-><init>(Lc/b/a/b;Lc/b/a/n/l;Lc/b/a/n/q;Landroid/content/Context;)V

    .line 17
    iput-object v1, p0, Lc/b/a/n/p;->a:Lc/b/a/i;

    :cond_8
    monitor-exit p0

    goto :goto_1

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_9
    :goto_1
    iget-object p1, p0, Lc/b/a/n/p;->a:Lc/b/a/i;

    return-object p1

    .line 18
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "You cannot start a load on a null Context"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public c(Lb/m/b/e;)Lc/b/a/i;
    .locals 3

    invoke-static {}, Lc/b/a/s/j;->h()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p0, p1}, Lc/b/a/n/p;->b(Landroid/content/Context;)Lc/b/a/i;

    move-result-object p1

    return-object p1

    .line 1
    :cond_0
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-nez v0, :cond_1

    .line 2
    iget-object v0, p0, Lc/b/a/n/p;->f:Lc/b/a/n/k;

    invoke-interface {v0, p1}, Lc/b/a/n/k;->a(Landroid/app/Activity;)V

    invoke-virtual {p1}, Lb/m/b/e;->m()Lb/m/b/r;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {p1}, Lc/b/a/n/p;->f(Landroid/content/Context;)Z

    move-result v2

    invoke-virtual {p0, p1, v0, v1, v2}, Lc/b/a/n/p;->g(Landroid/content/Context;Lb/m/b/r;Landroidx/fragment/app/Fragment;Z)Lc/b/a/i;

    move-result-object p1

    return-object p1

    .line 3
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "You cannot start a load for a destroyed activity"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final d(Landroid/app/FragmentManager;Landroid/app/Fragment;)Lc/b/a/n/o;
    .locals 3

    const-string v0, "com.bumptech.glide.manager"

    invoke-virtual {p1, v0}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v1

    check-cast v1, Lc/b/a/n/o;

    if-nez v1, :cond_1

    iget-object v1, p0, Lc/b/a/n/p;->b:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/b/a/n/o;

    if-nez v1, :cond_1

    new-instance v1, Lc/b/a/n/o;

    invoke-direct {v1}, Lc/b/a/n/o;-><init>()V

    .line 1
    iput-object p2, v1, Lc/b/a/n/o;->g:Landroid/app/Fragment;

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {p2}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    move-result-object p2

    invoke-virtual {v1, p2}, Lc/b/a/n/o;->a(Landroid/app/Activity;)V

    .line 2
    :cond_0
    iget-object p2, p0, Lc/b/a/n/p;->b:Ljava/util/Map;

    invoke-interface {p2, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object p2

    invoke-virtual {p2, v1, v0}, Landroid/app/FragmentTransaction;->add(Landroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    move-result-object p2

    invoke-virtual {p2}, Landroid/app/FragmentTransaction;->commitAllowingStateLoss()I

    iget-object p2, p0, Lc/b/a/n/p;->d:Landroid/os/Handler;

    const/4 v0, 0x1

    invoke-virtual {p2, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_1
    return-object v1
.end method

.method public final e(Lb/m/b/r;Landroidx/fragment/app/Fragment;)Lc/b/a/n/s;
    .locals 4

    const-string v0, "com.bumptech.glide.manager"

    invoke-virtual {p1, v0}, Lb/m/b/r;->H(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v1

    check-cast v1, Lc/b/a/n/s;

    if-nez v1, :cond_4

    iget-object v1, p0, Lc/b/a/n/p;->c:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/b/a/n/s;

    if-nez v1, :cond_4

    new-instance v1, Lc/b/a/n/s;

    invoke-direct {v1}, Lc/b/a/n/s;-><init>()V

    .line 1
    iput-object p2, v1, Lc/b/a/n/s;->a0:Landroidx/fragment/app/Fragment;

    if-eqz p2, :cond_3

    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    move-object v2, p2

    .line 2
    :goto_0
    iget-object v3, v2, Landroidx/fragment/app/Fragment;->v:Landroidx/fragment/app/Fragment;

    if-eqz v3, :cond_1

    move-object v2, v3

    goto :goto_0

    .line 3
    :cond_1
    iget-object v2, v2, Landroidx/fragment/app/Fragment;->s:Lb/m/b/r;

    if-nez v2, :cond_2

    goto :goto_1

    .line 4
    :cond_2
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {v1, p2, v2}, Lc/b/a/n/s;->H0(Landroid/content/Context;Lb/m/b/r;)V

    .line 5
    :cond_3
    :goto_1
    iget-object p2, p0, Lc/b/a/n/p;->c:Ljava/util/Map;

    invoke-interface {p2, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    new-instance p2, Lb/m/b/a;

    invoke-direct {p2, p1}, Lb/m/b/a;-><init>(Lb/m/b/r;)V

    const/4 v2, 0x0

    const/4 v3, 0x1

    .line 7
    invoke-virtual {p2, v2, v1, v0, v3}, Lb/m/b/a;->e(ILandroidx/fragment/app/Fragment;Ljava/lang/String;I)V

    .line 8
    invoke-virtual {p2, v3}, Lb/m/b/a;->i(Z)I

    .line 9
    iget-object p2, p0, Lc/b/a/n/p;->d:Landroid/os/Handler;

    const/4 v0, 0x2

    invoke-virtual {p2, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_4
    return-object v1
.end method

.method public final g(Landroid/content/Context;Lb/m/b/r;Landroidx/fragment/app/Fragment;Z)Lc/b/a/i;
    .locals 3

    invoke-virtual {p0, p2, p3}, Lc/b/a/n/p;->e(Lb/m/b/r;Landroidx/fragment/app/Fragment;)Lc/b/a/n/s;

    move-result-object p2

    .line 1
    iget-object p3, p2, Lc/b/a/n/s;->Z:Lc/b/a/i;

    if-nez p3, :cond_1

    .line 2
    invoke-static {p1}, Lc/b/a/b;->b(Landroid/content/Context;)Lc/b/a/b;

    move-result-object p3

    iget-object v0, p0, Lc/b/a/n/p;->e:Lc/b/a/n/p$b;

    .line 3
    iget-object v1, p2, Lc/b/a/n/s;->V:Lc/b/a/n/a;

    .line 4
    iget-object v2, p2, Lc/b/a/n/s;->W:Lc/b/a/n/q;

    .line 5
    check-cast v0, Lc/b/a/n/p$a;

    .line 6
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lc/b/a/i;

    invoke-direct {v0, p3, v1, v2, p1}, Lc/b/a/i;-><init>(Lc/b/a/b;Lc/b/a/n/l;Lc/b/a/n/q;Landroid/content/Context;)V

    if-eqz p4, :cond_0

    .line 7
    invoke-virtual {v0}, Lc/b/a/i;->i()V

    .line 8
    :cond_0
    iput-object v0, p2, Lc/b/a/n/s;->Z:Lc/b/a/i;

    move-object p3, v0

    :cond_1
    return-object p3
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 5

    iget v0, p1, Landroid/os/Message;->what:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_1

    const/4 v3, 0x2

    if-eq v0, v3, :cond_0

    const/4 v2, 0x0

    move-object p1, v1

    goto :goto_1

    :cond_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lb/m/b/r;

    iget-object p1, p0, Lc/b/a/n/p;->c:Ljava/util/Map;

    goto :goto_0

    :cond_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Landroid/app/FragmentManager;

    iget-object p1, p0, Lc/b/a/n/p;->b:Ljava/util/Map;

    :goto_0
    invoke-interface {p1, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v4, v1

    move-object v1, p1

    move-object p1, v4

    :goto_1
    if-eqz v2, :cond_2

    if-nez v1, :cond_2

    const/4 v0, 0x5

    const-string v1, "RMRetriever"

    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Failed to remove expected request manager fragment, manager: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    return v2
.end method
