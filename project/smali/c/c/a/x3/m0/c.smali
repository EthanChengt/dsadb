.class public final synthetic Lc/c/a/x3/m0/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/m0/z;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/m0/z;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m0/c;->b:Lc/c/a/x3/m0/z;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lc/c/a/x3/m0/c;->b:Lc/c/a/x3/m0/z;

    .line 1
    new-instance v0, Lc/c/a/a4/e;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/a4/e;-><init>(Landroid/content/Context;)V

    iput-object v0, p1, Lc/c/a/x3/m0/z;->v0:Lc/c/a/a4/e;

    .line 2
    iget-object v1, v0, Lc/c/a/a4/e;->c:Landroid/widget/TextView;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, v0, Lc/c/a/a4/e;->c:Landroid/widget/TextView;

    const-string v1, "\u4fee\u6539\u5206\u8fa8\u7387"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 3
    iget-object v0, p1, Lc/c/a/x3/m0/z;->v0:Lc/c/a/a4/e;

    iget-object v0, v0, Lc/c/a/a4/e;->d:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, p1, Lc/c/a/x3/m0/z;->v0:Lc/c/a/a4/e;

    iget-object v0, v0, Lc/c/a/a4/e;->d:Landroid/widget/TextView;

    const-string v1, ""

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lc/c/a/x3/m0/z;->v0:Lc/c/a/a4/e;

    iget-object v0, v0, Lc/c/a/a4/e;->e:Lcom/google/android/material/textfield/TextInputLayout;

    const-string v1, "\u5c4f\u5e55\u5bbd\u5ea6"

    invoke-virtual {v0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->setHint(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lc/c/a/x3/m0/z;->v0:Lc/c/a/a4/e;

    iget-object v0, v0, Lc/c/a/a4/e;->g:Landroid/widget/EditText;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setInputType(I)V

    iget-object v0, p1, Lc/c/a/x3/m0/z;->v0:Lc/c/a/a4/e;

    iget-object v0, v0, Lc/c/a/a4/e;->f:Lcom/google/android/material/textfield/TextInputLayout;

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p1, Lc/c/a/x3/m0/z;->v0:Lc/c/a/a4/e;

    iget-object v0, v0, Lc/c/a/a4/e;->f:Lcom/google/android/material/textfield/TextInputLayout;

    const-string v2, "\u5c4f\u5e55\u957f\u5ea6"

    invoke-virtual {v0, v2}, Lcom/google/android/material/textfield/TextInputLayout;->setHint(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lc/c/a/x3/m0/z;->v0:Lc/c/a/a4/e;

    iget-object v0, v0, Lc/c/a/a4/e;->h:Landroid/widget/EditText;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setInputType(I)V

    iget-object v0, p1, Lc/c/a/x3/m0/z;->v0:Lc/c/a/a4/e;

    const v1, 0x7f110035

    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/e;->b(Ljava/lang/String;)V

    iget-object v0, p1, Lc/c/a/x3/m0/z;->v0:Lc/c/a/a4/e;

    const v1, 0x7f1100bf

    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/e;->c(Ljava/lang/String;)V

    iget-object v0, p1, Lc/c/a/x3/m0/z;->v0:Lc/c/a/a4/e;

    iget-object v0, v0, Lc/c/a/a4/e;->i:Landroid/widget/Button;

    new-instance v1, Lc/c/a/x3/m0/v;

    invoke-direct {v1, p1}, Lc/c/a/x3/m0/v;-><init>(Lc/c/a/x3/m0/z;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p1, Lc/c/a/x3/m0/z;->Z:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p1, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "shell wm size;echo "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lc/c/a/x3/m0/z;->j0:Ljava/lang/String;

    invoke-static {v1, v2, v0}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    iget-object p1, p1, Lc/c/a/x3/m0/z;->v0:Lc/c/a/a4/e;

    invoke-virtual {p1}, Lc/c/a/a4/e;->e()V

    return-void
.end method
