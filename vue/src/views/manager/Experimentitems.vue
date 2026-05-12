<template>
    <div>
        <div class="card" style="margin-bottom: 10px;">
            <el-input style="width: 300px; margin-right: 10px"  v-model="data.itemname" placeholder="请输入项目名查询"></el-input>
            <el-button type="primary" @click="select">查询</el-button>
            <el-button type="info" style="margin: 0 10px" @click="reset">重置</el-button>
        </div>

        <div class="card" style="margin-bottom: 10px">
            <div style="margin-bottom: 10px">
                <el-button type="primary" @click="handleAdd">新增</el-button>
            </div>
            <el-table stripe :data="data.tableData">
                <el-table-column label="实验项目编号" prop="itemno"></el-table-column>
                <el-table-column label="实验项目名称" prop="itemname"></el-table-column>
                <el-table-column label="课程编号" prop="courseno"></el-table-column>
                <el-table-column label="实验学时" prop="itemhour"></el-table-column>
                <el-table-column label="实验内容" prop="itemcontent"></el-table-column>
                <el-table-column label="实验类型" prop="itemtype"></el-table-column>
                <el-table-column label="是否必做" prop="iscompulsory"></el-table-column>
                <el-table-column label="操作" align="center" width="160">
                    <template v-slot="scope">
                        <el-button type="primary" @click="handleEdit(scope.row)">编辑</el-button>
                        <el-button type="danger" @click="handleDelete(scope.row.itemno)">删除</el-button>
                    </template>
                </el-table-column>
            </el-table>
        </div>

        <div class="card">
            <el-pagination background layout="prev, pager, next" :page-size="8" v-model:current-page="data.pageNum" :total="1000"/>
        </div>

        <el-dialog title="信息" width="40%" v-model="data.formVisible" :close-on-click-modal="false" destroy-on-close>
            <el-form :model="data.form" label-width="100px" style="padding-right: 50px">
                <el-form-item label="实验项目编号" prop="itemno">
                    <el-input v-model="data.form.itemno" autocomplete="off" />
                </el-form-item>
                <el-form-item label="实验项目名称" prop="itemname">
                    <el-input v-model="data.form.itemname" autocomplete="off" />
                </el-form-item>
<!--                <el-form-item label="课程编号" prop="courseno">-->
<!--                    <el-input v-model="data.form.courseno" autocomplete="off" />-->
<!--                </el-form-item>-->
                <el-form-item label="课程编号">
                    <!-- 使用下拉框 -->
                    <el-select v-model="data.form.courseno">
                        <el-option
                                v-for="course in courseOptions"
                                :key="course.courseno"
                                :label="course.courseno"
                                :value="course.courseno"
                        ></el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="实验学时" prop="itemhour">
                    <el-input v-model="data.form.itemhour" autocomplete="off" />
                </el-form-item>
                <el-form-item label="实验内容" prop="itemcontent">
                    <el-input v-model="data.form.itemcontent" autocomplete="off" />
                </el-form-item>
                <el-form-item label="实验类型" prop="itemtype">
                    <el-input v-model="data.form.itemtype" autocomplete="off" />
                </el-form-item>
                <el-form-item label="是否必做" prop="iscompulsory">
                    <el-input v-model="data.form.iscompulsory" autocomplete="off" />
                </el-form-item>
            </el-form>
            <template #footer>
      <span class="dialog-footer">
        <el-button @click="data.formVisible = false">取 消</el-button>
        <el-button type="primary" @click="save">保 存</el-button>
      </span>
            </template>
        </el-dialog>

    </div>
</template>

<script setup>
    import request from "@/utils/request";
    // import {reactive} from "vue";
    // import {ElMessageBox} from "element-plus";
    import { ref,reactive, onMounted } from "vue";
    const courseOptions = ref([]); // 创建一个响应式变量用于存储课程编号选项
    import { ElMessage, ElMessageBox } from "element-plus";

    request.get('/').then(res => {
        console.log(res)
    })

    const data = reactive({
        pageNum: 1,
        itemno:'',
        itemname:'',
        courseno:'',
        itemhour:0,
        itemcontent:'',
        itemtype:0,
        iscompulsory:0,
        formVisible: false,
        form: {},
        tableData: []
    })
    const handleEdit = (row) => {
        data.form = JSON.parse(JSON.stringify(row))
        data.formVisible = true
        data.form.id=true
    }
    //删除
    const handleDelete = (itemno) => {
        ElMessageBox.confirm('删除数据后无法恢复，您确认删除吗？','删除确认',{type:'warning'}).then(res => {
            request.delete('/item/delete/'+itemno).then(res => {
                if (res.code === '200') {
                    load()
                    data.formVisible = false;
                    ElMessage.success("删除成功")
                } else {
                    ElMessage.error(res.msg)
                }
            }).catch(res => {
                ElMessage({
                    type:'info',
                    message:'Delete canceled'
                })
            })
        })
    }
    const loadCourseOptions = () => {
        // Make a GET request to your API endpoint
        request.get("/course")
            .then((response) => {
                if (response.code == 200) {//!!!!!!!
                    // Assign the course options data to the courseOptions variable
                    courseOptions.value = response.data || [];
                } else {
                    ElMessage.error("Failed to fetch course options");
                }
            })
            .catch((error) => {
                console.error("Error fetching course options:", error);
                ElMessage.error("An error occurred while fetching course options");
            });
    };
    const load=()=>{
        request.get('/item').then(res=>{
            console.log(res.data)
            data.tableData=res.data||[]
            data.total=res.data?res.data.length:0
        })
    }
    //增加
    const handleAdd = () => {
        data.form = {}
        data.formVisible = true
        data.form.id=null
    }
    // 保存数据到后台
    const save = () => {
        request.request({
            url: data.form.id ? '/item/update' : '/item/add',
            method: data.form.id ? 'PUT' : 'POST',
            data: data.form
        }).then(res => {
            if (res.code === '200') {
                load()    // 重新获取数据
                data.formVisible = false  // 关闭弹窗
                ElMessage.success("操作成功")
            } else {
                ElMessage.error(res.msg)
            }
        })
    }
    //查询
    // 查询
    const select = () => {
        request.get('/item/select/'+data.itemname).then(res => {
            if (res.code === '200') {
                data.tableData=res.data,
                    ElMessage.success("查询成功")
            } else {
                ElMessage.error(res.msg)
            }
        }).catch(res=>{
            ElMessage({
                type:'info',
                message:'Select canceled'
            })
        })
    }
    const reset=()=>{
        data.form.itemname=''
        load()
    }
    onMounted(() => {
        loadCourseOptions();
        load(); // 在组件挂载时加载数据


    });
</script>