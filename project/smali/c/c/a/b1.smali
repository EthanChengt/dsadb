.class public final synthetic Lc/c/a/b1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/MainActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/b1;->b:Lcom/didjdk/adbhelper/MainActivity;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/c/a/b1;->b:Lcom/didjdk/adbhelper/MainActivity;

    .line 1
    iget-boolean v1, v0, Lcom/didjdk/adbhelper/MainActivity;->q:Z

    if-nez v1, :cond_0

    const-wide/16 v1, 0x64

    iput-wide v1, v0, Lcom/didjdk/adbhelper/MainActivity;->s:J

    :cond_0
    iget-object v0, v0, Lcom/didjdk/adbhelper/MainActivity;->J:Lc/c/a/r3;

    const-string v1, ""

    invoke-virtual {v0, v1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    return-void
.end method
