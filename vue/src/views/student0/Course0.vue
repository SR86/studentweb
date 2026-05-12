<template>
    <div>
        <div class="card" style="margin-bottom: 10px;">
            <el-input style="width: 300px; margin-right: 10px" v-model="data.coursename" placeholder="请输入课程名称查询" :prefix-icon="Search"></el-input>
            <el-button type="primary" @click="select">查询</el-button>
            <el-button type="info" style="margin: 0 10px" @click="reset">重置</el-button>
        </div>
        <div class="card" style="margin-bottom: 10px">
<!--            <div style="margin-bottom: 10px">-->
<!--                <el-button type="primary" @click="handleAdd">新增</el-button>-->
<!--            </div>-->
            <el-table stripe :data="data.tableData">
                <el-table-column label="课程编号" prop="courseno"></el-table-column>
                <el-table-column label="课程名称" prop="coursename"></el-table-column>
                <el-table-column label="学分" prop="credit"></el-table-column>
                <el-table-column label="学时" prop="credithour"></el-table-column>
                <el-table-column label="课程类型" prop="coursetype"></el-table-column>
                <el-table-column label="实验方式" prop="experimenttype"></el-table-column>
                <el-table-column label="描述" prop="description"></el-table-column>
<!--                <el-table-column label="操作" align="center" width="160">-->
<!--                    <template v-slot="scope">-->
<!--                        <el-button type="primary" @click="handleEdit(scope.row)">编辑</el-button>-->
<!--                        <el-button type="danger" @click="handleDelete(scope.row.courseno)">删除</el-button>-->
<!--                    </template>-->
<!--                </el-table-column>-->
            </el-table>
        </div>

        <div class="card">
            <el-pagination v-model:current-page="data.pageNum" v-model:page-size="data.pageSize"
                           background layout="prev, pager, next" :total="1000" />
        </div>

        <el-dialog title="信息" width="40%" v-model="data.formVisible" :close-on-click-modal="false" destroy-on-close>
            <el-form :model="data.form" label-width="100px" style="padding-right: 50px">
                <el-form-item label="课程编号" prop="courseno">
                    <el-input v-model="data.form.courseno" autocomplete="off" />
                </el-form-item>
                <el-form-item label="课程名称" prop="coursename">
                    <el-input v-model="data.form.coursename" autocomplete="off" />
                </el-form-item>
                <el-form-item label="学分" prop="credit">
                    <el-input v-model="data.form.credit" autocomplete="off" />
                </el-form-item>
                <el-form-item label="学时" prop="credithour">
                    <el-input v-model="data.form.credithour" autocomplete="off" />
                </el-form-item>
                <el-form-item label="课程类型" prop="coursetype">
                    <el-input v-model="data.form.coursetype" autocomplete="off" />
                </el-form-item>
                <el-form-item label="实验方式" prop="experimenttype">
                    <el-input v-model="data.form.experimenttype" autocomplete="off" />
                </el-form-item>
                <el-form-item label="描述" prop="description">
                    <el-input v-model="data.form.description" autocomplete="off" />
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
    import {reactive, ref} from "vue";
    import {ElMessageBox} from "element-plus";



    request.get('/').then(res => {
        console.log(res)
    })

    const data = reactive({
        pageNum: 1,
        pageSize:8,
        coursename:'',
        courseno: '',
        credit:0,
        credithour:0,
        coursetype:0,
        experimenttype:0,
        description:'',
        formVisible: false,
        form: {},
        tableData: []
    })

    // //增加
    // const handleAdd = () => {
    //     data.form = {}
    //     data.formVisible = true
    //     data.form.id=null
    // }
    // const handleEdit = (row) => {
    //     data.form = JSON.parse(JSON.stringify(row))
    //     data.formVisible = true
    //     data.form.id=true
    // }
    const load=()=>{
        request.get('/course',).then(res=>{
            data.tableData=res.data||[]
            data.total=res.data?res.data.length:0
        })
    }

    const reset=()=>{
        data.form.coursename=''
        load()
    }
    // 查询
    const select = () => {
        request.get('/course/select/'+data.coursename).then(res => {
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


    // //删除
    // const handleDelete = (courseno) => {
    //     ElMessageBox.confirm('删除数据后无法恢复，您确认删除吗？','删除确认',{type:'warning'}).then(res =>
    //     {
    //         request.delete('/course/delete/' + courseno).then(res => {
    //             if (res.code === '200') {
    //                 load()
    //                 data.formVisible = false;
    //                 ElMessage.success("删除成功")
    //             } else {
    //                 ElMessage.error(res.msg)
    //             }
    //         }).catch(res=>{
    //             ElMessage({
    //                 type:'info',
    //                 message:'Delete canceled'
    //             })
    //         })
    //     })
    // }
    //
    //下面的不恢复
    // const handelCurrentChange = () => {
    //   // 当翻页的时候重新加载数据即可
    //   load()
    // }
    // 保存数据到后台
    const save = () => {
        request.request({
            url: data.form.id ? '/course/update' : '/course/add',
            method: data.form.id ? 'PUT' : 'POST',
            data: data.form
        }).then(res => {
            if (res.code === '200') {
                load();    // 重新获取数据
                data.formVisible = false;  // 关闭弹窗
                ElMessage.success("操作成功");
            } else {
                ElMessage.error(res.msg);
            }
        });
    };

    load()
</script>