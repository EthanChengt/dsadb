.class public final synthetic Lc/c/a/a0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/h3;

.field public final synthetic c:Lc/c/a/a4/e;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/h3;Lc/c/a/a4/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/a0;->b:Lc/c/a/h3;

    iput-object p2, p0, Lc/c/a/a0;->c:Lc/c/a/a4/e;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lc/c/a/a0;->b:Lc/c/a/h3;

    iget-object v0, p0, Lc/c/a/a0;->c:Lc/c/a/a4/e;

    .line 1
    iget-object v1, p1, Lc/c/a/h3;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    iget-object v2, v0, Lc/c/a/a4/e;->g:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    .line 2
    iput-object v2, v1, Lcom/didjdk/adbhelper/FastbootActivity;->T:Ljava/lang/String;

    .line 3
    iget-object v1, p1, Lc/c/a/h3;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    .line 4
    iget-object v1, v1, Lcom/didjdk/adbhelper/FastbootActivity;->F:Landroid/widget/TextView;

    const/4 v2, 0x0

    .line 5
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p1, Lc/c/a/h3;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    .line 6
    iget-object v1, p1, Lcom/didjdk/adbhelper/FastbootActivity;->F:Landroid/widget/TextView;

    .line 7
    iget-object p1, p1, Lcom/didjdk/adbhelper/FastbootActivity;->T:Ljava/lang/String;

    .line 8
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 9
    iget-object p1, v0, Lc/c/a/a4/e;->b:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
