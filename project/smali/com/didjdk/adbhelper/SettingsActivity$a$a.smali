.class public Lcom/didjdk/adbhelper/SettingsActivity$a$a;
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

    iput-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$a;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/preference/Preference;)Z
    .locals 2

    iget-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$a;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    invoke-static {p1}, Lb/s/m;->c(Landroid/content/Context;)V

    :try_start_0
    iget-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$a;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    iget-object v0, p1, Lcom/didjdk/adbhelper/SettingsActivity$a;->d0:Landroidx/preference/Preference;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    invoke-static {p1}, Lb/s/m;->u(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->E(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$a;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    invoke-static {p1}, Lb/s/m;->C(Landroid/content/Context;)V

    iget-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$a;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    iget-object v0, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$a;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    const v1, 0x7f110034

    invoke-virtual {v0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    :goto_0
    const/4 p1, 0x0

    return p1
.end method
