
<template>
    <div>
        <el-card class="box-card">
            <h2>注册</h2>
            <el-form
                    :model="data.form"
                    status-icon
                    :rules="rules"
                    ref="formRef"
                    label-position="left"
                    label-width="80px"
                    class="demo-ruleForm"
            >
                <el-form-item label="角色" prop="role">
                    <el-radio-group v-model="data.form.role">
                        <el-radio label="1">老师</el-radio>
                        <el-radio label="0">学生</el-radio>
                    </el-radio-group>
                </el-form-item>
                <el-form-item label="用户名" prop="uname">
                    <el-input v-model="data.form.uname"></el-input>
                </el-form-item>
                <el-form-item label="邮箱" prop="email">
                    <el-input type="email" v-model="data.form.email" placeholder="请输入您的邮箱地址"></el-input>
                </el-form-item>
                <el-form-item label="密码" prop="pass">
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
                    role: '',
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
                role:[{required: true, message: "角色选择不能为空！", trigger: "blur"},],
                pass:[{required: true, validator: validatePass2, trigger: "blur" },
                    { validator: validatePasswordStrength, trigger: "blur" } // 添加强密码验证规则
                ],
                password: [{required: true, validator: validatePass, trigger: "blur"},],
            })
            const formRef = ref(null);

            const submit = () => {
                formRef.value.validate((valid) => {
                    if (valid) {
                        request.post('/user/register', data.form).then(res => {
                            if (res.code === '200') {
                                ELMessage.success('注册成功')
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
                rules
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
