<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>学生管理系统 - 登录中心</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Microsoft YaHei', Arial, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            overflow: hidden;
        }

        .container {
            text-align: center;
            width: 100%;
            padding: 20px;
        }

        .welcome-title {
            color: white;
            font-size: 2.5rem;
            margin-bottom: 30px;
            text-shadow: 0 2px 10px rgba(0,0,0,0.2);
            animation: fadeInDown 1s ease;
        }

        .login-options {
            display: flex;
            justify-content: center;
            flex-wrap: wrap;
            gap: 30px;
            max-width: 900px;
            margin: 0 auto;
        }

        .login-card {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 20px;
            box-shadow: 0 20px 40px rgba(0, 0, 0, 0.2);
            padding: 40px 30px;
            width: 350px;
            transition: all 0.4s ease;
            cursor: pointer;
            position: relative;
            overflow: hidden;
        }

        .login-card:hover {
            transform: translateY(-15px);
            box-shadow: 0 30px 50px rgba(0, 0, 0, 0.3);
        }

        .login-card::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 5px;
        }

        .student-card::before {
            background: linear-gradient(to right, #4facfe, #00f2fe);
        }

        .admin-card::before {
            background: linear-gradient(to right, #fa709a, #fee140);
        }

        .icon-container {
            font-size: 60px;
            margin-bottom: 20px;
        }

        .student-icon {
            color: #4facfe;
        }

        .admin-icon {
            color: #fa709a;
        }

        .card-title {
            color: #333;
            font-size: 1.8rem;
            margin-bottom: 15px;
        }

        .card-description {
            color: #666;
            font-size: 1rem;
            margin-bottom: 25px;
            line-height: 1.6;
        }

        .login-btn {
            display: inline-block;
            padding: 15px 40px;
            border-radius: 30px;
            text-decoration: none;
            font-weight: bold;
            font-size: 1.1rem;
            transition: all 0.3s ease;
            border: none;
            cursor: pointer;
            width: 80%;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
        }

        .student-btn {
            background: linear-gradient(to right, #4facfe, #00f2fe);
            color: white;
        }

        .admin-btn {
            background: linear-gradient(to right, #fa709a, #fee140);
            color: white;
        }

        .login-btn:hover {
            transform: scale(1.05);
            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.3);
        }

        .footer {
            color: rgba(255, 255, 255, 0.8);
            margin-top: 50px;
            font-size: 0.9rem;
        }

        @keyframes fadeInDown {
            from {
                opacity: 0;
                transform: translateY(-30px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        @keyframes fadeInUp {
            from {
                opacity: 0;
                transform: translateY(30px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        .login-options {
            animation: fadeInUp 1s ease;
        }

        @media (max-width: 768px) {
            .login-options {
                flex-direction: column;
                align-items: center;
            }

            .login-card {
                width: 90%;
                max-width: 350px;
            }

            .welcome-title {
                font-size: 2rem;
            }
        }
    </style>
</head>
<body>
<div class="container">
    <h1 class="welcome-title">欢迎使用学生管理系统</h1>

    <div class="login-options">
        <div class="login-card student-card" onclick="window.location.href='stuLogin.jsp'">
            <div class="icon-container">
                <span class="student-icon">🎓</span>
            </div>
            <h2 class="card-title">学生登录</h2>
            <p class="card-description">学生用户请在此登录系统，查看个人信息、成绩等</p>
            <a href="stuLogin.jsp" class="login-btn student-btn">学生登录</a>
        </div>

        <div class="login-card admin-card" onclick="window.location.href='adminLogin.jsp'">
            <div class="icon-container">
                <span class="admin-icon">👑</span>
            </div>
            <h2 class="card-title">管理员登录</h2>
            <p class="card-description">管理员请在此登录系统，管理学生信息、课程等</p>
            <a href="adminLogin.jsp" class="login-btn admin-btn">管理员登录</a>
        </div>
    </div>

    <p class="footer">© 2025 学生管理系统 - 为您提供优质的管理服务</p>
</div>
</body>
</html>
