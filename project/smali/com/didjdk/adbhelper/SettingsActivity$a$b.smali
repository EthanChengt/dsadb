.class public Lcom/didjdk/adbhelper/SettingsActivity$a$b;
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

    iput-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$b;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/preference/Preference;)Z
    .locals 2

    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$b;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    const-class v1, Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "picker_mode"

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    iget-object v0, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$b;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/Fragment;->F0(Landroid/content/Intent;I)V

    const/4 p1, 0x0

    return p1
.end method
