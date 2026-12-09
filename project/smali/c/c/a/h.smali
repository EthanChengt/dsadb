.class public final synthetic Lc/c/a/h;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/ConnectActivity$c;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity$c;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/h;->b:Lcom/didjdk/adbhelper/ConnectActivity$c;

    iput-object p2, p0, Lc/c/a/h;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lc/c/a/h;->b:Lcom/didjdk/adbhelper/ConnectActivity$c;

    iget-object v0, p0, Lc/c/a/h;->c:Ljava/lang/String;

    .line 1
    iget-object v1, p1, Lcom/didjdk/adbhelper/ConnectActivity$c;->c:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 2
    iget-object v1, v1, Lcom/didjdk/adbhelper/ConnectActivity;->O:Ljava/util/List;

    .line 3
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_1
    iget-object v0, p1, Lcom/didjdk/adbhelper/ConnectActivity$c;->c:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 4
    iget-object v0, v0, Lcom/didjdk/adbhelper/ConnectActivity;->O:Ljava/util/List;

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    iget-object p1, p1, Lcom/didjdk/adbhelper/ConnectActivity$c;->c:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 6
    iget-object p1, p1, Lcom/didjdk/adbhelper/ConnectActivity;->N:Lcom/didjdk/adbhelper/ConnectActivity$c;

    .line 7
    invoke-virtual {p1}, Landroid/widget/ArrayAdapter;->notifyDataSetChanged()V

    return-void
.end method
