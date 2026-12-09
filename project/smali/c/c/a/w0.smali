.class public final synthetic Lc/c/a/w0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/FilePickerActivity$f;

.field public final synthetic c:Lcom/didjdk/adbhelper/FilePickerActivity$g;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/FilePickerActivity$f;Lcom/didjdk/adbhelper/FilePickerActivity$g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/w0;->b:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iput-object p2, p0, Lc/c/a/w0;->c:Lcom/didjdk/adbhelper/FilePickerActivity$g;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Lc/c/a/w0;->b:Lcom/didjdk/adbhelper/FilePickerActivity$f;

    iget-object v0, p0, Lc/c/a/w0;->c:Lcom/didjdk/adbhelper/FilePickerActivity$g;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$d0;->e()I

    move-result v0

    iget-object p1, p1, Lcom/didjdk/adbhelper/FilePickerActivity$f;->c:Lcom/didjdk/adbhelper/FilePickerActivity;

    .line 3
    iget-object p1, p1, Lcom/didjdk/adbhelper/FilePickerActivity;->y:Landroid/util/SparseBooleanArray;

    .line 4
    invoke-virtual {p1, v0}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-virtual {p1, v0, v1}, Landroid/util/SparseBooleanArray;->put(IZ)V

    return-void
.end method
