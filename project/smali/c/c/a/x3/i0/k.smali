.class public final synthetic Lc/c/a/x3/i0/k;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/c/a/a4/c$a;


# instance fields
.field public final synthetic a:Lc/c/a/x3/i0/q;

.field public final synthetic b:Lc/c/a/x3/i0/u;

.field public final synthetic c:Lc/c/a/a4/g;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/i0/q;Lc/c/a/x3/i0/u;Lc/c/a/a4/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/i0/k;->a:Lc/c/a/x3/i0/q;

    iput-object p2, p0, Lc/c/a/x3/i0/k;->b:Lc/c/a/x3/i0/u;

    iput-object p3, p0, Lc/c/a/x3/i0/k;->c:Lc/c/a/a4/g;

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 14

    iget-object v0, p0, Lc/c/a/x3/i0/k;->a:Lc/c/a/x3/i0/q;

    iget-object v1, p0, Lc/c/a/x3/i0/k;->b:Lc/c/a/x3/i0/u;

    iget-object v2, p0, Lc/c/a/x3/i0/k;->c:Lc/c/a/a4/g;

    .line 1
    iput-object v1, v0, Lc/c/a/x3/i0/q;->l0:Lc/c/a/x3/i0/u;

    const v3, 0x7f1100bf

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz p1, :cond_8

    if-eq p1, v6, :cond_7

    const/4 v7, 0x2

    if-eq p1, v7, :cond_4

    const/4 v8, 0x3

    const v9, 0x7f110035

    if-eq p1, v8, :cond_2

    const/4 v4, 0x4

    if-eq p1, v4, :cond_1

    const/4 v3, 0x5

    if-eq p1, v3, :cond_0

    goto/16 :goto_5

    :cond_0
    iget-object p1, v0, Lc/c/a/x3/i0/q;->v0:[Ljava/lang/String;

    iget-object v3, v1, Lc/c/a/x3/i0/u;->a:Ljava/lang/String;

    aput-object v3, p1, v5

    iget-object v1, v1, Lc/c/a/x3/i0/u;->c:Ljava/lang/String;

    aput-object v1, p1, v6

    new-instance p1, Landroid/content/Intent;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    const-class v3, Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-direct {p1, v1, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "picker_mode"

    invoke-virtual {p1, v1, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    invoke-virtual {v0, p1, v7}, Landroidx/fragment/app/Fragment;->F0(Landroid/content/Intent;I)V

    goto/16 :goto_5

    .line 2
    :cond_1
    new-instance p1, Lc/c/a/a4/h;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v4

    invoke-direct {p1, v4}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    const v4, 0x7f110126

    invoke-virtual {v0, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lc/c/a/a4/h;->e(Ljava/lang/String;)V

    const v4, 0x7f11004f

    invoke-virtual {v0, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lc/c/a/a4/h;->a(Ljava/lang/CharSequence;)V

    invoke-virtual {v0, v9}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lc/c/a/a4/h;->b(Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Lc/c/a/a4/h;->c(Ljava/lang/String;)V

    iget-object v3, p1, Lc/c/a/a4/h;->e:Landroid/widget/Button;

    new-instance v4, Lc/c/a/x3/i0/t;

    invoke-direct {v4, v0, v1, p1}, Lc/c/a/x3/i0/t;-><init>(Lc/c/a/x3/i0/q;Lc/c/a/x3/i0/u;Lc/c/a/a4/h;)V

    invoke-virtual {v3, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 3
    iget-object p1, p1, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    goto/16 :goto_5

    .line 4
    :cond_2
    new-instance p1, Lc/c/a/a4/h;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v3

    invoke-direct {p1, v3}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    iget-boolean v3, v1, Lc/c/a/x3/i0/u;->g:Z

    if-eqz v3, :cond_3

    const-string v3, "\u8be5\u5e94\u7528\u4e3a\u7cfb\u7edf\u5e94\u7528\uff0c\u8bf7\u8c28\u614e\u5378\u8f7d"

    goto :goto_0

    :cond_3
    const v3, 0x7f110129

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    :goto_0
    invoke-virtual {p1, v3}, Lc/c/a/a4/h;->e(Ljava/lang/String;)V

    const v3, 0x7f110086

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    .line 5
    iget-object v6, p1, Lc/c/a/a4/h;->d:Landroid/widget/CheckBox;

    invoke-virtual {v6, v5}, Landroid/widget/CheckBox;->setVisibility(I)V

    iget-object v6, p1, Lc/c/a/a4/h;->d:Landroid/widget/CheckBox;

    invoke-virtual {v6, v3}, Landroid/widget/CheckBox;->setText(Ljava/lang/CharSequence;)V

    iget-object v3, p1, Lc/c/a/a4/h;->d:Landroid/widget/CheckBox;

    invoke-virtual {v3, v5}, Landroid/widget/CheckBox;->setChecked(Z)V

    iget-object v3, p1, Lc/c/a/a4/h;->d:Landroid/widget/CheckBox;

    invoke-virtual {v3, v4}, Landroid/widget/CheckBox;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 6
    invoke-virtual {v0, v9}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Lc/c/a/a4/h;->b(Ljava/lang/String;)V

    const v3, 0x7f110135

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Lc/c/a/a4/h;->c(Ljava/lang/String;)V

    iget-object v3, p1, Lc/c/a/a4/h;->e:Landroid/widget/Button;

    new-instance v4, Lc/c/a/x3/i0/s;

    invoke-direct {v4, v0, p1, v1}, Lc/c/a/x3/i0/s;-><init>(Lc/c/a/x3/i0/q;Lc/c/a/a4/h;Lc/c/a/x3/i0/u;)V

    invoke-virtual {v3, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 7
    iget-object p1, p1, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    goto/16 :goto_5

    .line 8
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f110125

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v3, v1, Lc/c/a/x3/i0/u;->f:Z

    if-eqz v3, :cond_5

    const v3, 0x7f110059

    goto :goto_1

    :cond_5
    const v3, 0x7f110063

    :goto_1
    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v3, 0x7f11012f

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-boolean v3, v1, Lc/c/a/x3/i0/u;->f:Z

    if-eqz v3, :cond_6

    iget-boolean v3, v1, Lc/c/a/x3/i0/u;->g:Z

    if-eqz v3, :cond_6

    const v3, 0x7f11002a

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    :cond_6
    new-instance v3, Lc/c/a/x3/i0/r;

    invoke-direct {v3, v0, v1}, Lc/c/a/x3/i0/r;-><init>(Lc/c/a/x3/i0/q;Lc/c/a/x3/i0/u;)V

    invoke-virtual {v0, p1, v4, v3}, Lc/c/a/x3/i0/q;->L0(Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    goto/16 :goto_5

    :cond_7
    iget-object p1, v0, Lc/c/a/x3/i0/q;->j0:Lc/c/a/r3;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, v0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "shell am start -n "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v1, Lc/c/a/x3/i0/u;->c:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "/"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, Lc/c/a/x3/i0/u;->h:Ljava/lang/String;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " 2>&1;echo $?"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, v0, Lc/c/a/x3/i0/q;->m0:Ljava/lang/String;

    invoke-static {v3, v0, p1}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    goto/16 :goto_5

    .line 9
    :cond_8
    new-instance p1, Lc/c/a/a4/g;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v7

    invoke-direct {p1, v7, v6}, Lc/c/a/a4/g;-><init>(Landroid/content/Context;Z)V

    iget-object v7, v1, Lc/c/a/x3/i0/u;->p:Ljava/io/File;

    const v8, 0x7f08005c

    invoke-virtual {p1, v7, v8}, Lc/c/a/a4/g;->d(Ljava/io/File;I)V

    iget-object v7, v1, Lc/c/a/x3/i0/u;->d:Ljava/lang/String;

    invoke-virtual {p1, v7}, Lc/c/a/a4/g;->f(Ljava/lang/String;)V

    const v7, 0x7f1100cb

    invoke-virtual {v0, v7}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v7

    iget-object v8, v1, Lc/c/a/x3/i0/u;->c:Ljava/lang/String;

    invoke-virtual {p1, v7, v8}, Lc/c/a/a4/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    const v7, 0x7f1100dc

    invoke-virtual {v0, v7}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v7

    iget-wide v8, v1, Lc/c/a/x3/i0/u;->b:J

    const-wide/32 v10, 0x40000000

    const-string v12, "%.2f"

    cmp-long v13, v8, v10

    if-ltz v13, :cond_9

    .line 10
    :try_start_0
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    new-array v6, v6, [Ljava/lang/Object;

    long-to-float v8, v8

    const/high16 v9, 0x4e800000

    div-float/2addr v8, v9

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    aput-object v8, v6, v5

    invoke-static {v12, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " GB"

    goto :goto_2

    :catch_0
    nop

    goto :goto_3

    :cond_9
    const-wide/32 v10, 0x100000

    cmp-long v13, v8, v10

    if-ltz v13, :cond_a

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    new-array v6, v6, [Ljava/lang/Object;

    long-to-float v8, v8

    const/high16 v9, 0x49800000    # 1048576.0f

    div-float/2addr v8, v9

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    aput-object v8, v6, v5

    invoke-static {v12, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " MB"

    goto :goto_2

    :cond_a
    const-wide/16 v10, 0x400

    cmp-long v13, v8, v10

    if-ltz v13, :cond_b

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    new-array v6, v6, [Ljava/lang/Object;

    long-to-float v8, v8

    const/high16 v9, 0x44800000    # 1024.0f

    div-float/2addr v8, v9

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    aput-object v8, v6, v5

    invoke-static {v12, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " KB"

    goto :goto_2

    :cond_b
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "%.0f"

    new-array v6, v6, [Ljava/lang/Object;

    long-to-float v8, v8

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    aput-object v8, v6, v5

    invoke-static {v11, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " B"

    :goto_2
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    :goto_3
    invoke-virtual {p1, v7, v4}, Lc/c/a/a4/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    const v4, 0x7f1100dd

    invoke-virtual {v0, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    iget-object v6, v1, Lc/c/a/x3/i0/u;->i:Ljava/lang/String;

    invoke-virtual {p1, v4, v6}, Lc/c/a/a4/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    const v4, 0x7f11012b

    invoke-virtual {v0, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    iget-boolean v6, v1, Lc/c/a/x3/i0/u;->g:Z

    if-eqz v6, :cond_c

    const v6, 0x7f110146

    goto :goto_4

    :cond_c
    const v6, 0x7f1100b7

    :goto_4
    invoke-virtual {v0, v6}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p1, v4, v6}, Lc/c/a/a4/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    const v4, 0x7f11008d

    invoke-virtual {v0, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    iget v6, v1, Lc/c/a/x3/i0/u;->j:I

    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p1, v4, v6}, Lc/c/a/a4/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    const v4, 0x7f11012d

    invoke-virtual {v0, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    iget v6, v1, Lc/c/a/x3/i0/u;->k:I

    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p1, v4, v6}, Lc/c/a/a4/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    const v4, 0x7f110073

    invoke-virtual {v0, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    new-instance v6, Ljava/text/SimpleDateFormat;

    invoke-direct {v6}, Ljava/text/SimpleDateFormat;-><init>()V

    new-instance v7, Ljava/util/Date;

    iget-wide v8, v1, Lc/c/a/x3/i0/u;->l:J

    invoke-direct {v7, v8, v9}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v6, v7}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p1, v4, v6}, Lc/c/a/a4/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    const v4, 0x7f110087

    invoke-virtual {v0, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    new-instance v6, Ljava/text/SimpleDateFormat;

    invoke-direct {v6}, Ljava/text/SimpleDateFormat;-><init>()V

    new-instance v7, Ljava/util/Date;

    iget-wide v8, v1, Lc/c/a/x3/i0/u;->m:J

    invoke-direct {v7, v8, v9}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v6, v7}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p1, v4, v6}, Lc/c/a/a4/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    const v4, 0x7f11008c

    invoke-virtual {v0, v4}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v4

    iget-object v1, v1, Lc/c/a/x3/i0/u;->h:Ljava/lang/String;

    invoke-virtual {p1, v4, v1}, Lc/c/a/a4/g;->a(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v0

    .line 12
    iget-object v1, p1, Lc/c/a/a4/g;->g:Landroid/widget/Button;

    invoke-virtual {v1, v5}, Landroid/widget/Button;->setVisibility(I)V

    iget-object v1, p1, Lc/c/a/a4/g;->g:Landroid/widget/Button;

    invoke-virtual {v1, v0}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lc/c/a/a4/g;->g:Landroid/widget/Button;

    new-instance v1, Lc/c/a/a4/f;

    invoke-direct {v1, p1}, Lc/c/a/a4/f;-><init>(Lc/c/a/a4/g;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 13
    invoke-virtual {p1}, Lc/c/a/a4/g;->g()V

    .line 14
    :goto_5
    iget-object p1, v2, Lc/c/a/a4/g;->b:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
