<template>
	<el-tabs v-model="activeName" @tab-click="handleClick">
		<el-tab-pane label="普通商品类型" name="first">
			<div style="float: right;margin-right:2%;">
				<el-button style="margin: 10px 0;" :disabled="!isAuth('deliciousFoodGourmet:add')" size="mini"
					type="primary" icon="document" @click="advertNotice">添加</el-button>
			</div>
			<el-table v-loading="tableDataLoading" :data="guangaoData.records">
				<el-table-column fixed prop="labelId" label="编号" width="80"></el-table-column>
				<el-table-column prop="label" label="名称">
				</el-table-column>
				<el-table-column label="是否启用" prop="isEnable">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.isEnable" :active-value="openValue" 
							:disabled="scope.row.labelId==23" :inactive-value="closeValue" active-color="#13ce66"
							inactive-color="#ff4949" @change="change(scope.row)">
						</el-switch>
					</template>
				</el-table-column>
				<!-- <el-table-column label="是否是回收类型" prop="isRecovery">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.isRecovery" :active-value="openValue"
							:disabled="!isAuth('userList:delete')" :inactive-value="closeValue" active-color="#13ce66"
							inactive-color="#ff4949" @change="change(scope.row)">
						</el-switch>
					</template>
				</el-table-column> -->
				<!-- <el-table-column label="是否是商品分类" prop="isType">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.isType" :active-value="openValue"
							:disabled="!isAuth('userList:delete')" :inactive-value="closeValue" active-color="#13ce66"
							inactive-color="#ff4949" @change="change(scope.row)">
						</el-switch>
					</template>
				</el-table-column> -->
				<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				<el-table-column label="操作" width="150">
					<template slot-scope="scope">
						<el-button style="margin: 10px 0;" size="mini" type="primary" v-if="scope.row.labelId!=23"
							:disabled="!isAuth('deliciousFoodGourmet:update')"
							@click="advertUpdates(scope.row)">修改</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('deliciousFoodGourmet:delete')" v-if="scope.row.labelId!=23"
							@click="advertdeletes(scope.row)">删除</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[5, 10, 15, 20]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="guangaoData.total">
				</el-pagination>
			</div>
		</el-tab-pane>
		<el-tab-pane label="回收商品类型" name="second">
			<div style="float: right;margin-right:2%;">
				<el-button style="margin: 10px 0;" :disabled="!isAuth('deliciousFoodGourmet:add')" size="mini"
					type="primary" icon="document" @click="advertNotice">添加</el-button>
			</div>
			<el-table v-loading="tableDataLoading" :data="guangaoData.records">
				<el-table-column fixed prop="labelId" label="编号" width="80"></el-table-column>
				<el-table-column prop="label" label="名称">
				</el-table-column>
				<el-table-column label="是否启用" prop="isEnable">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.isEnable" :active-value="openValue"
							:disabled="!isAuth('userList:delete')" :inactive-value="closeValue" active-color="#13ce66"
							inactive-color="#ff4949" @change="change(scope.row)">
						</el-switch>
					</template>
				</el-table-column>
				<!-- <el-table-column label="是否是回收类型" prop="isRecovery">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.isRecovery" :active-value="openValue"
							:disabled="!isAuth('userList:delete')" :inactive-value="closeValue" active-color="#13ce66"
							inactive-color="#ff4949" @change="change(scope.row)">
						</el-switch>
					</template>
				</el-table-column> -->
				<!-- <el-table-column label="是否是商品分类" prop="isType">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.isType" :active-value="openValue"
							:disabled="!isAuth('userList:delete')" :inactive-value="closeValue" active-color="#13ce66"
							inactive-color="#ff4949" @change="change(scope.row)">
						</el-switch>
					</template>
				</el-table-column> -->
				<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				<el-table-column label="操作" width="150">
					<template slot-scope="scope">
						<el-button style="margin: 10px 0;" size="mini" type="primary"
							:disabled="!isAuth('deliciousFoodGourmet:update')"
							@click="advertUpdates(scope.row)">修改</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('deliciousFoodGourmet:delete')"
							@click="advertdeletes(scope.row)">删除</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[5, 10, 15, 20]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="guangaoData.total">
				</el-pagination>
			</div>
		</el-tab-pane>
		<!-- 添加/修改金句 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
				<el-input style="width:50%;" v-model="label" placeholder="请输入名称" type="text"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input v-model="sort" :min="0" style="width:50%;" placeholder="请输入排序" type="number"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">是否启用：</span>
				<el-radio-group v-model="isEnable">
					<el-radio :label="1">启用</el-radio>
					<el-radio :label="0">不启用</el-radio>
				</el-radio-group>
			</div>
			<!-- <div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">是否是回收类型：</span>
				<el-radio-group v-model="isRecovery">
					<el-radio :label="1">启用</el-radio>
					<el-radio :label="0">不启用</el-radio>
				</el-radio-group>
			</div> -->
			<!-- <div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">是否是商品分类：</span>
				<el-radio-group v-model="isType">
					<el-radio :label="1">启用</el-radio>
					<el-radio :label="0">不启用</el-radio>
				</el-radio-group>
			</div> -->

			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="advertNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</el-tabs>
</template>

<script>
	export default {
		data() {
			return {
				activeName: 'first',
				closeValue: 0,
				openValue: 1,
				page: 1,
				size: 10,
				classify: 2,
				labelId: '',
				label: '',
				isEnable: 1,
				isRecovery:1,
				isType: '',
				sort: '',
				createTime: '',
				titles: '添加金句',
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible1: false,
				dialogFormVisible: false,
				guangaoData: {},
				isRecoveryT:0,
				isTypeT: 1,
			}
		},
		methods: {
			handleClick(tab, event) {
				if (tab._props.label == '普通商品类型') {
					this.isRecoveryT = 0
					this.isTypeT = 1
					this.guangaoSelect()
				}
				if (tab._props.label == '回收商品类型') {
					this.isRecoveryT = 1
					this.isTypeT = 0
					this.guangaoSelect()
				}

			},
			handleSizeChange(val) {
				this.size = val
				this.guangaoSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.guangaoSelect()
			},
			// 添加话题弹框
			advertNotice() {
				this.titles = '添加'

				this.labelId = ''
				this.label = ''
				this.isEnable = 1
				// this.isRecovery = 1
				this.isType = 1
				this.sort = ''


				this.dialogFormVisible = true
			},
			// 添加话题
			advertNoticeTo() {
				if (this.label == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入名称',
						type: 'warning'
					})
					return
				}
				this.$http({
					url: this.$http.adornUrl('admin/labelType/saveLabelType'),
					method: 'post',
					params: this.$http.adornParams({
						'labelId': this.labelId,
						'label': this.label,
						'isEnable': this.isEnable,
						'isRecovery': this.isRecoveryT,
						'isType': this.isTypeT,
						'sort': this.sort,
					})
				}).then(({
					data
				}) => {
					if(data.code==0){
						this.dialogFormVisible = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.guangaoSelect()
							}
						})
					}else{
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
							}
						})
					}
					
				})
			},
			// 点击修改
			advertUpdates(rows) {
				this.titles = '修改金句'

				this.labelId = rows.labelId
				this.label = rows.label
				this.isEnable = rows.isEnable
				this.isRecovery = rows.isRecovery
				this.isType = rows.isType
				this.sort = rows.sort
				this.dialogFormVisible = true
			},

			// 删除广告
			advertdeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/labelType/deleteLabelTypeById'),
						method: 'post',
						params: this.$http.adornParams({
							'labelId': row.labelId
						})
					}).then(({
						data
					}) => {
						if(data.code==0){
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.guangaoSelect()
								}
							})
						}else{
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
							}
						})
					}
						
					})
				})
			},
			// 获取数据
			guangaoSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/labelType/getLabelTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'isRecovery': this.isRecoveryT,
						'isEnable': '',
						'isType': this.isTypeT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.guangaoData = returnData
				})
			},
			//启用/不启用
			change(row) {
				this.$http({
					url: this.$http.adornUrl('admin/labelType/saveLabelType'),
					method: 'post',
					params: this.$http.adornParams({
						'label': row.label,
						'isEnable': row.isEnable,
						'isRecovery': row.isRecovery,
						'isType': row.isType,
						'sort': row.sort,
						'labelId': row.labelId,

					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							showClose: true,
							message: '修改成功',
							type: 'success'
						})
						this.guangaoSelect()

					} else {
						this.$message({
							showClose: true,
							message: data.msg,
							type: 'error'
						})
						this.guangaoSelect()
					}
				})
			},
		},
		mounted() {
			this.guangaoSelect()
		}
	}
</script>

<style>
	.customWidth {
		width: 80% !important;
	}
</style>