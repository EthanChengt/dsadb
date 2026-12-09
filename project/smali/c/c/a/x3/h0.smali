.class public Lc/c/a/x3/h0;
.super Lc/c/a/x3/g0;
.source ""


# instance fields
.field public A0:Ljava/lang/String;

.field public B0:I

.field public X:I

.field public Y:I

.field public Z:I

.field public a0:I

.field public b0:F

.field public c0:Z

.field public d0:I

.field public e0:Landroid/view/Menu;

.field public f0:Landroid/view/View;

.field public g0:Landroid/view/View;

.field public h0:Landroid/view/View;

.field public i0:Landroid/view/View;

.field public j0:Landroid/view/View;

.field public k0:Landroid/view/View;

.field public l0:Landroid/view/View;

.field public m0:Landroid/view/View;

.field public n0:Landroid/widget/TextView;

.field public o0:Landroid/widget/TextView;

.field public p0:Landroid/widget/TextView;

.field public q0:Landroid/widget/TextView;

.field public r0:Landroid/widget/CheckBox;

.field public s0:Landroid/widget/CheckBox;

.field public t0:Landroid/widget/CheckBox;

.field public u0:Z

.field public v0:Z

.field public w0:[Ljava/lang/String;

.field public x0:[Ljava/lang/String;

.field public y0:[Ljava/lang/String;

.field public z0:[Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lc/c/a/x3/g0;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lc/c/a/x3/h0;->X:I

    const/4 v1, 0x1

    iput v1, p0, Lc/c/a/x3/h0;->Y:I

    iput v0, p0, Lc/c/a/x3/h0;->Z:I

    iput v0, p0, Lc/c/a/x3/h0;->a0:I

    iput-boolean v0, p0, Lc/c/a/x3/h0;->c0:Z

    iput-boolean v0, p0, Lc/c/a/x3/h0;->u0:Z

    iput-boolean v0, p0, Lc/c/a/x3/h0;->v0:Z

    const-string v0, "8000000"

    iput-object v0, p0, Lc/c/a/x3/h0;->A0:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final J0(Z)V
    .locals 3

    iput-boolean p1, p0, Lc/c/a/x3/h0;->c0:Z

    iget-object v0, p0, Lc/c/a/x3/h0;->g0:Landroid/view/View;

    const/4 v1, 0x0

    const/16 v2, 0x8

    if-eqz p1, :cond_0

    const/16 p1, 0x8

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/x3/h0;->h0:Landroid/view/View;

    iget-boolean v0, p0, Lc/c/a/x3/h0;->c0:Z

    if-eqz v0, :cond_1

    const/16 v0, 0x8

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/x3/h0;->i0:Landroid/view/View;

    iget-boolean v0, p0, Lc/c/a/x3/h0;->c0:Z

    if-eqz v0, :cond_2

    const/16 v0, 0x8

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/x3/h0;->k0:Landroid/view/View;

    iget-boolean v0, p0, Lc/c/a/x3/h0;->c0:Z

    if-eqz v0, :cond_3

    const/16 v1, 0x8

    :cond_3
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    iget p1, p0, Lc/c/a/x3/h0;->d0:I

    const/16 v0, 0x15

    if-ge p1, v0, :cond_4

    iget-object p1, p0, Lc/c/a/x3/h0;->g0:Landroid/view/View;

    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/x3/h0;->h0:Landroid/view/View;

    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lc/c/a/x3/h0;->k0:Landroid/view/View;

    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    :cond_4
    return-void
.end method

.method public O(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 2

    invoke-interface {p1}, Landroid/view/Menu;->clear()V

    const v0, 0x7f0d000a

    invoke-virtual {p2, v0, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    const p2, 0x7f09016f

    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object v0

    iget-boolean v1, p0, Lc/c/a/x3/h0;->c0:Z

    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    move-result-object p2

    const/4 v0, 0x0

    invoke-interface {p2, v0}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    iput-object p1, p0, Lc/c/a/x3/h0;->e0:Landroid/view/Menu;

    return-void
.end method

.method public P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 10

    const/4 p3, 0x1

    invoke-virtual {p0, p3}, Landroidx/fragment/app/Fragment;->w0(Z)V

    invoke-virtual {p0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v0

    iget-object v0, v0, Lcom/didjdk/adbhelper/MainActivity;->H:Lc/c/a/m3;

    iget-object v0, v0, Lc/c/a/m3;->a:Ljava/util/List;

    const/4 v1, 0x2

    invoke-interface {v0, v1, p0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    const v0, 0x7f0c004c

    const/4 v2, 0x0

    invoke-virtual {p1, v0, p2, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p2, 0x7f0901d3

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    invoke-static {p1}, Lb/s/j;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    const-string p2, "remote_settings"

    const-string v0, "false,0,1,0,0,false,false"

    invoke-interface {p1, p2, v0}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p2, ","

    invoke-virtual {p1, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    array-length p2, p1

    const/4 v0, 0x7

    if-ge p2, v0, :cond_0

    const-string v3, "false"

    const-string v4, "0"

    const-string v5, "1"

    const-string v6, "0"

    const-string v7, "0"

    const-string v8, "false"

    const-string v9, "false"

    filled-new-array/range {v3 .. v9}, [Ljava/lang/String;

    move-result-object p1

    :cond_0
    aget-object p2, p1, p3

    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lc/c/a/x3/h0;->X:I

    aget-object p2, p1, v1

    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lc/c/a/x3/h0;->Y:I

    const/4 p2, 0x3

    aget-object p2, p1, p2

    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lc/c/a/x3/h0;->Z:I

    const/4 p2, 0x4

    aget-object p2, p1, p2

    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lc/c/a/x3/h0;->a0:I

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p2

    invoke-virtual {p2}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const/high16 p3, 0x7f030000

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lc/c/a/x3/h0;->x0:[Ljava/lang/String;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p2

    invoke-virtual {p2}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f030006

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lc/c/a/x3/h0;->w0:[Ljava/lang/String;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p2

    invoke-virtual {p2}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f030008

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lc/c/a/x3/h0;->y0:[Ljava/lang/String;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p2

    invoke-virtual {p2}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f030005

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lc/c/a/x3/h0;->z0:[Ljava/lang/String;

    iget-object p2, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p3, 0x7f09007c

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/CheckBox;

    iput-object p2, p0, Lc/c/a/x3/h0;->t0:Landroid/widget/CheckBox;

    aget-object p3, p1, v2

    invoke-static {p3}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result p3

    invoke-virtual {p2, p3}, Landroid/widget/CheckBox;->setChecked(Z)V

    iget-object p2, p0, Lc/c/a/x3/h0;->t0:Landroid/widget/CheckBox;

    invoke-virtual {p2}, Landroid/widget/CheckBox;->isChecked()Z

    move-result p2

    iput-boolean p2, p0, Lc/c/a/x3/h0;->c0:Z

    iget-object p2, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p3, 0x7f09026d

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    iput-object p2, p0, Lc/c/a/x3/h0;->n0:Landroid/widget/TextView;

    iget-object p2, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p3, 0x7f09026b

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    iput-object p2, p0, Lc/c/a/x3/h0;->o0:Landroid/widget/TextView;

    iget-object p2, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p3, 0x7f09026e

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    iput-object p2, p0, Lc/c/a/x3/h0;->p0:Landroid/widget/TextView;

    iget-object p2, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p3, 0x7f09026c

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/TextView;

    iput-object p2, p0, Lc/c/a/x3/h0;->q0:Landroid/widget/TextView;

    iget-object p2, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p3, 0x7f09007b

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/CheckBox;

    iput-object p2, p0, Lc/c/a/x3/h0;->r0:Landroid/widget/CheckBox;

    const/4 p3, 0x5

    aget-object p3, p1, p3

    invoke-static {p3}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result p3

    invoke-virtual {p2, p3}, Landroid/widget/CheckBox;->setChecked(Z)V

    iget-object p2, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p3, 0x7f09007d

    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/CheckBox;

    iput-object p2, p0, Lc/c/a/x3/h0;->s0:Landroid/widget/CheckBox;

    const/4 p3, 0x6

    aget-object p1, p1, p3

    invoke-static {p1}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result p1

    invoke-virtual {p2, p1}, Landroid/widget/CheckBox;->setChecked(Z)V

    iget-object p1, p0, Lc/c/a/x3/h0;->n0:Landroid/widget/TextView;

    iget-object p2, p0, Lc/c/a/x3/h0;->w0:[Ljava/lang/String;

    iget p3, p0, Lc/c/a/x3/h0;->X:I

    aget-object p2, p2, p3

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Lc/c/a/x3/h0;->o0:Landroid/widget/TextView;

    iget-object p2, p0, Lc/c/a/x3/h0;->x0:[Ljava/lang/String;

    iget p3, p0, Lc/c/a/x3/h0;->Y:I

    aget-object p2, p2, p3

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Lc/c/a/x3/h0;->p0:Landroid/widget/TextView;

    iget-object p2, p0, Lc/c/a/x3/h0;->y0:[Ljava/lang/String;

    iget p3, p0, Lc/c/a/x3/h0;->Z:I

    aget-object p2, p2, p3

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Lc/c/a/x3/h0;->q0:Landroid/widget/TextView;

    iget-object p2, p0, Lc/c/a/x3/h0;->z0:[Ljava/lang/String;

    iget p3, p0, Lc/c/a/x3/h0;->a0:I

    aget-object p2, p2, p3

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p2, 0x7f090149

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    iget-object p1, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p2, 0x7f0901d0

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iget-object p1, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p2, 0x7f090063

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    new-instance p2, Lc/c/a/x3/u;

    invoke-direct {p2, p0}, Lc/c/a/x3/u;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {p1, p2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p2, 0x7f090140

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/h0;->g0:Landroid/view/View;

    new-instance p2, Lc/c/a/x3/w;

    invoke-direct {p2, p0}, Lc/c/a/x3/w;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p2, 0x7f09013c

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/h0;->h0:Landroid/view/View;

    new-instance p2, Lc/c/a/x3/r;

    invoke-direct {p2, p0}, Lc/c/a/x3/r;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p2, 0x7f090142

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/h0;->i0:Landroid/view/View;

    new-instance p2, Lc/c/a/x3/b0;

    invoke-direct {p2, p0}, Lc/c/a/x3/b0;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p2, 0x7f09013f

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/h0;->l0:Landroid/view/View;

    new-instance p2, Lc/c/a/x3/c0;

    invoke-direct {p2, p0}, Lc/c/a/x3/c0;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p2, 0x7f09013d

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/h0;->j0:Landroid/view/View;

    new-instance p2, Lc/c/a/x3/n;

    invoke-direct {p2, p0}, Lc/c/a/x3/n;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p2, 0x7f090141

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/h0;->k0:Landroid/view/View;

    new-instance p2, Lc/c/a/x3/x;

    invoke-direct {p2, p0}, Lc/c/a/x3/x;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    const p2, 0x7f09013e

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/h0;->m0:Landroid/view/View;

    new-instance p2, Lc/c/a/x3/q;

    invoke-direct {p2, p0}, Lc/c/a/x3/q;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lc/c/a/x3/h0;->t0:Landroid/widget/CheckBox;

    invoke-virtual {p1}, Landroid/widget/CheckBox;->isChecked()Z

    move-result p1

    invoke-virtual {p0, p1}, Lc/c/a/x3/h0;->J0(Z)V

    invoke-virtual {p0}, Lc/c/a/x3/g0;->H0()V

    .line 1
    new-instance p1, Ljava/lang/Thread;

    new-instance p2, Lc/c/a/x3/o;

    invoke-direct {p2, p0}, Lc/c/a/x3/o;-><init>(Lc/c/a/x3/h0;)V

    invoke-direct {p1, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 2
    iget-object p1, p0, Lc/c/a/x3/h0;->f0:Landroid/view/View;

    return-object p1
.end method

.method public Y(Landroid/view/MenuItem;)Z
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NonConstantResourceId"
        }
    .end annotation

    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    const v1, 0x7f090170

    if-ne v0, v1, :cond_0

    new-instance v0, Lc/c/a/a4/h;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    const v1, 0x7f110131

    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/h;->e(Ljava/lang/String;)V

    const v1, 0x7f1100f3

    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/h;->a(Ljava/lang/CharSequence;)V

    const v1, 0x7f110041

    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/h;->c(Ljava/lang/String;)V

    .line 1
    iget-object v0, v0, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 2
    :cond_0
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    const v1, 0x7f090171

    if-ne v0, v1, :cond_1

    new-instance v0, Lb/b/c/i$a;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lb/b/c/i$a;-><init>(Landroid/content/Context;)V

    const v1, 0x7f110021

    invoke-virtual {v0, v1}, Lb/b/c/i$a;->f(I)Lb/b/c/i$a;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    const v2, 0x7f0c0061

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    const v2, 0x7f09007e

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/CheckBox;

    iget-boolean v4, p0, Lc/c/a/x3/h0;->u0:Z

    invoke-virtual {v2, v4}, Landroid/widget/CheckBox;->setChecked(Z)V

    new-instance v4, Lc/c/a/x3/t;

    invoke-direct {v4, p0}, Lc/c/a/x3/t;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {v2, v4}, Landroid/widget/CheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    const v2, 0x7f09007f

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/CheckBox;

    iget-boolean v4, p0, Lc/c/a/x3/h0;->v0:Z

    invoke-virtual {v2, v4}, Landroid/widget/CheckBox;->setChecked(Z)V

    new-instance v4, Lc/c/a/x3/d0;

    invoke-direct {v4, p0}, Lc/c/a/x3/d0;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {v2, v4}, Landroid/widget/CheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 3
    iget-object v2, v0, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v1, v2, Landroidx/appcompat/app/AlertController$b;->o:Landroid/view/View;

    const v1, 0x7f1100bf

    .line 4
    iget-object v4, v2, Landroidx/appcompat/app/AlertController$b;->a:Landroid/content/Context;

    invoke-virtual {v4, v1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object v1

    iput-object v1, v2, Landroidx/appcompat/app/AlertController$b;->g:Ljava/lang/CharSequence;

    iget-object v1, v0, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v3, v1, Landroidx/appcompat/app/AlertController$b;->h:Landroid/content/DialogInterface$OnClickListener;

    .line 5
    invoke-virtual {v0}, Lb/b/c/i$a;->a()Lb/b/c/i;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    :cond_1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v0

    const v1, 0x7f09016f

    const/4 v2, 0x1

    if-ne v0, v1, :cond_3

    iget v0, p0, Lc/c/a/x3/h0;->d0:I

    if-nez v0, :cond_2

    return v2

    :cond_2
    const/16 v1, 0x15

    if-lt v0, v1, :cond_3

    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result v0

    xor-int/2addr v0, v2

    invoke-virtual {p0, v0}, Lc/c/a/x3/h0;->J0(Z)V

    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    move-result v0

    xor-int/2addr v0, v2

    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    :cond_3
    return v2
.end method
