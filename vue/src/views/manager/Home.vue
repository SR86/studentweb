<template>
  <div class="home-page">
    <div class="header">
      <h1>欢迎来到学生课程管理系统</h1>
    </div>
    <div class="user-info">
      <h2>欢迎您{{}}！</h2>
      <p>今天是{{ currentDate }}，祝您过得愉快！</p>
    </div>
    <div class="main-content">
      <!-- 在这里添加主要内容区域 -->
    </div>

  </div>


</template>

<script setup>
  import request from "@/utils/request";
  const currentDate = new Date().toLocaleString();


</script>




<style scoped>
  .home-page {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    height: 100vh;
    background-color: #f0f0f0;
  }

  .header {
    padding: 20px;
    background-color: #333;
    color: #fff;
  }

  .user-info {
    padding: 10px;
    background-color: #f5f5f5;
  }

  .main-content {
    padding: 20px;
  }

  .footer {
    padding: 10px;
    background-color: #333;
    color: #fff;
  }
</style>