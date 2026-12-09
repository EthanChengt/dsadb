.class public final synthetic Lc/c/a/x3/j0/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/x3/j0/d;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/j0/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/j0/c;->b:Lc/c/a/x3/j0/d;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    const-string v0, "114514 signature"

    return-void

    iget-object v0, p0, Lc/c/a/x3/j0/c;->b:Lc/c/a/x3/j0/d;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    :try_start_0
    iget-object v1, v0, Lc/c/a/x3/j0/d;->y0:Lc/c/a/r3;

    iget-object v1, v1, Lc/c/a/r3;->b:Ljava/io/DataOutputStream;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    invoke-virtual {v2}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v3

    invoke-virtual {v3}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object v2

    iget-object v2, v2, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    invoke-static {v2}, Lc/c/a/z3/g;->a(Ljava/lang/String;)[B

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/DataOutputStream;->write([B)V

    iget-object v0, v0, Lc/c/a/x3/j0/d;->y0:Lc/c/a/r3;

    iget-object v0, v0, Lc/c/a/r3;->b:Ljava/io/DataOutputStream;

    invoke-virtual {v0}, Ljava/io/DataOutputStream;->flush()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    :goto_0
    return-void
.end method
