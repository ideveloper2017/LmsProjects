package uz.lms.app.entity.course;

@jakarta.persistence.Entity()
@jakarta.persistence.Table(name = "courses")
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0097\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u00a2\u0006\u0002\u0010\u0010J\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010*\u001a\u00020\bH\u00c6\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\t\u0010,\u001a\u00020\fH\u00c6\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u00c6\u0003J`\u0010.\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u00c6\u0001\u00a2\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u000102H\u00d6\u0003J\t\u00103\u001a\u00020\nH\u00d6\u0001J\t\u00104\u001a\u00020\u0003H\u00d6\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0007\u001a\u00020\b8\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e\u00a2\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010\u0002\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u0016\u0010\u000b\u001a\u00020\f8\u0016X\u0097\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&\u00a8\u00065"}, d2 = {"Luz/lms/app/entity/course/Course;", "Luz/lms/app/entity/BaseEntity;", "title", "", "description", "price", "Ljava/math/BigDecimal;", "isPublished", "", "maxStudents", "", "tutor", "Luz/lms/app/entity/user/User;", "sections", "", "Luz/lms/app/entity/course/Section;", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;ZLjava/lang/Integer;Luz/lms/app/entity/user/User;Ljava/util/List;)V", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "()Z", "setPublished", "(Z)V", "getMaxStudents", "()Ljava/lang/Integer;", "setMaxStudents", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPrice", "()Ljava/math/BigDecimal;", "setPrice", "(Ljava/math/BigDecimal;)V", "getSections", "()Ljava/util/List;", "getTitle", "setTitle", "getTutor", "()Luz/lms/app/entity/user/User;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;ZLjava/lang/Integer;Luz/lms/app/entity/user/User;Ljava/util/List;)Luz/lms/app/entity/course/Course;", "equals", "other", "", "hashCode", "toString", "lms-backend"})
public class Course extends uz.lms.app.entity.BaseEntity {
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.NotNull()
    private java.lang.String title;
    @jakarta.persistence.Column(length = 1000)
    @org.jetbrains.annotations.Nullable()
    private java.lang.String description;
    @jakarta.persistence.Column(precision = 10, scale = 2)
    @org.jetbrains.annotations.Nullable()
    private java.math.BigDecimal price;
    @jakarta.persistence.Column(nullable = false)
    private boolean isPublished;
    @jakarta.persistence.Column(nullable = false)
    @org.jetbrains.annotations.Nullable()
    private java.lang.Integer maxStudents;
    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "tutor_id", nullable = false)
    @org.jetbrains.annotations.NotNull()
    private final uz.lms.app.entity.user.User tutor = null;
    @jakarta.persistence.OneToMany(mappedBy = "course", cascade = {jakarta.persistence.CascadeType.ALL}, fetch = jakarta.persistence.FetchType.LAZY)
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<uz.lms.app.entity.course.Section> sections = null;
    
    public Course(@jakarta.validation.constraints.NotBlank()
    @jakarta.validation.constraints.Size(max = 200)
    @org.jetbrains.annotations.NotNull()
    java.lang.String title, @jakarta.validation.constraints.Size(max = 1000)
    @org.jetbrains.annotations.Nullable()
    java.lang.String description, @org.jetbrains.annotations.Nullable()
    java.math.BigDecimal price, boolean isPublished, @org.jetbrains.annotations.Nullable()
    java.lang.Integer maxStudents, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User tutor, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends uz.lms.app.entity.course.Section> sections) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getTitle() {
        return null;
    }
    
    public void setTitle(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.String getDescription() {
        return null;
    }
    
    public void setDescription(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.math.BigDecimal getPrice() {
        return null;
    }
    
    public void setPrice(@org.jetbrains.annotations.Nullable()
    java.math.BigDecimal p0) {
    }
    
    public boolean isPublished() {
        return false;
    }
    
    public void setPublished(boolean p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public java.lang.Integer getMaxStudents() {
        return null;
    }
    
    public void setMaxStudents(@org.jetbrains.annotations.Nullable()
    java.lang.Integer p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public uz.lms.app.entity.user.User getTutor() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public java.util.List<uz.lms.app.entity.course.Section> getSections() {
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
    public final java.math.BigDecimal component3() {
        return null;
    }
    
    public final boolean component4() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.user.User component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<uz.lms.app.entity.course.Section> component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final uz.lms.app.entity.course.Course copy(@jakarta.validation.constraints.NotBlank()
    @jakarta.validation.constraints.Size(max = 200)
    @org.jetbrains.annotations.NotNull()
    java.lang.String title, @jakarta.validation.constraints.Size(max = 1000)
    @org.jetbrains.annotations.Nullable()
    java.lang.String description, @org.jetbrains.annotations.Nullable()
    java.math.BigDecimal price, boolean isPublished, @org.jetbrains.annotations.Nullable()
    java.lang.Integer maxStudents, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User tutor, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends uz.lms.app.entity.course.Section> sections) {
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