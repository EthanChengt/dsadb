.class public final Lc/c/a/z3/d;
.super Ljava/util/TimerTask;
.source ""


# instance fields
.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/view/View;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/z3/d;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/c/a/z3/d;->c:Landroid/view/View;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lc/c/a/z3/d;->b:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    new-instance v1, Lc/c/a/z3/d$a;

    invoke-direct {v1, p0}, Lc/c/a/z3/d$a;-><init>(Lc/c/a/z3/d;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
