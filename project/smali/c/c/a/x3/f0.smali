.class public Lc/c/a/x3/f0;
.super Lc/c/a/x3/g0;
.source ""


# instance fields
.field public X:Landroidx/core/widget/NestedScrollView;

.field public Y:Landroid/widget/EditText;

.field public Z:Landroid/widget/EditText;

.field public final a0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public b0:I

.field public c0:Lc/c/a/r3;

.field public d0:Landroid/view/View;

.field public final e0:Ljava/lang/String;

.field public f0:Z

.field public g0:Z

.field public h0:Z

.field public i0:Ljava/lang/StringBuilder;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lc/c/a/x3/g0;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/c/a/x3/f0;->a0:Ljava/util/ArrayList;

    const/4 v0, 0x0

    iput v0, p0, Lc/c/a/x3/f0;->b0:I

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lc/c/a/x3/f0;->e0:Ljava/lang/String;

    iput-boolean v0, p0, Lc/c/a/x3/f0;->h0:Z

    return-void
.end method


# virtual methods
.method public F(Landroid/os/Bundle;)V
    .locals 0

    const/4 p1, 0x1

    .line 1
    iput-boolean p1, p0, Landroidx/fragment/app/Fragment;->E:Z

    return-void
.end method

.method public H0()V
    .locals 0

    invoke-super {p0}, Lc/c/a/x3/g0;->H0()V

    invoke-virtual {p0}, Lc/c/a/x3/f0;->L0()V

    return-void
.end method

.method public I(Landroid/content/Context;)V
    .locals 0

    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->I(Landroid/content/Context;)V

    return-void
.end method

.method public final J0(Ljava/lang/String;I)Landroid/text/SpannableString;
    .locals 3

    new-instance v0, Landroid/text/SpannableString;

    invoke-direct {v0, p1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    if-eqz p2, :cond_1

    const/4 p1, 0x2

    if-eq p2, p1, :cond_0

    const-string p1, "#FFFFFF"

    goto :goto_0

    :cond_0
    const-string p1, "#FFFF0000"

    goto :goto_0

    :cond_1
    const-string p1, "#FF3AA23A"

    :goto_0
    new-instance p2, Landroid/text/style/ForegroundColorSpan;

    invoke-static {p1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p1

    invoke-direct {p2, p1}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    const/4 p1, 0x0

    invoke-virtual {v0}, Landroid/text/SpannableString;->length()I

    move-result v1

    const/16 v2, 0x21

    invoke-virtual {v0, p2, p1, v1, v2}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    return-object v0
.end method

.method public final K0()V
    .locals 6

    iget-object v0, p0, Lc/c/a/x3/f0;->Z:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, Lc/c/a/x3/f0;->Z:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    const-string v1, "adb shell "

    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/16 v1, 0xa

    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    :cond_0
    const-string v1, "clear"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    const-string v2, "\n"

    if-eqz v1, :cond_1

    iget-object v1, p0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    array-length v3, v1

    add-int/lit8 v3, v3, -0x1

    aget-object v1, v1, v3

    invoke-virtual {v2, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    iget-boolean v1, p0, Lc/c/a/x3/f0;->f0:Z

    if-nez v1, :cond_3

    const-string v1, "exit"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 1
    iget-object v1, p0, Lc/c/a/x3/f0;->c0:Lc/c/a/r3;

    invoke-virtual {v1, v0}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    .line 2
    new-instance v1, Landroid/os/Handler;

    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    new-instance v3, Lc/c/a/x3/e;

    invoke-direct {v3, p0}, Lc/c/a/x3/e;-><init>(Lc/c/a/x3/f0;)V

    const-wide/16 v4, 0x3e8

    invoke-virtual {v1, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0

    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ";echo \'"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lc/c/a/x3/f0;->e0:Ljava/lang/String;

    const-string v4, "\'$?\'|\'$(whoami)@$(getprop ro.build.product):$(pwd)"

    invoke-static {v1, v3, v4}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 3
    iget-object v3, p0, Lc/c/a/x3/f0;->c0:Lc/c/a/r3;

    invoke-virtual {v3, v1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    .line 4
    :goto_0
    iget-object v1, p0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/EditText;->append(Ljava/lang/CharSequence;)V

    goto :goto_1

    .line 5
    :cond_3
    iget-object v1, p0, Lc/c/a/x3/f0;->c0:Lc/c/a/r3;

    invoke-virtual {v1, v0}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    .line 6
    :goto_1
    iget-object v1, p0, Lc/c/a/x3/f0;->Z:Landroid/widget/EditText;

    const-string v2, ""

    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 7
    iget-object v1, p0, Lc/c/a/x3/f0;->a0:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lc/c/a/x3/f0;->a0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    iput v0, p0, Lc/c/a/x3/f0;->b0:I

    goto :goto_2

    .line 8
    :cond_4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    const v1, 0x7f1100df

    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    :goto_2
    return-void
.end method

.method public L(Landroid/os/Bundle;)V
    .locals 0

    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->L(Landroid/os/Bundle;)V

    return-void
.end method

.method public final L0()V
    .locals 4

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/x3/f0;->f0:Z

    iput-boolean v0, p0, Lc/c/a/x3/f0;->g0:Z

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lc/c/a/x3/f0;->i0:Ljava/lang/StringBuilder;

    new-instance v0, Lc/c/a/r3;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/r3;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lc/c/a/x3/f0;->c0:Lc/c/a/r3;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lc/c/a/r3;->h:Z

    new-instance v2, Landroid/os/Handler;

    new-instance v3, Lc/c/a/x3/j;

    invoke-direct {v3, p0}, Lc/c/a/x3/j;-><init>(Lc/c/a/x3/f0;)V

    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    iput-object v2, v0, Lc/c/a/r3;->j:Landroid/os/Handler;

    iput-boolean v1, p0, Lc/c/a/x3/f0;->h0:Z

    iget-object v0, p0, Lc/c/a/x3/f0;->c0:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "shell"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lc/c/a/x3/i;

    invoke-direct {v1, p0}, Lc/c/a/x3/i;-><init>(Lc/c/a/x3/f0;)V

    const-wide/16 v2, 0x3e8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public final M0(Z)V
    .locals 1

    if-eqz p1, :cond_0

    iget p1, p0, Lc/c/a/x3/f0;->b0:I

    if-lez p1, :cond_1

    add-int/lit8 p1, p1, -0x1

    goto :goto_0

    :cond_0
    iget p1, p0, Lc/c/a/x3/f0;->b0:I

    iget-object v0, p0, Lc/c/a/x3/f0;->a0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge p1, v0, :cond_1

    iget p1, p0, Lc/c/a/x3/f0;->b0:I

    add-int/lit8 p1, p1, 0x1

    :goto_0
    iput p1, p0, Lc/c/a/x3/f0;->b0:I

    :cond_1
    iget-object p1, p0, Lc/c/a/x3/f0;->a0:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-lez p1, :cond_3

    iget p1, p0, Lc/c/a/x3/f0;->b0:I

    iget-object v0, p0, Lc/c/a/x3/f0;->a0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge p1, v0, :cond_2

    iget-object p1, p0, Lc/c/a/x3/f0;->a0:Ljava/util/ArrayList;

    iget v0, p0, Lc/c/a/x3/f0;->b0:I

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Lc/c/a/x3/f0;->Z:Landroid/widget/EditText;

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lc/c/a/x3/f0;->Z:Landroid/widget/EditText;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setSelection(I)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, Lc/c/a/x3/f0;->Z:Landroid/widget/EditText;

    const-string v0, ""

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    :goto_1
    return-void
.end method

.method public O(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 1

    invoke-interface {p1}, Landroid/view/Menu;->clear()V

    const v0, 0x7f0d0005

    invoke-virtual {p2, v0, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    return-void
.end method

.method public P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    const p3, 0x7f0c0047

    const/4 v0, 0x0

    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/f0;->d0:Landroid/view/View;

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->w0(Z)V

    .line 1
    iget-object p1, p0, Lc/c/a/x3/f0;->d0:Landroid/view/View;

    const p2, 0x7f09008c

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/core/widget/NestedScrollView;

    iput-object p1, p0, Lc/c/a/x3/f0;->X:Landroidx/core/widget/NestedScrollView;

    iget-object p1, p0, Lc/c/a/x3/f0;->d0:Landroid/view/View;

    const p2, 0x7f090220

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/EditText;

    iput-object p1, p0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    iget-object p1, p0, Lc/c/a/x3/f0;->d0:Landroid/view/View;

    const p2, 0x7f09011e

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/EditText;

    iput-object p1, p0, Lc/c/a/x3/f0;->Z:Landroid/widget/EditText;

    new-instance p2, Lc/c/a/x3/c;

    invoke-direct {p2, p0}, Lc/c/a/x3/c;-><init>(Lc/c/a/x3/f0;)V

    invoke-virtual {p1, p2}, Landroid/widget/EditText;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    iget-object p1, p0, Lc/c/a/x3/f0;->d0:Landroid/view/View;

    const p2, 0x7f09005f

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    new-instance p2, Lc/c/a/x3/h;

    invoke-direct {p2, p0}, Lc/c/a/x3/h;-><init>(Lc/c/a/x3/f0;)V

    invoke-virtual {p1, p2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/f0;->d0:Landroid/view/View;

    const p2, 0x7f09005e

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    new-instance p2, Lc/c/a/x3/g;

    invoke-direct {p2, p0}, Lc/c/a/x3/g;-><init>(Lc/c/a/x3/f0;)V

    invoke-virtual {p1, p2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/f0;->d0:Landroid/view/View;

    const p2, 0x7f0900bc

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    new-instance p2, Lc/c/a/x3/d;

    invoke-direct {p2, p0}, Lc/c/a/x3/d;-><init>(Lc/c/a/x3/f0;)V

    invoke-virtual {p1, p2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 2
    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p1

    iget-object p1, p1, Lcom/didjdk/adbhelper/MainActivity;->H:Lc/c/a/m3;

    iget-object p1, p1, Lc/c/a/m3;->a:Ljava/util/List;

    const/4 p2, 0x6

    invoke-interface {p1, p2, p0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p1

    iget p1, p1, Lcom/didjdk/adbhelper/MainActivity;->z:I

    if-ne p1, p2, :cond_0

    .line 3
    invoke-super {p0}, Lc/c/a/x3/g0;->H0()V

    invoke-virtual {p0}, Lc/c/a/x3/f0;->L0()V

    .line 4
    :cond_0
    iget-object p1, p0, Lc/c/a/x3/f0;->d0:Landroid/view/View;

    return-object p1
.end method

.method public Q()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    return-void
.end method

.method public R()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    return-void
.end method

.method public S()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    return-void
.end method

.method public Y(Landroid/view/MenuItem;)Z
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NonConstantResourceId"
        }
    .end annotation

    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result p1

    const/4 v0, 0x1

    const-string v1, ""

    packed-switch p1, :pswitch_data_0

    goto/16 :goto_1

    :pswitch_0
    iget-object p1, p0, Lc/c/a/x3/f0;->c0:Lc/c/a/r3;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lc/c/a/r3;->d()V

    :cond_0
    iget-object p1, p0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    invoke-virtual {p1, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, Lc/c/a/x3/f0;->L0()V

    goto/16 :goto_1

    :pswitch_1
    new-instance p1, Lc/c/a/a4/g;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    invoke-direct {p1, v2}, Lc/c/a/a4/g;-><init>(Landroid/content/Context;)V

    .line 1
    iget-object v2, p1, Lc/c/a/a4/g;->c:Landroid/widget/TextView;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v2, p1, Lc/c/a/a4/g;->c:Landroid/widget/TextView;

    const-string v4, "\u5feb\u6377\u547d\u4ee4"

    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 2
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v4

    invoke-static {v4}, Lb/s/j;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v4

    const-string v5, "quick_commands"

    invoke-interface {v4, v5, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v4, ";qcmd;"

    invoke-virtual {v1, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    array-length v4, v1

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v4, :cond_2

    aget-object v6, v1, v5

    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_1

    new-instance v7, Lc/c/a/a4/d;

    invoke-direct {v7, v6}, Lc/c/a/a4/d;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_2
    new-instance v1, Lc/c/a/a4/d;

    const-string v4, "\u6dfb\u52a0\u547d\u4ee4"

    invoke-direct {v1, v4}, Lc/c/a/a4/d;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lc/c/a/a4/c;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v4

    invoke-direct {v1, v4, v2}, Lc/c/a/a4/c;-><init>(Landroid/content/Context;Ljava/util/List;)V

    iput-boolean v3, v1, Lc/c/a/a4/c;->f:Z

    new-instance v3, Lc/c/a/x3/b;

    invoke-direct {v3, p0, v2, p1, v1}, Lc/c/a/x3/b;-><init>(Lc/c/a/x3/f0;Ljava/util/List;Lc/c/a/a4/g;Lc/c/a/a4/c;)V

    .line 3
    iput-object v3, v1, Lc/c/a/a4/c;->d:Lc/c/a/a4/c$a;

    .line 4
    new-instance v3, Lc/c/a/x3/k;

    invoke-direct {v3, p0, v2, v1}, Lc/c/a/x3/k;-><init>(Lc/c/a/x3/f0;Ljava/util/List;Lc/c/a/a4/c;)V

    .line 5
    iput-boolean v0, v1, Lc/c/a/a4/c;->g:Z

    iput-object v3, v1, Lc/c/a/a4/c;->e:Lc/c/a/a4/c$b;

    .line 6
    iput-object v1, p1, Lc/c/a/a4/g;->d:Landroidx/recyclerview/widget/RecyclerView$g;

    iget-object v2, p1, Lc/c/a/a4/g;->f:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 7
    invoke-virtual {p1}, Lc/c/a/a4/g;->g()V

    goto :goto_1

    :pswitch_2
    iget-boolean p1, p0, Lc/c/a/x3/f0;->f0:Z

    if-eqz p1, :cond_3

    iget-object p1, p0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "\n"

    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    array-length v2, p1

    sub-int/2addr v2, v0

    aget-object p1, p1, v2

    invoke-virtual {v1, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_3
    iget-object p1, p0, Lc/c/a/x3/f0;->Y:Landroid/widget/EditText;

    invoke-virtual {p1, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "echo "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/c/a/x3/f0;->e0:Ljava/lang/String;

    const-string v2, "$(whoami)@$(getprop ro.build.product):$(pwd)"

    invoke-static {p1, v1, v2}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 8
    iget-object v1, p0, Lc/c/a/x3/f0;->c0:Lc/c/a/r3;

    invoke-virtual {v1, p1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    :goto_1
    return v0

    :pswitch_data_0
    .packed-switch 0x7f090163
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public a0()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    return-void
.end method

.method public f0()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    return-void
.end method

.method public h0()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    return-void
.end method

.method public i0()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    return-void
.end method
