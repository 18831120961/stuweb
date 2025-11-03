<%@ page contentType="text/html;charset=UTF-8" language="java" %>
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
    <script>
        function setPage(p){
            document.getElementById("pageNum").value = p;
            search();
        }
        function search(){
            document.getElementById("listform").submit();
        }
    </script>
</head>
<body>
<form method="post" action="${pageContext.request.contextPath}/stu/subject/searchhadsel.do" name="listform" id="listform">
    <input type="hidden" name="pageNum" id="pageNum" value="1">
    <div class="panel admin-panel">
        <div class="panel-head"><strong class="icon-reorder"> 选课列表</strong></div>
        <div class="padding border-bottom" >
            <ul class="search" style="padding-left:100px;">
                <li>搜索：</li>
                <li>
                    <input type="text" placeholder="请输入课程名称" name="subjectName" value="${param.subjectName}" class="input" style="width:250px; line-height:17px;display:inline-block" />
                </li>
                <li>
                    <select name="teaId" class="input" style="width:200px; line-height:17px;">
                        <option value="-1">所有老师</option>
                        <c:forEach items="${applicationScope.teaList}" var="tea">
                            <option value="${tea.teaId}" ${ param.teaId eq tea.teaId ?'selected':''} >
                                    ${tea.teaName}
                            </option>
                        </c:forEach>
                    </select>
                </li>
                <a href="javascript:search()" class="button border-main icon-search"> 搜索</a>
            </ul>
        </div>
        <table class="table table-hover text-center">
            <tr>
                <th width="10%" style="text-align:left; padding-left:20px;">课程编号</th>
                <th width="20%">课程名称</th>
                <th width="20%">老师名称</th>
                <th width="30%">课程描述</th>
                <th width="10%">操作</th>
            </tr>
            <c:forEach items="${requestScope.pageInfo.list}" var="subject">
                <tr>
                    <td style="text-align:left; padding-left:20px;">
                        <input type="checkbox" name="subjectId" value="${subject.subjectId}" class="itemCheckbox"/>${subject.subjectId}
                    </td>
                    <td width="10%">${subject.subjectName}</td>
                    <td width="10%">${subject.subjectTea.teaName}</td>
                    <td width="20%">${subject.subjectDesc}</td>
                    <td><div class="button-group">
                        <a class="button border-main" href="${pageContext.request.contextPath}/stu/subject/hadselect.do?subjectId=${subject.subjectId}"><span class="icon-edit"></span> 退课</a>
                    </div></td>
                </tr>
            </c:forEach>
            <tr>
                <td style="text-align:left; padding:19px 0;padding-left:20px;">
                    <input type="checkbox" id="checkAll"/>全选
                </td>
                <td colspan="4" style="text-align:left;padding-left:20px;">
                    <a href="javascript:void(0)" style="padding:5px 15px; margin:0 10px;" class="button border-blue icon-edit" > 批量选课</a>
                </td>
            </tr>
            <tr>
                <td colspan="5"><div class="pagelist">
                    <c:choose>
                        <c:when test="${requestScope.pageInfo.isFirstPage}">
                            <a href="javascript:void(0)">首页</a>
                            <a href="javascript:void(0)">上一页</a>
                        </c:when>
                        <c:otherwise>
                            <a href="javascript:setPage(1)">首页</a>
                            <a href="javascript:setPage(${requestScope.pageInfo.prePage})">上一页</a>
                        </c:otherwise>
                    </c:choose>
                    <c:forEach items="${requestScope.pageInfo.navigatepageNums}" var="n">
                        <c:choose>
                            <c:when test="${requestScope.pageInfo.pageNum eq n}">
                                <span class="current">${n}</span>
                            </c:when>
                            <c:otherwise>
                                <a href="javascript:setPage(${n})">${n}</a>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                    <c:choose>
                        <c:when test="${requestScope.pageInfo.isLastPage}">
                            <a href="javascript:void(0)">下一页</a>
                            <a href="javascript:void(0)">尾页</a>
                        </c:when>
                        <c:otherwise>
                            <a href="javascript:setPage(${requestScope.pageInfo.nextPage})">下一页</a>
                            <a href="javascript:setPage(${requestScope.pageInfo.pages})">尾页</a>
                        </c:otherwise>
                    </c:choose>
                </div></td>
            </tr>
        </table>
    </div>
</form>
</body>
</html>