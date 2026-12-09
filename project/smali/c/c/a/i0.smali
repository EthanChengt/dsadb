.class public final synthetic Lc/c/a/i0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/FastbootActivity;

.field public final synthetic c:Lc/c/a/a4/h;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/FastbootActivity;Lc/c/a/a4/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/i0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    iput-object p2, p0, Lc/c/a/i0;->c:Lc/c/a/a4/h;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lc/c/a/i0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    iget-object v0, p0, Lc/c/a/i0;->c:Lc/c/a/a4/h;

    .line 1
    iget-object v1, p1, Lcom/didjdk/adbhelper/FastbootActivity;->N:Landroid/widget/TextView;

    const-string v2, ""

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p1}, Lcom/didjdk/adbhelper/FastbootActivity;->C()V

    .line 2
    iget-object p1, v0, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
