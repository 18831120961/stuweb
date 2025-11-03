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
  <div class="panel-head"><strong class="icon-reorder"> 老师列表</strong></div>
  <div class="padding border-bottom">
    <button type="button" class="button border-yellow" onclick="window.location.href='${pageContext.request.contextPath}/admin/tea/teaAdd.jsp'">
      <span class="icon-plus-square-o"></span> 添加老师</button>
  </div>
  <table class="table table-hover text-center">
    <tr>
      <th width="5%">老师编号</th>
      <th width="10%">老师名称</th>
<%--      <th width="20%">老师日期</th>--%>
      <th width="10%">操作</th>
    </tr>
    <c:forEach items="${requestScope.tea13List}" var="tea13">
      <tr>
        <td>${tea13.teaId}</td>
        <td>${tea13.teaName}</td>
<%--        <td>${tea13.teaDate}</td>--%>
        <td><div class="button-group">
          <a class="button border-main" href="${pageContext.request.contextPath}/admin/tea/teatoedit.do?teaId=${tea13.teaId}"><span class="icon-edit"></span> 修改</a>
          <a class="button border-red" href="javascript:del(${tea13.teaId})">
            <span class="icon-trash-o"></span> 删除</a>
        </div></td>
      </tr>
    </c:forEach>
  </table>
</div>
<script>
  function del(teaId) {
    if(confirm("是否确认删除?")){
      location.href="${pageContext.request.contextPath}/admin/tea/teadel.do?teaId="+teaId;
    }
  }
</script>
</body>

</html>