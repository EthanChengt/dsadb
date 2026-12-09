.class public Lcom/didjdk/adbhelper/SettingsActivity$a$c$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/didjdk/adbhelper/SettingsActivity$a$c;->a(Landroidx/preference/Preference;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/didjdk/adbhelper/SettingsActivity$a$c;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/SettingsActivity$a$c;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$c$a;->c:Lcom/didjdk/adbhelper/SettingsActivity$a$c;

    iput-object p2, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$c$a;->b:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 1

    iget-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$c$a;->c:Lcom/didjdk/adbhelper/SettingsActivity$a$c;

    iget-object p1, p1, Lcom/didjdk/adbhelper/SettingsActivity$a$c;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const-string p2, "clipboard"

    invoke-virtual {p1, p2}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/ClipboardManager;

    iget-object p2, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$c$a;->b:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/content/ClipboardManager;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Lcom/didjdk/adbhelper/SettingsActivity$a$c$a;->c:Lcom/didjdk/adbhelper/SettingsActivity$a$c;

    iget-object p1, p1, Lcom/didjdk/adbhelper/SettingsActivity$a$c;->a:Lcom/didjdk/adbhelper/SettingsActivity$a;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const-string p2, "\u5df2\u590d\u5236"

    const/4 v0, 0x0

    invoke-static {p1, p2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void
.end method
