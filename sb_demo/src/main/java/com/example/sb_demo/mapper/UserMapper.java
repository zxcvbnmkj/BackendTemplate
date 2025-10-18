package com.example.sb_demo.mapper;
import com.example.sb_demo.entity.User;
import org.apache.ibatis.annotations.*;
import java.util.List;

// @Mapper 具有重要作用，表面当前类为接口类，告知 MyBatis 这是一个数据访问接口，绝对不可省略。但是有简写方法
// 只需要在启动类的上方写上：@MapperScan("com.example.sb_demo.mapper")就可以不用在每一个 mapper 类上方都加 @Mapper 注解
// @MapperScan("com.example.sb_demo.mapper")意为扫描mapper包下的所有接口
@Mapper
public interface UserMapper {
    // 查询所有用户
    @Select("SELECT * FROM user")
    List<User> findAll();

    // 根据ID查询用户
    @Select("SELECT * FROM user WHERE id = #{id}")
    User findById(Long id);

    // 插入用户
    @Insert("INSERT INTO user (name, age) VALUES (#{name}, #{age})")
    // 前者表示使用数据库的自增主键；后者表示将生成的自增 ID 设置到 User 对象的 id 属性中
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    // 更新用户
    @Update("UPDATE user SET name = #{name}, age = #{age} WHERE id = #{id}")
    int update(User user);

    // 删除用户
    @Delete("DELETE FROM user WHERE id = #{id}")
    int deleteById(Long id);
}
