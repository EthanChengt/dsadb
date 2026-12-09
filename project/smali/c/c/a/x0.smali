.class public final synthetic Lc/c/a/x0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/FilePickerActivity$g;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/FilePickerActivity$g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x0;->b:Lcom/didjdk/adbhelper/FilePickerActivity$g;

    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 0

    iget-object p1, p0, Lc/c/a/x0;->b:Lcom/didjdk/adbhelper/FilePickerActivity$g;

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$d0;->e()I

    const/4 p1, 0x1

    return p1
.end method
