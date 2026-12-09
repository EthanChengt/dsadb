.class public final synthetic Lc/c/a/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/ConnectActivity;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/f;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    iput-object p2, p0, Lc/c/a/f;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/c/a/f;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    iget-object v1, p0, Lc/c/a/f;->c:Ljava/lang/String;

    .line 1
    iget-object v0, v0, Lcom/didjdk/adbhelper/ConnectActivity;->I:Lc/c/a/r3;

    invoke-virtual {v0, v1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    return-void
.end method
