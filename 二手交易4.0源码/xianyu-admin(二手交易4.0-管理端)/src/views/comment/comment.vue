<template>
	<div>
		<el-tabs v-model="activeName" @tab-click="handleClick">
			<el-tab-pane label="商品评论" name="scond">
				<div style="margin:6px 0;display: inline-block;">
					<span>用户昵称：</span>
					<el-input style="width: 150px;" @keydown.enter.native="selectDt" clearable placeholder="请输入用户昵称"
						v-model="userName"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				</div>
				<div style="margin:6px 0;display: inline-block;">
					<span>订单号：</span>
					<el-input style="width: 150px;" @keydown.enter.native="selectDt" clearable placeholder="请输入订单号"
						v-model="phone"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				</div>
				<div style="margin:6px 0;display: inline-block;">
					<span>评论内容/关键字：</span>
					<el-input style="width: 200px;" @keydown.enter.native="selectDt" clearable placeholder="请输入评论内容/关键字"
						v-model="feedbackContent"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				</div>
				<div style="margin:6px 0;display: inline-block;">
					<span>评级：</span>
					<el-select v-model="satisfactionFlag" style="width:150px;margin-left: 10px;" @change="selectDt()">
						<el-option v-for="item in platformList" :key="item.id" :label="item.name" :value="item.id">
						</el-option>
					</el-select>
				</div>
				<div style="display: inline-block;">
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="selectDt">查询
					</el-button>
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="cleansDt">重置
					</el-button>
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="refreshDt">
						刷新
					</el-button>
				</div>
				<el-table v-loading="tableDataLoading" :data="tableData.records">
					<el-table-column prop="evaluateId" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="userName" label="用户昵称" width="150">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;"
								@click="updates(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="avatar" label="头像" width="100">
						<template slot-scope="scope">
							<img :src="scope.row.avatar" alt="" width="60" height="60">
						</template>
					</el-table-column>
					<el-table-column prop="indentNumber" label="订单号" width="160">
					</el-table-column>
					<el-table-column prop="satisfactionFlag" label="评级" width="100">
						<template slot-scope="scope">
							<span v-if="scope.row.satisfactionFlag == 5">非常满意</span>
							<span v-if="scope.row.satisfactionFlag == 1">非常差</span>
							<span v-if="scope.row.satisfactionFlag == 2">差</span>
							<span v-if="scope.row.satisfactionFlag == 3">一般</span>
							<span v-if="scope.row.satisfactionFlag == 4">满意</span>
						</template>
					</el-table-column>
					<el-table-column prop="goodsTitle" label="商品标题" width="180"></el-table-column>
					<el-table-column prop="evaluateMessage" label="评论内容">
					</el-table-column>
					<el-table-column prop="evaluateImg" label="评论图片" width="200">
						<template slot-scope="scope">
							<div style="display:flex;flex-wrap: wrap;" v-if=" scope.row.evaluateImg">
								<div style="margin: 2px;" v-for="(item,index) in scope.row.evaluateImg.split(',')"
									:key="index">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
										<img style="width: 300px; height: 300px" :src="item" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="feedbackContent" label="审核内容" width="180"></el-table-column>
					<el-table-column prop="feedbackStatus" label="状态" width="80">
						<template slot-scope="scope">
							<span v-if="scope.row.feedbackStatus == 0">待审核</span>
							<span v-if="scope.row.feedbackStatus == 1">已通过</span>
							<span v-if="scope.row.feedbackStatus == 2">已驳回</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180">
					</el-table-column>
					<el-table-column fixed="right" label="操作" width="150">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" @click="refuseClick(scope.row)"
								v-if="scope.row.feedbackStatus == 0" style="margin: 5px;">审核
							</el-button>
							<el-button size="mini" type="danger" :disabled="!isAuth('comment:delete')"
								@click="deletes(scope.row,1)">删除</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeDt" @current-change="handleCurrentChangeDt"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tableData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="回收评论" name="fast">
				<div style="margin:6px 0;display: inline-block;">
					<span>用户昵称：</span>
					<el-input style="width: 150px;" @keydown.enter.native="selectDt" clearable placeholder="请输入用户昵称"
						v-model="userName"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				</div>
				<div style="margin:6px 0;display: inline-block;">
					<span>订单号：</span>
					<el-input style="width: 150px;" @keydown.enter.native="selectDt" clearable placeholder="请输入订单号"
						v-model="phone"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				</div>
				<div style="margin:6px 0;display: inline-block;">
					<span>评论内容/关键字：</span>
					<el-input style="width: 200px;" @keydown.enter.native="selectDt" clearable placeholder="请输入评论内容/关键字"
						v-model="feedbackContent"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				</div>
				<div style="margin:6px 0;display: inline-block;">
					<span>评级：</span>
					<el-select v-model="satisfactionFlag" style="width:150px;margin-left: 10px;" @change="selectDt()">
						<el-option v-for="item in platformList" :key="item.id" :label="item.name" :value="item.id">
						</el-option>
					</el-select>
				</div>
				<div style="display: inline-block;">
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="selectDt">查询
					</el-button>
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="cleansDt">重置
					</el-button>
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="refreshDt">
						刷新
					</el-button>
				</div>
				<el-table v-loading="tableDataLoading" :data="tableData.records">
					<el-table-column prop="evaluateId" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="userName" label="用户昵称" width="150">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;"
								@click="updates(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="avatar" label="头像" width="100">
						<template slot-scope="scope">
							<img :src="scope.row.avatar" alt="" width="60" height="60">
						</template>
					</el-table-column>
					<el-table-column prop="indentNumber" label="订单号" width="160">
					</el-table-column>
					<el-table-column prop="satisfactionFlag" label="评级" width="100">
						<template slot-scope="scope">
							<span v-if="scope.row.satisfactionFlag == 5">非常满意</span>
							<span v-if="scope.row.satisfactionFlag == 1">非常差</span>
							<span v-if="scope.row.satisfactionFlag == 2">差</span>
							<span v-if="scope.row.satisfactionFlag == 3">一般</span>
							<span v-if="scope.row.satisfactionFlag == 4">满意</span>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="goodsTitle" label="商品标题" width="180"></el-table-column> -->
					<el-table-column prop="evaluateMessage" label="评论内容">
					</el-table-column>
					<el-table-column prop="evaluateImg" label="评论图片" width="200">
						<template slot-scope="scope">
							<div style="display:flex;flex-wrap: wrap;" v-if=" scope.row.evaluateImg">
								<div style="margin: 2px;" v-for="(item,index) in scope.row.evaluateImg.split(',')"
									:key="index">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
										<img style="width: 300px; height: 300px" :src="item" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="feedbackContent" label="审核内容" width="180"></el-table-column>
					<el-table-column prop="feedbackStatus" label="状态" width="80">
						<template slot-scope="scope">
							<span v-if="scope.row.feedbackStatus == 0">待审核</span>
							<span v-if="scope.row.feedbackStatus == 1">已通过</span>
							<span v-if="scope.row.feedbackStatus == 2">已驳回</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180">
					</el-table-column>
					<el-table-column fixed="right" label="操作" width="150">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" @click="refuseClick(scope.row)"
								v-if="scope.row.feedbackStatus == 0" style="margin: 5px;">审核
							</el-button>
							<el-button size="mini" type="danger" :disabled="!isAuth('comment:delete')"
								@click="deletes(scope.row,2)">删除</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeDt" @current-change="handleCurrentChangeDt"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tableData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="动态评论" name="three">
				<div style="margin:6px 0;display: inline-block;">
					<span>用户昵称：</span>
					<el-input style="width: 150px;" @keydown.enter.native="selectDt" clearable placeholder="请输入用户昵称"
						v-model="userName"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				</div>
				<!-- <div style="margin:6px 0;display: inline-block;">
					<span>订单号：</span>
					<el-input style="width: 150px;" @keydown.enter.native="selectDt" clearable placeholder="请输入订单号"
						v-model="phone"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				</div> -->
				<div style="margin:6px 0;display: inline-block;">
					<span>评论内容/关键字：</span>
					<el-input style="width: 200px;" @keydown.enter.native="selectDt" clearable placeholder="请输入评论内容/关键字"
						v-model="feedbackContent"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				</div>
				<div style="display: inline-block;">
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="selectDt">查询
					</el-button>
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="cleansDt">重置
					</el-button>
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="refreshDt">
						刷新
					</el-button>
				</div>
				<el-table v-loading="tableDataLoading" :data="tableData.records">
					<el-table-column prop="commentId" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="userName" label="用户昵称" width="150">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;"
								@click="updates(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="avatar" label="头像" width="100">
						<template slot-scope="scope">
							<img :src="scope.row.avatar" alt="" width="60" height="60">
						</template>
					</el-table-column>
					<el-table-column prop="commentContent" label="评论内容">
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180">
					</el-table-column>
					<el-table-column fixed="right" label="操作" width="150">
						<template slot-scope="scope">
							<el-button size="mini" type="danger" :disabled="!isAuth('comment:delete')"
								@click="deletes(scope.row,3)" style="margin: 5px;">删除</el-button>
							<el-button size="mini" type="primary" plain @click="talkAboutEr(scope.row)"
								style="margin: 5px;">回复列表
							</el-button>
							<!-- <el-button size="mini" type="primary" @click="refuseClick(scope.row)" v-if="scope.row.feedbackStatus == 0"
								style="margin: 5px;">审核
							</el-button> -->
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeDt" @current-change="handleCurrentChangeDt"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tableData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<!-- 回复列表 -->
			<el-dialog title="回复列表" :visible.sync="dialogFormVisibleHf" center width="80%">
				<el-table v-loading="tableDataLoadingHf" :data="pinglunDataHf.records">
					<el-table-column fixed prop="commentId" label="编号" width="80"></el-table-column>
					<el-table-column prop="userName" label="回复用户" width="100">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;"
								@click="updates(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="avatar" label="用户头像" width="100">
						<template slot-scope="scope">
							<img v-if="scope.row.avatar" :src="scope.row.avatar" alt="" width="60px" height="60">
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
							<img v-if="scope.row.byAvatar" :src="scope.row.byAvatar" alt="" width="60px" height="60">
						</template>
					</el-table-column>
					<el-table-column prop="commentContent" label="回复内容">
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
			<!-- 修改点赞次数 -->
			<el-dialog title="修改点赞次数" :visible.sync="dialogFormVisibleDz" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">点赞次数：</span>
					<el-input style="width:50%;" v-model="content" type="text" placeholder="请输入点赞次数">
					</el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisibleDz = false">取 消</el-button>
					<el-button type="primary" @click="refusetoDz()">确 定</el-button>
				</div>
			</el-dialog>
			<el-dialog title="审核" :visible.sync="dialogFormVisibleSh" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
					<el-radio-group v-model="radio">
						<el-radio :label="1">通过</el-radio>
						<el-radio :label="2">驳回</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span
						style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">审核理由：</span>
					<el-input style="width:50%;" v-model="content" type="textarea" :rows="4" placeholder="请输入审核理由">
					</el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisibleSh = false">取 消</el-button>
					<el-button type="primary" @click="refuseto()">确 定</el-button>
				</div>
			</el-dialog>
		</el-tabs>
	</div>
</template>
<script>
	export default {
		data() {
			return {
				size: 10,
				page: 1,
				goodsId: '',
				form: {
					commentId: '',
					reply: ''
				},
				scoreType: 0,
				scoreTypes: [{
						value: 0,
						label: '全部'
					},
					{
						value: 1,
						label: '好评'
					},
					{
						value: 2,
						label: '中评'
					},
					{
						value: 3,
						label: '差评'
					}
				],
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: [],
				content: '',
				title: '',
				userName: '',
				phone: '',
				activeName: 'scond',
				dialogFormVisibleHf: false,
				tableDataLoadingHf: false,
				pinglunDataHf: {},
				pageHf: 1,
				sizeHf: 10,
				parentId: 0,
				dialogFormVisibleDz: false,
				commentId: '',
				dialogFormVisibleSh: false,
				radio: '',
				evaluateId: '',
				feedbackContent: '',
				satisfactionFlag: '',
				platformList: [{
						id: '',
						name: '全部'
					},
					{
						id: 1,
						name: '非常差'
					},
					{
						id: 2,
						name: '差'
					},
					{
						id: 3,
						name: '一般'
					},
					{
						id: 4,
						name: '满意'
					},
					{
						id: 5,
						name: '非常满意'
					}
				],
				types: 1,

			}
		},
		methods: {
			// 返回上一级
			prev() {
				this.$router.back()
			},
			handleSizeChangeDt(val) {
				this.size = val;
				this.dataSelectDt()
			},
			handleCurrentChangeDt(val) {
				this.page = val;
				this.dataSelectDt()
			},
			
			// tabs切换
			handleClick(tab, event) {
				this.phone = ''
				this.page = 1
				this.userName = ''
				if (tab._props.label == '商品评论') {
					this.types = 1
					this.dataSelectDt()
				}
				if (tab._props.label == '动态评论') {
					this.types = 3
					this.dataSelectDt()
				}
				if (tab._props.label == '回收评论') {
					this.types = 2
					this.dataSelectDt()
				}
			},

			// 刷新
			refreshDt() {
				this.dataSelectDt()
			},
			//搜索
			selectDt() {
				this.page = 1
				this.dataSelectDt()
			},
			// 重置
			cleansDt() {
				this.userName = ''
				this.phone = ''
				this.feedbackContent = ''
				this.satisfactionFlag = ''
				this.page = 1
				this.dataSelectDt()
			},
			// 删除评论
			deletes(row, index) {
				if (index == 3) {
					this.$confirm(`确定删除此条信息?`, '提示', {
						confirmButtonText: '确定',
						cancelButtonText: '取消',
						type: 'warning'
					}).then(() => {
						this.$http({
							url: this.$http.adornUrl('admin/trendsComment/deleteTrendsComment'),
							method: 'post',
							params: this.$http.adornParams({
								'commentId': row.commentId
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
										this.dataSelectDt()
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
					}).catch(() => {})
				} else {
					this.$confirm(`确定删除此条信息?`, '提示', {
						confirmButtonText: '确定',
						cancelButtonText: '取消',
						type: 'warning'
					}).then(() => {
						this.$http({
							url: this.$http.adornUrl('admin/orders/deleteComment'),
							method: 'post',
							params: this.$http.adornParams({
								'evaluateId': row.evaluateId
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
										this.dataSelectDt()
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
					}).catch(() => {})
				}
			},
			// 获取动态评论
			dataSelectDt() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/orders/getEvaluateList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userName': this.userName,
						'evaluateMessage': this.feedbackContent,
						'indentNumber': this.phone,
						'satisfactionFlag': this.satisfactionFlag,
						'type': this.types,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			// 详情跳转
			updates(userId) {
				if (userId) {
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: userId
						}
					})
				}
			},
			// 商品跳转
			toGoods(title) {
				this.$router.push({
					path: '/shopAdmin1',
					query: {
						title: title
					}
				})
			},
			// 删除动态评论
			pldeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`gambit/deleteCommentById`),
						method: 'post',
						params: this.$http.adornParams({
							'commentId': row.commentId
						})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelectDt()
							}
						})
					})
				})
			},
			// 回复弹框
			talkAboutEr(row) {
				// this.talkId = row.talkId
				this.parentId = row.commentId
				this.pinglunSelectHf()
				this.dialogFormVisibleHf = true
			},
			// 获取回复数据
			pinglunSelectHf() {
				let gambitId = this.$route.query.gambitId
				this.tableDataLoadingHf = true
				this.$http({
					url: this.$http.adornUrl('admin/trendsComment/getReplyCommentList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageHf,
						'limit': this.sizeHf,
						// 'talkId': this.talkId,
						'parentCommentId': this.parentId,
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
						url: this.$http.adornUrl('admin/trendsComment/deleteTrendsComment'),
						method: 'post',
						params: this.$http.adornParams({
							'commentId': row.commentId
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
			// 修改点赞次数
			updateBtn(row) {
				this.commentId = row.commentId
				this.content == ''
				this.dialogFormVisibleDz = true
			},
			refusetoDz() {
				if (this.content === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入点赞次数',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('gambit/updateCommentGoodNum'),
					method: 'post',
					params: this.$http.adornParams({
						'commentId': this.commentId,
						'goodNum': this.content
					})
				}).then(({
					data
				}) => {
					if (data.status == 0) {
						this.dialogFormVisibleDz = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.content = ''
								this.dataSelectDt()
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
			},
			//审核弹框
			refuseClick(rows) {
				this.radio = ''
				this.content = ''
				this.evaluateId = rows.evaluateId
				this.dialogFormVisibleSh = true
			},
			//提交审核
			refuseto() {
				if (this.radio === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择审核结果',
						type: 'warning'
					});
					return
				}
				if (this.radio === 2) {
					if (this.content == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入审核理由',
							type: 'warning'
						});
						return
					}
				}
				this.$http({
					url: this.$http.adornUrl('admin/orders/updateEvaluateState'),
					method: 'post',
					params: this.$http.adornParams({
						'evaluateId': this.evaluateId,
						'feedbackStatus': this.radio,
						'feedbackContent': this.content
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisibleSh = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelectDt()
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
			},

		},
		activated() {
			this.dataSelectDt()
		}
	};
</script>

<style>
</style>