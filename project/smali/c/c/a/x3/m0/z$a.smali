.class public Lc/c/a/x3/m0/z$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/x3/m0/z;->H0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lc/c/a/x3/m0/z;


# direct methods
.method public constructor <init>(Lc/c/a/x3/m0/z;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/x3/m0/z$a;->a:Lc/c/a/x3/m0/z;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v8, v0, Lc/c/a/x3/m0/z$a;->a:Lc/c/a/x3/m0/z;

    .line 1
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    iget-object v3, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v8, Lc/c/a/x3/m0/z;->b0:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    const-string v9, "\n"

    const/4 v10, 0x0

    const/4 v3, 0x1

    if-eqz v2, :cond_3

    iget-boolean v2, v8, Lc/c/a/x3/m0/z;->s0:Z

    const v4, 0x7f1100c5

    if-eqz v2, :cond_0

    iget-object v2, v8, Lc/c/a/x3/m0/z;->B0:Ljava/util/List;

    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/c/a/x3/m0/y;

    invoke-virtual {v8, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v2, Lc/c/a/x3/m0/y;->c:Ljava/lang/String;

    iget-object v2, v8, Lc/c/a/x3/m0/z;->C0:Lc/c/a/x3/m0/x;

    .line 2
    iget-object v2, v2, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    .line 3
    :cond_0
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    const/4 v5, 0x0

    :goto_0
    array-length v6, v2

    if-ge v5, v6, :cond_2

    if-lez v5, :cond_1

    aget-object v6, v2, v5

    iget-object v7, v8, Lc/c/a/x3/m0/z;->b0:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_1

    add-int/lit8 v6, v5, -0x1

    aget-object v6, v2, v6

    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    const-string v7, "\\d{2,}"

    invoke-virtual {v6, v7}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_1

    iput-boolean v3, v8, Lc/c/a/x3/m0/z;->r0:Z

    iget-boolean v6, v8, Lc/c/a/x3/m0/z;->s0:Z

    if-eqz v6, :cond_1

    iput-boolean v10, v8, Lc/c/a/x3/m0/z;->q0:Z

    iget-object v6, v8, Lc/c/a/x3/m0/z;->B0:Ljava/util/List;

    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc/c/a/x3/m0/y;

    iput-boolean v3, v6, Lc/c/a/x3/m0/y;->e:Z

    iput-boolean v3, v8, Lc/c/a/x3/m0/z;->q0:Z

    invoke-virtual {v8, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v7

    iput-object v7, v6, Lc/c/a/x3/m0/y;->c:Ljava/lang/String;

    iget-object v6, v8, Lc/c/a/x3/m0/z;->C0:Lc/c/a/x3/m0/x;

    .line 4
    iget-object v6, v6, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {v6}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    :cond_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    .line 5
    :cond_2
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    iget-object v4, v8, Lc/c/a/x3/m0/z;->b0:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->lastIndexOf(Ljava/lang/String;)I

    move-result v4

    iget-object v5, v8, Lc/c/a/x3/m0/z;->b0:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    add-int/2addr v5, v4

    invoke-virtual {v2, v10, v5}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_3
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v4, v8, Lc/c/a/x3/m0/z;->c0:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_6

    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v8, Lc/c/a/x3/m0/z;->Y:Ljava/lang/String;

    .line 6
    iget-object v4, v8, Lc/c/a/x3/m0/z;->x0:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_4
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lc/c/a/x3/m0/z$b;

    iget-object v6, v5, Lc/c/a/x3/m0/z$b;->c:Ljava/lang/String;

    invoke-virtual {v2, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_4

    iget-object v6, v8, Lc/c/a/x3/m0/z;->y0:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 7
    :cond_5
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v4

    invoke-virtual {v2, v10, v4}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_6
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v4, v8, Lc/c/a/x3/m0/z;->d0:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_8

    iget-object v2, v8, Lc/c/a/x3/m0/z;->u0:Lc/c/a/a4/k;

    .line 8
    iget-object v2, v2, Lc/c/a/a4/k;->a:Lb/b/c/i;

    invoke-virtual {v2}, Landroid/app/Dialog;->dismiss()V

    .line 9
    new-instance v2, Ljava/io/File;

    iget-object v4, v8, Lc/c/a/x3/m0/z;->X:Ljava/lang/String;

    invoke-direct {v2, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_7

    .line 10
    new-instance v2, Lc/c/a/a4/h;

    invoke-virtual {v8}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v4

    invoke-direct {v2, v4}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    const v4, 0x7f1100c8

    invoke-virtual {v8, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Lc/c/a/a4/h;->e(Ljava/lang/String;)V

    const v4, 0x7f110035

    invoke-virtual {v8, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    .line 11
    iget-object v5, v2, Lc/c/a/a4/h;->g:Landroid/widget/Button;

    invoke-virtual {v5, v10}, Landroid/widget/Button;->setVisibility(I)V

    iget-object v5, v2, Lc/c/a/a4/h;->g:Landroid/widget/Button;

    invoke-virtual {v5, v4}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    iget-object v4, v2, Lc/c/a/a4/h;->g:Landroid/widget/Button;

    new-instance v5, Lc/c/a/a4/i;

    invoke-direct {v5, v2}, Lc/c/a/a4/i;-><init>(Lc/c/a/a4/h;)V

    invoke-virtual {v4, v5}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v4, 0x7f1100fd

    .line 12
    invoke-virtual {v8, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Lc/c/a/a4/h;->b(Ljava/lang/String;)V

    iget-object v4, v2, Lc/c/a/a4/h;->f:Landroid/widget/Button;

    new-instance v5, Lc/c/a/x3/m0/l;

    invoke-direct {v5, v8, v2}, Lc/c/a/x3/m0/l;-><init>(Lc/c/a/x3/m0/z;Lc/c/a/a4/h;)V

    invoke-virtual {v4, v5}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v4, 0x7f1100c2

    invoke-virtual {v8, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Lc/c/a/a4/h;->c(Ljava/lang/String;)V

    iget-object v4, v2, Lc/c/a/a4/h;->e:Landroid/widget/Button;

    new-instance v5, Lc/c/a/x3/m0/k;

    invoke-direct {v5, v8, v2}, Lc/c/a/x3/m0/k;-><init>(Lc/c/a/x3/m0/z;Lc/c/a/a4/h;)V

    invoke-virtual {v4, v5}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 13
    iget-object v2, v2, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {v2}, Landroid/app/Dialog;->show()V

    .line 14
    :cond_7
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v4

    invoke-virtual {v2, v10, v4}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_8
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v4, v8, Lc/c/a/x3/m0/z;->e0:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    const/4 v4, 0x2

    if-eqz v2, :cond_a

    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    array-length v5, v2

    sub-int/2addr v5, v4

    aget-object v5, v2, v5

    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v5

    const-string v6, ".+:.+"

    invoke-virtual {v5, v6}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_9

    array-length v5, v2

    sub-int/2addr v5, v4

    aget-object v2, v2, v5

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    const-string v5, ":"

    invoke-virtual {v2, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    aget-object v2, v2, v3

    goto :goto_2

    :cond_9
    invoke-virtual {v8}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    const v5, 0x7f110061

    invoke-virtual {v8, v5}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v5

    invoke-static {v2, v5}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    :goto_2
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v5

    invoke-virtual {v2, v10, v5}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_a
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v5, v8, Lc/c/a/x3/m0/z;->h0:Ljava/lang/String;

    invoke-virtual {v2, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    const-string v11, ""

    if-eqz v2, :cond_e

    iget-object v2, v8, Lc/c/a/x3/m0/z;->w0:Lc/c/a/a4/k;

    if-eqz v2, :cond_b

    .line 15
    iget-object v2, v2, Lc/c/a/a4/k;->a:Lb/b/c/i;

    invoke-virtual {v2}, Landroid/app/Dialog;->dismiss()V

    .line 16
    :cond_b
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    const/4 v5, 0x3

    new-array v6, v5, [F

    fill-array-data v6, :array_0

    array-length v7, v2

    const/4 v12, 0x0

    const/4 v13, 0x0

    :goto_3
    if-ge v12, v7, :cond_d

    aget-object v14, v2, v12

    if-ge v13, v5, :cond_c

    :try_start_0
    invoke-virtual {v14}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v14

    invoke-static {v14}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v14

    aput v14, v6, v13
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v13, v13, 0x1

    :catch_0
    :cond_c
    add-int/lit8 v12, v12, 0x1

    goto :goto_3

    .line 17
    :cond_d
    new-instance v2, Lb/b/c/i$a;

    invoke-virtual {v8}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v5

    invoke-direct {v2, v5}, Lb/b/c/i$a;-><init>(Landroid/content/Context;)V

    invoke-virtual {v2}, Lb/b/c/i$a;->a()Lb/b/c/i;

    move-result-object v12

    invoke-virtual {v12}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v2

    const v5, 0x7f0600d7

    invoke-virtual {v2, v5}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    invoke-virtual {v8}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    const v5, 0x7f0c0036

    const/4 v7, 0x0

    invoke-static {v2, v5, v7}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v13

    const v2, 0x7f09029d

    invoke-virtual {v13, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Landroid/widget/EditText;

    invoke-static {v11}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    aget v7, v6, v10

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    const v2, 0x7f090257

    invoke-virtual {v13, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Landroid/widget/EditText;

    invoke-static {v11}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    aget v14, v6, v3

    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v7, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    const v2, 0x7f090052

    invoke-virtual {v13, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    move-object v14, v2

    check-cast v14, Landroid/widget/EditText;

    invoke-static {v11}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    aget v15, v6, v4

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v14, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    const v2, 0x7f0901f1

    invoke-virtual {v13, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/SeekBar;

    aget v15, v6, v10

    const/high16 v16, 0x41a00000    # 20.0f

    mul-float v15, v15, v16

    float-to-int v15, v15

    invoke-virtual {v2, v15}, Landroid/widget/SeekBar;->setProgress(I)V

    new-instance v15, Lc/c/a/x3/m0/a0;

    invoke-direct {v15, v8, v5}, Lc/c/a/x3/m0/a0;-><init>(Lc/c/a/x3/m0/z;Landroid/widget/EditText;)V

    invoke-virtual {v2, v15}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    const v2, 0x7f0901f0

    invoke-virtual {v13, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/SeekBar;

    aget v3, v6, v3

    mul-float v3, v3, v16

    float-to-int v3, v3

    invoke-virtual {v2, v3}, Landroid/widget/SeekBar;->setProgress(I)V

    new-instance v3, Lc/c/a/x3/m0/b0;

    invoke-direct {v3, v8, v7}, Lc/c/a/x3/m0/b0;-><init>(Lc/c/a/x3/m0/z;Landroid/widget/EditText;)V

    invoke-virtual {v2, v3}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    const v2, 0x7f0901ef

    invoke-virtual {v13, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/SeekBar;

    aget v3, v6, v4

    mul-float v3, v3, v16

    float-to-int v3, v3

    invoke-virtual {v2, v3}, Landroid/widget/SeekBar;->setProgress(I)V

    new-instance v3, Lc/c/a/x3/m0/c0;

    invoke-direct {v3, v8, v14}, Lc/c/a/x3/m0/c0;-><init>(Lc/c/a/x3/m0/z;Landroid/widget/EditText;)V

    invoke-virtual {v2, v3}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    const v2, 0x7f09017f

    invoke-virtual {v13, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Landroid/widget/Button;

    new-instance v6, Lc/c/a/x3/m0/d0;

    move-object v2, v6

    move-object v3, v8

    move-object v4, v5

    move-object v5, v7

    move-object v7, v6

    move-object v6, v14

    move-object v14, v7

    move-object v7, v12

    invoke-direct/range {v2 .. v7}, Lc/c/a/x3/m0/d0;-><init>(Lc/c/a/x3/m0/z;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Lb/b/c/i;)V

    invoke-virtual {v15, v14}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v2, 0x7f09017c

    invoke-virtual {v13, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    new-instance v3, Lc/c/a/x3/m0/e0;

    invoke-direct {v3, v8, v12}, Lc/c/a/x3/m0/e0;-><init>(Lc/c/a/x3/m0/z;Lb/b/c/i;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    iget-object v2, v12, Lb/b/c/i;->d:Landroidx/appcompat/app/AlertController;

    .line 19
    iput-object v13, v2, Landroidx/appcompat/app/AlertController;->h:Landroid/view/View;

    iput v10, v2, Landroidx/appcompat/app/AlertController;->i:I

    iput-boolean v10, v2, Landroidx/appcompat/app/AlertController;->n:Z

    .line 20
    invoke-virtual {v12}, Landroid/app/Dialog;->show()V

    .line 21
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    invoke-virtual {v2, v10, v3}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_e
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v8, Lc/c/a/x3/m0/z;->m0:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_13

    iget-object v2, v8, Lc/c/a/x3/m0/z;->w0:Lc/c/a/a4/k;

    if-eqz v2, :cond_f

    .line 22
    iget-object v2, v2, Lc/c/a/a4/k;->a:Lb/b/c/i;

    invoke-virtual {v2}, Landroid/app/Dialog;->dismiss()V

    .line 23
    :cond_f
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    array-length v3, v2

    add-int/lit8 v3, v3, -0x2

    invoke-static {v10, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    aget-object v2, v2, v3

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    const-string v3, "device_default"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    const-string v5, "disabled"

    const-string v6, "enabled"

    if-nez v4, :cond_11

    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_11

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_10

    goto :goto_4

    :cond_10
    invoke-virtual {v8}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v2

    const-string v3, "\u8be5\u8bbe\u5907\u53ef\u80fd\u4e0d\u652f\u6301\u5893\u7891\u6a21\u5f0f"

    invoke-static {v2, v3}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    goto :goto_5

    .line 24
    :cond_11
    :goto_4
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_12

    const/4 v4, 0x2

    :cond_12
    new-instance v2, Lb/b/c/i$a;

    invoke-virtual {v8}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v7

    invoke-direct {v2, v7}, Lb/b/c/i$a;-><init>(Landroid/content/Context;)V

    const-string v7, "\u8bbe\u5907\u9ed8\u8ba4\u8bbe\u7f6e"

    const-string v12, "\u5df2\u542f\u7528"

    const-string v13, "\u5df2\u7981\u7528"

    filled-new-array {v7, v12, v13}, [Ljava/lang/String;

    move-result-object v7

    filled-new-array {v3, v6, v5}, [Ljava/lang/String;

    move-result-object v3

    new-instance v5, Lc/c/a/x3/m0/q;

    invoke-direct {v5, v8, v4, v3, v7}, Lc/c/a/x3/m0/q;-><init>(Lc/c/a/x3/m0/z;I[Ljava/lang/String;[Ljava/lang/String;)V

    .line 25
    iget-object v3, v2, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v7, v3, Landroidx/appcompat/app/AlertController$b;->l:[Ljava/lang/CharSequence;

    iput-object v5, v3, Landroidx/appcompat/app/AlertController$b;->n:Landroid/content/DialogInterface$OnClickListener;

    iput v4, v3, Landroidx/appcompat/app/AlertController$b;->s:I

    const/4 v4, 0x1

    iput-boolean v4, v3, Landroidx/appcompat/app/AlertController$b;->r:Z

    const-string v4, "\u6682\u505c\u6267\u884c\u7f13\u5b58\u7684\u5e94\u7528"

    .line 26
    iput-object v4, v3, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    .line 27
    invoke-virtual {v2}, Lb/b/c/i$a;->a()Lb/b/c/i;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/Dialog;->show()V

    .line 28
    :goto_5
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    invoke-virtual {v2, v10, v3}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_13
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v8, Lc/c/a/x3/m0/z;->j0:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_18

    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    array-length v3, v2

    const/4 v4, 0x0

    move-object v5, v11

    move-object v6, v5

    :goto_6
    if-ge v4, v3, :cond_16

    aget-object v7, v2, v4

    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v12

    const-string v13, "Physical size:.+"

    invoke-virtual {v12, v13}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v12

    const-string v13, "\u5f53\u524d\u5206\u8fa8\u7387"

    if-eqz v12, :cond_14

    const-string v5, "Physical size"

    invoke-virtual {v7, v5, v13}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v5

    goto :goto_7

    :cond_14
    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v12

    const-string v14, "Override size:.+"

    invoke-virtual {v12, v14}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_15

    invoke-static {v9}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v12, "Override size"

    invoke-virtual {v7, v12, v13}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v7, "\u7269\u7406\u5206\u8fa8\u7387"

    invoke-virtual {v5, v13, v7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v5

    :cond_15
    :goto_7
    add-int/lit8 v4, v4, 0x1

    goto :goto_6

    :cond_16
    iget-object v2, v8, Lc/c/a/x3/m0/z;->v0:Lc/c/a/a4/e;

    if-eqz v2, :cond_17

    iget-object v2, v2, Lc/c/a/a4/e;->d:Landroid/widget/TextView;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_17
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    invoke-virtual {v2, v10, v3}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_18
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v8, Lc/c/a/x3/m0/z;->i0:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    const-string v3, "\u64cd\u4f5c\u5b8c\u6210"

    if-eqz v2, :cond_19

    invoke-virtual {v8}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    invoke-static {v2, v3}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v4

    invoke-virtual {v2, v10, v4}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_19
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v4, v8, Lc/c/a/x3/m0/z;->k0:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1a

    invoke-virtual {v8}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    invoke-static {v2, v3}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v4

    invoke-virtual {v2, v10, v4}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_1a
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v4, v8, Lc/c/a/x3/m0/z;->l0:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1b

    invoke-virtual {v8}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    invoke-static {v2, v3}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    invoke-virtual {v2, v10, v3}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_1b
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v8, Lc/c/a/x3/m0/z;->n0:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1c

    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    invoke-virtual {v2, v10, v3}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_1c
    iget-object v2, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v8, Lc/c/a/x3/m0/z;->f0:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1d

    const/4 v2, 0x1

    iput-boolean v2, v8, Lc/c/a/x3/m0/z;->o0:Z

    :cond_1d
    iget-boolean v2, v8, Lc/c/a/x3/m0/z;->o0:Z

    if-eqz v2, :cond_1e

    iget-object v2, v8, Lc/c/a/x3/m0/z;->t0:Landroid/widget/TextView;

    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v3, v8, Lc/c/a/x3/m0/z;->f0:Ljava/lang/String;

    invoke-virtual {v1, v3, v11}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v1

    iget-object v3, v8, Lc/c/a/x3/m0/z;->g0:Ljava/lang/String;

    invoke-virtual {v1, v3, v11}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Landroid/widget/TextView;->append(Ljava/lang/CharSequence;)V

    iget-object v1, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v8, Lc/c/a/x3/m0/z;->g0:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1e

    iput-boolean v10, v8, Lc/c/a/x3/m0/z;->o0:Z

    iget-object v1, v8, Lc/c/a/x3/m0/z;->a0:Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    invoke-virtual {v1, v10, v2}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_1e
    return v10

    nop

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data
.end method
