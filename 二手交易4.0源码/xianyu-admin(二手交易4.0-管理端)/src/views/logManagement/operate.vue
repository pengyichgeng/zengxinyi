<template>
	<div>

		<div style="margin:5px;display: inline-block;">
			<span>状态：</span>
			<el-select v-model="info" style="width:150px;margin-left: 10px;" @change="select()">
				<el-option v-for="item in statesnum" :key="item.value" :label="item.label" :value="item.value">
				</el-option>
			</el-select>
		</div>
		<div style="margin:5px;display: inline-block;">
			<span>用户昵称：</span>
			<el-input style="width: 180px;" @keydown.enter.native="select" clearable placeholder="请输入用户昵称"
				v-model="sysUserName"></el-input>
		</div>
		<div style="margin:5px;display: inline-block;">
			<span>用户类型：</span>
			<el-select v-model="userType" style="width:150px;margin-left: 10px;" @change="select()">
				<el-option v-for="item in usernum" :key="item.value" :label="item.label" :value="item.value">
				</el-option>
			</el-select>
		</div>
		<!-- <div style="margin:5px;display: inline-block;">
			<span>开始时间：</span>
			<el-date-picker style="width: 200px;margin-left: 10px;" v-model="startTime" align="right"
				type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间"
				@change="select">
			</el-date-picker>
		</div>
		<div style="margin:5px;display: inline-block;">
			<span>结束时间：</span>
			<el-date-picker style="width: 200px;margin-left: 10px;" v-model="endTime" align="right"
				type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择结束时间"
				@change="select">
			</el-date-picker>
		</div> -->
		<div style="display: inline-block;">
			<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="select">查询
			</el-button>
			<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="cleans">重置
			</el-button>
		</div>
		<el-table v-loading="tableDataLoading" :data="tableData.list">
			<el-table-column prop="id" label="编号" width="80">
			</el-table-column>
			<el-table-column prop="userType" label="用户类型" width="100">
				<template slot-scope="scope">
					<div v-if="scope.row.userType==1">管理员</div>
					<div v-if="scope.row.userType==2">用户</div>
				</template>
			</el-table-column>
			<el-table-column prop="creatorName" label="操作管理员" width="130">
			</el-table-column>
			<el-table-column prop="userName" label="用户昵称" width="120">
				<template slot-scope="scope">
					<span style="color: #4f9dec;cursor: pointer;"
						@click="updates(scope.row.userId)">{{ scope.row.userName?scope.row.userName:'-' }}</span>
				</template>
			</el-table-column>
			<el-table-column prop="operation" label="用户操作" width="100">
			</el-table-column>
			<el-table-column prop="request_uri" label="请求URL" width="200">
				<template slot-scope="scope">
					<el-popover placement="top-start" title="" trigger="hover">
						<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
							slot="reference">{{scope.row.request_uri}}</div>
						<div style="width: 300px;word-break: break-all;">{{scope.row.request_uri}}</div>
					</el-popover>
				</template>
			</el-table-column>
			<el-table-column prop="request_method" label="请求方式" width="130">
			</el-table-column>
			<el-table-column prop="requestParams" label="请求参数" width="200">
				<template slot-scope="scope">
					<el-popover placement="top-start" title="" trigger="hover">
						<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
							slot="reference">{{scope.row.requestParams}}</div>
						<div style="width: 300px;word-break: break-all;">{{scope.row.requestParams}}</div>
					</el-popover>
				</template>
			</el-table-column>
			<el-table-column prop="requestTime" label="请求时长" width="80">
				<template slot-scope="scope">
					<div>{{scope.row.requestTime}}ms</div>
				</template>
			</el-table-column>
			<el-table-column prop="ip" label="操作IP " width="160">
			</el-table-column>
			<el-table-column prop="userAgent" label="用户代理">
				<template slot-scope="scope">
					<el-popover placement="top-start" title="" trigger="hover">
						<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
							slot="reference">{{scope.row.userAgent}}</div>
						<div style="width: 300px;word-break: break-all;">{{scope.row.userAgent}}</div>
					</el-popover>
				</template>
			</el-table-column>
			<el-table-column prop="createTime" label="操作时间" width="160">
			</el-table-column>
			<el-table-column prop="status" label="状态" width="100">
				<template slot-scope="scope">
					<div style="color: #13ce66;" v-if="scope.row.status==1">操作成功</div>
					<div style="color: #ff4949;" v-else>失败</div>
				</template>
			</el-table-column>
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
						label: '操作成功',
						value: 1
					},
					{
						label: '失败',
						value: 0
					},

				],
				userType: '',
				usernum: [{
						label: '全部',
						value: ''
					},
					{
						label: '管理员',
						value: 1
					},
					{
						label: '用户',
						value: 2
					},

				],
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
				this.userType = ''
				this.dataSelect()
			},

			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('sys/log/operation/page'),
					method: 'post',
					data: this.$http.adornData({
						'pageNum': this.page,
						'pageSize': this.limit,
						'order': '',
						'orderField': '',
						'userName': this.sysUserName,
						'creatorName': '',
						'status': this.info,
						'userType': this.userType,
						'_t': '',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData
				})
			}
		},
		mounted() {
			this.startTime = this.infos.stockDate
			this.endTime = this.infos.stockDate
			this.dataSelect()
		}
	}
</script>

<style>
</style>