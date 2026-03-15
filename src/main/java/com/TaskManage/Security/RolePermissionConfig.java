package com.TaskManage.Security;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import com.TaskManage.Enum.Permission;
import com.TaskManage.Enum.Role;

public class RolePermissionConfig {
    public static Map<Role,Set<Permission>>getRoleBasedPermissions(){
        Map<Role,Set<Permission>>rolePermissions=new HashMap<>();
        rolePermissions.put(Role.ADMIN,new HashSet<>(Arrays.asList(Permission.ISSUE_VIEW,Permission.ISSUE_EDIT,Permission.ISSUE_CREATE,Permission.ISSUE_DELETE,Permission.COMMENT_ADD,Permission.COMMENT_DELETE,Permission.USER_MANAGE)));
        rolePermissions.put(Role.MANAGER,new HashSet<>(Arrays.asList(Permission.ISSUE_VIEW,Permission.ISSUE_EDIT,Permission.ISSUE_CREATE,Permission.COMMENT_ADD,Permission.COMMENT_DELETE)));
        rolePermissions.put(Role.DEVELOPER,new HashSet<>(Arrays.asList(Permission.ISSUE_VIEW,Permission.ISSUE_EDIT,Permission.COMMENT_ADD)));
        rolePermissions.put(Role.TESTER,new HashSet<>(Arrays.asList(Permission.ISSUE_VIEW,Permission.COMMENT_ADD)));
        return rolePermissions;
    }
}
