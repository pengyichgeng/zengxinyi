<template>
	<div>
		<div style="display: inline-block;">
			<div style="position: relative;display: inline-block;">
				<span>商品类型：</span>
				<el-select v-model="labelIdT" filterable placeholder="请选择分类类型" style="width:200px;"
					@change="phoneSelect">
					<el-option v-for="item in guangaoData.records" :key="item.labelId" :label="item.label"
						:value="item.labelId">
					</el-option>
				</el-select>
			</div>
			<div style="position: relative;display: inline-block;">
				<span>商品名称：</span>
				<el-input style="width: 200px;" @keydown.enter.native="phoneSelect" placeholder="请输入商品名称"
					v-model="search">
				</el-input>&nbsp;&nbsp;
			</div>
			<el-button style="margin:10px;" size="mini" type="primary" icon="document" @click="phoneSelect">查询
			</el-button>
			<el-button style="margin:10px;" size="mini" type="primary" icon="document" @click="cleans2">重置
			</el-button>&nbsp;&nbsp;
			<el-button style="margin: 10px 0;" :disabled="!isAuth('locality:add')" size="mini" type="primary"
				icon="document" @click="choiaddNotice()">添加</el-button>&nbsp;&nbsp;&nbsp;&nbsp;
		</div>
		<el-table v-loading="tableDataLoading" :data="choicenData.list">
			<el-table-column prop="id" label="编号" width="80">
			</el-table-column>
			<el-table-column prop="labelName" label="商品类型">
			</el-table-column>
			<el-table-column prop="name" label="商品名称">
			</el-table-column>
			<el-table-column prop="createTime" label="创建时间" width="180">
			</el-table-column>
			<el-table-column label="操作" prop="id" width="240" fixed='right' align="center">
				<template slot-scope="scope">
					<el-button size="mini" type="primary" :disabled="!isAuth('locality:update')"
						@click="guigeCompile(scope.row)">规格列表
					</el-button>
					<el-button size="mini" type="primary" :disabled="!isAuth('locality:update')"
						@click="choiCompile(scope.row)">修改
					</el-button>
					<el-button size="mini" type="danger" :disabled="!isAuth('locality:delete')"
						@click="choidelete(scope.row)">删除
					</el-button>
				</template>
			</el-table-column>
		</el-table>
		<div style="text-align: center;margin-top: 10px;float:right">
			<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
				:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="choicenData.total">
			</el-pagination>
		</div>
		<!-- 添加弹框 -->
		<el-dialog :title="renwuTitles" customClass="customWidth" :visible.sync="dialogFormVisible5" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">商品类型：</span>
				<el-select v-model="labelId" filterable placeholder="请选择商品类型" style="width:65%;">
					<el-option v-for="item in guangaoData.records" :key="item.labelId" :label="item.label"
						:value="item.labelId">
					</el-option>
				</el-select>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">商品名称：</span>
				<el-input v-model="name" style="width:65%;" placeholder="请输入商品名称"></el-input>
			</div>
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisible5 = false">取 消</el-button>
				<el-button type="primary" @click="addmissionNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 规格列表 -->
		<el-dialog title="规格列表" customClass="customWidth" :visible.sync="dialogFormVisible1" center width="80%">
			<div style="float: right;margin-right:2%;">
				<el-button style="margin: 10px 0;"  size="mini" type="primary" plain
					icon="document" @click="animeDat2()">刷新</el-button>
				<el-button style="margin: 10px 0;" :disabled="!isAuth('locality:add')" size="mini" type="primary"
					icon="document" @click="guigeNotice()">添加</el-button>&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<el-table v-loading="tableDataLoading" :data="guigeData.list">
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="attributeName" label="规格名称">
				</el-table-column>
				<el-table-column prop="attributeValue" label="规格属性值">
				</el-table-column>
				<el-table-column prop="price" label="价格">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="180">
				</el-table-column>
				<el-table-column label="操作" prop="id" width="240" fixed='right' align="center">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('locality:update')"
							@click="ggCompile(scope.row)">修改
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('locality:delete')"
							@click="ggdelete(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size1" :current-page="page1"
					layout="total,sizes, prev, pager, next,jumper" :total="guigeData.total">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 添加/修改 规格弹框 -->
		<el-dialog :title="renwuTitles" customClass="customWidth" :visible.sync="dialogFormVisible2" center width="80%">

			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">规格名称：</span>
				<el-input v-model="attributeName" style="width:65%;" placeholder="请输入规格名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">属性值：</span>
				<!-- <el-input v-model="attributeValue" style="width:65%;" placeholder="请输入属性值"></el-input> -->
				<span class="bqList" v-for="(item,index) in attributeValue" :key="index">{{item}}
					<span class="delss">
						<i class="el-icon-delete" @click="clear2(index)"></i>
					</span>
				</span>
				<el-input v-model="bq" style="width:120px;" placeholder="请输入属性值"
					onkeyup="this.value=this.value.replace(/[, ]/g,'')" @keydown.enter.native="btnTj"></el-input>
				<el-button type="primary" class="tj" size="mini" icon="el-icon-edit" circle @click="btnTj">
				</el-button>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">价格：</span>
				<el-input v-model="price" style="width:65%;" placeholder="请输入价格"></el-input>
			</div>
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisible2 = false">取 消</el-button>
				<el-button type="primary" @click="ggNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	import {
		quillEditor
	} from 'vue-quill-editor'
	import 'quill/dist/quill.core.css'
	import 'quill/dist/quill.snow.css'
	import 'quill/dist/quill.bubble.css'
	import quillConfig from './quill-config.js'
	import axios from 'axios';
	import {
		jsonp
	} from 'vue-jsonp'
	import {
		provinceAndCityData,
		regionData,
		provinceAndCityDataPlus,
		regionDataPlus,
		CodeToText,
		TextToCode
	} from 'element-china-area-data'
	var cityOptions = []
	var geocoder, map, markersArray = [];
	export default {
		components: {
			quillEditor
		},
		data() {
			return {
				sUserId: '',
				userList: [],
				tableDataNft: [],
				size: 10,
				page: 1,
				size1: 10,
				page1: 1,
				size2: 10,
				page2: 1,
				state: '',
				limit: 10,
				openValue: 1,
				closeValue: 0,

				title: '',
				type: '',
				name: '',
				method: 'false',
				tableDataLoading: true,
				tableDataLoading4: false,
				dialogFormVisible3: false,
				dialogFormVisible5: false,
				dialogFormVisible10: false,
				dialogImageUrl: [],
				choicenData: {},
				pinglunData: {},
				boxIds: '',
				url: '',
				id: '',
				userId: '',
				search: '',
				classifyIds: '',
				statusId: '',
				statuss: [{
						id: '',
						title: '全部'
					},
					{
						id: 0,
						title: '下架'
					},
					{
						id: 1,
						title: '上架'
					},
					{
						id: 2,
						title: '已告罄'
					},
				],
				// 盲盒信息
				name: '', //名称
				boxImg: [], //轮播图
				img: '', //封面图
				userIdss: '', //创造人id
				sort: '', //排序
				isHot: 1,
				stock: '', //库存
				status: '', //状态0待审核  1上架  2下架 3驳回 (修改添加不传)
				phone1: '',
				id: '', //id
				labelId: '',
				nickName2: '',
				userIds: {}, //用户列表
				dialogVisible: false,
				renwuTitles: '添加藏品',
				labelIdT: '',
				guangaoData: {},
				recoveryId: '',
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				guigeData: {},
				attributeName: '',
				attributeValue: [],
				price: '',
				bq: '',

			}
		},
		methods: {
			
			handleSizeChange1(val) {
				this.limit = val
				this.InformationSelect()
			},
			handleCurrentChange1(val) {
				this.page = val
				this.InformationSelect()
			},
			handleSizeChange2(val) {
				this.size1 = val
				this.guigeSelect()
			},
			handleCurrentChange2(val) {
				this.page1 = val
				this.guigeSelect()
			},
			
			// 查询
			phoneSelect() {
				this.page = 1
				this.InformationSelect()
			},
			// 重置
			cleans2() {
				this.statusId = ''
				this.labelIdT = ''
				this.search = ''
				this.page = 1
				this.InformationSelect()
			},
			// 回收商品数据
			InformationSelect() {
				this.userId = this.$store.state.user.id
				this.$http({
					url: this.$http.adornUrl('admin/goodsRecovery/getGoodsRecoveryList'),
					method: 'get',
					params: this.$http.adornParams({
						'pageNum': this.page,
						'pageSize': this.limit,
						// 'isHot':'',
						'labelId': this.labelIdT,
						'name': this.search,
						// 'status': this.statusId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.choicenData = returnData
				})
			},
			
			//添加
			choiaddNotice() {
				this.id = '';
				this.renwuTitles = '添加'
				this.dialogFormVisible5 = true
				this.name = ''
				this.labelId = ''

			},
			// 确定添加/修改
			addmissionNoticeTo() {
				if (this.name == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入商品名称',
						type: 'warning'
					});
					return
				}
				// if (this.img == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请上传品牌图片',
				// 		type: 'warning'
				// 	});
				// 	return
				// }

				this.$http({
					url: this.$http.adornUrl('admin/goodsRecovery/saveGoodsRecovery'),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'name': this.name,
						'id': this.id,
						'labelId': this.labelId,
					})
				}).then(({
					data
				}) => {
					console.log('提交结果', data)
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisible5 = false
								this.InformationSelect()
							}
						})
					} else {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: data.msg,
							type: 'warning'
						});
					}
				})
			},
			// 修改
			choiCompile(row) {
				this.renwuTitles = '修改'
				this.name = row.name
				this.id = row.id
				this.labelId = row.labelId
				this.dialogFormVisible5 = true
			},
			// 删除
			choidelete(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`admin/goodsRecovery/deleteGoodsRecovery?id=${row.id}`),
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
									this.InformationSelect()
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
			
			// 上下架
			change3(row) {
				this.$http({
					url: this.$http.adornUrl('admin/brand/addBrand'),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'name': row.name,
						'sort': row.sort,
						'img': row.img,
						'isHot': row.isHot,
						'id': row.id,
						'classify': 2,
						'state': row.state,
						'labelId': row.labelId,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.InformationSelect()
							}
						})
					} else {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: data.msg,
							type: 'warning',
							onClose: () => {
								this.InformationSelect()
							}
						});
					}
				})
			},
			
			guangaoSelect() {
				this.$http({
					url: this.$http.adornUrl('admin/labelType/getLabelTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						// 'isRecovery': 1,
						//     'page':this.page,
						//     'limit':this.size,
						//     'isRecovery':'',
						// 'isEnable':'',
						// 'isType':'',
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.guangaoData = returnData
				})
			},
			// 规格列表
			guigeCompile(row) {
				this.page1 = 1
				this.recoveryId = row.id
				this.guigeSelect()
				this.dialogFormVisible1 = true
			},
			// 筛选信息
			animeDat2() {
				this.page1 = 1
				this.guigeSelect()
			},
			// 获取规格数据
			guigeSelect() {
				this.$http({
					url: this.$http.adornUrl('admin/goodsSpecifications/getSpecificationsList'),
					method: 'get',
					params: this.$http.adornParams({
						'pageNum': this.page1,
						'pageSize': this.size1,
						'recoveryId': this.recoveryId,
						'attributeName': '',
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.guigeData = returnData
				})
			},
			//添加
			guigeNotice() {
				this.renwuTitles = '添加'
				this.id = '';
				this.attributeName = ''
				this.attributeValue = []
				this.price = ''
				this.dialogFormVisible2 = true
			},
			// 修改
			ggCompile(row) {
				this.renwuTitles = '修改'
				this.id = row.id
				this.attributeName = row.attributeName
				if (row.attributeValue) {
					this.attributeValue = row.attributeValue.split(',')
				} else {
					this.attributeValue = []
				}
				this.price = row.price
				this.dialogFormVisible2 = true
			},
			// 确定添加/修改 规格
			ggNoticeTo() {
				if (this.attributeName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入规格名称',
						type: 'warning'
					});
					return
				}
				// if (this.img == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请上传品牌图片',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				if (this.renwuTitles == '添加') {
					var url = 'admin/goodsSpecifications/saveSpecifications'
				} else {
					var url = 'admin/goodsSpecifications/updateSpecifications'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'recoveryId': this.recoveryId,
						'attributeName': this.attributeName,
						'attributeValue': this.attributeValue.toString(),
						'id': this.id,
						'price': this.price,
					})
				}).then(({
					data
				}) => {
					console.log('提交结果', data)
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisible2 = false
								this.guigeSelect()
							}
						})
					} else {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: data.msg,
							type: 'warning'
						});
					}
				})
			},
			// 删除
			ggdelete(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`admin/goodsRecovery/deleteGoodsRecovery?id=${row.id}`),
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
									this.guigeSelect()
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
			// 删除标签
			clear2(index) {
				this.attributeValue.splice(index, 1);
			},
			// 添加标签
			btnTj() {
				if (this.bq == '' || this.bq == ' ') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入标签',
						type: 'warning'
					});
					return
				} else {
					console.log('this.bq', this.bq)
					this.attributeValue.push(this.bq)
					this.bq = ''
				}
			},
		},
		mounted() {
			this.InformationSelect()
			this.guangaoSelect()
		}
	}
</script>

<style>
	.customWidth {
		width: 80% !important;
	}

	.adver_main.box {
		display: block;
		max-width: 100%;
		text-align: center;
		border: 1px dotted rgba(67, 79, 103, .4);
	}

	.cards {
		padding: 0 8px;
		margin-bottom: 15px;
	}

	.adver_main.box a {
		display: flex;
		justify-content: center;
		height: 150px;
		line-height: 150px;
		text-decoration: none
	}

	.bannerManin {
		border: 1px solid #e8e8e8;
		font-size: 14px;
		padding: 0 24px;
		display: flex;
		justify-content: center;
		align-items: center;
		height: 113px;
		color: rgba(0, 0, 0, .65);
	}

	.bannerManin span {
		display: inline-block;
		margin-left: 5px;
	}

	.bannerManin img {
		width: 48px;
		height: 48px;
		border-radius: 50%;
	}

	.bannerbtn {
		display: flex;
		border-top: none !important;
		border: 1px solid #e8e8e8;
		padding: 11px;
		font-size: 14px;
		color: #3E8EF7;
	}

	.bannerbtn a {
		flex: 1;
		text-align: center;
		color: #3E8EF7 !important;
		text-decoration: none;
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

	.bqList {
		padding: 4px 14px;
		margin: 4px;
		border: 1px solid #efefef;
		font-size: 12px;
		color: #999;
		border-radius: 4px;
		margin-right: 15px;
	}

	.delss {
		display: none;
		position: relative;
	}

	.delss .el-icon-delete {
		position: absolute;
		top: 0;
	}

	.bqList:hover .delss {
		display: initial;
		opacity: 0.5;

	}

	.tj {
		padding: 6px !important;
		margin: 4px;
		font-size: 12px;
		border: 1px solid #ccc;
		border-radius: 4px;
	}
</style>