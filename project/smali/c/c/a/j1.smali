.class public final synthetic Lc/c/a/j1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/c/a/p3;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/p3;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/j1;->b:Lc/c/a/p3;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/c/a/j1;->b:Lc/c/a/p3;

    .line 1
    iget-object v0, v0, Lc/c/a/p3;->b:Lcom/didjdk/adbhelper/RemoteActivity;

    iget-object v0, v0, Lcom/didjdk/adbhelper/RemoteActivity;->S:Landroid/widget/TextView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    return-void
.end method
