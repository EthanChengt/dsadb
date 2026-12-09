.class public Lb/w/o$a;
.super Lb/w/l;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/w/o;->y()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/w/i;


# direct methods
.method public constructor <init>(Lb/w/o;Lb/w/i;)V
    .locals 0

    iput-object p2, p0, Lb/w/o$a;->a:Lb/w/i;

    invoke-direct {p0}, Lb/w/l;-><init>()V

    return-void
.end method


# virtual methods
.method public e(Lb/w/i;)V
    .locals 1

    iget-object v0, p0, Lb/w/o$a;->a:Lb/w/i;

    invoke-virtual {v0}, Lb/w/i;->y()V

    invoke-virtual {p1, p0}, Lb/w/i;->v(Lb/w/i$d;)Lb/w/i;

    return-void
.end method
