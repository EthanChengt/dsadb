.class public Lcom/didjdk/adbhelper/SettingsActivity;
.super Lc/c/a/y2;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/didjdk/adbhelper/SettingsActivity$a;
    }
.end annotation


# instance fields
.field public q:Lcom/didjdk/adbhelper/SettingsActivity$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/c/a/y2;-><init>()V

    return-void
.end method


# virtual methods
.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 3

    const/4 v0, 0x1

    if-ne p2, v0, :cond_0

    const-string v0, "currentDirectory_return"

    invoke-virtual {p3, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0}, Lb/s/j;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v2, "screencap_path"

    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    iget-object v1, p0, Lcom/didjdk/adbhelper/SettingsActivity;->q:Lcom/didjdk/adbhelper/SettingsActivity$a;

    iget-object v1, v1, Lcom/didjdk/adbhelper/SettingsActivity$a;->e0:Landroidx/preference/Preference;

    invoke-virtual {v1, v0}, Landroidx/preference/Preference;->E(Ljava/lang/CharSequence;)V

    :cond_0
    invoke-super {p0, p1, p2, p3}, Lb/m/b/e;->onActivityResult(IILandroid/content/Intent;)V

    return-void
.end method

.method public native onCreate(Landroid/os/Bundle;)V
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 1

    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result p1

    const v0, 0x102002c

    if-ne p1, v0, :cond_0

    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->onBackPressed()V

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public onResume()V
    .locals 2

    invoke-super {p0}, Lb/m/b/e;->onResume()V

    iget-object v0, p0, Lcom/didjdk/adbhelper/SettingsActivity;->q:Lcom/didjdk/adbhelper/SettingsActivity$a;

    iget-object v0, v0, Lcom/didjdk/adbhelper/SettingsActivity$a;->f0:Landroidx/preference/Preference;

    invoke-static {p0}, Lb/s/m;->J(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, "\u5df2\u89e3\u9501"

    goto :goto_0

    :cond_0
    const-string v1, "\u672a\u89e3\u9501"

    :goto_0
    invoke-virtual {v0, v1}, Landroidx/preference/Preference;->E(Ljava/lang/CharSequence;)V

    return-void
.end method
