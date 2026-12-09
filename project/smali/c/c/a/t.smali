.class public final synthetic Lc/c/a/t;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Lcom/didjdk/adbhelper/ConnectActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/t;->a:Lcom/didjdk/adbhelper/ConnectActivity;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 13

    iget-object v0, p0, Lc/c/a/t;->a:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 1
    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->y:I

    const/4 v1, 0x4

    const/4 v2, 0x0

    if-ne p1, v1, :cond_2

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->t:Lc/c/a/z3/a;

    const-string v3, "hXWUm+d5o7qZcEQx2O2EHfSVIQ=="

    invoke-virtual {v1, v3}, Lc/c/a/z3/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_0

    const p1, 0x7f1100d1

    invoke-virtual {v0, p1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->I:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, v0, Lcom/didjdk/adbhelper/ConnectActivity;->w:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v0, Lcom/didjdk/adbhelper/ConnectActivity;->s:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v3, Lcom/didjdk/adbhelper/ConnectActivity;->W:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/didjdk/adbhelper/ConnectActivity;->z()V

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    invoke-virtual {p1, v2, v1}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_0
    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->t:Lc/c/a/z3/a;

    const-string v3, "kGGelOdu"

    invoke-virtual {v1, v3}, Lc/c/a/z3/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->t:Lc/c/a/z3/a;

    const-string v3, "n26Bme5jtPycc1o8"

    invoke-virtual {v1, v3}, Lc/c/a/z3/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_2

    :cond_1
    const p1, 0x7f1100cf

    invoke-virtual {v0, p1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    invoke-virtual {v0}, Lcom/didjdk/adbhelper/ConnectActivity;->z()V

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    invoke-virtual {p1, v2, v1}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_2
    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    sget-object v1, Lcom/didjdk/adbhelper/ConnectActivity;->V:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    const/4 v3, 0x1

    if-eqz p1, :cond_5

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v4, v0, Lcom/didjdk/adbhelper/ConnectActivity;->t:Lc/c/a/z3/a;

    const-string v5, "s3KFl/Aw"

    invoke-virtual {v4, v5}, Lc/c/a/z3/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_4

    iget p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->v:I

    const/16 v4, 0x13b7

    if-ge p1, v4, :cond_3

    add-int/2addr p1, v3

    iput p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->v:I

    const-string p1, "adb -P "

    invoke-static {p1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget v4, v0, Lcom/didjdk/adbhelper/ConnectActivity;->v:I

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, " "

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->w:Ljava/lang/String;

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->I:Lc/c/a/r3;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v0, Lcom/didjdk/adbhelper/ConnectActivity;->w:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "kill-server 2>&1;"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v0, Lcom/didjdk/adbhelper/ConnectActivity;->w:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "start-server 2>&1;echo "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    :cond_3
    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    invoke-virtual {p1, v2, v1}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_4
    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->t:Lc/c/a/z3/a;

    const-string v4, "smGSle1k8K+YfVo8nfnFBxmzfTu80w2Tq23Z"

    invoke-virtual {v1, v4}, Lc/c/a/z3/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_5

    iput-boolean v3, v0, Lcom/didjdk/adbhelper/ConnectActivity;->K:Z

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->L:Landroid/widget/TextView;

    const v1, 0x7f1100f0

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lc/c/a/b3;

    invoke-direct {v1, v0}, Lc/c/a/b3;-><init>(Lcom/didjdk/adbhelper/ConnectActivity;)V

    const-wide/16 v4, 0x3e8

    invoke-virtual {p1, v1, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v1

    invoke-virtual {p1, v2, v1}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_5
    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    sget-object v1, Lcom/didjdk/adbhelper/ConnectActivity;->W:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    const-string v1, "-t "

    const-string v4, "device"

    const/4 v5, 0x2

    const-string v6, "\n"

    if-eqz p1, :cond_11

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 2
    invoke-virtual {p1, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    iget-object v7, v0, Lcom/didjdk/adbhelper/ConnectActivity;->E:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    array-length v7, p1

    const/4 v8, 0x0

    :goto_0
    if-ge v8, v7, :cond_f

    aget-object v9, p1, v8

    const-string v10, ".*\\s+.*\\stransport_id:.*"

    invoke-virtual {v9, v10}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_e

    new-instance v10, Lc/c/a/w3/a;

    invoke-direct {v10, v9}, Lc/c/a/w3/a;-><init>(Ljava/lang/String;)V

    iget-object v9, v10, Lc/c/a/w3/a;->a:Ljava/lang/String;

    iget-object v11, v0, Lcom/didjdk/adbhelper/ConnectActivity;->F:Ljava/lang/String;

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_c

    iput-object v10, v0, Lcom/didjdk/adbhelper/ConnectActivity;->H:Lc/c/a/w3/a;

    iget-object v9, v10, Lc/c/a/w3/a;->b:Ljava/lang/String;

    invoke-virtual {v9, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_a

    iget-object v9, v0, Lcom/didjdk/adbhelper/ConnectActivity;->E:Ljava/util/ArrayList;

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v9

    if-lt v9, v5, :cond_6

    invoke-static {v0}, Lb/s/m;->J(Landroid/content/Context;)Z

    move-result v9

    if-eqz v9, :cond_a

    :cond_6
    iget-object v9, v10, Lc/c/a/w3/a;->a:Ljava/lang/String;

    iget-object v11, v0, Lcom/didjdk/adbhelper/ConnectActivity;->r:Ljava/lang/String;

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_9

    iget-object v9, v0, Lcom/didjdk/adbhelper/ConnectActivity;->G:Ljava/lang/String;

    .line 3
    iget-object v11, v0, Lcom/didjdk/adbhelper/ConnectActivity;->O:Ljava/util/List;

    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_7
    :goto_1
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_8

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    invoke-virtual {v12, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_7

    invoke-interface {v11}, Ljava/util/Iterator;->remove()V

    goto :goto_1

    :cond_8
    iget-object v11, v0, Lcom/didjdk/adbhelper/ConnectActivity;->O:Ljava/util/List;

    invoke-interface {v11, v2, v9}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object v9, v0, Lcom/didjdk/adbhelper/ConnectActivity;->O:Ljava/util/List;

    invoke-interface {v9}, Ljava/util/List;->size()I

    new-instance v9, Lcom/didjdk/adbhelper/ConnectActivity$c;

    const v11, 0x7f0c005a

    iget-object v12, v0, Lcom/didjdk/adbhelper/ConnectActivity;->O:Ljava/util/List;

    invoke-direct {v9, v0, v0, v11, v12}, Lcom/didjdk/adbhelper/ConnectActivity$c;-><init>(Lcom/didjdk/adbhelper/ConnectActivity;Landroid/content/Context;ILjava/util/List;)V

    iput-object v9, v0, Lcom/didjdk/adbhelper/ConnectActivity;->N:Lcom/didjdk/adbhelper/ConnectActivity$c;

    iget-object v11, v0, Lcom/didjdk/adbhelper/ConnectActivity;->z:Landroid/widget/AutoCompleteTextView;

    invoke-virtual {v11, v9}, Landroid/widget/AutoCompleteTextView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 4
    :cond_9
    iget-object v9, v0, Lcom/didjdk/adbhelper/ConnectActivity;->E:Ljava/util/ArrayList;

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v9, v0, Lcom/didjdk/adbhelper/ConnectActivity;->x:Landroid/os/Handler;

    invoke-virtual {v9, v3}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    goto :goto_4

    :cond_a
    iget-object v9, v10, Lc/c/a/w3/a;->b:Ljava/lang/String;

    const-string v11, "unauthorized"

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_b

    iget-object v9, v0, Lcom/didjdk/adbhelper/ConnectActivity;->I:Lc/c/a/r3;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v11, v0, Lcom/didjdk/adbhelper/ConnectActivity;->w:Ljava/lang/String;

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v11, v0, Lcom/didjdk/adbhelper/ConnectActivity;->s:Ljava/lang/String;

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v11, Lcom/didjdk/adbhelper/ConnectActivity;->W:Ljava/lang/String;

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    goto :goto_2

    :cond_b
    iget-object v9, v0, Lcom/didjdk/adbhelper/ConnectActivity;->I:Lc/c/a/r3;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v12, v0, Lcom/didjdk/adbhelper/ConnectActivity;->w:Ljava/lang/String;

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v10, v10, Lc/c/a/w3/a;->d:Ljava/lang/String;

    const-string v12, " reconnect"

    invoke-static {v11, v10, v12}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    :goto_2
    invoke-virtual {v9, v10}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    goto :goto_4

    :cond_c
    iget-object v9, v10, Lc/c/a/w3/a;->b:Ljava/lang/String;

    invoke-virtual {v9, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_e

    invoke-static {v0}, Lb/s/m;->J(Landroid/content/Context;)Z

    move-result v9

    if-eqz v9, :cond_d

    goto :goto_3

    :cond_d
    iget-object v9, v0, Lcom/didjdk/adbhelper/ConnectActivity;->E:Ljava/util/ArrayList;

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v9

    if-ge v9, v5, :cond_e

    :goto_3
    iget-object v9, v0, Lcom/didjdk/adbhelper/ConnectActivity;->E:Ljava/util/ArrayList;

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_e
    :goto_4
    add-int/lit8 v8, v8, 0x1

    goto/16 :goto_0

    :cond_f
    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->E:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-nez p1, :cond_10

    const/4 p1, 0x0

    iput-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->H:Lc/c/a/w3/a;

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->L:Landroid/widget/TextView;

    const v3, 0x7f1100b9

    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setText(I)V

    goto :goto_5

    :cond_10
    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->L:Landroid/widget/TextView;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v7, 0x7f110046

    invoke-virtual {v0, v7}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v7, v0, Lcom/didjdk/adbhelper/ConnectActivity;->E:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v7

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const v7, 0x7f110145

    invoke-virtual {v0, v7}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_5
    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->M:Lcom/didjdk/adbhelper/ConnectActivity$b;

    invoke-virtual {p1}, Landroid/widget/ArrayAdapter;->notifyDataSetChanged()V

    .line 5
    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_11
    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    sget-object v3, Lcom/didjdk/adbhelper/ConnectActivity;->U:Ljava/lang/String;

    invoke-virtual {p1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_1f

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v7, ""

    .line 6
    invoke-virtual {p1, v6, v7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8, v3, v7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v8

    iget-object v9, v0, Lcom/didjdk/adbhelper/ConnectActivity;->r:Ljava/lang/String;

    invoke-virtual {v8, v9, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    const-string v8, "no host in"

    invoke-virtual {p1, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v8

    if-nez v8, :cond_1d

    const-string v8, "failed to resolve host"

    invoke-virtual {p1, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_12

    goto/16 :goto_9

    :cond_12
    const-string v8, "failed to connect"

    invoke-virtual {p1, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v8

    const-string v9, "Connection refused"

    if-eqz v8, :cond_16

    const-string v1, "Connection timed out"

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_13

    const-string v7, "\uff1a\u8fde\u63a5\u8d85\u65f6"

    goto :goto_6

    :cond_13
    invoke-virtual {p1, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_14

    const-string v7, "\uff1a\u8fde\u63a5\u88ab\u62d2\u7edd"

    goto :goto_6

    :cond_14
    const-string v1, "No route to host"

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_15

    const-string v7, "\uff1a\u627e\u4e0d\u5230\u4e3b\u673a"

    :cond_15
    :goto_6
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->F:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\u8fde\u63a5\u5931\u8d25"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_a

    :cond_16
    invoke-virtual {p1, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_17

    const-string p1, "\u62d2\u7edd\u8fde\u63a5"

    goto/16 :goto_b

    :cond_17
    const-string v5, "already connected to"

    invoke-virtual {p1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_19

    iget-object v5, v0, Lcom/didjdk/adbhelper/ConnectActivity;->H:Lc/c/a/w3/a;

    if-eqz v5, :cond_18

    iget-object v5, v5, Lc/c/a/w3/a;->a:Ljava/lang/String;

    invoke-virtual {p1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_18

    iget-object v5, v0, Lcom/didjdk/adbhelper/ConnectActivity;->H:Lc/c/a/w3/a;

    iget-object v5, v5, Lc/c/a/w3/a;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_18

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->I:Lc/c/a/r3;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v0, Lcom/didjdk/adbhelper/ConnectActivity;->w:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->H:Lc/c/a/w3/a;

    iget-object v1, v1, Lc/c/a/w3/a;->d:Ljava/lang/String;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->t:Lc/c/a/z3/a;

    const-string v5, "9nKSm+1kvrmPaBMtm/WKVA=="

    invoke-virtual {v1, v5}, Lc/c/a/z3/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto/16 :goto_8

    :cond_18
    const-string v1, "\u5df2\u7ecf\u8fde\u63a5\u5230"

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v4, v0, Lcom/didjdk/adbhelper/ConnectActivity;->F:Ljava/lang/String;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->I:Lc/c/a/r3;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v0, Lcom/didjdk/adbhelper/ConnectActivity;->w:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v0, Lcom/didjdk/adbhelper/ConnectActivity;->s:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v5, Lcom/didjdk/adbhelper/ConnectActivity;->W:Ljava/lang/String;

    invoke-static {v4, v5, v1}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->x:Landroid/os/Handler;

    const/4 v4, 0x3

    invoke-virtual {v1, v4}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    :cond_19
    const-string v1, "reconnecting"

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1b

    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->H:Lc/c/a/w3/a;

    if-eqz v1, :cond_1a

    iget-object v1, v1, Lc/c/a/w3/a;->a:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1b

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->I:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, v0, Lcom/didjdk/adbhelper/ConnectActivity;->w:Ljava/lang/String;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "connect "

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v0, Lcom/didjdk/adbhelper/ConnectActivity;->H:Lc/c/a/w3/a;

    iget-object v4, v4, Lc/c/a/w3/a;->a:Ljava/lang/String;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v0, Lcom/didjdk/adbhelper/ConnectActivity;->t:Lc/c/a/z3/a;

    const-string v5, "7WWUkO0q"

    invoke-virtual {v4, v5}, Lc/c/a/z3/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_7

    :cond_1a
    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->I:Lc/c/a/r3;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, v0, Lcom/didjdk/adbhelper/ConnectActivity;->w:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v0, Lcom/didjdk/adbhelper/ConnectActivity;->s:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v4, Lcom/didjdk/adbhelper/ConnectActivity;->W:Ljava/lang/String;

    invoke-static {v3, v4, v1}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    :cond_1b
    invoke-virtual {p1, v6, v7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "connected.+"

    invoke-virtual {v1, v3}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1c

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->I:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, v0, Lcom/didjdk/adbhelper/ConnectActivity;->w:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v0, Lcom/didjdk/adbhelper/ConnectActivity;->s:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v3, Lcom/didjdk/adbhelper/ConnectActivity;->W:Ljava/lang/String;

    :goto_7
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_8
    invoke-virtual {p1, v1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    goto :goto_c

    :cond_1c
    const-string v1, "failed to authenticate"

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_1e

    new-instance p1, Ljava/lang/Thread;

    new-instance v1, Lc/c/a/c3;

    invoke-direct {v1, v0}, Lc/c/a/c3;-><init>(Lcom/didjdk/adbhelper/ConnectActivity;)V

    invoke-direct {p1, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    new-instance p1, Ljava/lang/Thread;

    new-instance v1, Lc/c/a/c;

    invoke-direct {v1, v0}, Lc/c/a/c;-><init>(Lcom/didjdk/adbhelper/ConnectActivity;)V

    invoke-direct {p1, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    goto :goto_c

    :cond_1d
    :goto_9
    const-string p1, "\u65e0\u6cd5\u8fde\u63a5\u5230"

    invoke-static {p1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->F:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\u4e3b\u673a"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_a
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_b
    invoke-static {v0, p1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->x:Landroid/os/Handler;

    invoke-virtual {p1, v5}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 7
    :cond_1e
    :goto_c
    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    invoke-virtual {p1, v2, v0}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_1f
    return v2
.end method
