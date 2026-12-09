.class public final synthetic Lc/c/a/l0;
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

    iput-object p1, p0, Lc/c/a/l0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lc/c/a/l0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    new-instance v0, Lc/c/a/a4/e;

    invoke-direct {v0, p1}, Lc/c/a/a4/e;-><init>(Landroid/content/Context;)V

    .line 3
    iget-object v1, v0, Lc/c/a/a4/e;->c:Landroid/widget/TextView;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v1, v0, Lc/c/a/a4/e;->c:Landroid/widget/TextView;

    const-string v2, "\u8bf7\u8f93\u5165\u5206\u533a\u540d"

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    iget-object v1, v0, Lc/c/a/a4/e;->g:Landroid/widget/EditText;

    iget-object v2, p1, Lcom/didjdk/adbhelper/FastbootActivity;->F:Landroid/widget/TextView;

    invoke-virtual {v2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    const v1, 0x7f110035

    invoke-virtual {p1, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/e;->b(Ljava/lang/String;)V

    const v1, 0x7f1100bf

    invoke-virtual {p1, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/e;->c(Ljava/lang/String;)V

    iget-object v1, v0, Lc/c/a/a4/e;->i:Landroid/widget/Button;

    new-instance v2, Lc/c/a/f0;

    invoke-direct {v2, p1, v0}, Lc/c/a/f0;-><init>(Lcom/didjdk/adbhelper/FastbootActivity;Lc/c/a/a4/e;)V

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {v0}, Lc/c/a/a4/e;->e()V

    return-void
.end method
