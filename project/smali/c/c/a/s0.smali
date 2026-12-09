.class public final synthetic Lc/c/a/s0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/FastbootActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/FastbootActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/s0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lc/c/a/s0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    new-instance v0, Lc/c/a/a4/h;

    invoke-direct {v0, p1}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    .line 3
    iget-object v1, v0, Lc/c/a/a4/h;->b:Landroid/widget/TextView;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v1, v0, Lc/c/a/a4/h;->b:Landroid/widget/TextView;

    const-string v2, "\u662f\u5426\u8981\u91cd\u542f\u8bbe\u5907\uff1f"

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v1, 0x7f110035

    .line 4
    invoke-virtual {p1, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/h;->b(Ljava/lang/String;)V

    const v1, 0x7f1100bf

    invoke-virtual {p1, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lc/c/a/p0;

    invoke-direct {v2, p1, v0}, Lc/c/a/p0;-><init>(Lcom/didjdk/adbhelper/FastbootActivity;Lc/c/a/a4/h;)V

    invoke-virtual {v0, v1, v2}, Lc/c/a/a4/h;->d(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 5
    iget-object p1, v0, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void
.end method
