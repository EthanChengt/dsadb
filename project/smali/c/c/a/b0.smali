.class public final synthetic Lc/c/a/b0;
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

    iput-object p1, p0, Lc/c/a/b0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    iget-object p1, p0, Lc/c/a/b0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    .line 1
    iget-boolean v0, p1, Lcom/didjdk/adbhelper/FastbootActivity;->s:Z

    if-nez v0, :cond_0

    const-string v0, "\u8bbe\u5907\u672a\u8fde\u63a5"

    goto :goto_0

    :cond_0
    iget-object v0, p1, Lcom/didjdk/adbhelper/FastbootActivity;->E:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "\u8bf7\u9009\u62e9\u955c\u50cf\u6587\u4ef6"

    :goto_0
    invoke-static {p1, v0}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    new-instance v0, Lc/c/a/a4/h;

    invoke-direct {v0, p1}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    const-string v1, "\u5237\u5165"

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p1, Lcom/didjdk/adbhelper/FastbootActivity;->T:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\u5206\u533a"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lc/c/a/a4/h;->e(Ljava/lang/String;)V

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "\u662f\u5426\u5c06"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p1, Lcom/didjdk/adbhelper/FastbootActivity;->E:Landroid/widget/TextView;

    invoke-virtual {v3}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v3

    invoke-interface {v3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p1, Lcom/didjdk/adbhelper/FastbootActivity;->T:Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\u5206\u533a\uff1f\n\n\u4e00\u65e6\u5237\u5165\uff0c\u8be5\u5206\u533a\u539f\u6709\u6570\u636e\u5c06\u88ab\u8986\u76d6\uff0c\u8bf7\u63d0\u524d\u5907\u4efd\u539f\u5206\u533a\u3002"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/h;->a(Ljava/lang/CharSequence;)V

    const v1, 0x7f110035

    invoke-virtual {p1, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/h;->b(Ljava/lang/String;)V

    const v1, 0x7f1100bf

    invoke-virtual {p1, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lc/c/a/n0;

    invoke-direct {v2, p1, v0}, Lc/c/a/n0;-><init>(Lcom/didjdk/adbhelper/FastbootActivity;Lc/c/a/a4/h;)V

    invoke-virtual {v0, v1, v2}, Lc/c/a/a4/h;->d(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 2
    iget-object p1, v0, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    :goto_1
    return-void
.end method
