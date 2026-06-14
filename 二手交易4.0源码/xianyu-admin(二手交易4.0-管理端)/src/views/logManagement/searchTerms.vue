<template>
	<div>

		<div style="margin:5px;display: inline-block;">
			<span>搜索用户：</span>
			<el-input style="width: 180px;" @keydown.enter.native="select" clearable placeholder="请输入搜索用户"
				v-model="sysUserName"></el-input>
		</div>
		<div style="margin:5px;display: inline-block;">
			<span>用户电话：</span>
			<el-input style="width: 180px;" @keydown.enter.native="select" clearable placeholder="请输入用户电话"
				v-model="projectName"></el-input>
		</div>
		<div style="margin:5px;display: inline-block;">
			<span>搜索内容：</span>
			<el-input style="width: 180px;" @keydown.enter.native="select" clearable placeholder="请输入搜索内容"
				v-model="projectRemark"></el-input>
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
		<el-table v-loading="tableDataLoading" :data="tableData.list">
			<el-table-column prop="id" label="编号" width="80">
				<template slot-scope="scope">
					{{scope.$index+1}}
				</template>
			</el-table-column>
			<el-table-column prop="id" label="ID" width="160">
			</el-table-column>
			<!-- <el-table-column prop="status" label="操作" width="100">
      	<template slot-scope="scope">
      		<div style="color: #13ce66;" v-if="scope.row.operation==0">登录</div>
          <div style="color: orange;"  v-else-if="scope.row.operation==2">退出</div>
      	</template>
      </el-table-column> -->
			<el-table-column prop="userName" label="搜索用户" width="130">
				<template slot-scope="scope">
					<span style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row)">
						{{ scope.row.userName ? scope.row.userName : '未绑定' }}
					</span>
				</template>
			</el-table-column>
			<el-table-column prop="phone" label="用户电话 " width="160">
			</el-table-column>
			<el-table-column prop="searchContent" label="搜索内容 ">
			</el-table-column>
			<el-table-column prop="searchCount" label="搜索次数 " width="80">
			</el-table-column>
			<el-table-column prop="searchTime" label="搜索时间" width="160">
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
					{
						label: '账号已锁定',
						value: 2
					},
				],
			}
		},
		methods: {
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
				this.dataSelect()
			},

			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('searchRecord/searchRecord'),
					method: 'post',
					data: this.$http.adornData({
						'pageNum': this.page,
						'pageSize': this.limit,
						'content': this.projectRemark,
						'userId': '',
						'userName': this.sysUserName,
						'phone': this.projectName,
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
			}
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