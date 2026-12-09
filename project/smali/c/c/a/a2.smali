.class public final synthetic Lc/c/a/a2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/UnlockActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/UnlockActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/a2;->b:Lcom/didjdk/adbhelper/UnlockActivity;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/c/a/a2;->b:Lcom/didjdk/adbhelper/UnlockActivity;

    .line 1
    iget-object v1, v0, Lcom/didjdk/adbhelper/UnlockActivity;->u:Landroid/widget/TextView;

    iget-object v0, v0, Lcom/didjdk/adbhelper/UnlockActivity;->s:Ljava/lang/String;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method
