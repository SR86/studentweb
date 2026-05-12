
<template>
    <div>
        <el-card class="box-card">
            <h2 class="login-title">登录</h2>
            <el-form :model="data.form" status-icon :rules="rules" ref="formRef"
                     label-position="left" label-width="70px" class="login-from">
                <el-form-item label="角色" prop="role">
                    <el-radio-group v-model="data.form.role">
                        <el-radio label="1">老师</el-radio>
                        <el-radio label="0">学生</el-radio>
                    </el-radio-group>
                </el-form-item>
                <el-form-item label="用户名" prop="uname">
                    <el-input type="text" v-model="data.form.uname"></el-input>
                </el-form-item>
                <el-form-item label="密码" prop="password">
                    <el-input type="password" v-model="data.form.password" autocomplete="off"></el-input>
                </el-form-item>
                <el-form-item label="验证码" prop="code" align="left" style="margin-top: 20px">
                    <el-input v-model="data.form.code" style="width: 170px" placeholder="点击图片刷新"></el-input>
                    <el-tag class="login-tag-code" @click="getCode">{{ data.viewCode }}</el-tag>
                </el-form-item>
            </el-form>
            <div class="forgot-password" @click="goToPassword">
                <router-link to="/password">忘记密码？</router-link>
            </div>
            <div class="btnGroup">
                <el-button type="primary" @click="login">登录</el-button>
                <router-link to="/register">
                    <el-button style="margin-left: 10px">注册</el-button>
                </router-link>
            </div>
        </el-card>
    </div>
</template>

<script>
    import { reactive, ref } from "vue";
    import request from "@/utils/request";
    // import SIdentify from "@/views/begin/Sidentify.vue";
    import { ElMessage } from "element-plus";
    import router from "@/router";

    export default {
        setup() {
            // 使用 reactive 创建响应式数据对象
            const data = reactive({
                form: {
                    uname: '',
                    password: '',
                    role: '',
                    code: ''
                },
                viewCode:'',
            });
            // 获取验证码的方法
            const getCode = () => {
                data.viewCode = ''; // 重置验证码
                const codeString = '0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ';
                const codeArray = codeString.split('');
                const num = codeArray.length;
                const newCodeArray = [];
                for (let i = 0; i < 5; i++) {
                    const index = Math.floor(Math.random() * num);
                    newCodeArray.push(codeArray[index]);
                }
                data.viewCode = newCodeArray.join(''); // 设置新的验证码

            };

            // 验证码验证规则
            const validateCode = (rule, value, callback) => {
                if (data.form.code!==data.viewCode ) {
                    callback(new Error("验证码不正确！"));
                } else {
                    callback();
                }
            };


            const validatePass2 = (rule, value, callback) => {
                if (value === '') {
                    callback(new Error("密码不能为空！"));
                } else {
                    callback();
                }
            };
            const validateUserNameForStudent = (rule, value, callback) => {
                if (data.form.role === '0' && value.length !== 12) {
                    callback(new Error("当角色为学生时，用户名必须为12位阿拉伯数字！"));
                } else if (!/^\d{12}$/.test(value)) {
                    callback(new Error("用户名必须为12位阿拉伯数字！"));
                } else {
                    callback();
                }
            };

            const rules = reactive({
                uname: [
                    {required: true, message: "用户名不能为空！", trigger: "blur"},
                    { validator: validateUserNameForStudent, trigger: "blur" } // 自定义验证规则
                ],

                password: [{required: true, validator: validatePass2, trigger: "blur"},],
                role:[{required: true, message: "角色选择不能为空！", trigger: "blur"},],
                code:[
                    { required: true, message: '请输入验证码', trigger: 'blur' },
                    { validator: validateCode, trigger: 'blur' } // 添加验证码验证规则
                ],

            })

            const formRef = ref(null);

            const login = () => {
                formRef.value.validate((valid) => {
                    if (valid) {
                        request.get('/user/login', { params: { uname: data.form.uname, password: data.form.password, role: data.form.role } }).then(res => {
                            if (res.code === '200') {
                                ElMessage.success('登录成功');
                                sessionStorage.setItem('userInfo', true); // 或者存储用户信息对象

                                // 根据角色导航到不同的页面
                                if (data.form.role === '1') {
                                    // 老师角色，导航到 home 页面
                                    router.push('home');
                                } else if (data.form.role === '0') {
                                    // 学生角色，导航到 home0 页面
                                    router.push('home0');
                                } else {
                                    // 未知角色，可能需要处理错误或重定向到默认页面
                                    router.push('/'); // 或者其他默认页面
                                }
                            } else {
                                ElMessage.error(res.msg);
                            }
                        });
                    }
                });
            };

            // 初始化验证码
            getCode();
            return {
                data, // 确保返回 data 对象
                formRef,
                login,
                getCode, // 提供获取验证码的方法给模板使用
                validateCode, // 提供验证码验证规则
                rules
            };
        }
    };
</script>

<style scoped>
    /* 设置登录面板居中，宽度为400px */
    .box-card {
        margin: auto auto;
        width: 400px;
    }
    /* 设置登录面板中的表单居中 */
    .login-from {
        margin: auto auto;
    }
    .forgot-password {
        position: absolute;
        right: 20px;
        bottom: 20px;
        font-size: 14px;
        cursor: pointer;
    }
</style>













