package cn.iocoder.yudao.module.contract.service.contractTree;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.contract.controller.admin.contractTree.vo.ContractTreeVo;
import cn.iocoder.yudao.module.contract.dal.dataobject.contractTree.ContractTreeDo;
import cn.iocoder.yudao.module.contract.dal.mysql.contractTree.ContractTreeMapper;
import cn.iocoder.yudao.module.system.dal.redis.RedisKeyConstants;
import cn.iocoder.yudao.module.system.enums.permission.MenuTypeEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.google.common.annotations.VisibleForTesting;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.system.dal.dataobject.permission.MenuDO.ID_ROOT;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

@Service
@Slf4j
public class ContractTreeServiceImpl implements ContractTreeService {


    @Resource
    private ContractTreeMapper menuContractMapper;

    /**
     * 校验父菜单是否合法
     * <p>
     * 1. 不能设置自己为父菜单
     * 2. 父菜单不存在
     * 3. 父菜单必须是 {@link MenuTypeEnum#MENU} 菜单类型
     *
     * @param parentId 父菜单编号
     * @param childId  当前菜单编号
     */
    @VisibleForTesting
    void validateParentMenu(Long parentId, Long childId) {
        if (parentId == null || ID_ROOT.equals(parentId)) {
            return;
        }
        // 不能设置自己为父菜单
        if (parentId.equals(childId)) {
            throw exception(MENU_PARENT_ERROR);
        }
        ContractTreeDo menu = menuContractMapper.selectById(parentId);
        // 父菜单不存在
        if (menu == null) {
            throw exception(MENU_PARENT_NOT_EXISTS);
        }
    }

    /**
     * 校验菜单是否合法
     * <p>
     * 1. 校验相同父菜单编号下，是否存在相同的菜单名
     *
     * @param name     菜单名字
     * @param parentId 父菜单编号
     * @param id       菜单编号
     */
    @VisibleForTesting
    void validateMenu(Long parentId, String name, Long id) {
        ContractTreeDo menu = menuContractMapper.selectOne(new LambdaQueryWrapper<ContractTreeDo>()
                .eq(ContractTreeDo::getParentId, parentId).eq(ContractTreeDo::getName, name)
        );
        if (menu == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的菜单
        if (id == null) {
            throw exception(MENU_NAME_DUPLICATE);
        }
        if (!menu.getId().equals(id)) {
            throw exception(MENU_NAME_DUPLICATE);
        }
    }

    @Override
    @CacheEvict(value = RedisKeyConstants.CONTRACT_TREE_ID_LIST, key = "#createReqVO.permission",
            condition = "#createReqVO.permission != null")
    public Long createMenu(ContractTreeVo createReqVO) {
        // 校验父菜单存在
        validateParentMenu(createReqVO.getParentId(), null);
        // 校验菜单（自己）
        validateMenu(createReqVO.getParentId(), createReqVO.getName(), null);

        // 插入数据库
        ContractTreeDo menu = BeanUtils.toBean(createReqVO, ContractTreeDo.class);

        menuContractMapper.insert(menu);
        // 返回
        return menu.getId();
    }

    @Override
    @CacheEvict(value = RedisKeyConstants.CONTRACT_TREE_ID_LIST,
            allEntries = true) // allEntries 清空所有缓存，因为 permission 如果变更，涉及到新老两个 permission。直接清理，简单有效
    public void updateMenu(ContractTreeVo updateReqVO) {
        // 校验更新的菜单是否存在
        if (menuContractMapper.selectById(updateReqVO.getId()) == null) {
            throw exception(MENU_NOT_EXISTS);
        }
        // 校验父菜单存在
        validateParentMenu(updateReqVO.getParentId(), updateReqVO.getId());
        // 校验菜单（自己）
        validateMenu(updateReqVO.getParentId(), updateReqVO.getName(), updateReqVO.getId());

        // 更新到数据库
        ContractTreeDo updateObj = BeanUtils.toBean(updateReqVO, ContractTreeDo.class);
        menuContractMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = RedisKeyConstants.CONTRACT_TREE_ID_LIST,
            allEntries = true) // allEntries 清空所有缓存，因为此时不知道 id 对应的 permission 是多少。直接清理，简单有效
    public void deleteMenu(Long id) {
        // 校验是否还有子菜单
        Long count = menuContractMapper.selectCount(new LambdaQueryWrapper<ContractTreeDo>()
                .eq(ContractTreeDo::getParentId, id)
        );
        if (count > 0) {
            throw exception(MENU_EXISTS_CHILDREN);
        }
        // 校验删除的菜单是否存在
        if (menuContractMapper.selectById(id) == null) {
            throw exception(MENU_NOT_EXISTS);
        }
        // 标记删除
        menuContractMapper.deleteById(id);

    }

    @Override
    public List<ContractTreeDo> getMenuList(ContractTreeVo reqVO) {
        return menuContractMapper.selectList(new LambdaQueryWrapper<ContractTreeDo>()
                .eq(ContractTreeDo::getParentId, 0)
                .eq(ContractTreeDo::getDeleted, 0)
        );
    }

    @Override
    public ContractTreeDo getMenu(Long id) {
        return menuContractMapper.selectById(id);
    }

    @Override
    public Long createDictType(ContractTreeVo createReqVO) {
        ContractTreeDo bean = BeanUtils.toBean(createReqVO, ContractTreeDo.class);
        bean.setParentId(0L);
        menuContractMapper.insert(bean);
        return bean.getId();
    }

    @Override
    public List<ContractTreeDo> getDictTypeMenuList(ContractTreeVo reqVO) {
        return menuContractMapper.selectList(new LambdaQueryWrapper<ContractTreeDo>()
                .ne(ContractTreeDo::getId, reqVO.getParentId())
                .eq(ContractTreeDo::getDictType, reqVO.getDictType())
                .eq(ContractTreeDo::getDeleted, 0)
        );
    }
}
