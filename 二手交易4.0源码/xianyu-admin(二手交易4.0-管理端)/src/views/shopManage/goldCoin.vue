<template>
	<div>
		<div style="position: relative;display: inline-block;">
			<span>类型：</span>
			<el-select v-model="goldChangeT" style="width:150px;margin-left: 10px;"
				@change="select()">
				<el-option v-for="item in statesnum" :key="item.value" :label="item.label" :value="item.value">
				</el-option>
			</el-select>&nbsp;&nbsp;
		</div>
		<div style="margin:5px;display: inline-block;">
			<span>用户昵称：</span>
			<el-input style="width: 180px;" @keydown.enter.native="select" clearable placeholder="请输入搜索用户昵称"
				v-model="sysUserName"></el-input>
		</div>
		<div style="margin:5px;display: inline-block;">
			<span>用户电话：</span>
			<el-input style="width: 180px;" @keydown.enter.native="select" clearable placeholder="请输入用户电话"
				v-model="projectName"></el-input>
		</div>
		<div style="margin:5px;display: inline-block;">
			<span>开始时间：</span>
			<el-date-picker style="width: 200px;margin-left: 10px;" v-model="startTime" align="right" type="date"
				format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间" @change="select">
			</el-date-picker>
		</div>
		<div style="margin:5px;display: inline-block;">
			<span>结束时间：</span>
			<el-date-picker style="width: 200px;margin-left: 10px;" v-model="endTime" align="right" type="date"
				format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择结束时间" @change="select">
			</el-date-picker>
		</div>
		<div style="display: inline-block;">
			<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="select">查询
			</el-button>
			<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="cleans">重置
			</el-button>
		</div>
		<el-table v-loading="tableDataLoading" :data="tableData.records">
			<el-table-column prop="id" width="80" label="编号">
			</el-table-column>
			<el-table-column prop="userName" label="用户昵称" width="160">
				<template slot-scope="scope">
					<span style="color: #f56c6c;cursor: pointer;" @click="updates(scope.row)">{{scope.row.userName ? scope.row.userName : '未设置'}}</span>
				</template>
			</el-table-column>
			<el-table-column prop="title" label="用户头像" width="150">
				<template slot-scope="scope">
					<div v-if="scope.row.avatar == null || scope.row.avatar == ''">
						暂无图片
					</div>
					<div v-else>
						<el-popover placement="top-start" title="" trigger="hover">
							<img style="width: 50px; height: 50px" :src="scope.row.avatar" alt=""
								slot="reference">
							<img style="width: 200px; height: 200px" :src="scope.row.avatar" alt="">
						</el-popover>
					</div>
				</template>
			</el-table-column>
			<el-table-column prop="phone" width="160" label="手机号">
			</el-table-column>
			<el-table-column prop="remark" label="内容"></el-table-column>
			<el-table-column prop="goldCoins" label="数量" width="100">
				<template slot-scope="scope">
					<span style="color: #f56c6c;" v-if="scope.row.goldChange==2">- {{ scope.row.goldCoins }}</span>
					<span style="color: #006600;" v-if="scope.row.goldChange==1">+ {{ scope.row.goldCoins }}</span>
				</template>
			</el-table-column>
			<el-table-column prop="createTime" width="160" label="创建时间">
			</el-table-column>
			<!-- <el-table-column label="操作" fixed='right' width="120">
				<template slot-scope="scope">
					<el-button style='margin:5px;' size="mini" type="danger" icon="document" :disabled="!isAuth('leaveAMessage:delete')" @click="confirmDel(scope.row)">
						删除
					</el-button>
				</template>
			</el-table-column> -->
		</el-table>
		<div style="text-align: center;margin-top: 10px;">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[10, 15, 20, 25]" :page-size="limit" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="tableData.total">
			</el-pagination>
		</div>

	</div>
</template>

<script>
	export default {
		data() {
			return {
				limit: 10,
				page: 1,
				integralName: '',
				describes: '',
				integralNum: '',

				tableDataLoading: true,
				tableData: [],
				projectName: '',
				projectRemark: '',
				info: '',
				sysUserName: '',
				startTime: '',
				endTime: '',
				infos: {
					stockDate: this.getNowTime(), //日期
				},
				statesnum: [{
						label: '全部',
						value: ''
					},
					{
						label: '添加',
						value: 1
					},
					{
						label: '减少',
						value: 2
					},
				],
				goldChangeT:'',
			}
		},
		methods: {
			// 详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date();
				var year = now.getFullYear(); //得到年份
				var month = now.getMonth(); //得到月份
				var date = now.getDate(); //得到日期
				var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
				var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
				var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
				month = month + 1;
				month = month.toString().padStart(2, "0");
				date = date.toString().padStart(2, "0");
				var defaultDate = `${year}-${month}-${date}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			// 详情跳转
			updates(row) {
				if(row.userId){
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: row.userId
						}
					})
				}
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			// 查询
			select() {
				this.page = 1
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.page = 1
				this.projectName = ''
				this.projectRemark = ''
				this.info = ''
				this.sysUserName = ''
				this.startTime = ''
				this.endTime = ''
				this.integralName = ''
				this.goldChangeT = ''
				this.dataSelect()
			},

			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/GoldRecords/goldRecordsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						// 'messageContent': this.projectRemark,
						'userId': '',
						'userName': this.sysUserName,
						'phone': this.projectName,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'goldChange':this.goldChangeT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData
				})
			},
			confirmDel(row){
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/goodsMessage/deleteGoodsMessageById'),
						method: 'post',
						params: this.$http.adornParams({
							'messageId':row.messageId
						})
					}).then(({
						data
					}) => {
						if (data && data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
							})
						}
				
					})
				}).catch(() => {})
			},
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style>
</style>