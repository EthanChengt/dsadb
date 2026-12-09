.class public final synthetic Lc/c/a/x3/m0/k;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/m0/z;

.field public final synthetic c:Lc/c/a/a4/h;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/m0/z;Lc/c/a/a4/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m0/k;->b:Lc/c/a/x3/m0/z;

    iput-object p2, p0, Lc/c/a/x3/m0/k;->c:Lc/c/a/a4/h;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    iget-object p1, p0, Lc/c/a/x3/m0/k;->b:Lc/c/a/x3/m0/z;

    iget-object v0, p0, Lc/c/a/x3/m0/k;->c:Lc/c/a/a4/h;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    new-instance v1, Ljava/io/File;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/Activity;->getCacheDir()Ljava/io/File;

    move-result-object v2

    const-string v3, "tmp/screenshot.png"

    invoke-direct {v1, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    const-string v3, "adb.tool.fileprovider"

    .line 3
    invoke-static {v2, v3}, Landroidx/core/content/FileProvider;->a(Landroid/content/Context;Ljava/lang/String;)Landroidx/core/content/FileProvider$a;

    move-result-object v2

    invoke-interface {v2, v1}, Landroidx/core/content/FileProvider$a;->b(Ljava/io/File;)Landroid/net/Uri;

    move-result-object v1

    .line 4
    new-instance v2, Landroid/content/Intent;

    const-string v3, "android.intent.action.VIEW"

    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v3, "image/*"

    invoke-virtual {v2, v1, v3}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    const/4 v1, 0x1

    invoke-virtual {v2, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    invoke-virtual {p1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 5
    iget-object p1, v0, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
