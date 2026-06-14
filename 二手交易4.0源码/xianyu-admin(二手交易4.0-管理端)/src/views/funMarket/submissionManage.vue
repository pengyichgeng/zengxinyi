<template>
	<div>
		<el-form :inline="true" :model="searchForm" style="margin-bottom:10px;">
			<el-form-item label="宝藏名称">
				<el-input v-model="searchForm.treasureName" placeholder="请输入宝藏名称" clearable
					@keydown.enter.native="select" style="width:200px;"></el-input>
			</el-form-item>
			<el-form-item label="审核状态">
				<el-select v-model="searchForm.verifyStatus" placeholder="请选择状态" clearable @change="select">
					<el-option label="待审核" :value="0"></el-option>
					<el-option label="通过" :value="1"></el-option>
					<el-option label="未通过" :value="2"></el-option>
					<el-option label="存疑" :value="3"></el-option>
				</el-select>
			</el-form-item>
			<el-form-item>
				<el-button type="primary" @click="select">查询</el-button>
				<el-button @click="reset">重置</el-button>
			</el-form-item>
		</el-form>

		<el-table v-loading="tableDataLoading" :data="tableData.records" border>
			<el-table-column prop="userName" label="用户昵称" width="120"></el-table-column>
			<el-table-column prop="treasureName" label="宝藏名称" min-width="160"></el-table-column>
			<el-table-column prop="submitTime" label="提交时间" width="160"></el-table-column>
			<el-table-column prop="submitType" label="提交类型" width="100">
				<template slot-scope="scope">
					<el-tag :type="scope.row.submitType == 1 ? 'primary' : 'warning'" size="small">
						{{ scope.row.submitType == 1 ? '标准' : '懒人' }}
					</el-tag>
				</template>
			</el-table-column>
			<el-table-column prop="verifyStatus" label="审核状态" min-width="100">
				<template slot-scope="scope">
					<el-tag :type="verifyTagType(scope.row.verifyStatus)" size="small">
						{{ verifyStatusText(scope.row.verifyStatus) }}
					</el-tag>
				</template>
			</el-table-column>
			<el-table-column prop="confidence" label="置信度" width="80">
				<template slot-scope="scope">
					<span>{{ scope.row.confidence ? (scope.row.confidence * 100).toFixed(0) + '%' : '-' }}</span>
				</template>
			</el-table-column>
			<el-table-column label="图片预览" min-width="120">
				<template slot-scope="scope">
					<el-button size="mini" type="text" @click="openDetail(scope.row)">查看详情</el-button>
				</template>
			</el-table-column>
			<el-table-column label="操作" min-width="160" fixed="right">
				<template slot-scope="scope">
					<el-button size="mini" type="success" 
						v-if="scope.row.verifyStatus == 0 || scope.row.verifyStatus == 3"
						@click="openDetail(scope.row)">审核</el-button>
					<el-button size="mini" type="primary" 
						v-if="scope.row.verifyStatus != 0"
						@click="openDetail(scope.row)">查看</el-button>
				</template>
			</el-table-column>
		</el-table>

		<div style="text-align: center;margin-top: 10px;">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[5, 10, 15, 20]" :page-size="limit" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="tableData.total">
			</el-pagination>
		</div>

		<!-- 详情/审核弹窗 -->
		<el-dialog title="提交详情" :visible.sync="detailVisible" width="800px" center @close="closeDetail">
			<div v-if="detailData">
				<div style="margin-bottom: 15px;">
					<span style="font-weight:bold;">用户昵称：</span>{{ detailData.userName }}
					<span style="margin-left:20px;font-weight:bold;">宝藏名称：</span>{{ detailData.treasureName }}
					<span style="margin-left:20px;font-weight:bold;">提交时间：</span>{{ detailData.submitTime }}
					<span style="margin-left:20px;font-weight:bold;">提交类型：</span>
					<el-tag :type="detailData.submitType == 1 ? 'primary' : 'warning'" size="small">
						{{ detailData.submitType == 1 ? '标准' : '懒人' }}
					</el-tag>
				</div>

				<!-- 图片预览 -->
				<div style="margin-bottom: 15px;">
					<span style="font-weight:bold;display:block;margin-bottom:8px;">图片凭证：</span>
					<div style="display:flex;flex-wrap:wrap;gap:10px;">
						<div v-for="(img, index) in detailData.imageList" :key="index"
							style="text-align:center;">
							<el-image style="width:200px;height:200px;" :src="img" 
								:preview-src-list="detailData.imageList"
								fit="cover">
							</el-image>
							<div style="font-size:12px;color:#999;margin-top:4px;">
								{{ imageLabel(index, detailData.submitType) }}
							</div>
						</div>
						<div v-if="!detailData.imageList || detailData.imageList.length == 0"
							style="color:#999;">暂无图片</div>
					</div>
				</div>

				<!-- AI识别结果 -->
				<div style="margin-bottom: 15px;">
					<span style="font-weight:bold;display:block;margin-bottom:8px;">AI识别结果：</span>
					<div style="background:#f5f7fa;padding:12px;border-radius:4px;max-height:200px;overflow-y:auto;">
						<pre style="margin:0;white-space:pre-wrap;word-break:break-all;font-size:12px;">{{ formatJson(detailData.aiResult) }}</pre>
					</div>
				</div>

				<!-- 审核 -->
				<div v-if="detailData.verifyStatus == 0 || detailData.verifyStatus == 3"
					style="border-top:1px solid #e4e7ed;padding-top:15px;">
					<span style="font-weight:bold;display:block;margin-bottom:8px;">审核操作：</span>
					<div style="margin-bottom:10px;">
						<el-radio-group v-model="auditStatus">
							<el-radio :label="1">通过</el-radio>
							<el-radio :label="2">未通过</el-radio>
							<el-radio :label="3">存疑</el-radio>
						</el-radio-group>
					</div>
					<div style="margin-bottom:10px;">
						<el-input v-model="auditRemark" type="textarea" :rows="3"
							placeholder="请输入审核备注"></el-input>
					</div>
					<div>
						<el-button type="primary" @click="submitVerify">提交审核</el-button>
					</div>
				</div>
				<div v-else style="border-top:1px solid #e4e7ed;padding-top:15px;">
					<span style="font-weight:bold;">审核结果：</span>
					<el-tag :type="verifyTagType(detailData.verifyStatus)" size="small" style="margin-left:10px;">
						{{ verifyStatusText(detailData.verifyStatus) }}
					</el-tag>
					<span v-if="detailData.adminRemark" style="margin-left:10px;color:#999;">
						备注：{{ detailData.adminRemark }}
					</span>
				</div>
			</div>
		</el-dialog>
	</div>
</template>

<script>
export default {
	data() {
		return {
			searchForm: {
				treasureName: '',
				verifyStatus: ''
			},
			tableDataLoading: false,
			tableData: {
				records: [],
				total: 0
			},
			page: 1,
			limit: 10,
			detailVisible: false,
			detailData: null,
			auditStatus: 1,
			auditRemark: '',
			selectDebounce: null
		}
	},
	created() {
		this.getList()
	},
	methods: {
		getList() {
			this.tableDataLoading = true
			this.$http({
				url: this.$http.adornUrl('funMarket/getSubmissionList'),
				method: 'get',
				params: this.$http.adornParams({
					'page': this.page,
					'limit': this.limit,
					'treasureName': this.searchForm.treasureName,
					'verifyStatus': this.searchForm.verifyStatus
				})
			}).then(({ data }) => {
				this.tableDataLoading = false
				if (data.code == 0) {
					this.tableData = data.data
				} else {
					this.$message.error(data.msg)
				}
			}).catch(() => {
				this.tableDataLoading = false
			})
		},
		select() {
			var that = this
			if (that.selectDebounce) {
				clearTimeout(that.selectDebounce)
			}
			that.selectDebounce = setTimeout(function() {
				that.page = 1
				that.getList()
			}, 300)
		},
		reset() {
			this.searchForm.treasureName = ''
			this.searchForm.verifyStatus = ''
			this.select()
		},
		handleSizeChange(val) {
			this.limit = val
			this.getList()
		},
		handleCurrentChange(val) {
			this.page = val
			this.getList()
		},
		verifyTagType(status) {
			var map = { 0: 'warning', 1: 'success', 2: 'danger', 3: 'info' }
			return map[status] || 'info'
		},
		verifyStatusText(status) {
			var map = { 0: '待审核', 1: '通过', 2: '未通过', 3: '存疑' }
			return map[status] || '未知'
		},
		imageLabel(index, submitType) {
			if (submitType == 1) {
				var labels = ['超市门面', '商品', '价格标签']
				return labels[index] || ''
			}
			return '小票'
		},
		formatJson(obj) {
			if (!obj) return '暂无数据'
			try {
				if (typeof obj === 'string') {
					obj = JSON.parse(obj)
				}
				return JSON.stringify(obj, null, 2)
			} catch (e) {
				return obj
			}
		},
		openDetail(row) {
			this.detailData = row
			this.auditStatus = 1
			this.auditRemark = ''
			// 处理图片列表（字段名映射到后端 entity）
			if (row && !row.imageList) {
				row.imageList = []
				if (row.shopImage) row.imageList.push(row.shopImage)
				if (row.productImage) row.imageList.push(row.productImage)
				if (row.priceImage) row.imageList.push(row.priceImage)
				if (row.receiptImage) row.imageList.push(row.receiptImage)
			}
			this.detailVisible = true
		},
		closeDetail() {
			this.detailData = null
			this.auditStatus = 1
			this.auditRemark = ''
		},
		submitVerify() {
			if (!this.auditStatus) {
				this.$message.warning('请选择审核结果')
				return
			}
			var that = this
			var statusText = { 1: '通过', 2: '不通过', 3: '存疑' }
			that.$confirm('确定将该提交审核结果为「' + (statusText[that.auditStatus] || '未知') + '」吗？', '提示', {
				confirmButtonText: '确定',
				cancelButtonText: '取消',
				type: 'warning'
			}).then(() => {
				that.$http({
					url: that.$http.adornUrl('funMarket/adminVerify'),
					method: 'post',
					data: that.$http.adornData({
						'submissionId': that.detailData.submissionId,
						'verifyStatus': that.auditStatus,
						'adminRemark': that.auditRemark
					})
				}).then(({ data }) => {
					if (data.code == 0) {
						that.$message({
							message: '审核成功',
							type: 'success'
						})
						that.detailVisible = false
						that.getList()
					} else {
						that.$message.error(data.msg)
					}
				})
			}).catch(() => {
				that.$message({
					type: 'info',
					message: '已取消'
				})
			})
		}
	}
}
</script>
