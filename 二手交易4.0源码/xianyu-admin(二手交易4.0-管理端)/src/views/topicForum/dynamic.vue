<template>
	<el-tabs v-model="activeName" @tab-click="handleClick">
		<el-tab-pane label="动态列表" name="first">
			<div style="margin:2% 0;display: inline-block;">
				<span>状态：</span>
				<el-select v-model="status" placeholder="请选择状态" style="width:150px;" @change="selectTrigger()">
					<el-option v-for="item in statusList" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<!-- <div style="margin:2% 0;display: inline-block;">
				<span>动态类型：</span>
				<el-select v-model="typeIdT" placeholder="请选择动态类型" style="width:150px;" @change="selectTrigger()">
					<el-option v-for="item in typeList" :key="item.id" :label="item.typeName" :value="item.id">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;&nbsp;
			</div> -->
			<div style="margin:2% 0;display: inline-block;">
				<span>用户昵称：</span>
				<el-input v-model="title" clearable placeholder="请输入用户昵称" style="width: 150px;"
					@keydown.enter.native="selectTrigger"></el-input>
				&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<div style="margin:2% 0;display: inline-block;">
				<span>动态内容：</span>
				<el-input v-model="trendsContent" clearable placeholder="请输入动态内容" style="width: 150px;"
					@keydown.enter.native="selectTrigger"></el-input>
				&nbsp;&nbsp;&nbsp;&nbsp;
			</div>

			<div style="display: inline-block;">
				<el-button icon="document" size="mini" style="margin-left:15px;" type="primary"
					@click="selectTrigger">查询
				</el-button>
				<el-button icon="document" size="mini" style="margin-left:15px;" type="primary" @click="cleans">重置
				</el-button>
				<!-- <el-button :disabled="!isAuth('dynamic:add')" icon="document" size="mini" style="margin-left:15px;"
				type="primary" @click="addOrEditGongGao('新增',{})">新增
			</el-button> -->
			</div>
			<el-table v-loading="tableDataLoading" :data="dongtaiList.records">
				<el-table-column fixed label="编号" prop="trendsId" width="80">
				</el-table-column>
				<el-table-column label="用户昵称" prop="userName" fixed>
					<template slot-scope="scope">
						<div style="color: #0066CC;cursor: pointer;" @click="updates(scope.row.userId)">
							{{scope.row.userName}}
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="avatar" label="头像" width="100">
					<template slot-scope="scope">
						<img v-if="scope.row.avatar &&scope.row.avatar!=''" :src="scope.row.avatar" width="40"
							height="40" />
						<span v-else>暂无图片</span>
					</template>
				</el-table-column>
				<!-- <el-table-column label="动态类型" prop="typeName" width="80">
				</el-table-column> -->
				<el-table-column label="动态内容" prop="trendsContent" width="300">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover">
							<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
								slot="reference">{{scope.row.trendsContent}}</div>
							<div style="width: 300px;">{{scope.row.trendsContent}}</div>
						</el-popover>
					</template>
				</el-table-column>
				<el-table-column prop="trendsImage" label="动态图片" width="200">
					<template slot-scope="scope">
						<div style="display:flex;flex-wrap: wrap;" v-if="scope.row.trendsImage">
							<div style="margin: 2px;" v-for="(item,index) in scope.row.trendsImage.split(',')"
								:key="index">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
									<img style="width: 300px; height: 300px" :src="item" alt="">
								</el-popover>
							</div>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="realLikeCount" label="真实点赞次数" width="70"></el-table-column>
				<el-table-column prop="virtualLikeCount" label="虚拟点赞次数" width="70" fixed="right">
					<template slot-scope="scope">
						<div>{{scope.row.virtualLikeCount?scope.row.virtualLikeCount:0}}</div>
						<span size="mini" :disabled="!isAuth('dynamic:update')"
							style="margin: 5px;color: #3E8EF7;cursor: pointer;" @click="updateBtn(scope.row,1)">修改
						</span>
					</template>
				</el-table-column>
				<el-table-column prop="totalLikeCount" label="总点赞次数" width="70"></el-table-column>
				<!-- <el-table-column label="浏览量" prop="browseCount" width="80">
				</el-table-column> -->
				<el-table-column prop="totalViewCount" label="总浏览数" width="70"></el-table-column>
				<el-table-column prop="browseCount" label="真实浏览数" width="70"></el-table-column>
				<el-table-column prop="virtualViewCount" label="虚拟浏览数" width="70" fixed="right">
					<template slot-scope="scope">
						<div>{{scope.row.virtualViewCount?scope.row.virtualViewCount:0}}</div>
						<span size="mini" :disabled="!isAuth('dynamic:update')"
							style="margin: 5px;color: #3E8EF7;cursor: pointer;" @click="updateBtn(scope.row,3)">修改
						</span>
					</template>
				</el-table-column>
				<el-table-column label="视频地址" prop="videoUrl" width="160">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" v-if="scope.row.videoUrl" style="margin: 5px;"
							@click="playVideo(scope.row.videoUrl)">播放视频
						</el-button>
					</template>
				</el-table-column>
				<el-table-column label="关联商品" prop="videoUrl" width="160">
					<template slot-scope="scope">
						{{scope.row.goodTitle}}
						<el-button v-if="scope.row.goodId" plain size="mini" style="margin: 5px;" type="primary"
							@click="shopBtn(scope.row.goodTitle)">查看商品
						</el-button> 
					</template>
				</el-table-column>
				<el-table-column label="省市区" prop="province" width="160">
					<template slot-scope="scope">
						<div>
							{{scope.row.province}}{{scope.row.city}}{{scope.row.district}}
						</div>
					</template>
				</el-table-column>
				<el-table-column label="经纬度" prop="lng" width="200">
					<template slot-scope="scope">
						<div> 经度：{{scope.row.lng}}</div>
						<div> 纬度：{{scope.row.lat}}</div>
					</template>
				</el-table-column>
				<el-table-column label="审核理由" prop="auditContent" width="200">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover">
							<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
								slot="reference">{{scope.row.auditContent}}</div>
							<div style="width: 300px;">{{scope.row.auditContent}}</div>
						</el-popover>
					</template>
				</el-table-column>
				<el-table-column label="创建时间" prop="createTime" width="150">
				</el-table-column>
				<el-table-column prop="isListing" label="上下架" width="60" align="center" fixed="right">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.isListing" @change="changeSxj(scope.row.isListing,scope.row.trendsId)"
							:active-value="openValue" :inactive-value="closeValue" active-color="#13ce66"
							inactive-color="#ff4949">
						</el-switch>
					</template>
				</el-table-column>
				<el-table-column label="状态" prop="status" fixed="right" align="center" width="100">
					<template slot-scope="scope">
						<span style="color: #ff4949;" v-if="scope.row.status === 0 ">待审核</span>
						<span style="color: #13ce66;" v-if="scope.row.status === 1 ">已通过</span>
						<span style="color: #ff4949;" v-if="scope.row.status === 2 ">已拒绝</span>
						<span style="color: #ff4949;" v-if="scope.row.isDelete==1 ">（已删除动态）</span>
					</template>
				</el-table-column>
				<el-table-column label="操作" width="160" fixed="right">
					<template slot-scope="scope">
						<el-button :disabled="!isAuth('dynamic:update')" size="mini" style="margin: 5px;" type="primary"
							plain v-if="scope.row.status === 0 " @click="updateExamine(scope.row)">审核
						</el-button>
						<el-button :disabled="!isAuth('dynamic:update')" size="mini" style="margin: 5px;" type="primary"
						@click="addOrEditGongGao('修改',scope.row)">修改
					</el-button>
					<el-button size="mini" type="warning" v-if="scope.row.isDelete!=1"
						:disabled="!isAuth('dynamic:delete')" style="margin: 3px;" @click="advertdeletes1(scope.row)">
						删除动态</el-button>
						<el-button :disabled="!isAuth('dynamic:delete')" size="mini" style="margin: 5px;" type="danger"
							@click="dtdeletes(scope.row)">删除数据
						</el-button>
						<el-button size="mini" type="primary" @click="talkAbout(scope.row)" style="margin: 3px;">评论列表
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination :current-page="page" :page-size="limit" :page-sizes="[10, 20, 30, 40]"
					:total="dongtaiList.total" layout="total,sizes, prev, pager, next,jumper"
					@size-change="handleSizeChangeDt" @current-change="handleCurrentChangeDt">
				</el-pagination>
			</div>
		</el-tab-pane>
		<!--新增/修改类型-->
		<el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="80%" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 100px;display: inline-block;text-align: right;position: relative;bottom: 95px;">动态内容：</span>
				<el-input style="width:80%;" v-model="content" type="textarea" :rows="5"
					placeholder="请输入评论内容"></el-input>
			</div>
			<div style="margin-bottom: 10px;display: flex;align-items: center;">
				<span style="width: 100px;display: inline-block;text-align: right;">图片：</span>
				<div style="display: flex;flex-wrap: wrap;">
					<div class="imgs" v-for="(item,index) in img" :key="index">
						<img width="100%" class="images" height="100%" :src="item" alt="">
						<span class="dels">
							<i class="el-icon-delete" @click="dels2(index)"></i>
						</span>
					</div>
					<div class="imgs">
						<el-upload :action="$http.adornUrlUp('alioss/upload')" list-type="picture-card"
							:show-file-list="false" :on-success="handleRemove2" v-if="img.length<9" :multiple="true">
							<i class="el-icon-plus"></i>
						</el-upload>
					</div>
				</div>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 100px;display: inline-block;text-align: right;">视频：</span>
				<div style="display: inline-block;">
					<el-upload class="upload-demo" v-model="videoUrl" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="videoSuccess1" :before-upload="beforeVideoUpload"
						:on-progress="handlePreviewV">
						<el-button size="small" type="primary" v-loading="tableDataLoading5">点击上传</el-button>
						<el-input v-if="videoUrl" v-model="videoUrl" style="width:300px;">
						</el-input>
					</el-upload>
				</div>
			</div>
			
			<span slot="footer" class="dialog-footer">
				<el-button @click="dialogVisible = false">取 消</el-button>
				<el-button type="primary" @click="submitForm()">确 定</el-button>
			</span>
		</el-dialog>
		<el-dialog title="审核" :visible.sync="dialogVisibleExa" width="60%" center>
			<el-form ref="form" label-width="80px">
				<el-form-item label="审核类型">
					<el-radio v-model="res" :label="1">通过</el-radio>
					<el-radio v-model="res" :label="2">拒绝</el-radio>
				</el-form-item>
				<el-form-item label="审核理由">
					<el-input v-model="remarks" type="textarea" :rows="3" placeholder="请输入审核理由"></el-input>
				</el-form-item>

			</el-form>
			<span slot="footer" class="dialog-footer">
				<el-button @click="dialogVisibleExa = false">取 消</el-button>
				<el-button type="primary" @click="updateExamines()">确 定</el-button>
			</span>
		</el-dialog>
		<el-dialog title="视频" :visible.sync="tableDateUrl" center width="600px">
			<video v-if="videoUrls!=''" :src="videoUrls" ref="videoRef" width="400" controls
				style="margin: 30px 70px;"></video>
			<video v-else ref="videoRef" width="400" style="margin: 30px 70px;" type="audio/wav"
				controls="controls"></video>
			<div slot="footer" class="dialog-footer">
				<el-button @click="tableDateUrl = false">取 消</el-button>
			</div>
		</el-dialog>
		<!-- 评论列表 -->
		<el-dialog title="评论列表" :visible.sync="dialogFormVisible1" center width="80%">
			<div style="text-align: right;margin-right: 20px;">
				<el-button style="margin-left:15px;" size="mini" plain type="primary" icon="document"
					@click="selectPl">刷新
				</el-button>
				<!-- <el-button style='margin-left:15px;' size="mini" :disabled="!isAuth('comments:add')" type="primary"
					icon="document" @click="addNoticewz(1,1)">添加评论</el-button>
				<el-button size="mini" type="danger" icon="document" plain @click="advertdeletesPlsjpl()"
					:disabled="checkBoxData2.length <= 0 || !isAuth('dynamic:delete')">
					批量删除评论
				</el-button> -->
			</div>
			<el-table v-loading="tableDataLoading1" :data="pinglunData.records" >
				<!-- <el-table-column type="selection">@selection-change="changeFun2"
				</el-table-column> -->
				<el-table-column fixed prop="commentId" label="编号" width="80"></el-table-column>
				<el-table-column prop="userName" label="评论用户" width="100">
					<template slot-scope="scope">
						<span style="color: #4f9dec;cursor: pointer;"
							@click="updates(scope.row.userId)">{{ scope.row.userName?scope.row.userName:'未绑定' }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="avatar" label="用户头像" width="100">
					<template slot-scope="scope">
						<img :src="scope.row.avatar" alt="" width="60px" height="60">
					</template>
				</el-table-column>
				<el-table-column prop="commentContent" label="评论内容">
				</el-table-column>
				
				<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				<el-table-column label="操作" width="100">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" plain @click="talkAboutEr(scope.row)"
							style="margin: 5px;">回复列表
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('dynamic:delete')" style="margin:5px"
							@click="pldeletes(scope.row)">删除</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
					:page-sizes="[10, 20, 30, 40]" :page-size="size1" :current-page="page1"
					layout="total,sizes, prev, pager, next,jumper" :total="pinglunData.total">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 修改点赞次数 -->
		<el-dialog title="修改次数" :visible.sync="dialogFormVisibleDz" center>
			<div style="margin-bottom: 10px;" v-if="indexType==1">
				<span style="width: 200px;display: inline-block;text-align: right;">点赞次数：</span>
				<el-input style="width:50%;" v-model="content" type="text" placeholder="请输入点赞次数">
				</el-input>
			</div>
			<div style="margin-bottom: 10px;" v-if="indexType==3">
				<span style="width: 200px;display: inline-block;text-align: right;">浏览次数：</span>
				<el-input style="width:50%;" v-model="content" type="text" placeholder="请输入浏览次数">
				</el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleDz = false">取 消</el-button>
				<el-button type="primary" @click="refusetoDz()">确 定</el-button>
			</div>
		</el-dialog>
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
	</el-tabs>
</template>

<script>
	export default {
		data() {
			return {
				closeValue:2,
				openValue:1,
				activeName: 'first',
				from: {
					title: '',
					content: '',
					status: 1,
					noticeId: '',
				},
				dialogTitle: '',
				dialogVisible: false,
				page: 1,
				limit: 10,
				title: '',
				status: '',
				statusList: [{
						label: '全部',
						value: ''
					},
					{
						label: '待审核',
						value: 0
					}, {
						label: '已通过',
						value: 1
					}, {
						label: '已拒绝',
						value: 2
					}
				],
				gongGaoList: {},
				dongtaiList: {},
				tableDataLoading: false,
				typeName: '',
				sort: '',
				id: '',
				tableDateUrl: false,
				videoUrls: '',
				remarks: '', //审核原因
				dialogVisibleExa: false,
				res: 1, //审核类型
				trendsId: '',
				trendsContent: '',
				typeIdT:'',
				typeList:[],
				page1: 1,
				size1: 10,
				pinglunData: {},
				talkId: '',
				tableDataLoading1:false,
				dialogFormVisibleDz: false,
				indexType:'',
				content:'',
				img: [],
				dialogFormVisible1:false,
				videoUrl:'',
				tableDataLoading5:false,
				dialogFormVisibleHf:false,
				tableDataLoadingHf: false,
				pinglunDataHf: {},
				pageHf: 1,
				sizeHf: 10,
				parentId: 0,

			}
		},
		mounted() {
			this.getDongtaiList()
			this.getGongGaoListPa()
		},
		methods: {
			videoSuccess1(file) {
				console.log(file)
				this.videoUrl = file.data;
			
			
				this.tableDataLoading5 = false
			},
			// 验证只能上传视频
			beforeVideoUpload(file) {
				var testmsg = file.name.substring(file.name.lastIndexOf('.') + 1)
				const extension = testmsg === 'mp4'
				if (!extension) {
					this.$message({
						message: "上传文件只能是mp4格式！",
						type: 'error'
					})
				}
				return extension;
			},
			handlePreviewV(file) {
				this.tableDataLoading5 = true
			},
			// 图片上传
			handleRemove2(file, ) {
				console.log('--------', file)
				this.img.push(file.data);
			},
			// 删除图图
			dels2(index) {
				console.log(this.img)
				this.img.splice(index, 1);
			
			},
			handleClick(tab, event) {
				this.page = 1
				if (tab._props.label == '动态列表') {

					this.getDongtaiList()
				}
				if (tab._props.label == '动态类型') {

					this.getGongGaoList()
				}

			},
			//删除公告
			advertdeletes(item) {
				this.$confirm('是否删除该信息?', '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/trends/deleteTrendsType'),
						method: 'get',
						params: this.$http.adornParams({
							id: item.id
						})
					}).then(({
						data
					}) => {
						if (data && data.code === 0) {
							this.$message({
								message: '删除成功',
								type: 'success'
							});
							this.getGongGaoList()
						} else {
							this.$message.error(data.msg);
						}
					})
				}).catch(() => {

				});
			},

			//修改 动态
			submitForm() {

				this.$http({
					url: this.$http.adornUrl('admin/trends/saveTrends'),
					method: 'post',
					params: this.$http.adornParams({
						'trendsImage': this.img.toString(),
						'videoUrl': this.videoUrl,
						'trendsId': this.trendsId,
						'trendsContent':this.content,
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						this.$message({
							message: '提交成功',
							type: 'success'
						});
						this.dialogVisible = false
						this.getDongtaiList()
					} else {
						this.$message.error(data.msg);
					}

				})

			},
			//新增/修改公告
			addOrEditGongGao(title, row) {
				this.dialogTitle = title
				if (JSON.stringify(row) !== '{}') {
					if (row.trendsImage) {
						this.img = row.trendsImage.split(',')
					} else {
						this.img = []
					}
					if (row.videoUrl) {
						this.videoUrl = row.videoUrl
					} else {
						this.videoUrl = ''
					}
					this.content = row.trendsContent
					this.sort = row.sort
					this.trendsId = row.trendsId
				} else {
					this.content = ''
					this.videoUrl = ''
					this.trendsId = ''
				}
				this.dialogVisible = true
			},
			//分页
			
			handleSizeChangeDt(val) {
				this.limit = val
				this.getDongtaiList()
			},
			handleCurrentChangeDt(val) {
				this.page = val
				this.getDongtaiList()
			},
			handleSizeChange(val) {
				this.limit = val
				this.getGongGaoList()
			},
			handleCurrentChange(val) {
				this.page = val
				this.getGongGaoList()
			},
			//重置查询条件
			cleans() {
				this.status = ''
				this.title = ''
				this.trendsContent = ''
				this.page = 1
				this.typeIdT = ''
				this.getDongtaiList()
				this.getGongGaoListPa()
			},
			//点击查询按钮查询
			select() {
				this.page = 1
				this.getDongtaiList()
			},
			//状态筛选
			selectTrigger() {
				this.page = 1
				this.getDongtaiList()
			},
			// 获取类型数据
			getGongGaoList() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/trends/selectTrendsTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'typeName': '',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					this.gongGaoList = data.data
				})
			},
			//  无分页 类型数据
			getGongGaoListPa() {
				this.$http({
					url: this.$http.adornUrl('admin/trends/selectTrendsTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'page':-1,
						'limit': this.limit,
						'typeName': '',
					})
				}).then(({
					data
				}) => {
					this.typeList = data.data.records
				})
			},
			// 跳转商品列表
			shopBtn(titles){
				this.$router.push({
					path: '/shopManage',
					query: {
						titles: titles
					}
				})
			},
			// 详情跳转
			updates(userId) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userId
					}
				})
			},
			// 获取动态数据
			getDongtaiList() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/trends/getTrendsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userName': this.title,
						'status': this.status,
						'trendsContent': this.trendsContent,
						'typeId':this.typeIdT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					this.dongtaiList = data.data
				})
			},
			playVideo(url) {
				this.videoUrls = ''
				if (url.indexOf("m3u8") != -1) {
					var hls = new Hls();
					hls.loadSource(url);
					hls.attachMedia(this.$refs.videoRef);
					hls.on(Hls.Events.MANIFEST_PARSED, function() {
						this.$refs.videoRef.play();
					});
					this.tableDateUrl = true
				} else {
					this.tableDateUrl = true
					this.videoUrls = url;
				}
			},
			//审核
			updateExamines() {
				if (this.res != 1 && !this.remarks) {
					this.$message({
						message: '请输入拒绝理由',
						type: 'warning'
					});
					return
				}
				let that = this
				that.$http({
					url: that.$http.adornUrl('admin/trends/examineTrends'),
					method: 'post',
					params: that.$http.adornParams({
						'trendsId': this.trendsId,
						'status': this.res,
						'auditContent': this.remarks
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success'
						});
						that.dialogVisibleExa = false
						that.getDongtaiList()
					} else {
						this.$message.error(data.msg);
					}
				})
			},
			//打开店铺审核弹窗
			updateExamine(row) {
				this.trendsId = row.trendsId
				this.remarks = ''
				this.res = 1
				this.dialogVisibleExa = true
			},
			// 删除动态
			advertdeletes1(row) {
				this.$confirm(`确定删除此条动态?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/trends/fakeDeletionTrends'),
						method: 'get',
						params: this.$http.adornParams({
							'trendsId': row.trendsId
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
									this.guangaoSelect()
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
			//删除数据
			dtdeletes(item) {
				this.$confirm('是否删除该信息?', '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/trends/deleteTrends'),
						method: 'get',
						params: this.$http.adornParams({
							trendsId: item.trendsId
						})
					}).then(({
						data
					}) => {
						if (data && data.code === 0) {
							this.$message({
								message: '删除成功',
								type: 'success'
							});
							this.getDongtaiList()
						} else {
							this.$message.error(data.msg);
						}
					})
				}).catch(() => {

				});
			},
			// 修改点赞次数
			updateBtn(row, index) {
				
				this.indexType = index
				this.talkId = row.trendsId
				
			
				this.content = ''
				this.dialogFormVisibleDz = true
			
			},
			refusetoDz() {
			
				if (this.indexType == 1) {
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
						url: this.$http.adornUrl('admin/trends/updateTrendsLike'),
						method: 'post',
						params: this.$http.adornParams({
							'trendsId': this.talkId,
							'virtualLikeCount': this.content
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.dialogFormVisibleDz = false
							this.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.content = ''
									this.getDongtaiList()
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
				}  else {
					if (this.content === '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入浏览次数',
							type: 'warning'
						});
						return
					}
					this.$http({
						url: this.$http.adornUrl('admin/trends/updateTrendsBrowse'),
						method: 'post',
						params: this.$http.adornParams({
							'trendsId': this.talkId,
							'virtualViewCount': this.content
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.dialogFormVisibleDz = false
							this.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.content = ''
									this.getDongtaiList()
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
				}
			
			},
			// 上下架
			changeSxj(isListing, trendsId) {
				
				this.$http({
					url: this.$http.adornUrl('admin/trends/saveTrends'),
					method: 'post',
					params: this.$http.adornParams({
						'trendsId': trendsId,
						'isListing': isListing
					})
				}).then(({
					data
				}) => {
					console.log('data',data)
					if (data.code == 0) {
						
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.getDongtaiList()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
								this.getDongtaiList()
							}
						})
					}
			
				})
			},
			// 谈论列表
			talkAbout(row) {
				this.talkId = row.trendsId
				this.page1 = 1
				this.pinglunSelect(this.talkId)
				this.dialogFormVisible1 = true
			},
			handleSizeChange1(val) {
				this.size1 = val
				this.pinglunSelect(this.talkId)
			},
			handleCurrentChange1(val) {
				this.page1 = val
				this.pinglunSelect(this.talkId)
			},
			selectPl() {
				this.page1 = 1
				this.pinglunSelect(this.talkId)
			},
			// 获取评论数据
			pinglunSelect(talkId) {
				let gambitId = this.$route.query.gambitId
				this.tableDataLoading1 = true
				this.$http({
					url: this.$http.adornUrl('admin/trendsComment/getCommentList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.size1,
						'trendsId': talkId,
						'parentId': 0
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data
					this.pinglunData = returnData
				})
			},
			// 删除评论
			pldeletes(row) {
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
									this.pinglunSelect(this.talkId)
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
			// 评论是否置顶
			changeZd(val, id) {
				this.$http({
					url: this.$http.adornUrl('gambit/updateCommentIsRecommend'),
					method: 'post',
					params: this.$http.adornParams({
						'commentId': id,
						// 'isRecommend':vals
					})
				}).then(({
					data
				}) => {
					if (data.status == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.pinglunSelect(this.talkId)
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
								this.pinglunSelect(this.talkId)
							}
						})
					}
			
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
		},

	}
</script>

<style>
	.customWidth {
		width: 80% !important;
	}
	.imgs {
		position: relative;
		border-radius: 6px;
		width: 148px;
		height: 148px;
		margin-right: 10px;
		display: inline-block;
	}
	
	.dels {
		position: absolute;
		top: 0;
		left: 0;
		display: none;
	}
	
	.dels .el-icon-delete {
		line-height: 148px;
		padding-left: 58px;
		font-size: 25px;
		color: #fff;
	}
	
	.imgs:hover .dels {
		width: 100%;
		height: 100%;
		background: #000;
		display: block;
		opacity: 0.5;
	}
</style>