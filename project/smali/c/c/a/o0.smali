.class public final synthetic Lc/c/a/o0;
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

    iput-object p1, p0, Lc/c/a/o0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    iget-object p1, p0, Lc/c/a/o0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p1, Lcom/didjdk/adbhelper/FastbootActivity;->w:Z

    new-instance v0, Lb/b/c/i$a;

    invoke-direct {v0, p1}, Lb/b/c/i$a;-><init>(Landroid/content/Context;)V

    const v1, 0x7f0c0040

    const/4 v2, 0x0

    invoke-static {p1, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    const v3, 0x7f090271

    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    iput-object v3, p1, Lcom/didjdk/adbhelper/FastbootActivity;->J:Landroid/widget/TextView;

    .line 2
    iget-object v3, v0, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v1, v3, Landroidx/appcompat/app/AlertController$b;->o:Landroid/view/View;

    const-string v1, "\u8bbe\u5907\u4fe1\u606f"

    .line 3
    iput-object v1, v3, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    const v1, 0x7f110041

    .line 4
    invoke-virtual {v0, v1, v2}, Lb/b/c/i$a;->b(ILandroid/content/DialogInterface$OnClickListener;)Lb/b/c/i$a;

    invoke-virtual {v0}, Lb/b/c/i$a;->h()Lb/b/c/i;

    iget-object v0, p1, Lcom/didjdk/adbhelper/FastbootActivity;->J:Landroid/widget/TextView;

    const-string v1, "fastboot getvar all;fastboot oem device-info\n\n"

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2}, Lcom/didjdk/adbhelper/FastbootActivity;->z(Ljava/lang/String;I)Landroid/text/SpannableString;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lcom/didjdk/adbhelper/FastbootActivity;->N:Landroid/widget/TextView;

    const-string v1, "fastboot getvar all;fastboot oem device-info\n"

    invoke-virtual {p1, v1, v2}, Lcom/didjdk/adbhelper/FastbootActivity;->z(Ljava/lang/String;I)Landroid/text/SpannableString;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->append(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lcom/didjdk/adbhelper/FastbootActivity;->R:Lc/c/a/r3;

    const-string v1, "fastboot getvar all;fastboot oem device-info"

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object p1, p1, Lcom/didjdk/adbhelper/FastbootActivity;->U:Ljava/lang/String;

    invoke-static {v1, p1, v0}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    return-void
.end method
