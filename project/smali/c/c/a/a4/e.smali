.class public Lc/c/a/a4/e;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:Landroid/content/Context;

.field public final b:Lb/b/c/i;

.field public final c:Landroid/widget/TextView;

.field public d:Landroid/widget/TextView;

.field public e:Lcom/google/android/material/textfield/TextInputLayout;

.field public f:Lcom/google/android/material/textfield/TextInputLayout;

.field public g:Landroid/widget/EditText;

.field public h:Landroid/widget/EditText;

.field public i:Landroid/widget/Button;

.field public j:Landroid/widget/Button;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/a4/e;->a:Landroid/content/Context;

    new-instance v0, Lb/b/c/i$a;

    invoke-direct {v0, p1}, Lb/b/c/i$a;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lb/b/c/i$a;->a()Lb/b/c/i;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/a4/e;->b:Lb/b/c/i;

    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v1

    const v2, 0x7f0600d7

    invoke-virtual {v1, v2}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    const v1, 0x7f0c0039

    const/4 v2, 0x0

    invoke-static {p1, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    const v2, 0x7f0900b8

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    iput-object v2, p0, Lc/c/a/a4/e;->c:Landroid/widget/TextView;

    const v2, 0x7f0900b3

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    iput-object v2, p0, Lc/c/a/a4/e;->d:Landroid/widget/TextView;

    const v2, 0x7f0900b6

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Lcom/google/android/material/textfield/TextInputLayout;

    iput-object v2, p0, Lc/c/a/a4/e;->e:Lcom/google/android/material/textfield/TextInputLayout;

    const v2, 0x7f0900b7

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Lcom/google/android/material/textfield/TextInputLayout;

    iput-object v2, p0, Lc/c/a/a4/e;->f:Lcom/google/android/material/textfield/TextInputLayout;

    const v2, 0x7f0900b1

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/EditText;

    iput-object v2, p0, Lc/c/a/a4/e;->g:Landroid/widget/EditText;

    const v2, 0x7f0900b2

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/EditText;

    iput-object v2, p0, Lc/c/a/a4/e;->h:Landroid/widget/EditText;

    const v2, 0x7f0900b5

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    iput-object v2, p0, Lc/c/a/a4/e;->i:Landroid/widget/Button;

    const v2, 0x7f0900b4

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    iput-object v2, p0, Lc/c/a/a4/e;->j:Landroid/widget/Button;

    .line 1
    iget-object v2, v0, Lb/b/c/i;->d:Landroidx/appcompat/app/AlertController;

    .line 2
    iput-object v1, v2, Landroidx/appcompat/app/AlertController;->h:Landroid/view/View;

    const/4 v1, 0x0

    iput v1, v2, Landroidx/appcompat/app/AlertController;->i:I

    iput-boolean v1, v2, Landroidx/appcompat/app/AlertController;->n:Z

    .line 3
    new-instance v1, Lc/c/a/a4/e$a;

    invoke-direct {v1, p0, p1}, Lc/c/a/a4/e$a;-><init>(Lc/c/a/a4/e;Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/c/a/a4/e;->g:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public b(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lc/c/a/a4/e;->j:Landroid/widget/Button;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setVisibility(I)V

    iget-object v0, p0, Lc/c/a/a4/e;->j:Landroid/widget/Button;

    invoke-virtual {v0, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Lc/c/a/a4/e;->j:Landroid/widget/Button;

    new-instance v0, Lc/c/a/a4/e$c;

    invoke-direct {v0, p0}, Lc/c/a/a4/e$c;-><init>(Lc/c/a/a4/e;)V

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public c(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lc/c/a/a4/e;->i:Landroid/widget/Button;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setVisibility(I)V

    iget-object v0, p0, Lc/c/a/a4/e;->i:Landroid/widget/Button;

    invoke-virtual {v0, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Lc/c/a/a4/e;->i:Landroid/widget/Button;

    new-instance v0, Lc/c/a/a4/e$b;

    invoke-direct {v0, p0}, Lc/c/a/a4/e$b;-><init>(Lc/c/a/a4/e;)V

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public d(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lc/c/a/a4/e;->c:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, p0, Lc/c/a/a4/e;->c:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public e()V
    .locals 4

    iget-object v0, p0, Lc/c/a/a4/e;->a:Landroid/content/Context;

    iget-object v1, p0, Lc/c/a/a4/e;->g:Landroid/widget/EditText;

    .line 1
    new-instance v2, Ljava/util/Timer;

    invoke-direct {v2}, Ljava/util/Timer;-><init>()V

    new-instance v3, Lc/c/a/z3/d;

    invoke-direct {v3, v0, v1}, Lc/c/a/z3/d;-><init>(Landroid/content/Context;Landroid/view/View;)V

    const-wide/16 v0, 0xc8

    invoke-virtual {v2, v3, v0, v1}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 2
    iget-object v0, p0, Lc/c/a/a4/e;->b:Lb/b/c/i;

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-void
.end method
