<template>
    <div>
        <div style="height: 60px; background-color: #fff; display: flex; align-items: center; border-bottom: 1px solid #ddd">
            <div style="flex: 1">
                <div style="padding-left: 20px; display: flex; align-items: center">
                    <img src="@/assets/imgs/logo.png" alt="" style="width: 40px">
                    <div style="font-weight: bold; font-size: 24px; margin-left: 5px">学生课程管理系统</div>
                </div>
            </div>
            <div style="width: fit-content; padding-right: 10px; display: flex; align-items: center;">
                <img :src="avatarUrl" alt="" style="width: 40px; height: 40px">
                <span style="margin-left: 5px">管理员</span>
                <!--        <input type="file" @change="onFileChange" ref="fileInput">-->
                <!--        <button @click="uploadAvatar">上传头像</button>-->
            </div>
        </div>
        <div style="display: flex">
            <div style="width: 200px; border-right: 1px solid #ddd; min-height: calc(100vh - 60px)">
                <el-menu router style="border: none" :default-active="$route.path" :default-openeds="['/home0', '2']">
                    <el-menu-item index="/home0">
                        <el-icon><HomeFilled /></el-icon>
                        <span>系统首页</span>
                    </el-menu-item>
                    <el-sub-menu index="2">
                        <template #title>
                            <el-icon><Memo /></el-icon>
                            <span>课程管理</span>
                        </template>
                        <el-menu-item index="/course0">
                            <el-icon><Document /></el-icon>
                            <span>课程信息</span>
                        </el-menu-item>
                        <el-menu-item index="/experimentitems0">
                            <el-icon><Document /></el-icon>
                            <span>实验项目</span>
                        </el-menu-item>
                        <el-menu-item index="/Password0">
                            <el-icon><Document /></el-icon>
                            <span>修改密码</span>
                        </el-menu-item>
                    </el-sub-menu>
                    <el-menu-item index="login" @click="logout">
                        <el-icon><SwitchButton /></el-icon>
                        <span>退出系统</span>
                    </el-menu-item>
                </el-menu>
            </div>
            <div style="flex: 1; width: 0; background-color: #f8f8ff; padding: 10px">
                <router-view />
            </div>
        </div>

    </div>
</template>

<script setup>

    import { ref,  } from 'vue';

    // const fileInput = ref(null); // 用于存储文件输入元素
    // const avatarUrl = ref(''); // 用于存储管理员头像的URL

    const logout = () => {
        sessionStorage.setItem('userInfo', false)
        localStorage.removeItem('student-user')
    }
    // const onFileChange = (event) => {
    //   const file = event.target.files[0];
    //   const reader = new FileReader();
    //   reader.onload = () => {
    //     avatarUrl.value = reader.result;
    //   };
    //   reader.readAsDataURL(file);
    // };
    //
    // const uploadAvatar = () => {
    //   if (fileInput.value) {
    //     const formData = new FormData();
    //     formData.append('avatar', fileInput.value.files[0]);
    //     fetch('/upload', {
    //       method: 'POST',
    //       body: formData,
    //     })
    //             .then((response) => response.json())
    //             .then((data) => {
    //               if (data.success) {
    //                 alert('头像上传成功！');
    //                 avatarUrl.value = data.url;
    //               } else {
    //                 alert('头像上传失败！');
    //               }
    //             })
    //             .catch((error) => {
    //               console.error(error);
    //             });
    //   } else {
    //     alert('请选择一个文件上传！');
    //   }
    // }

</script>


<!--const logout = () => {-->
<!--  localStorage.removeItem('student-user')-->
<!--}-->
<!--</script>-->

<style scoped>
    .el-menu-item.is-active {
        background-color: #dcede9 !important;
    }
    .el-menu-item:hover {
        color: #11A983;
    }
    :deep(th)  {
        color: #333;
    }
</style>
