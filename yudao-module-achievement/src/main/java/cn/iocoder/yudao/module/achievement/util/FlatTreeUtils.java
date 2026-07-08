package cn.iocoder.yudao.module.achievement.util;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.achievement.enums.ErrorCodeConstants.PROJECT_TREE_NODE_DUPLICATED;

/**
 * 用List保存的树结构工具
 *
 * @@author wang
 * @since 2025-10-29
 */
public class FlatTreeUtils {
    public static <T, K> int calculateDepth(Map<K, T> nodeMap,
                               Map<K, List<T>> parentToChildrenMap,
                               Function<T, K> idValue,
                               K currentNodeId) {
        T currentNode = nodeMap.get(currentNodeId);
        if (currentNode == null) {
            throw new RuntimeException("节点不存在, id=" + currentNode);
        }

        // 获取当前节点的所有子节点
        List<T> children = parentToChildrenMap.get(currentNodeId);
        if (children == null || children.isEmpty()) {
            return 1; // 当前节点是叶子节点，深度为1
        }

        int maxChildDepth = 0;
        for (T child : children) {
            K childId = idValue.apply(child);
            int childDepth = calculateDepth(nodeMap, parentToChildrenMap, idValue, childId);
            if (childDepth > maxChildDepth) {
                maxChildDepth = childDepth;
            }
        }

        return maxChildDepth + 1;
    }

    public static <T, K> void visitChildren(Map<K, List<T>> parentToChildrenMap,
                                            Function<T, K> idValue,
                                            K currentNodeId,
                                            boolean ignoreDuplicated,
                                            Consumer<Collection<K>> action) {
        List<T> childrenList = parentToChildrenMap.get(currentNodeId);
        if (CollUtil.isEmpty(childrenList)) {
            return;
        }

        Set<K> visitedSet = new HashSet<>();
        Set<K> childIds = CollectionUtils.convertSet(childrenList, idValue);
        while (CollUtil.isNotEmpty(childIds)) {
            if (ignoreDuplicated) {
                childIds.removeAll(visitedSet);
                if (CollUtil.isEmpty(childIds)) {
                    break;
                }
            } else {
                if (CollUtil.containsAny(childIds, visitedSet)) {
                    throw exception(PROJECT_TREE_NODE_DUPLICATED);
                }
            }

            visitedSet.addAll(childIds);
            action.accept(childIds);

            // 获取孙子节点
            Set<K> grandsonIds = new HashSet<>();
            for (K childId : childIds) {
                childrenList = parentToChildrenMap.get(childId);
                if (CollUtil.isEmpty(childrenList)) {
                    continue;
                }
                grandsonIds.addAll(CollectionUtils.convertSet(childrenList, idValue));
            }
            childIds = grandsonIds;
        }
    }
}
