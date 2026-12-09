.class public final synthetic Lc/c/a/x;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/ConnectActivity;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    iput-object p2, p0, Lc/c/a/x;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lc/c/a/x;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    iget-object v1, p0, Lc/c/a/x;->c:Ljava/lang/String;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    new-instance v2, Lb/b/c/i$a;

    invoke-direct {v2, v0}, Lb/b/c/i$a;-><init>(Landroid/content/Context;)V

    .line 3
    iget-object v3, v2, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    const-string v4, "\u7528\u6237\u534f\u8bae\u548c\u9690\u79c1\u653f\u7b56"

    iput-object v4, v3, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    .line 4
    invoke-static {v1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    move-result-object v1

    .line 5
    iget-object v3, v2, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v1, v3, Landroidx/appcompat/app/AlertController$b;->f:Ljava/lang/CharSequence;

    const/4 v1, 0x0

    const-string v4, "\u4e0d\u540c\u610f"

    .line 6
    iput-object v4, v3, Landroidx/appcompat/app/AlertController$b;->i:Ljava/lang/CharSequence;

    iput-object v1, v3, Landroidx/appcompat/app/AlertController$b;->j:Landroid/content/DialogInterface$OnClickListener;

    .line 7
    new-instance v1, Lc/c/a/d;

    invoke-direct {v1, v0}, Lc/c/a/d;-><init>(Lcom/didjdk/adbhelper/ConnectActivity;)V

    const-string v0, "\u540c\u610f\u5e76\u7ee7\u7eed"

    .line 8
    iput-object v0, v3, Landroidx/appcompat/app/AlertController$b;->g:Ljava/lang/CharSequence;

    iput-object v1, v3, Landroidx/appcompat/app/AlertController$b;->h:Landroid/content/DialogInterface$OnClickListener;

    .line 9
    invoke-virtual {v2}, Lb/b/c/i$a;->h()Lb/b/c/i;

    return-void
.end method
