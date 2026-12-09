.class public final Landroidx/lifecycle/SavedStateHandleController$1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/o/e;


# instance fields
.field public final synthetic a:Lb/o/d;

.field public final synthetic b:Lb/u/a;


# virtual methods
.method public d(Lb/o/g;Lb/o/d$a;)V
    .locals 0

    sget-object p1, Lb/o/d$a;->ON_START:Lb/o/d$a;

    if-ne p2, p1, :cond_0

    iget-object p1, p0, Landroidx/lifecycle/SavedStateHandleController$1;->a:Lb/o/d;

    check-cast p1, Lb/o/h;

    .line 1
    iget-object p1, p1, Lb/o/h;->a:Lb/c/a/b/a;

    invoke-virtual {p1, p0}, Lb/c/a/b/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-object p1, p0, Landroidx/lifecycle/SavedStateHandleController$1;->b:Lb/u/a;

    const-class p2, Landroidx/lifecycle/SavedStateHandleController$a;

    invoke-virtual {p1, p2}, Lb/u/a;->a(Ljava/lang/Class;)V

    :cond_0
    return-void
.end method
