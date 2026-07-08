package cn.iocoder.yudao.module.project.dal.mysql.project.projectStart;

import cn.iocoder.yudao.module.project.controller.admin.project.vo.ProjectContractDetailVO;
import cn.iocoder.yudao.module.project.dal.dataobject.project.projectStart.ProjectStartInfoDo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ProjectStartInfoMapper extends BaseMapper<ProjectStartInfoDo> {
    List<ProjectContractDetailVO> selectContractList(@Param("projectNumber") String projectNumber);

    List<ProjectContractDetailVO> selectContractListByContractNumber(@Param("contractNumber") String contractNumber);

    List<Map<String, Object>> selectSummaryList(@Param("contractNumbers") List<String> contractNumbers);
}
