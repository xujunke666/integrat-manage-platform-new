package cn.iocoder.yudao.module.qualitysafety.dal.mysql.qualitySafetyFile;

import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.SystemMenuContract.SystemMenuContractDO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.qualitySafetyFile.QualitySafetyFileDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface QualitySafetyFileMapper extends BaseMapper<QualitySafetyFileDO> {
    List<SystemMenuContractDO> selectDefaultCatalogue(@Param("dictType") String dictType, @Param("parentId") int i);

    /**
     * 全局统计每个 directory_id 的文件数(树是共享的,所有项目一起算)。
     * 不带 project_id 过滤,因为目录树按 project_type 全局共享。
     * 返回所有非空 directory_id 的计数,调用方按需过滤(@Select 注解不支持 <foreach>)。
     */
    @Select("SELECT directory_id AS directoryId, COUNT(1) AS counts " +
            "FROM quality_safety_file " +
            "WHERE deleted = 0 AND directory_id IS NOT NULL " +
            "GROUP BY directory_id")
    List<FileCountVO> countAllByDirectoryId();
}
