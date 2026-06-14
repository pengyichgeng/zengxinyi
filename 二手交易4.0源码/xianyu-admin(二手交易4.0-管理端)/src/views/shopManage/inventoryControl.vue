<template>
	<div>
		<div>
			<div style="position: relative;display: inline-block;margin: 3px;">
				<span>商品类型：</span>
				<el-select v-model="labelIdT" filterable placeholder="请选择商品类型" style="width:200px;" @change="select5">
					<el-option v-for="item in labelList" :key="item.labelId" :label="item.label" :value="item.labelId">
					</el-option>
				</el-select>
			</div>
			<div style="position: relative;display: inline-block;margin: 3px;">
				<span>品牌名称：</span>
				<el-select v-model="brandIdT" filterable placeholder="请选择商品品牌" style="width:200px;"
					:disabled="labelIdT==''" @change="select6">
					<el-option v-for="item in brandList" :key="item.id" :label="item.brandName" :value="item.id">
					</el-option>
				</el-select>
			</div>
			<div style="position: relative;display: inline-block;margin: 3px;">
				<span>商品品牌：</span>
				<el-select v-model="recoveryIdT" filterable placeholder="请选择商品品牌" style="width:200px;"
					:disabled="brandIdT==''" @change="shuaxin">
					<el-option v-for="item in recoveryList" :key="item.id" :label="item.name" :value="item.id">
					</el-option>
				</el-select>
			</div>
			<div style="position: relative;display: inline-block;margin: 3px;">
				<span>商品描述：</span>
				<el-input style="width: 150px;" @keydown.enter.native="shuaxin" clearable placeholder="请输入商品描述"
					v-model="goodTitleT"></el-input>
			</div>
			<div style="position: relative;display: inline-block;margin: 3px;">
				<span>开始时间：</span>
				<el-date-picker style="width: 160px;margin-left: 10px;" v-model="startTime" align="right" type="date"
					format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
				</el-date-picker>&nbsp;&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin: 3px;">
				<span>截止时间：</span>
				<el-date-picker style="width: 160px;" v-model="endTime" align="right" type="datetime"
					format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
				</el-date-picker>
			</div>
			<div style="position: relative;display: inline-block;margin: 3px;">
				<el-button size="mini" type="primary"  @click="shuaxin()">查询
				</el-button>
				<el-button size="mini" type="primary" plain icon="document" @click="cleaes">
					重置</el-button>
				<el-button size="mini" type="primary" :disabled="!isAuth('taskConfig:add')" @click="renwuAmend()">添加
				</el-button>
			</div>
			
		</div>
		<el-table v-loading="tableDataLoading" :data="renwuData.records">
			<el-table-column fixed prop="id" label="编号" align="center" width="80">
			</el-table-column>
			<el-table-column prop="label" label="商品类型"></el-table-column>
			<!-- <el-table-column prop="typeName" label="商品分类"></el-table-column> -->
			<el-table-column prop="brandName" label="品牌名称"></el-table-column>
			<el-table-column prop="recoveryName" label="品牌商品">
			</el-table-column>
			<el-table-column prop="goodTitle" label="商品描述"></el-table-column>
			<el-table-column prop="putPrice" label="回收价">
			</el-table-column>
			<el-table-column prop="outPrice" label="售出价">
			</el-table-column>
			<el-table-column prop="stock" label="总库存数量">
			</el-table-column>
			<el-table-column prop="outStock" label="已出库数量">
			</el-table-column>
			<el-table-column prop="createTime" label="创建时间">
			</el-table-column>

			<el-table-column label="操作" prop="id" width="160">
				<template slot-scope="scope">
					<el-button size="mini" type="primary" :disabled="!isAuth('taskConfig:update')"
						@click="renwuAmend(scope.row)">编辑
					</el-button>
					<el-button size="mini" type="danger" :disabled="!isAuth('taskConfig:delete')"
						@click="choidelete(scope.row)">删除
					</el-button>
				</template>
			</el-table-column>
		</el-table>
		<div style="text-align: center;margin-top: 10px;">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
				layout="total,sizes, prev, pager, next" :total="renwuData.total">
			</el-pagination>
		</div>
		<!-- 修改任务弹框 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisible1" center>
			<el-form :model="form1">
				<el-form-item label="商品类型" :label-width="formLabelWidth">
					<el-select v-model="form1.labelId" placeholder="请选择" @change="select2" style="width: 60%;">
						<el-option v-for="item in labelList" :key="item.labelId" :label="item.label"
							:value="item.labelId">
						</el-option>
					</el-select>
				</el-form-item>
				<!-- <el-form-item label="一级商品分类" :label-width="formLabelWidth">
					<el-select v-model="form1.typeId" placeholder="请选择" @change="select7"
						:disabled="form1.labelId==''" style="width: 60%;">
						<el-option v-for="item in YtypeList" :key="item.typeId" :label="item.typeName"
							:value="item.typeId">
						</el-option>
					</el-select>
				</el-form-item> -->
				<!-- <el-form-item label="二级商品分类" :label-width="formLabelWidth">
					<el-select v-model="form1.typeId" placeholder="请选择" :disabled="form1.YtypeId==''"
						style="width: 60%;">
						<el-option v-for="item in typeList" :key="item.typeId" :label="item.typeName"
							:value="item.typeId" style="width: 60%;">
						</el-option>
					</el-select>
				</el-form-item> -->
				<el-form-item label="品牌" :label-width="formLabelWidth">
					<el-select v-model="form1.brandId" placeholder="请选择" @change="select4" :disabled="form1.labelId==''"
						style="width: 60%;">
						<el-option v-for="item in brandList" :key="item.id" :label="item.brandName" :value="item.id">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="品牌商品" :label-width="formLabelWidth">
					<el-select v-model="form1.recoveryId" placeholder="请选择" :disabled="form1.brandId==''"
						style="width: 60%;">
						<el-option v-for="item in recoveryList" :key="item.id" :label="item.name" :value="item.id">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="商品描述：" :label-width="formLabelWidth">
					<el-input v-model="form1.goodTitle" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="回收价：" :label-width="formLabelWidth">
					<el-input v-model="form1.putPrice" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="出售价：" :label-width="formLabelWidth">
					<el-input v-model="form1.outPrice" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="总库存数量：" :label-width="formLabelWidth">
					<el-input v-model="form1.stock" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="已出库存：" :label-width="formLabelWidth">
					<el-input v-model="form1.outStock" style="width:65%;"></el-input>
				</el-form-item>


			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible1 = false">取 消</el-button>
				<el-button type="primary" @click="renwuNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				page: 1,
				limit: 10,
				state: 1,
				openValue: 1,
				closeValue: 2,
				classify: 1,
				money: '',
				condition: 'renwu',
				activeName: 'first',
				dialogFormVisible: false,
				tableDataLoading: true,
				dialogFormVisible1: false,
				formLabelWidth: '200px',
				tableData: [],
				renwuData: [],
				form: {
					id: '',
					rate: ''
				},
				form1: {
					labelId: '', //商品类型Id
					// YtypeId: '', //一级商品分类id
					typeId: '', //二级商品分类id
					brandId: '', //品牌id
					recoveryId: '', //品牌商品id
					goodTitle: '', //商品描述
					id: '',
					outPrice: '', //出售价
					outStock: '', //已出库存
					putPrice: '', //回收价
					stock: '', //库存数量


				},
				titles: '',
				titles: '添加',
				labelList: [], //商品类型
				YtypeList: [], //一级商品分类
				typeList: [], //二级商品分类
				brandList: [], //品牌
				recoveryList: [], //品牌商品
				degreeList: [], //新旧程度
				// skuList: [], //商品规格
				// dataJsonList: [], //规格值列表
				labelIdT: '',
				brandIdT: '',
				recoveryIdT: '',
				goodTitleT: '',
				startTime: '',
				endTime: '',



			}
		},
		methods: {
			handleSizeChange(val) {
				this.limit = val;
				this.dataSelect();
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect();
			},
			// 修改任务弹框
			renwuAmend(rows) {
				if (rows) {
					this.titles = '修改'
					this.form1.labelId = rows.labelId
					this.form1.typeId = rows.typeId
					this.form1.brandId = rows.brandId
					this.form1.recoveryId = rows.recoveryId
					this.form1.goodTitle = rows.goodTitle
					this.form1.id = rows.id
					this.form1.outPrice = rows.outPrice
					this.form1.outStock = rows.outStock
					this.form1.putPrice = rows.putPrice
					this.form1.stock = rows.stock



				} else {
					this.titles = '添加'
					this.form1.labelId = ''
					this.form1.typeId = ''
					this.form1.brandId = ''
					this.form1.recoveryId = ''
					this.form1.goodTitle = ''
					this.form1.id = ''
					this.form1.outPrice = ''
					this.form1.outStock = ''
					this.form1.putPrice = ''
					this.form1.stock = ''
				}
				this.select1()
				this.dialogFormVisible1 = true;

			},
			// 修改任务
			renwuNoticeTo() {
				if (this.titles == '添加') {
					var url = 'admin/stockManage/addStockManage'
				} else {
					var url = 'admin/stockManage/addStockManage'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					params: this.$http.adornParams({
						// data: this.$http.adornData({
						'labelId': this.form1.labelId,
						'typeId': this.form1.typeId,
						'brandId': this.form1.brandId,
						'recoveryId': this.form1.recoveryId,
						'goodTitle': this.form1.goodTitle,
						'id': this.form1.id,
						'outPrice': this.form1.outPrice,
						'outStock': this.form1.outStock,
						'putPrice': this.form1.putPrice,
						'stock': this.form1.stock,
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						this.dialogFormVisible1 = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
								this.titles = ''
							}
						})
					} else {
						this.$message.error(data.msg)
					}
				})
			},
			// 删除
			choidelete(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`admin/stockManage/deleteStockManage?id=${row.id}`),
						method: 'post',
						params: this.$http.adornParams({})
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
			shuaxin() {
				this.page = 1
				this.dataSelect()
			},
			cleaes() {
				this.page = 1
				this.endTime = ''
				this.startTime = ''
				this.labelIdT = ''
				this.brandIdT = ''
				this.recoveryIdT = ''
				this.goodTitleT = ''
				this.dataSelect()
				this.select1()
			},
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/stockManage/getStockManageList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'labelId': this.labelIdT,
						'brandId': this.brandIdT,
						'recoveryId': this.recoveryIdT,
						'goodTitle': this.goodTitleT,
						'startTime': this.startTime,
						'endTime': this.endTime,
						// 'goodsVo':'',
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.renwuData = returnData
					}
				})
			},
			// 获取商品类型 goodStatus
			select1() {
				if (this.titles == '添加') {
					this.form1.labelId = ''
					// this.form1.YtypeId = ''
					this.form1.typeId = ''
					this.form1.recoveryId = ''
					// this.form1.degreeId = ''
					// this.form1.skuId = ''
					this.form1.brandId = ''
					// this.skuList = []
				}
				this.$http({
					url: this.$http.adornUrl('admin/labelType/getLabelTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'isRecovery': '',
						'isType': '',
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.labelList = returnData.records
					if (this.titles == '修改') {
						this.select2()
					}
				})
			},
			// 获取一级商品分类 /品牌
			select2() {
				if (this.titles == '添加') {
					this.form1.YtypeId = ''
					this.form1.typeId = ''
					this.form1.recoveryId = ''
					// this.form1.degreeId = ''
					// this.form1.skuId = ''
					this.form1.brandId = ''
					// this.skuList = []
				}
				if (this.titles === '') {
					this.brandIdT = ''
					this.recoveryIdT = ''
					// this.skuList = []
				}
				// 一级商品分类
				this.$http({
					url: this.$http.adornUrl('admin/goodsType/getGoodsTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'parentId': 0,
						'labelId': this.form1.labelId,

					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.YtypeList = data.data.records
						// if (this.titles == '修改') {
						// 	this.select7()
						// }
					}
				})
				// 品牌
				this.$http({
					url: this.$http.adornUrl('admin/brand/getBrandList'),
					method: 'get',
					params: this.$http.adornParams({
						'labelId': this.form1.labelId,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.brandList = returnData.records
					if (this.titles == '修改') {
						this.select4()
					}
				})
			},
			// 获取二级商品分类
			// select7() {
			// 	if (this.titles == '添加') {
			// 		this.form1.typeId = ''
			// 		this.form1.recoveryId = ''
			// 		// this.form1.degreeId = ''
			// 		// this.form1.skuId = ''
			// 		this.form1.brandId = ''
			// 		// this.skuList = []
			// 	}
			// 	this.$http({ //admin/goodsType/getGoodsTypeList?parentId=5
			// 		url: this.$http.adornUrl('admin/goodsType/getGoodsTypeList'),
			// 		method: 'get',
			// 		params: this.$http.adornParams({
			// 			'parentId': this.form1.YtypeId,

			// 		})
			// 	}).then(({
			// 		data
			// 	}) => {
			// 		if (data.code == 0) {
			// 			this.typeList = data.data.records
			// 		}
			// 	})
			// },

			// 获取品牌商品
			select4() {
				if (this.titles == '添加') {
					this.form1.recoveryId = ''
					// this.form1.degreeId = ''
					// this.form1.skuId = ''
					// this.skuList = []
				}
				this.$http({
					url: this.$http.adornUrl('admin/goodsRecovery/getGoodsRecoveryList'),
					method: 'get',
					params: this.$http.adornParams({
						'pageNum': -1,
						'pageSize': 10,
						'brandId': this.form1.brandId,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.recoveryList = returnData.list

				})
			},
			// 获取 品牌
			select5() {
				this.brandIdT = ''
				// 品牌
				this.$http({
					url: this.$http.adornUrl('admin/brand/getBrandList'),
					method: 'get',
					params: this.$http.adornParams({
						'labelId': this.labelIdT,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.brandList = returnData.records

				})
			},
			select6() {

				this.$http({
					url: this.$http.adornUrl('admin/goodsRecovery/getGoodsRecoveryList'),
					method: 'get',
					params: this.$http.adornParams({
						'pageNum': -1,
						'pageSize': 10,
						'brandId': this.brandIdT,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.recoveryList = returnData.list

				})
			},

		},
		mounted() {
			this.dataSelect()
			this.select1()
		}
	}
</script>

<style>
</style>