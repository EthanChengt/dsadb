.class public final synthetic Lc/c/a/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x2;

.field public final synthetic c:Lc/c/a/a4/h;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x2;Lc/c/a/a4/h;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/b;->b:Lc/c/a/x2;

    iput-object p2, p0, Lc/c/a/b;->c:Lc/c/a/a4/h;

    iput-object p3, p0, Lc/c/a/b;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lc/c/a/b;->b:Lc/c/a/x2;

    iget-object v0, p0, Lc/c/a/b;->c:Lc/c/a/a4/h;

    iget-object v1, p0, Lc/c/a/b;->d:Ljava/lang/String;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-object v0, v0, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 3
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    const-string v2, "selectedAPK_return"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v1, p1, Lc/c/a/x2;->c:Lcom/didjdk/adbhelper/AppPickerActivity$a;

    iget-object v1, v1, Lcom/didjdk/adbhelper/AppPickerActivity$a;->c:Lcom/didjdk/adbhelper/AppPickerActivity;

    const/4 v2, 0x3

    invoke-virtual {v1, v2, v0}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    iget-object p1, p1, Lc/c/a/x2;->c:Lcom/didjdk/adbhelper/AppPickerActivity$a;

    iget-object p1, p1, Lcom/didjdk/adbhelper/AppPickerActivity$a;->c:Lcom/didjdk/adbhelper/AppPickerActivity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void
.end method
