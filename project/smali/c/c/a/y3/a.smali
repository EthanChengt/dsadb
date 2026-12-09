.class public final synthetic Lc/c/a/y3/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/y3/h$a;

.field public final synthetic c:Ljava/lang/Exception;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/y3/h$a;Ljava/lang/Exception;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/y3/a;->b:Lc/c/a/y3/h$a;

    iput-object p2, p0, Lc/c/a/y3/a;->c:Ljava/lang/Exception;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/c/a/y3/a;->b:Lc/c/a/y3/h$a;

    iget-object v1, p0, Lc/c/a/y3/a;->c:Ljava/lang/Exception;

    .line 1
    iget-object v2, v0, Lc/c/a/y3/h$a;->c:Lc/c/a/y3/h;

    .line 2
    iget-object v2, v2, Lc/c/a/y3/h;->i:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 3
    iget-object v2, v2, Lcom/didjdk/adbhelper/RemoteActivity;->S:Landroid/widget/TextView;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, v0, Lc/c/a/y3/h$a;->c:Lc/c/a/y3/h;

    .line 4
    iget-object v0, v0, Lc/c/a/y3/h;->i:Lcom/didjdk/adbhelper/RemoteActivity;

    .line 5
    iget-object v0, v0, Lcom/didjdk/adbhelper/RemoteActivity;->S:Landroid/widget/TextView;

    invoke-virtual {v1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method
