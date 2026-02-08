<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Student</title>
<style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f6ff;
        }

        .container {
            width: 450px;
            margin: 40px auto;
            background: #fff;
            padding: 25px;
            border-radius: 8px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }

        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 20px;
        }

        label {
            font-weight: bold;
            display: block;
            margin-top: 12px;
        }

        input[type="text"],
        input[type="email"],
        input[type="number"],
        input[type="date"],
        select,
        textarea {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }

        .radio-group,
        .checkbox-group {
            margin-top: 5px;
        }

        .radio-group label,
        .checkbox-group label {
            font-weight: normal;
            margin-right: 15px;
        }

        textarea {
            resize: none;
        }

        .btn {
            width: 100%;
            margin-top: 20px;
            padding: 10px;
            background: #4a6cf7;
            color: #fff;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            cursor: pointer;
        }

        .btn:hover {
            background: #364fc7;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Student Registration Form</h2>

    <form action="updatestudent" method="post">
    
        <label>ID</label>
        <input type="text" name="id" value="${sbean.id}" readonly="readonly">
        <label>Full Name</label> ${fullnameERR}
        <input type="text" name="fullname" placeholder="Enter full name" value="${sbean.fullname}">

        <label>Email</label> ${emailERR}
        <input type="email" name="email" placeholder="Enter email" value="${sbean.email}">

        <label>Age</label> ${ageERR}
        <input type="number" name="age" min="1" max="100" value="${sbean.age}">

        <label>Date of Birth</label> ${dobERR}
        <input type="date" name="dob" value="${sbean.dob}">

        <label>Gender</label> ${genderERR}
        <div class="radio-group">
            <label><input type="radio" name="gender" value="Male" ${sbean.gender == 'Male' ? 'checked' : ''}> Male</label>
            <label><input type="radio" name="gender" value="Female" ${sbean.gender == 'Female' ? 'checked' : ''}> Female</label>
            <label><input type="radio" name="gender" value="Other" ${sbean.gender == 'Other' ? 'checked' : ''}> Other</label>
        </div>

        <label>Hobbies</label> ${hobbiesERR}
        <div class="checkbox-group">
            <label><input type="checkbox" name="hobby" value="Reading" ${sbean.isAvailableHobbies("Reading") ? 'checked' : ''}> Reading</label>
            <label><input type="checkbox" name="hobby" value="Sports" ${sbean.isAvailableHobbies("Sports") ? 'checked' : ''}> Sports</label>
            <label><input type="checkbox" name="hobby" value="Music" ${sbean.isAvailableHobbies("Music") ? 'checked' : ''}> Music</label>
            <label><input type="checkbox" name="hobby" value="Coding" ${sbean.isAvailableHobbies("Coding") ? 'checked' : ''}> Coding</label>
        </div>

        <label>Course</label> ${courseERR}
        <select name="course">
            <option value="">Select course</option>
            <option value="C Language" ${sbean.course == 'C Language' ? 'selected' : ''}>C Language</option>
            <option value="C++ Language" ${sbean.course == 'C++ Language' ? 'selected' : ''}>C++ Language</option>
            <option value="Python" ${sbean.course == 'Python' ? 'selected' : ''}>Python</option>
            <option value="Java" ${sbean.course == 'Java' ? 'selected' : ''}>Java</option>
        </select>

        <label>Address</label> ${addressERR}
        <textarea rows="3" placeholder="Enter address" name="address">${sbean.address}</textarea>

        <button class="btn" type="submit">UPDATE</button>
    </form>
</div>
</body>
</html>