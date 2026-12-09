.class public final synthetic Lc/c/a/p;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/ConnectActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/p;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    iget-object p1, p0, Lc/c/a/p;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 1
    iget-object p2, p1, Lcom/didjdk/adbhelper/ConnectActivity;->E:Ljava/util/ArrayList;

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/c/a/w3/a;

    .line 2
    iget-object p3, p2, Lc/c/a/w3/a;->b:Ljava/lang/String;

    iget-object p4, p1, Lcom/didjdk/adbhelper/ConnectActivity;->t:Lc/c/a/z3/a;

    const-string p5, "smWBkeFv"

    invoke-virtual {p4, p5}, Lc/c/a/z3/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_1

    iput-object p2, p1, Lcom/didjdk/adbhelper/ConnectActivity;->H:Lc/c/a/w3/a;

    .line 3
    invoke-virtual {p1}, Lcom/didjdk/adbhelper/ConnectActivity;->z()V

    new-instance p2, Landroid/content/Intent;

    const-class p3, Lcom/didjdk/adbhelper/MainActivity;

    invoke-direct {p2, p1, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p4, p1, Lcom/didjdk/adbhelper/ConnectActivity;->w:Ljava/lang/String;

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, "-t "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p4, p1, Lcom/didjdk/adbhelper/ConnectActivity;->H:Lc/c/a/w3/a;

    iget-object p4, p4, Lc/c/a/w3/a;->d:Ljava/lang/String;

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, " "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    const-string p4, "ADB"

    invoke-virtual {p2, p4, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object p3, p1, Lcom/didjdk/adbhelper/ConnectActivity;->H:Lc/c/a/w3/a;

    iget-object p3, p3, Lc/c/a/w3/a;->a:Ljava/lang/String;

    iget-object p4, p1, Lcom/didjdk/adbhelper/ConnectActivity;->r:Ljava/lang/String;

    invoke-virtual {p3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    const-string p4, "deviceFromUSB"

    invoke-virtual {p2, p4, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    iget-object p3, p1, Lcom/didjdk/adbhelper/ConnectActivity;->H:Lc/c/a/w3/a;

    iget-object p3, p3, Lc/c/a/w3/a;->c:Ljava/lang/String;

    const-string p4, "model"

    invoke-virtual {p2, p4, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object p3, p1, Lcom/didjdk/adbhelper/ConnectActivity;->H:Lc/c/a/w3/a;

    iget-object p3, p3, Lc/c/a/w3/a;->a:Ljava/lang/String;

    iget-object p4, p1, Lcom/didjdk/adbhelper/ConnectActivity;->r:Ljava/lang/String;

    invoke-virtual {p3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    const-string p3, "USB"

    goto :goto_0

    :cond_0
    iget-object p3, p1, Lcom/didjdk/adbhelper/ConnectActivity;->H:Lc/c/a/w3/a;

    iget-object p3, p3, Lc/c/a/w3/a;->a:Ljava/lang/String;

    :goto_0
    const-string p4, "address"

    invoke-virtual {p2, p4, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/4 p3, 0x1

    invoke-virtual {p1, p2, p3}, Lb/m/b/e;->startActivityForResult(Landroid/content/Intent;I)V

    :cond_1
    return-void
.end method
