.class public Lcom/didjdk/adbhelper/FeedbackActivity;
.super Lc/c/a/y2;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/c/a/y2;-><init>()V

    return-void
.end method


# virtual methods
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
