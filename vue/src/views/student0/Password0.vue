<template>
    <div>
        <el-card style="width: 50%">
            <el-form ref="fromRef" :model="user" label-width="80px" style="padding-right: 20px" :rules="rules">
                <el-form-item label="原始密码" prop="password">
                    <el-input v-model="user.password" show-password></el-input>
                </el-form-item>
                <el-form-item label="新密码" prop="newPassword">
                    <el-input v-model="user.newPassword"></el-input>
                </el-form-item>
                <el-form-item label="确认密码" prop="confirmPassword">
                    <el-input v-model="user.confirmPassword"></el-input>
                </el-form-item>
                <div style="text-align: center;margin-bottom: 20px"><el-button type="primary" @click="update">确认修改</el-button></div>
            </el-form>
        </el-card>
    </div>
</template>

<script>
    import { ref, reactive, onMounted } from 'vue';

    export default {
        setup() {
            const user = reactive(JSON.parse(localStorage.getItem('honey-user') || '{}'));
            const validatePassword = (rule, value) => {
                if (value === '') {
                    return '请输入确认密码';
                } else if (value !== user.newPassword) {
                    return '两次密码不一致';
                }
                return true;
            };

            const rules = reactive({
                password: [{
                    required: true,
                    message: '请输入原始密码',
                    trigger: 'blur'
                }],
                newPassword: [{
                    required: true,
                    message: '请输入新密码',
                    trigger: 'blur'
                }],
                confirmPassword: [{
                    validator: validatePassword,
                    required: true,
                    trigger: 'blur'
                }]
            });

            const update = async () => {
                try {
                    await this.$refs.formRef.validate(async (valid) => {
                        if (valid) {
                            user.password = user.newPassword;
                            const response = await this.$request.put('/user/update', user);
                            if (response.code === '200') {
                                this.$message.success('保存成功');
                                this.$router.push('/login');
                            } else {
                                this.$message.error(response.msg);
                            }
                        }
                    });
                } catch (error) {
                    console.error(error);
                }
            };

            onMounted(() => {
                // 如果需要在组件挂载后执行某些操作，可以在这里添加
            });

            return {
                user,
                rules,
                update
            };
        }
    };
</script>

<style scoped>
    /deep/.el-form-item__label {
        font-weight: bold;
    }
</style>