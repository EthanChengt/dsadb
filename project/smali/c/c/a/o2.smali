.class public final synthetic Lc/c/a/o2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/UnlockActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/UnlockActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/o2;->b:Lcom/didjdk/adbhelper/UnlockActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    iget-object p1, p0, Lc/c/a/o2;->b:Lcom/didjdk/adbhelper/UnlockActivity;

    .line 1
    iget-object v0, p1, Lcom/didjdk/adbhelper/UnlockActivity;->t:Ljava/lang/String;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Lb/b/c/i$a;

    invoke-direct {v0, p1}, Lb/b/c/i$a;-><init>(Landroid/content/Context;)V

    const v1, 0x7f0c003a

    const/4 v2, 0x0

    invoke-static {p1, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Lb/b/c/i$a;->g(Landroid/view/View;)Lb/b/c/i$a;

    .line 2
    iget-object v3, v0, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    const-string v4, "\u89e3\u9501\u8bf4\u660e"

    iput-object v4, v3, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    const v3, 0x7f110041

    .line 3
    invoke-virtual {v0, v3, v2}, Lb/b/c/i$a;->b(ILandroid/content/DialogInterface$OnClickListener;)Lb/b/c/i$a;

    invoke-virtual {v0}, Lb/b/c/i$a;->h()Lb/b/c/i;

    const v0, 0x7f09009f

    invoke-virtual {v1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iget-object p1, p1, Lcom/didjdk/adbhelper/UnlockActivity;->t:Ljava/lang/String;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_0
    return-void
.end method
