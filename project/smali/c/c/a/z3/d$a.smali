.class public Lc/c/a/z3/d$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/z3/d;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lc/c/a/z3/d;


# direct methods
.method public constructor <init>(Lc/c/a/z3/d;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/z3/d$a;->b:Lc/c/a/z3/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lc/c/a/z3/d$a;->b:Lc/c/a/z3/d;

    iget-object v0, v0, Lc/c/a/z3/d;->c:Landroid/view/View;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    iget-object v0, p0, Lc/c/a/z3/d$a;->b:Lc/c/a/z3/d;

    iget-object v0, v0, Lc/c/a/z3/d;->c:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    iget-object v0, p0, Lc/c/a/z3/d$a;->b:Lc/c/a/z3/d;

    iget-object v0, v0, Lc/c/a/z3/d;->c:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    iget-object v0, p0, Lc/c/a/z3/d$a;->b:Lc/c/a/z3/d;

    iget-object v0, v0, Lc/c/a/z3/d;->c:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "input_method"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    iget-object v1, p0, Lc/c/a/z3/d$a;->b:Lc/c/a/z3/d;

    iget-object v1, v1, Lc/c/a/z3/d;->c:Landroid/view/View;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    return-void
.end method
