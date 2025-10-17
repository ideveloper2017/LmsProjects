package uz.lms.app.repository.course;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH&J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\r"}, d2 = {"Luz/lms/app/repository/course/SectionRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Luz/lms/app/entity/course/Section;", "", "countByCourse", "course", "Luz/lms/app/entity/course/Course;", "findByCourseAndOrderIndex", "Ljava/util/Optional;", "orderIndex", "", "findByCourseOrderByOrderIndex", "", "lms-backend"})
public abstract interface SectionRepository extends org.springframework.data.jpa.repository.JpaRepository<uz.lms.app.entity.course.Section, java.lang.Long> {
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.course.Section> findByCourseOrderByOrderIndex(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.Optional<uz.lms.app.entity.course.Section> findByCourseAndOrderIndex(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course, int orderIndex);
    
    public abstract long countByCourse(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
}