.class public Lc/c/a/h3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/widget/AdapterView$OnItemSelectedListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/FastbootActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/FastbootActivity;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/h3;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    iget-object p1, p0, Lc/c/a/h3;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    invoke-virtual {p1}, Lb/b/c/j;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const p2, 0x7f030002

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x2

    if-ne p3, p2, :cond_0

    new-instance p1, Lc/c/a/a4/e;

    iget-object p2, p0, Lc/c/a/h3;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    invoke-direct {p1, p2}, Lc/c/a/a4/e;-><init>(Landroid/content/Context;)V

    .line 1
    iget-object p2, p1, Lc/c/a/a4/e;->c:Landroid/widget/TextView;

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p2, p1, Lc/c/a/a4/e;->c:Landroid/widget/TextView;

    const-string p3, "\u8bf7\u8f93\u5165\u5206\u533a\u540d"

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 2
    iget-object p2, p0, Lc/c/a/h3;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    const p3, 0x7f110035

    invoke-virtual {p2, p3}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lc/c/a/a4/e;->b(Ljava/lang/String;)V

    iget-object p2, p0, Lc/c/a/h3;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    const p3, 0x7f1100bf

    invoke-virtual {p2, p3}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lc/c/a/a4/e;->c(Ljava/lang/String;)V

    iget-object p2, p1, Lc/c/a/a4/e;->i:Landroid/widget/Button;

    new-instance p3, Lc/c/a/a0;

    invoke-direct {p3, p0, p1}, Lc/c/a/a0;-><init>(Lc/c/a/h3;Lc/c/a/a4/e;)V

    invoke-virtual {p2, p3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p1}, Lc/c/a/a4/e;->e()V

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lc/c/a/h3;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    aget-object p1, p1, p3

    .line 3
    iput-object p1, p2, Lcom/didjdk/adbhelper/FastbootActivity;->T:Ljava/lang/String;

    .line 4
    iget-object p1, p2, Lcom/didjdk/adbhelper/FastbootActivity;->F:Landroid/widget/TextView;

    const/4 p2, 0x4

    .line 5
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setVisibility(I)V

    :goto_0
    return-void
.end method

.method public onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;)V"
        }
    .end annotation

    return-void
.end method
