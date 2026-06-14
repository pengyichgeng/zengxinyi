<template>
	<div>
		<el-form :inline="true" :model="searchForm" style="margin-bottom:10px;">
			<el-form-item label="超市品牌">
				<el-select v-model="searchForm.brand" placeholder="请选择品牌" clearable @change="select">
					<el-option v-for="item in brandList" :key="item" :label="item" :value="item"></el-option>
				</el-select>
			</el-form-item>
			<el-form-item label="状态">
				<el-select v-model="searchForm.status" placeholder="请选择状态" clearable @change="select">
					<el-option label="进行中" :value="1"></el-option>
					<el-option label="已结束" :value="0"></el-option>
				</el-select>
			</el-form-item>
			<el-form-item>
				<el-button type="primary" @click="select">查询</el-button>
				<el-button @click="reset">重置</el-button>
				<el-button type="success" @click="openAdd">新增宝藏</el-button>
			</el-form-item>
		</el-form>

		<el-table v-loading="tableDataLoading" :data="tableData.records" border>
			<el-table-column prop="goodName" label="商品名称" min-width="160"></el-table-column>
			<el-table-column prop="brand" label="超市品牌" width="120"></el-table-column>
			<el-table-column prop="targetPrice" label="目标价格" width="100">
				<template slot-scope="scope">
					<span>¥{{ scope.row.targetPrice }}</span>
				</template>
			</el-table-column>
			<el-table-column label="周期" width="220">
				<template slot-scope="scope">
					<span>{{ scope.row.startTime }} ~ {{ scope.row.endTime }}</span>
				</template>
			</el-table-column>
			<el-table-column prop="status" label="状态" width="80">
				<template slot-scope="scope">
					<el-tag :type="scope.row.status == 1 ? 'success' : 'info'" size="small">
						{{ scope.row.status == 1 ? '进行中' : '已结束' }}
					</el-tag>
				</template>
			</el-table-column>
			<el-table-column label="奖项名额" width="200">
				<template slot-scope="scope">
					<span>一等奖：{{ scope.row.firstCount || 0 }}个</span><br/>
					<span>二等奖：{{ scope.row.secondCount || 0 }}个</span><br/>
					<span>三等奖：{{ scope.row.thirdCount || 0 }}个</span>
				</template>
			</el-table-column>
			<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
			<el-table-column label="操作" width="140" fixed="right">
				<template slot-scope="scope">
					<el-button size="mini" type="primary" @click="openEdit(scope.row)">编辑</el-button>
					<el-button size="mini" type="danger" @click="doDelete(scope.row)">删除</el-button>
				</template>
			</el-table-column>
		</el-table>

		<div style="text-align: center;margin-top: 10px;">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[5, 10, 15, 20]" :page-size="limit" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="tableData.total">
			</el-pagination>
		</div>

		<!-- 新增/编辑弹窗 -->
		<el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="600px" center
			@close="resetForm">
			<el-form ref="form" :model="form" :rules="rules" label-width="120px">
				<el-form-item label="超市品牌" prop="brand">
					<el-select v-model="form.brand" placeholder="请选择超市品牌" style="width:100%;">
						<el-option v-for="item in brandList" :key="item" :label="item" :value="item"></el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="商品名称" prop="goodName">
					<el-input v-model="form.goodName" placeholder="请输入商品名称"></el-input>
				</el-form-item>
				<el-form-item label="目标价格" prop="targetPrice">
					<el-input v-model="form.targetPrice" placeholder="请输入目标价格" type="number"></el-input>
				</el-form-item>
				<el-form-item label="周期" prop="dateRange">
					<el-date-picker v-model="form.dateRange" type="daterange" range-separator="至"
						start-placeholder="开始日期" end-placeholder="结束日期" value-format="yyyy-MM-dd HH:mm:ss"
						:picker-options="datePickerOptions"
						style="width:100%;">
					</el-date-picker>
				</el-form-item>
				<el-form-item label="奖项名额" required>
					<div style="display:flex;gap:10px;">
						<el-input v-model="form.firstCount" placeholder="一等奖个数" type="number" style="flex:1;">
							<template slot="prepend">一等奖</template>
						</el-input>
						<el-input v-model="form.secondCount" placeholder="二等奖个数" type="number" style="flex:1;">
							<template slot="prepend">二等奖</template>
						</el-input>
						<el-input v-model="form.thirdCount" placeholder="三等奖个数" type="number" style="flex:1;">
							<template slot="prepend">三等奖</template>
						</el-input>
					</div>
				</el-form-item>
				<el-form-item label="奖项积分值" required>
					<div style="display:flex;gap:10px;">
						<el-input v-model="form.firstScore" placeholder="一等奖积分" type="number" style="flex:1;">
							<template slot="prepend">一等奖</template>
						</el-input>
						<el-input v-model="form.secondScore" placeholder="二等奖积分" type="number" style="flex:1;">
							<template slot="prepend">二等奖</template>
						</el-input>
						<el-input v-model="form.thirdScore" placeholder="三等奖积分" type="number" style="flex:1;">
							<template slot="prepend">三等奖</template>
						</el-input>
					</div>
				</el-form-item>
				<el-form-item label="参与规则说明">
					<el-input v-model="form.description" type="textarea" :rows="4"
						placeholder="请输入描述/参与规则说明"></el-input>
				</el-form-item>
			</el-form>
			<div slot="footer" style="text-align:center;">
				<el-button @click="dialogVisible = false">取消</el-button>
				<el-button type="primary" @click="submitForm">保存</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
export default {
	data() {
		return {
			searchForm: {
				brand: '',
				status: ''
			},
			brandList: ['Tesco', 'Sainsbury', 'Lidl', 'Asda', 'Morrisons', 'Aldi'],
			tableDataLoading: false,
			tableData: {
				records: [],
				total: 0
			},
			page: 1,
			limit: 10,
			dialogVisible: false,
			dialogTitle: '',
			isEdit: false,
			editId: null,
			form: {
				brand: '',
				goodName: '',
				targetPrice: '',
				dateRange: [],
				firstCount: 0,
				secondCount: 0,
				thirdCount: 0,
				firstScore: 500,
				secondScore: 250,
				thirdScore: 100,
				description: ''
			},
			rules: {
				brand: [{ required: true, message: '请选择超市品牌', trigger: 'change' }],
				goodName: [{ required: true, message: '请输入商品名称', trigger: 'blur' }]
			},
			selectDebounce: null,
			datePickerOptions: {
				disabledDate(time) {
					return time.getTime() > Date.now() + 365 * 24 * 60 * 60 * 1000 // 最多选择未来一年
				}
			}
		}
	},
	created() {
		this.getList()
	},
	methods: {
		getList() {
			this.tableDataLoading = true
			this.$http({
				url: this.$http.adornUrl('funMarket/getTreasureList'),
				method: 'get',
				params: this.$http.adornParams({
					'page': this.page,
					'limit': this.limit,
					'brand': this.searchForm.brand,
					'status': this.searchForm.status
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
			this.searchForm.brand = ''
			this.searchForm.status = ''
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
		resetForm() {
			this.form = {
				brand: '',
				goodName: '',
				targetPrice: '',
				dateRange: [],
				firstCount: 0,
				secondCount: 0,
				thirdCount: 0,
				firstScore: 500,
				secondScore: 250,
				thirdScore: 100,
				description: ''
			}
			this.isEdit = false
			this.editId = null
			if (this.$refs.form) {
				this.$refs.form.resetFields()
			}
		},
		openAdd() {
			this.dialogTitle = '新增宝藏'
			this.isEdit = false
			this.editId = null
			this.resetForm()
			this.dialogVisible = true
		},
		openEdit(row) {
			this.dialogTitle = '编辑宝藏'
			this.isEdit = true
			this.editId = row.treasureId
			this.form = {
				brand: row.brandName || '',
				goodName: row.productName || '',
				targetPrice: row.targetPrice || '',
				dateRange: row.startTime && row.endTime ? [row.startTime, row.endTime] : [],
				firstCount: row.firstPrizeCount || 0,
				secondCount: row.secondPrizeCount || 0,
				thirdCount: row.thirdPrizeCount || 0,
				firstScore: row.firstPrizePoints || 500,
				secondScore: row.secondPrizePoints || 250,
				thirdScore: row.thirdPrizePoints || 100,
				description: row.description || ''
			}
			this.dialogVisible = true
		},
		submitForm() {
			this.$refs.form.validate((valid) => {
				if (!valid) return
				let params = {
					brandName: this.form.brand,
					productName: this.form.goodName,
					targetPrice: this.form.targetPrice,
					startTime: this.form.dateRange && this.form.dateRange.length > 0 ? this.form.dateRange[0] : '',
					endTime: this.form.dateRange && this.form.dateRange.length > 0 ? this.form.dateRange[1] : '',
					firstPrizeCount: parseInt(this.form.firstCount) || 0,
					secondPrizeCount: parseInt(this.form.secondCount) || 0,
					thirdPrizeCount: parseInt(this.form.thirdCount) || 0,
					firstPrizePoints: parseInt(this.form.firstScore) || 0,
					secondPrizePoints: parseInt(this.form.secondScore) || 0,
					thirdPrizePoints: parseInt(this.form.thirdScore) || 0,
					description: this.form.description
				}
				if (this.isEdit) {
					params.treasureId = this.editId
				}
				this.$http({
					url: this.$http.adornUrl('funMarket/saveTreasure'),
					method: 'post',
					data: this.$http.adornData(params)
				}).then(({ data }) => {
					if (data.code == 0) {
						this.$message({
							message: this.isEdit ? '编辑成功' : '新增成功',
							type: 'success'
						})
						this.dialogVisible = false
						this.getList()
					} else {
						this.$message.error(data.msg)
					}
				})
			})
		},
		doDelete(row) {
			var that = this
			that.$confirm('确定删除该宝藏商品吗？', '提示', {
				confirmButtonText: '确定',
				cancelButtonText: '取消',
				type: 'warning'
			}).then(() => {
				that.$http({
					url: that.$http.adornUrl('funMarket/deleteTreasure'),
					method: 'post',
					data: that.$http.adornData({
						'treasureId': row.treasureId
					})
				}).then(({ data }) => {
					if (data.code == 0) {
						that.$message({
							message: '删除成功',
							type: 'success'
						})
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
