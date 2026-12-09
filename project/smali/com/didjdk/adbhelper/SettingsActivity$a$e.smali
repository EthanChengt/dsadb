.class public Lcom/didjdk/adbhelper/SettingsActivity$a$e;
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

    iput-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$e;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/preference/Preference;)Z
    .locals 3

    iget-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$e;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$e;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    const-class v2, Lcom/didjdk/adbhelper/UnlockActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->E0(Landroid/content/Intent;)V

    const/4 p1, 0x0

    return p1
.end method
