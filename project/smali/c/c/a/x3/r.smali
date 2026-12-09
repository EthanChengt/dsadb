.class public final synthetic Lc/c/a/x3/r;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/h0;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/h0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/r;->b:Lc/c/a/x3/h0;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    iget-object p1, p0, Lc/c/a/x3/r;->b:Lc/c/a/x3/h0;

    .line 1
    new-instance v0, Lb/b/c/i$a;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lb/b/c/i$a;-><init>(Landroid/content/Context;)V

    iget v1, p1, Lc/c/a/x3/h0;->Y:I

    new-instance v2, Lc/c/a/x3/l;

    invoke-direct {v2, p1}, Lc/c/a/x3/l;-><init>(Lc/c/a/x3/h0;)V

    .line 2
    iget-object p1, v0, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    iget-object v3, p1, Landroidx/appcompat/app/AlertController$b;->a:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const/high16 v4, 0x7f030000

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object v3

    iput-object v3, p1, Landroidx/appcompat/app/AlertController$b;->l:[Ljava/lang/CharSequence;

    iget-object p1, v0, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v2, p1, Landroidx/appcompat/app/AlertController$b;->n:Landroid/content/DialogInterface$OnClickListener;

    iput v1, p1, Landroidx/appcompat/app/AlertController$b;->s:I

    const/4 v1, 0x1

    iput-boolean v1, p1, Landroidx/appcompat/app/AlertController$b;->r:Z

    .line 3
    invoke-virtual {v0}, Lb/b/c/i$a;->a()Lb/b/c/i;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void
.end method
