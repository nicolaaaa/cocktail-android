.class public abstract Lcom/example/myapplication/data/AppDatabase;
.super Landroidx/room/RoomDatabase;
.source "AppDatabase.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/example/myapplication/data/AppDatabase$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0008\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/example/myapplication/data/AppDatabase;",
        "Landroidx/room/RoomDatabase;",
        "<init>",
        "()V",
        "recipeDao",
        "Lcom/example/myapplication/data/RecipeDao;",
        "Companion",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/example/myapplication/data/AppDatabase$Companion;

.field private static volatile INSTANCE:Lcom/example/myapplication/data/AppDatabase;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/example/myapplication/data/AppDatabase$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/example/myapplication/data/AppDatabase$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/example/myapplication/data/AppDatabase;->Companion:Lcom/example/myapplication/data/AppDatabase$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 9
    invoke-direct {p0}, Landroidx/room/RoomDatabase;-><init>()V

    .line 8
    return-void
.end method

.method public static final synthetic access$getINSTANCE$cp()Lcom/example/myapplication/data/AppDatabase;
    .locals 1

    .line 8
    sget-object v0, Lcom/example/myapplication/data/AppDatabase;->INSTANCE:Lcom/example/myapplication/data/AppDatabase;

    return-object v0
.end method

.method public static final synthetic access$setINSTANCE$cp(Lcom/example/myapplication/data/AppDatabase;)V
    .locals 0
    .param p0, "<set-?>"    # Lcom/example/myapplication/data/AppDatabase;

    .line 8
    sput-object p0, Lcom/example/myapplication/data/AppDatabase;->INSTANCE:Lcom/example/myapplication/data/AppDatabase;

    return-void
.end method


# virtual methods
.method public abstract recipeDao()Lcom/example/myapplication/data/RecipeDao;
.end method
