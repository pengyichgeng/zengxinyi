<template>
	<div>
		<div>
			<el-button size="mini" type="primary" plain
				@click="shuaxin()">刷新
			</el-button>
			<el-button size="mini" type="primary" :disabled="!isAuth('assignment:add')"
				@click="renwuAmend()">添加
			</el-button>
		</div>
		<el-table v-loading="tableDataLoading" :data="renwuData.list">
			<el-table-column fixed prop="id" label="编号" align="center" width="80">
			</el-table-column>
			<el-table-column prop="type" label="任务类型" width="160">
				<template slot-scope="scope">
					<span v-if="scope.row.type === 1 ">实名认证</span>
					<span v-if="scope.row.type === 2 ">邀请好友签到</span>
					<span v-if="scope.row.type === 3 ">商品发布</span>
					<span v-if="scope.row.type === 4 ">商品买卖</span>
				</template>
			</el-table-column>
			<el-table-column prop="tasksName" label="任务名称">
			</el-table-column>
			<el-table-column prop="taskImg" label="图片" width="100">
				<template slot-scope="scope">
					<img v-if="scope.row.taskImg &&scope.row.taskImg!=''" :src="scope.row.taskImg"
						width="40" height="40" />
					<span v-else>暂无图片</span>
				</template>
			</el-table-column>
			<el-table-column prop="species" label="任务奖励的金币数">
			</el-table-column>
			<el-table-column prop="oneMission" label="是否一次性任务" width="100">
				<template slot-scope="scope">
					<el-switch v-model="scope.row.oneMission"
						:disabled="!isAuth('locality:update')" @change="change3(scope.row)"
						:active-value="openValue" :inactive-value="closeValue" active-color="#13ce66"
						inactive-color="#ff4949">
					</el-switch>
					<span style="color: #13ce66;" v-if="scope.row.oneMission === 1 ">是</span>
							<span style="color: #ff4949;" v-if="scope.row.oneMission === 0 ">否</span>
				</template>
			</el-table-column>
			<el-table-column label="操作" prop="id" width="160">
				<template slot-scope="scope">
					<el-button size="mini" type="primary" :disabled="!isAuth('assignment:update')"
						@click="renwuAmend(scope.row)">编辑
					</el-button>
					<el-button size="mini" type="danger" :disabled="!isAuth('assignment:delete')"
						@click="choidelete(scope.row)">删除
					</el-button>
				</template>
			</el-table-column>
		</el-table>
		<div style="text-align: center;margin-top: 10px;float:right">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="renwuData.total">
			</el-pagination>
		</div>
		<!-- 修改任务弹框 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisible1" center width="80%">
			<el-form :model="form1">
				<el-form-item label="任务类型：" :label-width="formLabelWidth">
					<el-radio-group v-model="form1.type">
						<el-radio :label="1">实名认证</el-radio>
						<el-radio :label="2">邀请好友签到</el-radio>
						<el-radio :label="3">商品发布</el-radio>
						<el-radio :label="4">商品买卖</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-form-item label="任务名称：" :label-width="formLabelWidth">
					<el-input v-model="form1.tasksName" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="任务奖励的金币数：" :label-width="formLabelWidth">
					<el-input v-model="form1.species" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="图片：" :label-width="formLabelWidth">
					<div
						style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
						<el-upload class="avatar-uploader" v-model="form1.taskImg"
							:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
							:on-success="handleAvatarSuccess5">
							<img v-if="form1.taskImg!=''" :src="form1.taskImg" class="avatar"
								style="border-radius: 6px;width: 148px;height: 148px;" />
							<i v-else class="el-icon-plus avatar-uploader-icon iconss"></i>
						</el-upload>
					</div>
				</el-form-item>
				<el-form-item label="是否一次性任务：" :label-width="formLabelWidth">
					<el-radio-group v-model="form1.oneMission">
						<el-radio :label="1">是</el-radio>
						<el-radio :label="0">否</el-radio>
					</el-radio-group>
				</el-form-item>
				
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible1 = false">取 消</el-button>
				<el-button type="primary" @click="renwuNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				page: 1,
				limit: 10,
				state: 1,
				openValue: 1,
				closeValue: 0,
				classify: 1,
				money: '',
				condition: 'renwu',
				activeName: 'first',
				dialogFormVisible: false,
				tableDataLoading: true,
				dialogFormVisible1: false,
				formLabelWidth: '200px',
				tableData: [],
				renwuData: [],
				form: {
					id: '',
					rate: ''
				},
				form1: {
					id: '',
					species: '',
					tasksName: '',
					taskImg:'',
					oneMission:1,
					type:'',
				},
				titles:'',
				typeList:[
					{
							id: 1,
							title: '实名认证'
						},
						{
							id: 2,
							title: '邀请好友签到'
						},
						{
							id: 3,
							title: '商品发布'
						},
						{
							id: 4,
							title: '商品买卖'
						},
				],
			}
		},
		methods: {
			handleSizeChange(val) {
				this.limit = val;
				this.dataSelect();
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect();
			},
			// 封面图片上传
			handleAvatarSuccess5(file) {
				this.form1.taskImg = file.data;
			},
			// 修改任务弹框
			renwuAmend(rows) {
				if(rows){
					this.titles = '修改'
					this.form1.id = rows.id;
					this.form1.tasksName = rows.tasksName
					this.form1.species = rows.species;
					this.form1.type = rows.type
					this.form1.oneMission = rows.oneMission
					this.form1.taskImg = rows.taskImg
				}else{
					this.titles = '添加'
					this.form1.id = '';
					this.form1.tasksName = ''
					this.form1.species = '';
					this.form1.type = ''
					this.form1.oneMission = ''
					this.form1.taskImg =''
					
				}
				this.dialogFormVisible1 = true;
				
			},
			// 修改任务
			renwuNoticeTo() {
				this.$http({
					url: this.$http.adornUrl('admin/tbDailyTasks/saveOrUpdateTbDailyTasks'),
					method: 'post',
					params: this.$http.adornParams({
						'id': this.form1.id,
						'tasksName': this.form1.tasksName,
						'species': this.form1.species,
						'type': this.form1.type,
						'oneMission': this.form1.oneMission,
						'taskImg': this.form1.taskImg,
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						this.dialogFormVisible1 = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					} else {
						this.$message.error(data.msg)
					}
				})
			},
			change3(row) {
				this.$http({
					url: this.$http.adornUrl('admin/tbDailyTasks/saveOrUpdateTbDailyTasks'),
					method: 'post',
					params: this.$http.adornParams({
						'id': row.id,
						'tasksName': row.tasksName,
						'species': row.species,
						'type': row.type,
						'oneMission': row.oneMission,
						'taskImg': row.taskImg,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					} else {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: data.msg,
							type: 'warning',
							onClose: () => {
								this.dataSelect()
							}
						});
					}
				})
			},
			// 删除
			choidelete(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`admin/tbDailyTasks/deleteTbDailyTasks?id=${row.id}`),
						method: 'get',
						params: this.$http.adornParams({})
					}).then(({
						data
					}) => {
						if(data && data.code==0){
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						}else{
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
							})
						}
			
					})
				}).catch(() => {})
			},
			shuaxin(){
				this.dataSelect()
			},
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/tbDailyTasks/getTbDailyTasksList'),
					method: 'get',
					params: this.$http.adornParams({
						'pageNum':this.page,
						'pageSize':this.limit,
						
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.renwuData = returnData
					}
				})
			},
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style>
</style>
