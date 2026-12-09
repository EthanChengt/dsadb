.class public Lc/c/a/w2$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/w2;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lc/c/a/w2;


# direct methods
.method public constructor <init>(Lc/c/a/w2;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/w2$b;->b:Lc/c/a/w2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lc/c/a/w2$b;->b:Lc/c/a/w2;

    iget-object v0, v0, Lc/c/a/w2;->b:Lcom/didjdk/adbhelper/AppPickerActivity;

    .line 1
    iget-object v0, v0, Lcom/didjdk/adbhelper/AppPickerActivity;->t:Landroid/widget/ProgressBar;

    const/16 v1, 0x8

    .line 2
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    iget-object v0, p0, Lc/c/a/w2$b;->b:Lc/c/a/w2;

    iget-object v0, v0, Lc/c/a/w2;->b:Lcom/didjdk/adbhelper/AppPickerActivity;

    .line 3
    iget-object v1, v0, Lcom/didjdk/adbhelper/AppPickerActivity;->q:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    iget-object v0, v0, Lcom/didjdk/adbhelper/AppPickerActivity;->r:Lcom/didjdk/adbhelper/AppPickerActivity$a;

    .line 5
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    iget-object v0, p0, Lc/c/a/w2$b;->b:Lc/c/a/w2;

    iget-object v0, v0, Lc/c/a/w2;->b:Lcom/didjdk/adbhelper/AppPickerActivity;

    .line 6
    iget-object v0, v0, Lcom/didjdk/adbhelper/AppPickerActivity;->r:Lcom/didjdk/adbhelper/AppPickerActivity$a;

    .line 7
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$g;->a:Landroidx/recyclerview/widget/RecyclerView$h;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$h;->b()V

    return-void
.end method
