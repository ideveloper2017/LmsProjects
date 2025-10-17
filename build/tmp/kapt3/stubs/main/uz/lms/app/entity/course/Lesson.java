package uz.lms.app.entity.course;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "lessons")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0097\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\tH\u00c6\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u0007H\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00078\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\b\u001a\u00020\t8\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006\u001f"}, d2 = {"Luz/lms/app/entity/course/Lesson;", "Luz/lms/app/entity/BaseEntity;", "title", "", "content", "videoUrl", "orderIndex", "", "section", "Luz/lms/app/entity/course/Section;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILuz/lms/app/entity/course/Section;)V", "getContent", "()Ljava/lang/String;", "getOrderIndex", "()I", "getSection", "()Luz/lms/app/entity/course/Section;", "getTitle", "getVideoUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "lms-backend"})
public class Lesson extends uz.lms.app.entity.BaseEntity {
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String title = null;
    @jakarta.persistence.Column(length = 2000)
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String content = null;
    @jakarta.persistence.Column()
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String videoUrl = null;
    @jakarta.persistence.Column(nullable = false)
    private final int orderIndex = 0;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "section_id", nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.entity.course.Section section = null;
    
    public Lesson(@jakarta.validation.constraints.NotBlank()
    @jakarta.validation.constraints.Size(max = 200)
    @org.jetbrains.annotations.NotNull()
    java.lang.String title, @jakarta.validation.constraints.Size(max = 2000)
    @org.jetbrains.annotations.Nullable()
    java.lang.String content, @org.jetbrains.annotations.Nullable()
    java.lang.String videoUrl, int orderIndex, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Section section) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getTitle() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.String getContent() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.String getVideoUrl() {
        return null;
    }
    
    public int getOrderIndex() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.entity.course.Section getSection() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.course.Section component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.course.Lesson copy(@jakarta.validation.constraints.NotBlank()
    @jakarta.validation.constraints.Size(max = 200)
    @org.jetbrains.annotations.NotNull()
    java.lang.String title, @jakarta.validation.constraints.Size(max = 2000)
    @org.jetbrains.annotations.Nullable()
    java.lang.String content, @org.jetbrains.annotations.Nullable()
    java.lang.String videoUrl, int orderIndex, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Section section) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}