<template>
    <div>
        <el-card class="box-card">
            <h2>重置密码</h2>
            <el-form
                    :model="data.form"
                    status-icon
                    :rules="rules"
                    ref="formRef"
                    label-position="left"
                    label-width="80px"
                    class="demo-ruleForm"
            >
                <el-form-item label="用户名" prop="uname">
                    <el-input v-model="data.form.uname"></el-input>
                </el-form-item>
                <el-form-item label="邮箱" prop="email">
                    <el-input type="email" v-model="data.form.email" placeholder="请输入您的邮箱地址"></el-input>
                </el-form-item>
                <el-row>
                    <el-col :span="14">
                        <el-form-item label="验证码" prop="code">
                            <el-input type="text" v-model="data.form.code" placeholder="请输入验证码" autocomplete="off"></el-input>
                        </el-form-item>
                    </el-col>
                    <el-col :span="10">
                        <el-form-item>
                            <el-button type="primary" @click="sendVerificationCode">发送</el-button>
                        </el-form-item>
                    </el-col>
                </el-row>
                <el-form-item label="新的密码" prop="pass">
                    <el-input type="password" v-model="data.form.pass" placeholder="至少8位，且包含字母数字和特殊字符！" autocomplete="off"></el-input>
                </el-form-item>
                <el-form-item label="确认密码" prop="password">
                    <el-input type="password" v-model="data.form.password" autocomplete="off"></el-input>
                </el-form-item>

            </el-form>
            <div class="btnGroup">
                <el-button type="primary" @click="submit">提交</el-button>
                <el-button @click="goBack">返回</el-button>
            </div>
        </el-card>
    </div>
</template>

<script>
    import { reactive, ref } from "vue";
    import request from "@/utils/request";
    import { ElMessage } from "element-plus";
    import router from "@/router";

    export default {
        setup() {
            // 使用 reactive 创建响应式数据对象
            const data = reactive({
                form: {
                    uname: '',
                    email: '',
                    pass:'',
                    code:'',
                    password: ''
                }
            });

            const validatePass = (rule, value, callback) => {
                if (value !== data.form.pass) {
                    callback(new Error("两次输入的密码不一致！"));
                } else if (value === ''){
                    callback(new Error("密码不能为空！"));
                }else{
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
            const validatePasswordStrength = (rule, value, callback) => {
                if (!/^(?=.*[a-zA-Z])(?=.*\d)(?=.*[!@#$%^&*]).{8,}$/.test(value)) {
                    callback(new Error('密码至少8位，且包含字母、数字和特殊字符！'));
                } else {
                    callback();
                }
            };

            const rules = reactive({
                uname: [{required: true, message: "用户名不能为空！", trigger: "blur"},],
                email: [
                    { required: true, message: '请输入邮箱地址', trigger: 'blur' },
                    { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }],
                code:[{required: true, message: "验证码不能为空！", trigger: "blur"},],
                pass:[{required: true, validator: validatePass2, trigger: "blur" },
                    { validator: validatePasswordStrength, trigger: "blur" } // 添加强密码验证规则
                ],
                password: [{required: true, validator: validatePass, trigger: "blur"},],
            })
            const formRef = ref(null);
            const isValidEmail = (email) => {
                // 在这里添加验证逻辑，比如使用正则表达式
                const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
                return emailRegex.test(email);
            };
            const sendVerificationCode = () => {
                const email = data.form.email;

                // 验证邮箱地址是否有效
                if (isValidEmail(email)) {
                    // 调用后端 API 发送验证码
                    request.post('/user/send-verification-code', { email }).then(response => {
                        if (response.code === '200') {
                            // 如果后端返回成功，显示成功消息
                            ElMessage.success('验证码已发送');
                        } else {
                            // 如果后端返回错误，显示错误消息
                            ElMessage.error(response.msg || '发送验证码失败');
                        }
                    }).catch(error => {
                        // 处理请求错误
                        console.error('发送验证码时发生错误:', error);
                        ElMessage.error('发送验证码时发生错误');
                    });
                } else {
                    // 如果邮箱地址无效，显示错误消息
                    ElMessage.error('请输入有效的邮箱地址');
                }
            };

            const submit = () => {
                formRef.value.validate((valid) => {
                    if (valid) {
                        request.post('/user/updata', data.form).then(res => {
                            if (res.code === '200') {
                                ELMessage.success('修改成功')
                                router.push('/login')
                            } else {
                                ElMessage.error(res.msg)
                            }
                        })
                    }
                })
            }
            const goBack=()=> {
                router.push('/login')
            }
            return {
                data, // 确保返回 data 对象
                formRef,
                submit,
                goBack,
                rules,
                sendVerificationCode
            };
        }
    };
</script>

<style scoped>
    .box-card {
        margin: auto auto;
        width: 400px;
    }
    .login-from {
        margin: auto auto;
    }
</style>
