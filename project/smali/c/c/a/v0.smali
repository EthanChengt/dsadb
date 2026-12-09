.class public final synthetic Lc/c/a/v0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/FeedbackActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/FeedbackActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/v0;->b:Lcom/didjdk/adbhelper/FeedbackActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    iget-object p1, p0, Lc/c/a/v0;->b:Lcom/didjdk/adbhelper/FeedbackActivity;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    new-instance v0, Lb/b/c/i$a;

    invoke-direct {v0, p1}, Lb/b/c/i$a;-><init>(Landroid/content/Context;)V

    const v1, 0x7f0c0038

    const/4 v2, 0x0

    invoke-static {p1, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Lb/b/c/i$a;->g(Landroid/view/View;)Lb/b/c/i$a;

    new-instance v1, Lc/c/a/u0;

    invoke-direct {v1, p1}, Lc/c/a/u0;-><init>(Lcom/didjdk/adbhelper/FeedbackActivity;)V

    .line 3
    iget-object p1, v0, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    iget-object v2, p1, Landroidx/appcompat/app/AlertController$b;->a:Landroid/content/Context;

    const v3, 0x7f1100fe

    invoke-virtual {v2, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object v2

    iput-object v2, p1, Landroidx/appcompat/app/AlertController$b;->g:Ljava/lang/CharSequence;

    iget-object p1, v0, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v1, p1, Landroidx/appcompat/app/AlertController$b;->h:Landroid/content/DialogInterface$OnClickListener;

    .line 4
    invoke-virtual {v0}, Lb/b/c/i$a;->a()Lb/b/c/i;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void
.end method
