<template>
	<div>
		<el-tabs v-model="activeName" @tab-click="handleClick">
			<el-tab-pane label="消息聊天" name="first">
				<div style="margin:2% 0;display: inline-block;">
					<span>用户昵称:</span>
					<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入用户昵称"
						v-model="nickName">
					</el-input>
				</div>
				<div style="margin:2% 0;display: inline-block;">
					<span>手机号:</span>
					<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入手机号"
						v-model="phoneT">
					</el-input>
				</div>
				
				<div style="margin:2% 0;display: inline-block;">
					<span>内容:</span>
					<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入聊天内容"
						v-model="content">
					</el-input>
				</div>
				<div style="margin:5px;display: inline-block;">
					<span>开始时间：</span>
					<el-date-picker style="width: 160px;margin-left: 10px;" v-model="startTime" align="right"
						type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
					</el-date-picker>&nbsp;&nbsp;&nbsp;
				</div>
				<div style="margin:5px;display: inline-block;">
					<span>截止时间：</span>
					<el-date-picker style="width: 160px;margin-left: 10px;" v-model="endTime" align="right"
						type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
					</el-date-picker>
				</div>
				<div style="display: inline-block;">
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document"
						@click="select">查询</el-button>
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document"
						@click="cleans">重置</el-button>
				</div>
				<el-table v-loading="tableDataLoading" :data="tableData.records">
					<el-table-column prop="chatContentId" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="userName" label="用户昵称" width="150">
						<template slot-scope="scope">
							<div style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)">
								{{scope.row.userName ? scope.row.userName : '未绑定'}}
							</div>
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
					<el-table-column prop="phone" label="手机号" width="160">
					</el-table-column>
					<el-table-column prop="content" label="信息内容" min-width="320">
						<template slot-scope="scope">
							<div v-if="scope.row.messageType==1" class="html1" v-html="scope.row.content"></div>
							<div v-if="scope.row.messageType==2">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="scope.row.content" alt=""
										slot="reference">
									<img style="width: 200px; height: 200px" :src="scope.row.content" alt="">
								</el-popover>
							</div>
							<div v-if="scope.row.messageType==3">
								<audio :src="scope.row.content" type="audio/wav" controls="controls"></audio>
							</div>
							<div v-if="scope.row.messageType==4">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="$http.adornUrlEmiji(scope.row.content)"
										alt="" slot="reference">
									<img style="width: 200px; height: 200px"
										:src="$http.adornUrlEmiji(scope.row.content)" alt="">
								</el-popover>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="150">
					</el-table-column>
					<el-table-column prop="contentCount" label="用户是否删除" width="100">
						<template slot-scope="scope">
							<span style="color: #ff4949;" v-if="scope.row.isDelete==1 ">用户已删除</span>
							<span v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="操作" width="100">
						<template slot-scope="scope">
							<el-button size="mini" type="danger" :disabled="!isAuth('chatRecordList:delete')"
								@click="deleteuser(scope.row)">删除</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tableData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<!-- <el-tab-pane label="活动聊天" name="second">
				<div style="margin:2% 0;display: inline-block;">
					<span>用户昵称:</span>
					<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入用户昵称"
						v-model="nickName">
					</el-input>
				</div>
				<div style="margin:2% 0;display: inline-block;">
					<span>内容:</span>
					<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入聊天内容"
						v-model="content">
					</el-input>
				</div>
				<div style="margin:5px;display: inline-block;">
					<span>开始时间：</span>
					<el-date-picker style="width: 160px;margin-left: 10px;" v-model="startTime" align="right"
						type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
					</el-date-picker>&nbsp;&nbsp;&nbsp;
				</div>
				<div style="margin:5px;display: inline-block;">
					<span>截止时间：</span>
					<el-date-picker style="width: 160px;margin-left: 10px;" v-model="endTime" align="right"
						type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
					</el-date-picker>
				</div>
				<div style="display: inline-block;">
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document"
						@click="selectHd">查询</el-button>
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document"
						@click="cleansHd">重置</el-button>
				</div>
				<el-table v-loading="tableDataLoading" :data="tableData.list">
					<el-table-column prop="activityChatContentId" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="userName" label="用户昵称" width="150">
						<template slot-scope="scope">
							<div style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)">
								{{scope.row.userName ? scope.row.userName : '未绑定'}}
							</div>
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
					<el-table-column prop="content" label="信息内容">
						<template slot-scope="scope">
							<div v-if="scope.row.messageType==1" class="html1" v-html="scope.row.content"></div>
							<div v-if="scope.row.messageType==2">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="scope.row.content" alt=""
										slot="reference">
									<img style="width: 200px; height: 200px" :src="scope.row.content" alt="">
								</el-popover>
							</div>
							<div v-if="scope.row.messageType==3">
								<audio :src="scope.row.content" type="audio/wav" controls="controls"></audio>
							</div>
							<div v-if="scope.row.messageType==4">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="$http.adornUrlEmiji(scope.row.content)"
										alt="" slot="reference">
									<img style="width: 200px; height: 200px"
										:src="$http.adornUrlEmiji(scope.row.content)" alt="">
								</el-popover>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="150">
					</el-table-column>
					<el-table-column prop="contentCount" label="用户是否删除" width="100">
						<template slot-scope="scope">
							<span style="color: #ff4949;" v-if="scope.row.isDelete==1 ">用户已删除</span>
							<span v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="操作" width="100">
						<template slot-scope="scope">
							<el-button size="mini" type="danger" :disabled="!isAuth('chatRecordList:delete')"
								@click="deleteuserHd(scope.row)">删除</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeHd" @current-change="handleCurrentChangeHd"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tableData.totalCount">
					</el-pagination>
				</div>
			</el-tab-pane> -->
		</el-tabs>
	</div>
</template>
<script>
	export default {
		data() {
			return {
				limit: 10,
				page: 1,
				userId: '',
				content: '',
				nickName: '',
				phoneT:'',
				state: '',
				imgs: [],
				formLabelWidth: '200px',
				activeName: 'first',
				tableDataLoading: false,
				tableData: {},
				userData: {},
				chatConversationId: '',
				startTime: '',
				endTime: '',
			}
		},
		methods: {
			handleClick(tab, event) {
				if (tab._props.label == '消息聊天') {
					this.page = 1
					this.limit = 10
					this.dataSelect()
				}
				if (tab._props.label == '活动聊天') {
					this.page = 1
					this.limit = 10
					this.dataSelectHd()
				}
			},
			handleSizeChange(val) {
				this.limit = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			handleSizeChangeHd(val) {
				this.limit = val;
				this.dataSelectHd()
			},
			handleCurrentChangeHd(val) {
				this.page = val;
				this.dataSelectHd()
			},
			// 用户详情跳转
			updates(userid) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userid
					}
				})
			},

			// 查询
			select() {
				this.page = 1
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.page = 1
				this.content = ''
				this.nickName = ''
				this.phoneT = ''
				this.startTime = ''
				this.endTime = ''
				this.dataSelect()
			},

			// 获取聊天会话列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('chat/selectChatContent'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'chatConversationId': '',
						'content': this.content,
						'userName': this.nickName,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'phone':this.phoneT,
					})

				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},

			//删除聊天
			deleteuser(row) {
				// let delid = row.userId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('chat/deleteChatContentById?chatContentId=' + row
							.chatContentId),
						method: 'post',
						params: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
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
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				})
			},
			// 查询
			selectHd() {
				this.page = 1
				this.dataSelectHd()
			},
			// 重置
			cleansHd() {
				this.page = 1
				this.content = ''
				this.nickName = ''
				this.startTime = ''
				this.endTime = ''
				this.dataSelectHd()
			},

			// 获取聊天会话列表
			dataSelectHd() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('activityChat/selectChatContent'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'activityId': '',
						'content': this.content,
						'userName': this.nickName,
						'startTime': this.startTime,
						'endTime': this.endTime,
					})

				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},

			//删除聊天
			deleteuserHd(row) {
				// let delid = row.userId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(
							'activityChat/deleteChatContentById?activityChatContentId=' + row
							.activityChatContentId),
						method: 'post',
						params: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelectHd()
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
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style>
	.html1 p img {
		width: 50px;
		height: auto;
	}
</style>