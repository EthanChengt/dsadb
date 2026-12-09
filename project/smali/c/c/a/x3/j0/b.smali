.class public final synthetic Lc/c/a/x3/j0/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$h;


# instance fields
.field public final synthetic a:Lc/c/a/x3/j0/d;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/j0/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/j0/b;->a:Lc/c/a/x3/j0/d;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Lc/c/a/x3/j0/b;->a:Lc/c/a/x3/j0/d;

    .line 1
    iget-object v0, v0, Lc/c/a/x3/j0/d;->w0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    return-void
.end method
