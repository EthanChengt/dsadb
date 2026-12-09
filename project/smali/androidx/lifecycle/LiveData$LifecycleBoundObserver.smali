.class public Landroidx/lifecycle/LiveData$LifecycleBoundObserver;
.super Landroidx/lifecycle/LiveData$a;
.source ""

# interfaces
.implements Lb/o/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/LiveData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "LifecycleBoundObserver"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/lifecycle/LiveData<",
        "TT;>.a;",
        "Lb/o/e;"
    }
.end annotation


# instance fields
.field public final e:Lb/o/g;

.field public final synthetic f:Landroidx/lifecycle/LiveData;


# virtual methods
.method public d(Lb/o/g;Lb/o/d$a;)V
    .locals 0

    iget-object p1, p0, Landroidx/lifecycle/LiveData$LifecycleBoundObserver;->e:Lb/o/g;

    invoke-interface {p1}, Lb/o/g;->a()Lb/o/d;

    move-result-object p1

    check-cast p1, Lb/o/h;

    .line 1
    iget-object p1, p1, Lb/o/h;->b:Lb/o/d$b;

    .line 2
    sget-object p2, Lb/o/d$b;->b:Lb/o/d$b;

    if-ne p1, p2, :cond_0

    iget-object p1, p0, Landroidx/lifecycle/LiveData$LifecycleBoundObserver;->f:Landroidx/lifecycle/LiveData;

    iget-object p2, p0, Landroidx/lifecycle/LiveData$a;->a:Lb/o/m;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/LiveData;->f(Lb/o/m;)V

    return-void

    :cond_0
    invoke-virtual {p0}, Landroidx/lifecycle/LiveData$LifecycleBoundObserver;->j()Z

    move-result p1

    invoke-virtual {p0, p1}, Landroidx/lifecycle/LiveData$a;->h(Z)V

    return-void
.end method

.method public i()V
    .locals 1

    iget-object v0, p0, Landroidx/lifecycle/LiveData$LifecycleBoundObserver;->e:Lb/o/g;

    invoke-interface {v0}, Lb/o/g;->a()Lb/o/d;

    move-result-object v0

    check-cast v0, Lb/o/h;

    .line 1
    iget-object v0, v0, Lb/o/h;->a:Lb/c/a/b/a;

    invoke-virtual {v0, p0}, Lb/c/a/b/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public j()Z
    .locals 2

    iget-object v0, p0, Landroidx/lifecycle/LiveData$LifecycleBoundObserver;->e:Lb/o/g;

    invoke-interface {v0}, Lb/o/g;->a()Lb/o/d;

    move-result-object v0

    check-cast v0, Lb/o/h;

    .line 1
    iget-object v0, v0, Lb/o/h;->b:Lb/o/d$b;

    .line 2
    sget-object v1, Lb/o/d$b;->e:Lb/o/d$b;

    .line 3
    invoke-virtual {v0, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v0

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method
