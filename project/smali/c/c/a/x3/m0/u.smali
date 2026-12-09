.class public final synthetic Lc/c/a/x3/m0/u;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/m0/z;

.field public final synthetic c:Lc/c/a/a4/e;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/m0/z;Lc/c/a/a4/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m0/u;->b:Lc/c/a/x3/m0/z;

    iput-object p2, p0, Lc/c/a/x3/m0/u;->c:Lc/c/a/a4/e;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Lc/c/a/x3/m0/u;->b:Lc/c/a/x3/m0/z;

    iget-object v0, p0, Lc/c/a/x3/m0/u;->c:Lc/c/a/a4/e;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-object v1, v0, Lc/c/a/a4/e;->g:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, v0, Lc/c/a/a4/e;->g:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p1, Lc/c/a/x3/m0/z;->p0:Ljava/lang/String;

    .line 3
    iget-object v0, v0, Lc/c/a/a4/e;->b:Lb/b/c/i;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    const v0, 0x7f11002b

    .line 4
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Lc/c/a/x3/m0/z;->J0(Ljava/lang/String;I)V

    :cond_0
    return-void
.end method
