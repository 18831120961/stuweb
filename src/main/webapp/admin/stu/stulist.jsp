<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-cn">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
<meta name="renderer" content="webkit">
<title></title>
<base href="${pageContext.request.contextPath}/">
<link rel="stylesheet" href="css/pintuer.css">
<link rel="stylesheet" href="css/admin.css">
<script src="js/jquery.js"></script>
<script src="js/pintuer.js"></script>
</head>
<body>
<div class="panel admin-panel">
  <div class="panel-head"><strong class="icon-reorder"> 学生列表</strong></div>
  <div class="padding border-bottom">
    <button type="button" class="button border-yellow" onclick="window.location.href='${pageContext.request.contextPath}/admin/stu/stuadd.jsp'">
      <span class="icon-plus-square-o"></span> 添加学生</button>
  </div>
  <table class="table table-hover text-center">
    <tr>
      <th width="100" style="text-align:left; padding-left:20px;">ID</th>
      <th width="5%">学生编号</th>
      <th width="10%">学生名称</th>
      <th width="10%">学生电话</th>
      <th width="10%">学生地址</th>
      <th width="20%">学生选课</th>
      <th width="10%">课程成绩</th>
      <th width="10%">操作</th>
    </tr>
    <c:forEach items="${requestScope.stu13List}" var="stu13">
    <tr>
      <td style="text-align:left; padding-left:20px;"><input type="checkbox" name="id[]" value="${stu13.stuId}" />
      <td>${stu13.stuId}</td>
      <td>${stu13.stuName}</td>
      <td>${stu13.stuPhone}</td>
       <td>${stu13.stuAddress}</td>
      <td><div class="button-group">
        <a class="button border-main" href="${pageContext.request.contextPath}/admin/stu/stutoedit.do?stuId=${stu13.stuId}"><span class="icon-edit"></span> 修改</a>
        <a class="button border-red" href="javascript:del(${stu13.stuId})">
          <span class="icon-trash-o"></span> 删除</a>

      </div></td>
    </tr>
    </c:forEach>
  </table>
</div>
<tr>
  <td style="text-align:left; padding:19px 0;padding-left:20px;"><input type="checkbox" id="checkall"/>
    全选 </td>
  <td colspan="7" style="text-align:left;padding-left:20px;"><a href="javascript:void(0)" class="button border-red icon-trash-o" style="padding:5px 15px;" onclick="DelSelect()"> 删除</a>

</tr>

<script>
  function del(stuId) {
    if(confirm("是否确认删除?")){
      location.href="${pageContext.request.contextPath}/admin/stu/studel.do?stuId="+stuId;
    }
  }
  $("#checkall").click(function(){
    $("input[name='id[]']").each(function(){
      if (this.checked) {
        this.checked = false;
      }
      else {
        this.checked = true;
      }
    });
  })

  //批量删除
  // 批量删除 - 增强版
  function DelSelect(){
    var Checkbox = false;
    var stuIds = ""; // 收集选中的ID

    // 遍历所有选中的checkbox
    $("input[name='id[]']:checked").each(function(){
      var val = $(this).val();
      // 验证ID值是否存在且不为空，并且是有效数字
      if (val && val.toString().trim() !== "" && !isNaN(val) && parseInt(val) > 0) {
        stuIds += val + ",";
        Checkbox = true;
      }
    });

    if (Checkbox){
      // 移除末尾的逗号
      stuIds = stuIds.substring(0, stuIds.length - 1);

      // 最终检查stuIds是否为空
      if (!stuIds || stuIds.trim() === "") {
        alert("请选择有效的内容进行删除!");
        return false;
      }

      var t = confirm("您确认要删除选中的内容吗？");
      if (t == false) return false;
      location.href = "${pageContext.request.contextPath}/admin/stu/studels.do?stuIds=" + encodeURIComponent(stuIds);
    }
    else{
      alert("请选择您要删除的内容!");
      return false;
    }
  }
</script>


</body>
</html>