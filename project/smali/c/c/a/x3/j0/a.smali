.class public final synthetic Lc/c/a/x3/j0/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Lc/c/a/x3/j0/d;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/j0/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/j0/a;->a:Lc/c/a/x3/j0/d;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 14

    iget-object v0, p0, Lc/c/a/x3/j0/a;->a:Lc/c/a/x3/j0/d;

    .line 1
    iget-object v1, v0, Lc/c/a/x3/j0/d;->n0:Ljava/lang/StringBuilder;

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, v0, Lc/c/a/x3/j0/d;->n0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lc/c/a/x3/j0/d;->a0:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz p1, :cond_18

    iget-object p1, v0, Lc/c/a/x3/j0/d;->n0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v3, v0, Lc/c/a/x3/j0/d;->X:Ljava/lang/String;

    invoke-virtual {p1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    array-length v3, p1

    const/4 v4, 0x0

    :goto_0
    const-string v5, ""

    if-ge v4, v3, :cond_12

    aget-object v6, p1, v4

    const-string v7, "\n"

    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x0

    :goto_1
    array-length v9, v7

    if-ge v8, v9, :cond_0

    aget-object v9, v7, v8

    invoke-virtual {v9}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v9

    aput-object v9, v7, v8

    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_0
    aget-object v8, v7, v2

    iget-object v9, v0, Lc/c/a/x3/j0/d;->b0:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1

    :try_start_0
    invoke-virtual {v0, v7}, Lc/c/a/x3/j0/d;->N0([Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    nop

    :cond_1
    :goto_2
    aget-object v8, v7, v2

    iget-object v9, v0, Lc/c/a/x3/j0/d;->k0:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    :try_start_1
    invoke-virtual {v0, v7}, Lc/c/a/x3/j0/d;->M0([Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    nop

    :cond_2
    :goto_3
    aget-object v8, v7, v2

    iget-object v9, v0, Lc/c/a/x3/j0/d;->l0:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_3

    :try_start_2
    invoke-virtual {v0, v7}, Lc/c/a/x3/j0/d;->J0([Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_4

    :catch_2
    nop

    :cond_3
    :goto_4
    aget-object v8, v7, v2

    iget-object v9, v0, Lc/c/a/x3/j0/d;->e0:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    const-string v9, "\\s*:\\s*"

    if-eqz v8, :cond_5

    .line 2
    :try_start_3
    array-length v8, v7

    const/4 v10, 0x0

    :goto_5
    if-ge v10, v8, :cond_5

    aget-object v11, v7, v10

    const-string v12, ".+:.+"

    invoke-virtual {v11, v12}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_4

    invoke-virtual {v11, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v12

    aget-object v12, v12, v2

    invoke-virtual {v12}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v11

    aget-object v11, v11, v1

    iget-object v13, v0, Lc/c/a/x3/j0/d;->s0:Ljava/util/Map;

    invoke-interface {v13, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    :cond_4
    add-int/lit8 v10, v10, 0x1

    goto :goto_5

    :catch_3
    nop

    .line 3
    :cond_5
    aget-object v8, v7, v2

    iget-object v10, v0, Lc/c/a/x3/j0/d;->f0:Ljava/lang/String;

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_6

    :try_start_4
    invoke-virtual {v0, v7}, Lc/c/a/x3/j0/d;->O0([Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    goto :goto_6

    :catch_4
    nop

    :cond_6
    :goto_6
    aget-object v8, v7, v2

    iget-object v10, v0, Lc/c/a/x3/j0/d;->m0:Ljava/lang/String;

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_8

    .line 4
    :try_start_5
    array-length v8, v7

    const/4 v10, 0x0

    :goto_7
    if-ge v10, v8, :cond_8

    aget-object v11, v7, v10

    const-string v12, ".+\\s*:\\s*.+"

    invoke-virtual {v11, v12}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_7

    invoke-virtual {v11}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v12

    aget-object v12, v12, v2

    invoke-virtual {v11}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v11

    aget-object v11, v11, v1

    iget-object v13, v0, Lc/c/a/x3/j0/d;->v0:Ljava/util/Map;

    invoke-interface {v13, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    :cond_7
    add-int/lit8 v10, v10, 0x1

    goto :goto_7

    :catch_5
    nop

    .line 5
    :cond_8
    aget-object v8, v7, v2

    iget-object v9, v0, Lc/c/a/x3/j0/d;->d0:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_9

    :try_start_6
    invoke-virtual {v0, v7}, Lc/c/a/x3/j0/d;->K0([Ljava/lang/String;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_6

    goto :goto_8

    :catch_6
    nop

    :cond_9
    :goto_8
    aget-object v8, v7, v2

    iget-object v9, v0, Lc/c/a/x3/j0/d;->c0:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_b

    .line 6
    :try_start_7
    array-length v8, v7

    const/4 v9, 0x0

    :goto_9
    if-ge v9, v8, :cond_b

    aget-object v10, v7, v9

    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v11

    const-string v12, ".+:\\s+.+"

    invoke-virtual {v11, v12}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_a

    const-string v11, ":\\s+"

    invoke-virtual {v10, v11}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v12

    aget-object v12, v12, v2

    invoke-virtual {v10, v11}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v10

    aget-object v10, v10, v1

    iget-object v11, v0, Lc/c/a/x3/j0/d;->q0:Ljava/util/Map;

    invoke-interface {v11, v12, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_7

    :cond_a
    add-int/lit8 v9, v9, 0x1

    goto :goto_9

    :catch_7
    nop

    .line 7
    :cond_b
    aget-object v8, v7, v2

    iget-object v9, v0, Lc/c/a/x3/j0/d;->g0:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_c

    :try_start_8
    invoke-virtual {v0, v7}, Lc/c/a/x3/j0/d;->L0([Ljava/lang/String;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_8

    goto :goto_a

    :catch_8
    nop

    :cond_c
    :goto_a
    aget-object v8, v7, v2

    iget-object v9, v0, Lc/c/a/x3/j0/d;->h0:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_d

    :try_start_9
    invoke-virtual {v0, v7}, Lc/c/a/x3/j0/d;->L0([Ljava/lang/String;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_9

    goto :goto_b

    :catch_9
    nop

    :cond_d
    :goto_b
    aget-object v8, v7, v2

    iget-object v9, v0, Lc/c/a/x3/j0/d;->i0:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_e

    :try_start_a
    invoke-virtual {v0, v7}, Lc/c/a/x3/j0/d;->L0([Ljava/lang/String;)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_a

    goto :goto_c

    :catch_a
    nop

    :cond_e
    :goto_c
    aget-object v8, v7, v2

    iget-object v9, v0, Lc/c/a/x3/j0/d;->j0:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_f

    :try_start_b
    invoke-virtual {v0, v7}, Lc/c/a/x3/j0/d;->L0([Ljava/lang/String;)V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_b

    goto :goto_d

    :catch_b
    nop

    :cond_f
    :goto_d
    iget-object v7, v0, Lc/c/a/x3/j0/d;->a0:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_11

    const-string v7, "Permission denied"

    invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_10

    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v5

    const-string v6, "/sdcard/adbhelper"

    iput-object v6, v5, Lcom/didjdk/adbhelper/MainActivity;->t:Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v6, v0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    const-string v7, "shell mkdir /sdcard/adbhelper;"

    invoke-static {v5, v6, v7}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    :cond_10
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v7, v0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "push "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v8

    invoke-virtual {v8}, Landroid/app/Activity;->getFilesDir()Ljava/io/File;

    move-result-object v8

    invoke-virtual {v8}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, "/scrcpy_server "

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v8

    iget-object v8, v8, Lcom/didjdk/adbhelper/MainActivity;->t:Ljava/lang/String;

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, "/scrcpy_server.apk;"

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v8, v0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v7

    invoke-virtual {v7}, Landroid/app/Activity;->getFilesDir()Ljava/io/File;

    move-result-object v7

    invoke-virtual {v7}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "/server "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v7

    iget-object v7, v7, Lcom/didjdk/adbhelper/MainActivity;->t:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "/adbhelper_server.apk;echo "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v7, v0, Lc/c/a/x3/j0/d;->Z:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    iget-object v7, v0, Lc/c/a/x3/j0/d;->y0:Lc/c/a/r3;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v7, v5}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    :cond_11
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_0

    :cond_12
    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    if-eqz p1, :cond_13

    .line 8
    new-instance v3, Lc/c/a/x3/j0/e$d;

    invoke-direct {v3, p1}, Lc/c/a/x3/j0/e$d;-><init>(Lc/c/a/x3/j0/e;)V

    iput v2, v3, Lc/c/a/x3/j0/e$d;->a:I

    iget-object p1, p1, Lc/c/a/x3/j0/e;->d:Ljava/util/ArrayList;

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    :cond_13
    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    new-instance v3, Lc/c/a/x3/j0/c;

    invoke-direct {v3, v0}, Lc/c/a/x3/j0/c;-><init>(Lc/c/a/x3/j0/d;)V

    const-wide/16 v6, 0x1b8b

    invoke-virtual {p1, v3, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 10
    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f11012a

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Lc/c/a/x3/j0/e;->i(Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f1100ea

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v4, v0, Lc/c/a/x3/j0/d;->o0:Ljava/util/Map;

    const-string v6, "ro.product.name"

    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-static {v4}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v3, v4}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p1

    iget-object v3, v0, Lc/c/a/x3/j0/d;->o0:Ljava/util/Map;

    const-string v4, "ro.boot.serialno"

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3, v5}, Lb/s/m;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p1, Lcom/didjdk/adbhelper/MainActivity;->w:Ljava/lang/String;

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f11010c

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v6, v0, Lc/c/a/x3/j0/d;->o0:Ljava/util/Map;

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-static {v4}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v3, v4}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    iget-object v3, v0, Lc/c/a/x3/j0/d;->o0:Ljava/util/Map;

    const-string v4, "ro.build.version.sdk"

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v6, "API"

    invoke-virtual {p1, v6, v3}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f11010a

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v6, v0, Lc/c/a/x3/j0/d;->o0:Ljava/util/Map;

    const-string v7, "ro.build.version.security_patch"

    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v6}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p1, v3, v6}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    iget-object v3, v0, Lc/c/a/x3/j0/d;->o0:Ljava/util/Map;

    const-string v6, "ro.build.fingerprint"

    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v6, "Fingerprint"

    invoke-virtual {p1, v6, v3}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const-string v3, "CPU"

    invoke-virtual {p1, v3}, Lc/c/a/x3/j0/e;->i(Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f1100e9

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v6, v0, Lc/c/a/x3/j0/d;->r0:Ljava/util/Map;

    const-string v7, "Processor"

    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v6}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p1, v3, v6}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f11004b

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v5}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    iget-object v6, v0, Lc/c/a/x3/j0/d;->r0:Ljava/util/Map;

    const-string v7, "processor"

    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    if-nez v6, :cond_14

    goto :goto_e

    .line 11
    :cond_14
    :try_start_c
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v6
    :try_end_c
    .catch Ljava/lang/NumberFormatException; {:try_start_c .. :try_end_c} :catch_c

    goto :goto_f

    :catch_c
    :goto_e
    const/4 v6, 0x0

    :goto_f
    add-int/2addr v6, v1

    .line 12
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f11001b

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, v0, Lc/c/a/x3/j0/d;->o0:Ljava/util/Map;

    const-string v6, "ro.product.cpu.abilist"

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-static {v5}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f110103

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Lc/c/a/x3/j0/e;->i(Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f110106

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, v0, Lc/c/a/x3/j0/d;->p0:Ljava/util/Map;

    const-string v6, "Override density"

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-static {v5}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    iget-object v3, v0, Lc/c/a/x3/j0/d;->p0:Ljava/util/Map;

    const-string v5, "ppi"

    invoke-interface {v3, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v6, "PPI"

    invoke-virtual {p1, v6, v3}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f110107

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v6, v0, Lc/c/a/x3/j0/d;->p0:Ljava/util/Map;

    const-string v7, "Physical size"

    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    iget-object v8, v0, Lc/c/a/x3/j0/d;->p0:Ljava/util/Map;

    invoke-interface {v8, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    const-string v8, "\\s"

    const/4 v9, 0x0

    .line 13
    :try_start_d
    invoke-virtual {v6, v8}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v10

    aget-object v10, v10, v2

    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v10

    invoke-virtual {v6, v8}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v6

    const/4 v11, 0x2

    aget-object v6, v6, v11

    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v6

    invoke-virtual {v5, v8}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v12

    aget-object v12, v12, v2

    invoke-static {v12}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v12

    invoke-virtual {v5, v8}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v5

    aget-object v5, v5, v11

    invoke-static {v5}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v5

    int-to-float v8, v10

    div-float/2addr v8, v12

    float-to-double v10, v8

    const-wide/high16 v12, 0x4000000000000000L    # 2.0

    invoke-static {v10, v11, v12, v13}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v10

    int-to-float v6, v6

    div-float/2addr v6, v5

    float-to-double v5, v6

    invoke-static {v5, v6, v12, v13}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v5

    add-double/2addr v10, v5

    invoke-static {v10, v11}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v5

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "%.2f"

    new-array v11, v1, [Ljava/lang/Object;

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    aput-object v5, v11, v2

    invoke-static {v10, v11}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " \u82f1\u5bf8"

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_d

    goto :goto_10

    :catch_d
    move-object v5, v9

    .line 14
    :goto_10
    invoke-static {v5}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f11011e

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Lc/c/a/x3/j0/e;->i(Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f11012c

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, v0, Lc/c/a/x3/j0/d;->t0:Ljava/util/Map;

    const-string v6, "/system"

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-static {v5, v1}, Lb/s/m;->l(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f11006c

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, v0, Lc/c/a/x3/j0/d;->t0:Ljava/util/Map;

    const-string v6, "external"

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-static {v5, v1}, Lb/s/m;->l(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f110080

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Lc/c/a/x3/j0/e;->i(Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f1100b6

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, v0, Lc/c/a/x3/j0/d;->o0:Ljava/util/Map;

    const-string v6, "gsm.network.type"

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f1100c9

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, v0, Lc/c/a/x3/j0/d;->o0:Ljava/util/Map;

    const-string v6, "gsm.operator.alpha"

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f11008e

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, v0, Lc/c/a/x3/j0/d;->u0:Ljava/util/Map;

    const-string v6, "mobile ip"

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f110144

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, v0, Lc/c/a/x3/j0/d;->u0:Ljava/util/Map;

    const-string v6, "wifi ssid"

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-static {v5}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f110142

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, v0, Lc/c/a/x3/j0/d;->u0:Ljava/util/Map;

    const-string v6, "wifi ip"

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f11002e

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Lc/c/a/x3/j0/e;->i(Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f11002f

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v6, v0, Lc/c/a/x3/j0/d;->v0:Ljava/util/Map;

    const-string v8, "level"

    invoke-interface {v6, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    const-string v8, "-"

    invoke-static {v6, v8}, Lb/s/m;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " %"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f110030

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, v0, Lc/c/a/x3/j0/d;->v0:Ljava/util/Map;

    const-string v6, "true"

    :try_start_e
    const-string v10, "AC powered"

    .line 15
    invoke-interface {v5, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    invoke-virtual {v10, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_15

    const-string v5, "\u4ea4\u6d41\u5145\u7535"

    goto :goto_11

    :cond_15
    const-string v10, "USB powered"

    invoke-interface {v5, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    invoke-virtual {v10, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_16

    const-string v5, "USB\u5145\u7535"

    goto :goto_11

    :cond_16
    const-string v10, "Wireless powered"

    invoke-interface {v5, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_17

    const-string v5, "\u65e0\u7ebf\u5145\u7535"

    goto :goto_11

    :cond_17
    const-string v5, "\u672a\u5145\u7535"
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_e

    goto :goto_11

    :catch_e
    const-string v5, "\u672a\u77e5"

    .line 16
    :goto_11
    invoke-static {v5}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f110140

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v6, v0, Lc/c/a/x3/j0/d;->v0:Ljava/util/Map;

    const-string v10, "voltage"

    invoke-interface {v6, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v6, v8}, Lb/s/m;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " mV"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v3, v5}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    const v3, 0x7f11012e

    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, v0, Lc/c/a/x3/j0/d;->v0:Ljava/util/Map;

    const-string v6, "temperature"

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 17
    :try_start_f
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v5

    div-int/lit8 v5, v5, 0xa

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, " \u2103"

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_f

    .line 18
    :catch_f
    invoke-virtual {p1, v3, v9}, Lc/c/a/x3/j0/e;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p1

    iget-object v3, v0, Lc/c/a/x3/j0/d;->p0:Ljava/util/Map;

    invoke-interface {v3, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p1, Lcom/didjdk/adbhelper/MainActivity;->x:Ljava/lang/String;

    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p1

    iget-object v3, v0, Lc/c/a/x3/j0/d;->o0:Ljava/util/Map;

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Lb/s/m;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p1, Lcom/didjdk/adbhelper/MainActivity;->y:Ljava/lang/String;

    iget-object p1, v0, Lc/c/a/x3/j0/d;->x0:Lc/c/a/x3/j0/e;

    .line 20
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    .line 21
    iget-object p1, v0, Lc/c/a/x3/j0/d;->w0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {p1, v2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    iget-object p1, v0, Lc/c/a/x3/j0/d;->n0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    iget-object p1, v0, Lc/c/a/x3/j0/d;->n0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_18
    iget-object p1, v0, Lc/c/a/x3/j0/d;->n0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v3, v0, Lc/c/a/x3/j0/d;->Z:Ljava/lang/String;

    invoke-virtual {p1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_19

    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p1

    iput-boolean v1, p1, Lcom/didjdk/adbhelper/MainActivity;->r:Z

    iget-object p1, v0, Lc/c/a/x3/j0/d;->n0:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p1, v2, v0}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_19
    return v2
.end method
