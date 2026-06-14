<template>
	<div>
		<div style="display: inline-block;">
			<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="select">查询
			</el-button>
			<!-- <el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="cleans">重置
			</el-button> -->
		</div>
		<el-table v-loading="tableDataLoading" :data="tableData.list">
			<el-table-column prop="id" label="编号" width="80">
			</el-table-column>
			<el-table-column prop="requestUri" label="请求URL" width="200">
				<template slot-scope="scope">
					<el-popover placement="top-start" title="" trigger="hover">
						<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
							slot="reference">{{scope.row.requestUri}}</div>
						<div style="width: 300px;word-break: break-all;">{{scope.row.requestUri}}</div>
					</el-popover>
				</template>
			</el-table-column>
			<el-table-column prop="requestMethod" label="请求方式" width="130">
			</el-table-column>
			<el-table-column prop="requestParams" label="请求参数">
				<template slot-scope="scope">
					<el-popover placement="top-start" title="" trigger="hover">
						<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
							slot="reference">{{scope.row.requestParams}}</div>
						<div style="width: 300px;word-break: break-all;">{{scope.row.requestParams}}</div>
					</el-popover>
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
			<el-table-column prop="status" label="异常信息" width="100">
				<template slot-scope="scope">
					<div style="color: #13ce66;cursor: pointer;" @click="errorInfoBtn(scope.row)">查看</div>
				</template>
			</el-table-column>
		</el-table>
		<div style="text-align: center;margin-top: 10px;">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[10, 15, 20, 25]" :page-size="limit" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="tableData.total">
			</el-pagination>
		</div>
		<!--  异常信息-->
		<el-dialog title="异常信息" :visible.sync="dialogVisible" width="80%" center>
			<div style="overflow: auto;">
				{{errorInfo}}
			</div>

			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogVisible = false">取 消</el-button>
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
				dialogVisible: false,
				errorInfo: '',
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
			errorInfoBtn(row) {
				this.errorInfo = row.errorInfo
				this.dialogVisible = true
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
					url: this.$http.adornUrl('sys/log/error/page'),
					method: 'post',
					data: this.$http.adornData({
						'pageNum': this.page,
						'pageSize': this.limit,
						'order': '',
						'orderField': '',
						'creatorName': '',
						'status': '',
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