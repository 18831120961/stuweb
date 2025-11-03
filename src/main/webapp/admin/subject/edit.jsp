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
</head>
<body>
<div class="panel admin-panel">
    <div class="panel-head" id="add"><strong><span class="icon-pencil-square-o"></span>修改课程</strong></div>
    <div class="body-content">
        <form method="post" class="form-x" action="${pageContext.request.contextPath}/admin/subject/edit.do">
            <input type="hidden" name="subjectId" value="${requestScope.subject13.subjectId}">
            <div class="form-group">
                <div class="label">
                    <label>课程名称：</label>
                </div>
                <div class="field">
                    <input class="input w50" name="subjectName" value="${requestScope.subject13.subjectName}" data-validate="required:请输入课程名称" />
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>课程老师：</label>
                </div>
                <div class="field">
                    <select name="subjectTeaId" class="input w50">
                        <c:forEach items="${applicationScope.teaList}" var="tea">
                            <c:choose>
                                <c:when test="${requestScope.subject13.subjectTeaId eq tea.teaId}">
                                    <option value="${tea.teaId}" selected >${tea.teaName}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${tea.teaId}" >${tea.teaName}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>课程描述：</label>
                </div>
                <div class="field">
                    <textarea class="input" name="subjectDesc" style=" height:90px;">${requestScope.subject13.subjectDesc}</textarea>
                    <div class="tips"></div>
                </div>
            </div>

            <div class="form-group">
                <div class="label">
                    <label></label>
                </div>
                <div class="field">
                    <button class="button bg-main icon-check-square-o" type="submit"> 提交</button>
                </div>
            </div>
        </form>
    </div>
</div>

</body></html>
