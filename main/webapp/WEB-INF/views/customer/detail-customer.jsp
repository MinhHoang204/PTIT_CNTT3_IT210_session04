<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%--
  Created by IntelliJ IDEA.
  User: ha
  Date: 4/8/2026
  Time: 2:00 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
    <title>Thông tin chi tiết khách hàng</title>
    <!-- Required meta tags -->
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">

    <!-- Bootstrap CSS -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
</head>
<body>
    <div class="container">
        <h2 class="text-center">Thông Tin Khách Hàng</h2>
        <table class="table table-bordered table-striped">
            <tr>
                <td><b>Mã khách hàng: </b></td>
                <td>${customer.cusId}</td>
            </tr>
            <tr>
                <td><b>Họ tên khách hàng: </b></td>
                <td>${customer.fullName}</td>
            </tr>
            <tr>
                <td><b>Giới tính: </b></td>
                <td>${customer.gender?"Nam":"Nữ"}</td>
            </tr>
            <tr>
                <td><b>Ngày Sinh: </b></td>
                <td><fmt:formatDate pattern="dd/MM/yyyy" value="${customer.birthday}"/></td>
            </tr>
            <tr>
                <td><b>Địa chỉ: </b></td>
                <td>${customer.address}</td>
            </tr>
            <tr>
                <td><b>Số điện thoại: </b></td>
                <td>${customer.phone}</td>
            </tr>
            <tr>
                <td><b>Email: </b></td>
                <td>${customer.email}</td>
            </tr>
        </table>
        <a href="${pageContext.request.contextPath}/customers">Trở lại</a>
    </div>
<!-- Optional JavaScript -->
<!-- jQuery first, then Popper.js, then Bootstrap JS -->
<script src="https://code.jquery.com/jquery-3.3.1.slim.min.js"
        integrity="sha384-q8i/X+965DzO0rT7abK41JStQIAqVgRVzpbzo5smXKp4YfRvH+8abtTE1Pi6jizo"
        crossorigin="anonymous"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.14.7/umd/popper.min.js"
        integrity="sha384-UO2eT0CpHqdSJQ6hJty5KVphtPhzWj9WO1clHTMGa3JDZwrnQq4sF86dIHNDz0W1"
        crossorigin="anonymous"></script>
<script src="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/js/bootstrap.min.js"
        integrity="sha384-JjSmVgyd0p3pXB1rRibZUAYoIIy6OrQ6VrjIEaFf/nJGzIxFDsf4x0xIM+B07jRM"
        crossorigin="anonymous"></script>
</body>
</html>