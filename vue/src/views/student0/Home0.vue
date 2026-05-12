
<template>
    <div class="home-page">
        <div class="header">
            <h1>欢迎来到学生课程管理系统</h1>
        </div>
        <div class="user-info">
            <h2>欢迎您！</h2>
            <p>今天是{{ currentDate }}，祝您过得愉快！</p>
        </div>
        <div class="main-content">
            <!-- 在这里添加主要内容区域 -->
        </div>
        <div>
            <!--      <el-upload action="http://localhost:9090/upload" list-type="picture" :on-success="handleImgUploadSuccess">-->
            <!--        <el-button type="primary">上传头像</el-button>-->
            <!--      </el-upload>-->
<!--            <input type="file" ref="fileInput" @change="uploadFile" />-->
<!--            <button @submit="submitFile">上传文件</button>-->
        </div>
    </div>
</template>
<script setup>
    import { reactive, ref} from 'vue';
    // import request from "@/utils/request";
    const currentDate = ref(new Date().toLocaleString()); // 使用 ref 来包装变量，以便在模板中正确显示数据
    const data = ({
        file:null
    })
    const uploadFile  = (event) => {
        data.file = event.target.files[0];
    };
    const submitFile =() =>{
        let formData = new FormData();
        formData.append('file', data.file);
        request.post('/upload', formData)
            .then(response => {
                console.log(response);
            })
            .catch(error => {
                console.error(error);
            });
    };
    // const handleImgUploadSuccess = (res) => {
    //   data.avatar = res.data
    // }
    // import request from "@/utils/request";
    // import {ElMessage} from "element-plus";
    // import router from "@/router";
    // import {Plus} from "@element-plus/icons-vue"
    //
    // const data = reactive({
    //   form: JSON.parse(localStorage.getItem('student-user') || "{}")
    // })
    //
    // const update = () => {
    //   request.post('/upload', data).then(res => {
    //     if (res.code === '200') {
    //       ElMessage.success("操作成功")
    //     } else {
    //       ElMessage.error(res.msg)
    //     }
    //   })
    // }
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
