.class public final synthetic Lc/c/a/l1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/RemoteActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/RemoteActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/l1;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lc/c/a/l1;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    const/4 v0, 0x4

    .line 1
    invoke-virtual {p1, v0}, Lcom/didjdk/adbhelper/RemoteActivity;->y(I)V

    return-void
.end method
