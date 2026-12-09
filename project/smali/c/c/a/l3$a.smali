.class public Lc/c/a/l3$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/l3;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ljava/io/File;

.field public final synthetic c:Lc/c/a/l3;


# direct methods
.method public constructor <init>(Lc/c/a/l3;Ljava/io/File;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/l3$a;->c:Lc/c/a/l3;

    iput-object p2, p0, Lc/c/a/l3$a;->b:Ljava/io/File;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    iget-object v0, p0, Lc/c/a/l3$a;->c:Lc/c/a/l3;

    iget-object v0, v0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v0, v0, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-static {v0}, Lb/s/j;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "last_used_directory"

    invoke-static {v1}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Lc/c/a/l3$a;->c:Lc/c/a/l3;

    iget-object v2, v2, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v2, v2, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    iget v2, v2, Lcom/didjdk/adbhelper/FilePickerActivity;->q:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lc/c/a/l3$a;->c:Lc/c/a/l3;

    iget-object v2, v2, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v2, v2, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    .line 1
    iget-object v2, v2, Lcom/didjdk/adbhelper/FilePickerActivity;->w:Ljava/lang/String;

    .line 2
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    iget-object v0, p0, Lc/c/a/l3$a;->b:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    const-string v1, "selectedAPK_return"

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, Lc/c/a/l3$a;->c:Lc/c/a/l3;

    iget-object v0, v0, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v0, v0, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    const/4 v1, 0x3

    invoke-virtual {v0, v1, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    iget-object p1, p0, Lc/c/a/l3$a;->c:Lc/c/a/l3;

    iget-object p1, p1, Lc/c/a/l3;->c:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object p1, p1, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void
.end method
