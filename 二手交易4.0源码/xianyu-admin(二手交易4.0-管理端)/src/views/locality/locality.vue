<template>
	<div>
		<div>
			<div style="position: relative;display: inline-block;">
				<span>商品类型：</span>
				<el-select v-model="labelIdT" filterable placeholder="请选择商品类型" style="width:200px;"  @change="phoneSelect">
					<el-option v-for="item in guangaoData.records" :key="item.labelId" :label="item.label" :value="item.labelId">
					</el-option>
				</el-select>
			</div>
			<div style="position: relative;display: inline-block;">
				<span>分类名称：</span>
				<el-input v-model="search" placeholder="请输入分类名称" style="width: 200px;"
					@keydown.enter.native="phoneSelect">
				</el-input>&nbsp;&nbsp;
			</div>
			
			<div style="position: relative;display: inline-block;">
				<span>启用状态：</span>
				<el-select v-model="statusKt" style="width:150px;margin-left: 10px;" @change="phoneSelect">
					<el-option v-for="item in statuss" :key="item.value" :label="item.title" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;
			</div>
			<el-button icon="document" size="mini" style="margin:10px;" type="primary" @click="phoneSelect">查询
			</el-button>
			<el-button icon="document" size="mini" style="margin:10px;" type="primary" @click="cleans">重置
			</el-button>&nbsp;&nbsp;
			<el-button :disabled="!isAuth('locality:add')" icon="document" size="mini" style="margin:10px;"
				type="primary" @click="openDialog(null,1)">添加
			</el-button>
		</div>
		<el-table v-loading="tableDataLoading" :data="classList.records">
			<el-table-column label="编号" prop="typeId" width="80">
			</el-table-column>
			<el-table-column prop="labelName" label="商品类型">
			</el-table-column>
			<el-table-column label="分类名称" prop="typeName">
			</el-table-column>
			<el-table-column label="图标" prop="typeImg" width="100">
				<template slot-scope="scope">
					<div v-if="scope.row.typeImg == null || scope.row.typeImg == ''">
						暂无图片
					</div>
					<div v-if="scope.row.typeImg" style="display:flex;flex-wrap: wrap;">
						<el-popover placement="top-start" title="" trigger="hover">
							<img slot="reference" :src="scope.row.typeImg" alt=""
								style="width: 50px; height: 50px">
							<img :src="scope.row.typeImg" alt="" style="width: 200px; height: 200px">
						</el-popover>
					</div>
				</template>
			</el-table-column>
			<el-table-column label="是否启用" prop="isEnable">
				<template slot-scope="scope">
					<el-switch v-model="scope.row.isEnable" :active-value="openValue" 
						:disabled="scope.row.typeId==34" :inactive-value="closeValue" active-color="#13ce66"
						inactive-color="#ff4949" @change="change(scope.row)">
					</el-switch>
				</template>
			</el-table-column>
			<el-table-column label="是否是回收类型" prop="isRecovery">
				<template slot-scope="scope">
					<el-switch v-model="scope.row.isRecovery" :active-value="openValue"
						:disabled="scope.row.typeId==34" :inactive-value="closeValue" active-color="#13ce66"
						inactive-color="#ff4949" @change="change(scope.row)">
					</el-switch>
				</template>
			</el-table-column>
			<el-table-column label="是否是商品分类" prop="isType">
				<template slot-scope="scope">
					<el-switch v-model="scope.row.isType" :active-value="openValue"
						:disabled="scope.row.typeId==34" :inactive-value="closeValue" active-color="#13ce66"
						inactive-color="#ff4949" @change="change(scope.row)">
					</el-switch>
				</template>
			</el-table-column>
			<el-table-column label="排序" prop="sort">
			</el-table-column>
			<el-table-column label="创建时间" prop="createTime" width="160">
			</el-table-column>
			<el-table-column fixed='right' label="操作" prop="id" width="240">
				<template slot-scope="scope">
					<el-button :disabled="!isAuth('locality:update')" size="mini" type="primary"
						@click="openDialog(scope.row,2)">修改
					</el-button>
					<el-button :disabled="!isAuth('locality:delete')" size="mini" type="danger" v-if="scope.row.typeId!=34"
						@click="kongtoudelete(scope.row)">删除
					</el-button>
					<el-button size="mini" type="primary" @click="erjiList(scope.row)" v-if="scope.row.typeId!=34">二级分类
					</el-button>
				</template>
			</el-table-column>
		</el-table>
		<div style="text-align: center;margin-top: 10px;">
			<el-pagination :current-page="page" :page-size="limit" :page-sizes="[10, 20, 30, 50, 100]"
				:total="classList.total" layout="total,sizes, prev, pager, next,jumper" @size-change="handleSizeChange"
				@current-change="handleCurrentChange">
			</el-pagination>
		</div>
		<!--新增分类弹窗-->
		<el-dialog :title="title" :visible.sync="dialogVisible" width="60%" @close="close" center>
			<el-form ref="dynamicValidateForm" :model="dynamicValidateForm" class="demo-dynamic" label-width="200px">
				<el-form-item  label="商品类型">
					<el-select v-model="dynamicValidateForm.labelId" filterable placeholder="请选择商品类型" style="width:50%;" :disabled="dynamicValidateForm.typeId==34">
						<el-option v-for="item in guangaoData.records" :key="item.labelId" :label="item.label" :value="item.labelId">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :rules="[
						  { required: true, message: '请输入分类名称', trigger: 'blur' },
   					 ]" label="分类名称" prop="typeName">
					<el-input v-model="dynamicValidateForm.typeName" :disabled="dynamicValidateForm.typeId==34" placeholder="请输入分类名称" style="width:50%;"></el-input>
				</el-form-item>
				<el-form-item label="启用" prop="isEnable">
					<el-radio-group v-model="dynamicValidateForm.isEnable" :disabled="dynamicValidateForm.typeId==34">
						<el-radio :label="1">启用</el-radio>
						<el-radio :label="0">不启用</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-form-item label="是否是回收类型" prop="isRecovery">
					<el-radio-group v-model="dynamicValidateForm.isRecovery" :disabled="dynamicValidateForm.typeId==34">
						<el-radio :label="1">启用</el-radio>
						<el-radio :label="0">不启用</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-form-item label="是否是商品分类" prop="isType">
					<el-radio-group v-model="dynamicValidateForm.isType" :disabled="dynamicValidateForm.typeId==34">
						<el-radio :label="1">启用</el-radio>
						<el-radio :label="0">不启用</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-form-item :rules="[
						  { required: true, message: '请上传图标', trigger: 'blur' },
   					 ]" label="图标" prop="typeImg">
					<el-upload :action="$http.adornUrlUp('alioss/upload')" :on-success="handleAvatarSuccess"
						:show-file-list="false" class="avatar-uploader">
						<img v-if="dynamicValidateForm.typeImg" :src="dynamicValidateForm.typeImg" class="avatar">
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</el-form-item>
				<el-form-item :rules="[
						  { required: true, message: '请输入排序', trigger: 'blur' },
   					 ]" label="排序" prop="sort">
					<el-input v-model="dynamicValidateForm.sort" :min="0" placeholder="请输入排序" style="width:50%;"
						type="number"></el-input>
				</el-form-item>
			</el-form>
			<span slot="footer" class="dialog-footer">
				<el-button @click="dialogVisible = false">取 消</el-button>
				<el-button type="primary" @click="submitForm('dynamicValidateForm')">确 定</el-button>
			</span>
		</el-dialog>
		<el-dialog title="二级分类" :visible.sync="dialogVisibleEr" width="80%" center @close="close1">
			<el-button :disabled="!isAuth('locality:add')" icon="document" size="mini" style="margin:10px;"
				type="primary" @click="openDialog(null,3)">添加
			</el-button>
			<el-table v-loading="tableDataLoading" :data="classDatasEr">
				<el-table-column label="编号" prop="typeId" width="80">
				</el-table-column>
				<el-table-column label="分类名称" prop="typeName">
				</el-table-column>
				<el-table-column label="图标" prop="typeImg" width="100">
					<template slot-scope="scope">
						<div v-if="scope.row.typeImg == null || scope.row.typeImg == ''">
							暂无图片
						</div>
						<div v-if="scope.row.typeImg" style="display:flex;flex-wrap: wrap;">
							<el-popover placement="top-start" title="" trigger="hover">
								<img slot="reference" :src="scope.row.typeImg" alt=""
									style="width: 50px; height: 50px">
								<img :src="scope.row.typeImg" alt="" style="width: 200px; height: 200px">
							</el-popover>
						</div>
					</template>
				</el-table-column>
				<el-table-column label="是否启用" prop="isEnable">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.isEnable" :active-value="openValue"
							:disabled="!isAuth('userList:delete')" :inactive-value="closeValue" active-color="#13ce66"
							inactive-color="#ff4949" @change="change(scope.row)">
						</el-switch>
					</template>
				</el-table-column>
				<el-table-column label="是否是回收类型" prop="isRecovery">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.isRecovery" :active-value="openValue"
							:disabled="!isAuth('userList:delete')" :inactive-value="closeValue" active-color="#13ce66"
							inactive-color="#ff4949" @change="change(scope.row)">
						</el-switch>
					</template>
				</el-table-column>
				<el-table-column label="是否是商品分类" prop="isType">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.isType" :active-value="openValue"
							:disabled="!isAuth('userList:delete')" :inactive-value="closeValue" active-color="#13ce66"
							inactive-color="#ff4949" @change="change(scope.row)">
						</el-switch>
					</template>
				</el-table-column>
				<el-table-column label="排序" prop="sort">
				</el-table-column>
				<el-table-column label="创建时间" prop="createTime" width="160">
				</el-table-column>
				<el-table-column align="center" fixed='right' label="操作" prop="id" width="240">
					<template slot-scope="scope">
						<el-button :disabled="!isAuth('locality:update')" size="mini" type="primary"
							@click="openDialog(scope.row,2)">修改
						</el-button>
						<el-button :disabled="!isAuth('locality:delete')" size="mini" type="danger"
							@click="kongtoudelete(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				mubanData2: [],
				mubanData: [],
				show: false,
				dynamicValidateForm: {
					typeName: '', //分类名称
					isEnable: 1, //1:启用  2:不启用
					typeImg: '', //图标
					sort: '', //排序
					isRecovery:1,
					isType:1,
					labelId:'',
					
				},
				title: '新增',
				dialogVisible: false,
				dialogVisibleEr:false,
				closeValue: 0,
				openValue: 1,
				statusKt: '',
				statuss: [{
						value: '',
						title: '全部'
					},
					{
						value: 0,
						title: '不启用'
					},
					{
						value: 1,
						title: '启用'
					}
				],
				search: '',
				page: 1,
				limit: 10,
				classList: {},
				tableDataLoading: false,
				show2: false,
				labelId: '',
				typeName:'',
				typeImg:'',
				isEnable:1,
				isRecovery:1,
				isType:1,
				sort:'',
				parentId:0,
				
				parentIdnum:'',
				classnum: [{
						value: '0',
						label: '一级分类'
					},
					{
						value: '1',
						label: '二级分类'
					}
				],
				classDatas: [],
				value: [],
				classDatasEr:[],
				guangaoData:[],
				labelIdT:'',
				
			}
		},
		mounted() {
			this.getClassList()
			this.guangaoSelect()
		},
		methods: {
			
			//关闭弹窗后初始化组件
			close() {
				this.dynamicValidateForm = {
					typeName: '', //分类名称
					isEnable: 1, //1:启用  2:不启用
					typeImg: '', //图标
					sort: '', //排序
					typeId: '',
					isRecovery:1,
					isType:1,
					labelId:'',
				}
			},
			close1(){
				this.parentId = 0
			}, 
			//上传图标
			handleAvatarSuccess(res, file) {
				this.dynamicValidateForm.typeImg = res.data
			},
			//新增/修改分类
			submitForm(formName) {
				this.dynamicValidateForm.parentId = this.parentId
				
				this.$refs[formName].validate((valid) => {
					if (valid) {
						if (this.title == '修改') {
							this.$http({
								url: this.$http.adornUrl('admin/goodsType/saveGoodsType'),
								method: 'post',
								params: this.$http.adornParams(this.dynamicValidateForm)
								// data: this.$http.adornData(this.dynamicValidateForm)
							}).then(({
								data
							}) => {
								if (data.code == 0) {
									this.$message({
										type: 'success',
										message: '修改成功!'
									})
									this.dialogVisible = false
									if(this.parentId==0){
										this.getClassList()
										
									}else{
										this.classSelectEr()
									}
									
								} else {
									this.$message({
										type: 'error',
										message: data.msg
									})
								}
							})
						} else {
							this.$http({
								url: this.$http.adornUrl('admin/goodsType/saveGoodsType'),
								method: 'post',
								params: this.$http.adornParams(this.dynamicValidateForm)
								// data: this.$http.adornData(this.dynamicValidateForm)
							}).then(({
								data
							}) => {
								if (data.code == 0) {
									this.$message({
										type: 'success',
										message: '新增成功!'
									})
									this.dialogVisible = false
									if(this.parentId==0){
										this.getClassList()
										
									}else{
										this.classSelectEr()
									}
								} else {
									this.$message({
										type: 'error',
										message: data.msg
									})
								}
							})
						}

					} else {
						console.log('error submit!!')
						return false
					}
				})
			},
			//打开弹窗
			openDialog(row, type) {
				if (type == 1) {
					this.parentId = ''
					this.title = '新增'
				}else if (type == 3) {
					// this.parentId = row.typeId
					this.title = '新增'
				}  else {
					this.title = '修改'
					this.parentId = row.parentId
					this.dynamicValidateForm = {
						typeName: row.typeName, //分类名称
						isEnable: row.isEnable, //1:启用  2:不启用
						typeImg: row.typeImg, //图标
						sort: row.sort, //排序
						typeId: row.typeId, //分类id
						isRecovery:row.isRecovery,
						isType:row.isType,
						labelId:row.labelId,
					}
				}
				this.classSelect()
				this.guangaoSelect()
				this.dialogVisible = true
			},
			//删除
			deleteClass(classId, type) {
				let title = ''
				if (type == 1) {
					title = '此操作将永久删除该分类和该分类下的模板与数据, 是否继续?'
				} else {
					title = '此操作将永久删除该分类, 是否继续?'
				}
				this.$confirm(title, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/scTableClass/deleteClass'),
						method: 'get',
						params: this.$http.adornParams({
							'classId': classId
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								type: 'success',
								message: '删除成功!'
							})
							this.getClassList()
						} else {
							this.$message({
								type: 'error',
								message: '删除失败!'
							})
							this.getClassList()
						}
					})

				}).catch(() => {
					this.$message({
						type: 'info',
						message: '已取消删除'
					})
				})
			},
			//删除分类
			kongtoudelete(row) {
				this.$http({
					url: this.$http.adornUrl('admin/goodsType/deleteGoodsTypeById'),
					method: 'post',
					params: this.$http.adornParams({
						'typeId': row.typeId,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							type: 'success',
							message: '修改成功!'
						})
						if(this.parentId==0){
							this.getClassList()
							
						}else{
							this.classSelectEr()
						}
					} else {
						this.$message({
							showClose: true,
							message: data.msg,
							type: 'error'
						})
					}
				})
			},
			//启用/不启用
			change(row) {
				this.$http({
					url: this.$http.adornUrl('admin/goodsType/saveGoodsType'),
					method: 'post',
					params: this.$http.adornParams({
						'labelId': row.labelId,
						'typeName': row.typeName,
						'typeImg': row.typeImg,
						'isEnable': row.isEnable,
						'isRecovery': row.isRecovery,
						'isType': row.isType,
						'sort': row.sort,
						'parentId': row.parentId,
						'typeId': row.typeId,
						
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							showClose: true,
							message: '修改成功',
							type: 'success'
						})
						if(this.parentId==0){
							this.getClassList()
							
						}else{
							this.classSelectEr()
						}
					} else {
						this.$message({
							showClose: true,
							message: data.msg,
							type: 'error'
						})
						if(this.parentId==0){
							this.getClassList()
							
						}else{
							this.classSelectEr()
						}
					}
				})
			},
			//重置
			cleans() {
				this.page = 1
				this.statusKt = ''
				this.search = ''
				this.labelIdT = ''
				this.getClassList()

			},
			//查询
			phoneSelect() {
				this.page = 1
				this.getClassList()
			},
			//获取分类列表数据
			getClassList() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/goodsType/getGoodsTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'typeName': this.search,
						'isEnable': this.statusKt,
						'parentId':0,
						'labelId':this.labelIdT,
						
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data.code == 0) {
						this.classList = data.data
					}
				})
			},
			//分页
			handleSizeChange(val) {
				this.limit = val
				this.getClassList()
			},
			handleCurrentChange(val) {
				this.page = val
				this.getClassList()
			},
			// 获取一级分类数据
			classSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/goodsType/getGoodsTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'parentId':0
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.classDatas = returnData.records
				})
			},
			// 二级分类弹框
			erjiList(row){
				this.parentId = row.typeId
				this.classSelectEr()
				this.dialogVisibleEr = true
			},
			classSelectEr() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/goodsType/getGoodsTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'parentId':this.parentId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.classDatasEr = returnData.records
				})
			},
			guangaoSelect() {
			  this.$http({
			    url: this.$http.adornUrl('admin/labelType/getLabelTypeList'),
			    method: 'get',
			    params: this.$http.adornParams({
					'isType':1,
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
		},
		

	}
</script>

<style>
	.customWidth {
		width: 80% !important;
	}

	.avatar-uploader .el-upload {
		border: 1px dashed #d9d9d9;
		border-radius: 6px;
		cursor: pointer;
		position: relative;
		overflow: hidden;
	}

	.avatar-uploader .el-upload:hover {
		border-color: #409EFF;
	}

	.avatar-uploader-icon {
		font-size: 28px;
		color: #8c939d;
		width: 178px;
		height: 178px;
		line-height: 178px;
		text-align: center;
	}

	.avatar {
		width: 178px;
		height: 178px;
		display: block;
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