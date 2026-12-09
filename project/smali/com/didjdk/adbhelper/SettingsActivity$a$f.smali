.class public Lcom/didjdk/adbhelper/SettingsActivity$a$f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroidx/preference/Preference$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/didjdk/adbhelper/SettingsActivity$a;->G0(Landroid/os/Bundle;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/didjdk/adbhelper/SettingsActivity$a;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/SettingsActivity$a;)V
    .locals 0

    iput-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$f;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/preference/Preference;)Z
    .locals 1

    new-instance p1, Landroid/content/Intent;

    const-string v0, "android.intent.action.SENDTO"

    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v0, "mailto:didjdk@163.com"

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    iget-object v0, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$f;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$f;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-virtual {v0, p1}, Landroidx/fragment/app/Fragment;->E0(Landroid/content/Intent;)V

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
