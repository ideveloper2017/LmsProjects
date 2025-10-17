package uz.lms.app.repository.grade;

@org.springframework.stereotype.Repository()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\bg\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001c\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH'J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH&J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0001\u0010\u0007\u001a\u00020\bH'\u00a2\u0006\u0002\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'\u00a2\u0006\u0002\u0010\u0012\u00a8\u0006\u0013"}, d2 = {"Luz/lms/app/repository/grade/GradeRepository;", "Lorg/springframework/data/jpa/repository/JpaRepository;", "Luz/lms/app/entity/grade/Grade;", "", "countGradesByStudentAndCourse", "student", "Luz/lms/app/entity/user/User;", "course", "Luz/lms/app/entity/course/Course;", "findByCourse", "", "findByStudent", "findByStudentAndCourse", "findByStudentOrderByCreatedDateDesc", "getAverageScoreByCourse", "", "(Luz/lms/app/entity/course/Course;)Ljava/lang/Double;", "getAverageScoreByStudent", "(Luz/lms/app/entity/user/User;)Ljava/lang/Double;", "lms-backend"})
public abstract interface GradeRepository extends org.springframework.data.jpa.repository.JpaRepository<uz.lms.app.entity.grade.Grade, java.lang.Long> {
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.grade.Grade> findByStudent(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.grade.Grade> findByCourse(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.grade.Grade> findByStudentAndCourse(@org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student, @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT g FROM Grade g WHERE g.student = :student ORDER BY g.createdDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<uz.lms.app.entity.grade.Grade> findByStudentOrderByCreatedDateDesc(@org.springframework.data.repository.query.Param(value = "student")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT AVG(CAST(g.score AS DOUBLE)) FROM Grade g WHERE g.course = :course")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Double getAverageScoreByCourse(@org.springframework.data.repository.query.Param(value = "course")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT AVG(CAST(g.score AS DOUBLE)) FROM Grade g WHERE g.student = :student")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Double getAverageScoreByStudent(@org.springframework.data.repository.query.Param(value = "student")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student);
    
    @org.springframework.data.jpa.repository.Query(value = "SELECT COUNT(g) FROM Grade g WHERE g.student = :student AND g.course = :course")
    public abstract long countGradesByStudentAndCourse(@org.springframework.data.repository.query.Param(value = "student")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.user.User student, @org.springframework.data.repository.query.Param(value = "course")
    @org.jetbrains.annotations.NotNull()
    uz.lms.app.entity.course.Course course);
}