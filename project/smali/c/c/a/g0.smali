.class public final synthetic Lc/c/a/g0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/FastbootActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/FastbootActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/g0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lc/c/a/g0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/4 v1, 0x4

    const-string v2, "picker_mode"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    invoke-virtual {p1, v0, v1}, Lb/m/b/e;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method
