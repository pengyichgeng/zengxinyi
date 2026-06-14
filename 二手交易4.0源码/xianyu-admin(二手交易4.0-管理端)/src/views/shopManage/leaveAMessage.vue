<template>
	<div>

		<div style="margin:5px;display: inline-block;">
			<span>用户昵称：</span>
			<el-input style="width: 180px;" @keydown.enter.native="select" clearable placeholder="请输入搜索用户昵称"
				v-model="sysUserName"></el-input>
		</div>
		<!-- <div style="margin:5px;display: inline-block;">
			<span>用户电话：</span>
			<el-input style="width: 180px;" @keydown.enter.native="select" clearable placeholder="请输入用户电话"
				v-model="projectName"></el-input>
		</div> -->
		<div style="margin:5px;display: inline-block;">
			<span>内容：</span>
			<el-input style="width: 180px;" @keydown.enter.native="select" clearable placeholder="请输入内容"
				v-model="projectRemark"></el-input>
		</div>
		<!-- <div style="margin:5px;display: inline-block;">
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
		</div> -->
		<div style="display: inline-block;">
			<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="select">查询
			</el-button>
			<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="cleans">重置
			</el-button>
		</div>
		<el-table v-loading="tableDataLoading" :data="tableData.records">
			<el-table-column prop="messageId" width="80" label="编号">
			</el-table-column>
			<el-table-column prop="nickName" label="用户昵称" width="160">
				<template slot-scope="scope">
					<span style="color: #f56c6c;cursor: pointer;" @click="updates(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未设置'}}</span>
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
			<el-table-column prop="messageContent" label="内容">
			</el-table-column>
			<el-table-column prop="createTime" width="220" label="创建时间">
			</el-table-column>
			<el-table-column label="操作" fixed='right' width="120">
				<template slot-scope="scope">
					<el-button size="mini" type="primary" plain @click="talkAboutEr(scope.row)"
						style="margin: 5px;">回复列表
					</el-button>
					<el-button style='margin:5px;' size="mini" type="danger" icon="document" :disabled="!isAuth('leaveAMessage:delete')" @click="confirmDel(scope.row)">
						删除
					</el-button>
				</template>
			</el-table-column>
		</el-table>
		<div style="text-align: center;margin-top: 10px;">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[10, 15, 20, 25]" :page-size="limit" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="tableData.total">
			</el-pagination>
		</div>
		<!-- 回复列表 -->
		<el-dialog title="回复列表" :visible.sync="dialogFormVisibleHf" center width="80%">
			<el-table v-loading="tableDataLoadingHf" :data="pinglunDataHf.records">
				<el-table-column fixed prop="messageId" label="编号" width="80"></el-table-column>
				<el-table-column prop="userName" label="回复用户" width="100">
					<template slot-scope="scope">
						<span style="color: #4f9dec;cursor: pointer;"
							@click="updates(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="avatar" label="用户头像" width="100">
					<template slot-scope="scope">
						<img v-if="scope.row.avatar" :src="scope.row.avatar" alt="" width="60px"
							height="60">
					</template>
				</el-table-column>
				<el-table-column prop="byUserName" label="被回复用户" width="100">
					<template slot-scope="scope">
						<span style="color: #4f9dec;cursor: pointer;"
							@click="updates(scope.row.byUserId)">{{scope.row.byUserName ? scope.row.byUserName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="byAvatar" label="被回复用户头像" width="100">
					<template slot-scope="scope">
						<img v-if="scope.row.byAvatar" :src="scope.row.byAvatar" alt="" width="60px"
							height="60">
					</template>
				</el-table-column>
				<el-table-column prop="messageContent" label="回复内容">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				<el-table-column label="操作" width="150">
					<template slot-scope="scope">
						<el-button size="mini" type="danger" :disabled="!isAuth('dynamic:delete')"
							@click="pldeletesEr(scope.row)">删除</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeHf" @current-change="handleCurrentChangeHf"
					:page-sizes="[10, 20, 30, 40]" :page-size="sizeHf" :current-page="pageHf"
					layout="total,sizes, prev, pager, next,jumper" :total="pinglunDataHf.total">
				</el-pagination>
			</div>
		</el-dialog>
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
						label: '操作成功',
						value: 1
					},
					{
						label: '失败',
						value: 0
					},
					{
						label: '账号已锁定',
						value: 2
					},
				],
				dialogFormVisibleHf:false,
				tableDataLoadingHf: false,
				pinglunDataHf: {},
				pageHf: 1,
				sizeHf: 10,
				parentId: 0,
			}
		},
		methods: {
			// 详情跳转
			updates(userId) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userId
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
				this.dataSelect()
			},

			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/goodsMessage/getGoodsMessageList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'messageContent': this.projectRemark,
						'userId': '',
						'userName': this.sysUserName,
						// 'phone': this.projectName,
						'startTime': this.startTime,
						'endTime': this.endTime,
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
			// 回复弹框
			talkAboutEr(row) {
				// this.talkId = row.talkId
				this.parentId = row.messageId
				this.pinglunSelectHf()
				this.dialogFormVisibleHf = true
			},
			// 获取回复数据
			pinglunSelectHf() {
				let gambitId = this.$route.query.gambitId
				this.tableDataLoadingHf = true
				this.$http({
					url: this.$http.adornUrl('admin/goodsMessage/getReplyGoodsMessageList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageHf,
						'limit': this.sizeHf,
						'messageId': this.parentId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingHf = false
					let returnData = data.data
					this.pinglunDataHf = returnData
				})
			},
			// 删除评论
			pldeletesEr(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/goodsMessage/deleteGoodsMessageById'),
						method: 'post',
						params: this.$http.adornParams({
							'messageId': row.messageId
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.pinglunSelectHf()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}
			
					})
				})
			},
			handleSizeChangeHf(val) {
				this.sizeHf = val
				this.pinglunSelectHf()
			},
			handleCurrentChangeHf(val) {
				this.pageHf = val
				this.pinglunSelectHf()
			},
		},
		mounted() {
			// this.startTime = this.infos.stockDate
			// this.endTime = this.infos.stockDate
			this.dataSelect()
		}
	}
</script>

<style>
</style>