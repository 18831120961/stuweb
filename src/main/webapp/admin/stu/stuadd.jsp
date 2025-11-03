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
    <div class="panel-head" id="add"><strong><span class="icon-pencil-square-o"></span>增加学生</strong></div>
    <div class="body-content">
        <form method="post" class="form-x" action="${pageContext.request.contextPath}/admin/stu/stutoadd.do">
            <div class="form-group">
                <div class="label">
                    <label>学生名称：</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" value="" name="stuName" data-validate="required:请输入标题" />
                    <div class="tips"></div>
                </div>
            </div>


            <div class="form-group">
                <div class="label">
                    <label>学生密码：</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" value="" name="stuPass" data-validate="required:请输入标题" />
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>学生电话：</label>
                </div>
                <div class="field">
                    <input type="text" class="input w50" value="" name="stuPhone" data-validate="required:请输入标题" />
                    <div class="tips"></div>
                </div>
            </div>
            <div class="form-group">
                <div class="label">
                    <label>学生地址：</label>
                </div>
                <div class="field">
                    <textarea class="input" name="stuAddress" style=" height:90px;"></textarea>
                    <div class="tips"></div>
                </div>
            </div>

            <%--            <div class="form-group">--%>
            <%--                <div class="label">--%>
            <%--                    <label>老师时间：</label>--%>
            <%--                </div>--%>
            <%--                <div class="field">--%>
            <%--                    <input type="datetime-local" class="input w50" name="teaDate" />--%>
            <%--                    <div class="tips"></div>--%>
            <%--                </div>--%>
            <%--            </div>--%>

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
