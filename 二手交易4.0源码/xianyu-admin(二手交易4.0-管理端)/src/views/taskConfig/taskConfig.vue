<template>
	<div>
		<div>
			<el-button size="mini" type="primary" plain
				@click="shuaxin()">刷新
			</el-button>
			<el-button size="mini" type="primary" :disabled="!isAuth('taskConfig:add')"
				@click="renwuAmend()">添加
			</el-button>
		</div>
		<el-table v-loading="tableDataLoading" :data="renwuData.records">
			<el-table-column fixed prop="id" label="编号" align="center" width="80">
			</el-table-column>
			<el-table-column prop="consecutiveDays" label="连续签到的天数">
			</el-table-column>
			<el-table-column prop="goldCoins" label="奖励的金币数">
			</el-table-column>
			<el-table-column label="操作" prop="id" width="160">
				<template slot-scope="scope">
					<el-button size="mini" type="primary" :disabled="!isAuth('taskConfig:update')"
						@click="renwuAmend(scope.row)">编辑
					</el-button>
					<el-button size="mini" type="danger" :disabled="!isAuth('taskConfig:delete')"
						@click="choidelete(scope.row)">删除
					</el-button>
				</template>
			</el-table-column>
		</el-table>
		<!-- 修改任务弹框 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisible1" center>
			<el-form :model="form1">
				<el-form-item label="连续签到的天数：" :label-width="formLabelWidth">
					<el-input v-model="form1.consecutiveDays" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="奖励的金币数：" :label-width="formLabelWidth">
					<el-input v-model="form1.goldCoins" style="width:65%;"></el-input>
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
				closeValue: 2,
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
					goldCoins: '',
					consecutiveDays: '',
				},
				titles:'',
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
			// 修改任务弹框
			renwuAmend(rows) {
				if(rows){
					this.titles = '修改'
					this.form1.id = rows.id;
					this.form1.consecutiveDays = rows.consecutiveDays
					this.form1.goldCoins = rows.goldCoins;
				}else{
					this.titles = '添加'
					this.form1.id = '';
					this.form1.consecutiveDays = ''
					this.form1.goldCoins = '';
				}
				this.dialogFormVisible1 = true;
				
			},
			// 修改任务
			renwuNoticeTo() {
				this.$http({
					url: this.$http.adornUrl('admin/signInReward/addSignInReward'),
					method: 'post',
					params: this.$http.adornParams({
						'id': this.form1.id,
						'consecutiveDays': this.form1.consecutiveDays,
						'goldCoins': this.form1.goldCoins,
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
			// 删除
			choidelete(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`admin/signInReward/deleteSignInReward?id=${row.id}`),
						method: 'post',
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
					url: this.$http.adornUrl('admin/signInReward/selectSignInRewardList'),
					method: 'get',
					params: this.$http.adornParams({
						// 'page':1,
						// 'limit':10,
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
			}
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style>
</style>
