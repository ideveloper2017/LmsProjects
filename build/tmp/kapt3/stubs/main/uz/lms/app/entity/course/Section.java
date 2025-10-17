package uz.lms.app.entity.course;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "sections")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0097\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\bH\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u00c6\u0003JC\u0010\u001b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u00d6\u0003J\t\u0010 \u001a\u00020\u0006H\u00d6\u0001J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0007\u001a\u00020\b8\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00068\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010\u00a8\u0006\""}, d2 = {"Luz/lms/app/entity/course/Section;", "Luz/lms/app/entity/BaseEntity;", "title", "", "description", "orderIndex", "", "course", "Luz/lms/app/entity/course/Course;", "lessons", "", "Luz/lms/app/entity/course/Lesson;", "(Ljava/lang/String;Ljava/lang/String;ILuz/lms/app/entity/course/Course;Ljava/util/List;)V", "getCourse", "()Luz/lms/app/entity/course/Course;", "getDescription", "()Ljava/lang/String;", "getLessons", "()Ljava/util/List;", "getOrderIndex", "()I", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "lms-backend"})
public class Section extends uz.lms.app.entity.BaseEntity {
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String title = null;
    @jakarta.persistence.Column(length = 1000)
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String description = null;
    @jakarta.persistence.Column(nullable = false)
    private final int orderIndex = 0;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "course_id", nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.entity.course.Course course = null;
    @jakarta.persistence.OneToMany(mappedBy = "section", cascade = {jakarta.persistence.CascadeType.ALL}, fetch = jakarta.persistence.FetchType.LAZY)
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<uz.lms.app.entity.course.Lesson> lessons = null;
    
    public Section(@jakarta.validation.constraints.NotBlank()
    @jakarta.validation.constraints.Size(max = 200)
    @org.jetbrains.annotations.NotNull()
    java.lang.String title, @jakarta.validation.constraints.Size(max = 1000)
    @org.jetbrains.annotations.Nullable()
    java.lang.String description, int orderIndex, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends uz.lms.app.entity.course.Lesson> lessons) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getTitle() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.String getDescription() {
        return null;
    }
    
    public int getOrderIndex() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.entity.course.Course getCourse() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<uz.lms.app.entity.course.Lesson> getLessons() {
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
    
    public final int component3() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.course.Course component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<uz.lms.app.entity.course.Lesson> component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.course.Section copy(@jakarta.validation.constraints.NotBlank()
    @jakarta.validation.constraints.Size(max = 200)
    @org.jetbrains.annotations.NotNull()
    java.lang.String title, @jakarta.validation.constraints.Size(max = 1000)
    @org.jetbrains.annotations.Nullable()
    java.lang.String description, int orderIndex, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends uz.lms.app.entity.course.Lesson> lessons) {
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