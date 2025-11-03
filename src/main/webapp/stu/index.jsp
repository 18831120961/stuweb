<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-cn">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no"/>
    <meta name="renderer" content="webkit">
    <title>后台管理中心</title>
    <base href="${pageContext.request.contextPath}/">
    <link rel="stylesheet" href="css/pintuer.css">
    <link rel="stylesheet" href="css/admin.css">
    <script src="js/jquery.js"></script>
</head>
<body style="background-color:#f2f9fd;">
<div class="header bg-main">
    <div class="logo margin-big-left fadein-top">
        <h1><img src="images/y.jpg" class="radius-circle rotate-hover" height="50" alt=""/>
            学员[${sessionScope.stu13.stuName}]</h1>
    </div>
    <div class="head-l">
        <a href="" class="button button-little bg-green"  target="_blank">
            <span class="icon-home"></span> 前台首页</a> &nbsp;&nbsp;
        <a href="" class="button button-little bg-blue">
            <span class="icon-wrench"></span> 清除缓存</a> &nbsp;&nbsp;
        <a href="${pageContext.request.contextPath}/stu/logout.do" class="button button-little bg-red" >
            <span class="icon-power-off"></span> 退出登录</a>
    </div>
</div>
<div class="leftnav">
    <div class="leftnav-title"><strong><span class="icon-list"></span>菜单列表</strong></div>
    <h2><span class="icon-user"></span>课程操作</h2>
    <ul style="display:block">
        <li><a href="${pageContext.request.contextPath}/stu/subject/searchsel.do" target="right">
            <span class="icon-caret-right"></span>选课</a></li>
        <li><a href="${pageContext.request.contextPath}/stu/subject/searchhadsel.do" target="right">
            <span class="icon-caret-right"></span>已选课程</a></li>
    </ul>
    <h2><span class="icon-user"></span>个人操作</h2>
    <ul style="display:block">
        <li><a href="" target="right">
            <span class="icon-caret-right"></span>个人信息</a></li>
        <li><a href="" target="right">
            <span class="icon-caret-right"></span>修改密码</a></li>
    </ul>
</div>
<script type="text/javascript">
    $(function () {
        $(".leftnav h2").click(function () {
            $(this).next().slideToggle(200);
            $(this).toggleClass("on");
        })
        $(".leftnav ul li a").click(function () {
            $("#a_leader_txt").text($(this).text());
            $(".leftnav ul li a").removeClass("on");
            $(this).addClass("on");
        })
    });
</script>
<div class="admin">
    <iframe scrolling="auto" rameborder="0" width="100%" height="100%"
            src="${pageContext.request.contextPath}/stu/subject/searchsel.do"
            name="right"></iframe>
</div>
<div style="text-align:center;">
</div>
</body>
</html>