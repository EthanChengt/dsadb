.class public Lcom/didjdk/adbhelper/SettingsActivity$a;
.super Lb/s/f;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/didjdk/adbhelper/SettingsActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final synthetic g0:I


# instance fields
.field public d0:Landroidx/preference/Preference;

.field public e0:Landroidx/preference/Preference;

.field public f0:Landroidx/preference/Preference;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb/s/f;-><init>()V

    return-void
.end method


# virtual methods
.method public G0(Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 5

    .line 1
    iget-object p1, p0, Lb/s/f;->W:Lb/s/j;

    if-eqz p1, :cond_7

    .line 2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    .line 3
    iput-boolean v2, p1, Lb/s/j;->e:Z

    .line 4
    new-instance v3, Lb/s/i;

    invoke-direct {v3, v0, p1}, Lb/s/i;-><init>(Landroid/content/Context;Lb/s/j;)V

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v4, 0x7f140001

    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object v0

    :try_start_0
    invoke-virtual {v3, v0, v1}, Lb/s/i;->c(Lorg/xmlpull/v1/XmlPullParser;Landroidx/preference/PreferenceGroup;)Landroidx/preference/Preference;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {v0}, Landroid/content/res/XmlResourceParser;->close()V

    .line 6
    check-cast v1, Landroidx/preference/PreferenceScreen;

    invoke-virtual {v1, p1}, Landroidx/preference/Preference;->o(Lb/s/j;)V

    .line 7
    iget-object v0, p1, Lb/s/j;->d:Landroid/content/SharedPreferences$Editor;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p1, Lb/s/j;->e:Z

    if-eqz p2, :cond_2

    .line 8
    invoke-virtual {v1, p2}, Landroidx/preference/PreferenceGroup;->H(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object v1

    instance-of p1, v1, Landroidx/preference/PreferenceScreen;

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Preference object with key "

    const-string v1, " is not a PreferenceScreen"

    invoke-static {v0, p2, v1}, Lc/a/a/a/a;->p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_0
    check-cast v1, Landroidx/preference/PreferenceScreen;

    .line 9
    iget-object p1, p0, Lb/s/f;->W:Lb/s/j;

    .line 10
    iget-object p2, p1, Lb/s/j;->g:Landroidx/preference/PreferenceScreen;

    if-eq v1, p2, :cond_4

    if-eqz p2, :cond_3

    invoke-virtual {p2}, Landroidx/preference/PreferenceGroup;->s()V

    :cond_3
    iput-object v1, p1, Lb/s/j;->g:Landroidx/preference/PreferenceScreen;

    const/4 v0, 0x1

    :cond_4
    if-eqz v0, :cond_6

    if-eqz v1, :cond_6

    .line 11
    iput-boolean v2, p0, Lb/s/f;->Y:Z

    iget-boolean p1, p0, Lb/s/f;->Z:Z

    if-eqz p1, :cond_6

    .line 12
    iget-object p1, p0, Lb/s/f;->b0:Landroid/os/Handler;

    invoke-virtual {p1, v2}, Landroid/os/Handler;->hasMessages(I)Z

    move-result p1

    if-eqz p1, :cond_5

    goto :goto_1

    :cond_5
    iget-object p1, p0, Lb/s/f;->b0:Landroid/os/Handler;

    invoke-virtual {p1, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_6
    :goto_1
    const-string p1, "clear_cache"

    .line 13
    invoke-virtual {p0, p1}, Lb/s/f;->b(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object p1

    iput-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a;->d0:Landroidx/preference/Preference;

    :try_start_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p2

    invoke-static {p2}, Lb/s/m;->u(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroidx/preference/Preference;->E(Ljava/lang/CharSequence;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    :goto_2
    iget-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a;->d0:Landroidx/preference/Preference;

    new-instance p2, Lcom/didjdk/adbhelper/SettingsActivity$a$a;

    invoke-direct {p2, p0}, Lcom/didjdk/adbhelper/SettingsActivity$a$a;-><init>(Lcom/didjdk/adbhelper/SettingsActivity$a;)V

    .line 14
    iput-object p2, p1, Landroidx/preference/Preference;->f:Landroidx/preference/Preference$d;

    const-string p1, "screencap_path"

    .line 15
    invoke-virtual {p0, p1}, Lb/s/f;->b(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object p2

    iput-object p2, p0, Lcom/didjdk/adbhelper/SettingsActivity$a;->e0:Landroidx/preference/Preference;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    invoke-static {v0}, Lb/s/j;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/Activity;->getExternalCacheDir()Ljava/io/File;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, p1, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/preference/Preference;->E(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a;->e0:Landroidx/preference/Preference;

    new-instance p2, Lcom/didjdk/adbhelper/SettingsActivity$a$b;

    invoke-direct {p2, p0}, Lcom/didjdk/adbhelper/SettingsActivity$a$b;-><init>(Lcom/didjdk/adbhelper/SettingsActivity$a;)V

    .line 16
    iput-object p2, p1, Landroidx/preference/Preference;->f:Landroidx/preference/Preference$d;

    const-string p1, "show_log"

    .line 17
    invoke-virtual {p0, p1}, Lb/s/f;->b(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object p1

    new-instance p2, Lcom/didjdk/adbhelper/SettingsActivity$a$c;

    invoke-direct {p2, p0}, Lcom/didjdk/adbhelper/SettingsActivity$a$c;-><init>(Lcom/didjdk/adbhelper/SettingsActivity$a;)V

    .line 18
    iput-object p2, p1, Landroidx/preference/Preference;->f:Landroidx/preference/Preference$d;

    const-string p1, "about_app"

    .line 19
    invoke-virtual {p0, p1}, Lb/s/f;->b(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object p1

    new-instance p2, Lcom/didjdk/adbhelper/SettingsActivity$a$d;

    invoke-direct {p2, p0}, Lcom/didjdk/adbhelper/SettingsActivity$a$d;-><init>(Lcom/didjdk/adbhelper/SettingsActivity$a;)V

    .line 20
    iput-object p2, p1, Landroidx/preference/Preference;->f:Landroidx/preference/Preference$d;

    const-string p1, "unlock_advanced"

    .line 21
    invoke-virtual {p0, p1}, Lb/s/f;->b(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object p1

    iput-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a;->f0:Landroidx/preference/Preference;

    new-instance p2, Lcom/didjdk/adbhelper/SettingsActivity$a$e;

    invoke-direct {p2, p0}, Lcom/didjdk/adbhelper/SettingsActivity$a$e;-><init>(Lcom/didjdk/adbhelper/SettingsActivity$a;)V

    .line 22
    iput-object p2, p1, Landroidx/preference/Preference;->f:Landroidx/preference/Preference$d;

    const-string p1, "contact_author"

    .line 23
    invoke-virtual {p0, p1}, Lb/s/f;->b(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    move-result-object p1

    new-instance p2, Lcom/didjdk/adbhelper/SettingsActivity$a$f;

    invoke-direct {p2, p0}, Lcom/didjdk/adbhelper/SettingsActivity$a$f;-><init>(Lcom/didjdk/adbhelper/SettingsActivity$a;)V

    .line 24
    iput-object p2, p1, Landroidx/preference/Preference;->f:Landroidx/preference/Preference$d;

    return-void

    :catchall_0
    move-exception p1

    .line 25
    invoke-interface {v0}, Landroid/content/res/XmlResourceParser;->close()V

    throw p1

    .line 26
    :cond_7
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "This should be called after super.onCreate."

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
