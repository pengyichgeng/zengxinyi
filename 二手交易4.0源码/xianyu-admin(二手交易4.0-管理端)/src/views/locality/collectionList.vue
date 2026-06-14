<template>
	<div>
		<div style="display: inline-block;">
			<div style="position: relative;display: inline-block;">
			<span>普通/回收类型：</span>
			<el-select v-model="shopType" style="width:150px;margin-left: 10px;" @change="animeDat()">
				<el-option v-for="item in shopTypes" :key="item.value" :label="item.title" :value="item.id">
				</el-option>
			</el-select>&nbsp;&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;">
				<span>商品类型：</span>
				<el-select v-model="labelIdT" filterable placeholder="请选择商品类型" style="width:200px;"
					@change="phoneSelect">
					<el-option v-for="item in guangaoData.records" :key="item.labelId" :label="item.label"
						:value="item.labelId">
					</el-option>
				</el-select>
			</div>
			<!-- <div style="position: relative;display: inline-block;">
			<span>状态：</span>
			<el-select v-model="statusId" style="width:150px;margin-left: 10px;" @change="phoneSelect()">
				<el-option v-for="item in statuss" :key="item.value" :label="item.title" :value="item.id">
				</el-option>
			</el-select>&nbsp;&nbsp;&nbsp;
			</div> -->
			<div style="position: relative;display: inline-block;">
				<span>品牌名称：</span>
				<el-input style="width: 200px;" @keydown.enter.native="phoneSelect" placeholder="请输入品牌名称"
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
		<el-table v-loading="tableDataLoading" :data="choicenData.records">
			<el-table-column prop="id" label="编号" width="80">
			</el-table-column>
			<el-table-column prop="state" label="普通/回收类型" width="120">
				<template slot-scope="scope">
					<span style="color: #13ce66;" v-if="scope.row.isRecovery === 1 ">回收类型</span>
					<span style="color: #ff4949;" v-else>普通类型</span>
				</template>
			</el-table-column>
			<el-table-column prop="labelName" label="商品类型">
			</el-table-column>
			<el-table-column prop="brandName" label="品牌名称">
			</el-table-column>
			<el-table-column prop="img" label="封面图" width="100">
				<template slot-scope="scope">
					<img v-if="scope.row.img &&scope.row.img!=''" :src="scope.row.img" width="40" height="40" />
					<span v-else>暂无图片</span>
				</template>
			</el-table-column>
			<el-table-column prop="sort" label="排序" width="100">
			</el-table-column>
			<el-table-column prop="isHot" label="是否热门品牌" width="120">
				<template slot-scope="scope">
					<el-switch v-model="scope.row.isHot" :disabled="!isAuth('locality:update')"
						@change="change3(scope.row)" :active-value="openValue" :inactive-value="closeValue"
						active-color="#13ce66" inactive-color="#ff4949">
					</el-switch>
				</template>
			</el-table-column>
			<!-- <el-table-column prop="state" label="状态" width="100">
				<template slot-scope="scope">
					<el-switch v-model="scope.row.state" :disabled="!isAuth('locality:update')"
						@change="change3(scope.row)" :active-value="openValue" :inactive-value="closeValue"
						active-color="#13ce66" inactive-color="#ff4949">
					</el-switch>
					<span style="color: #13ce66;" v-if="scope.row.state === 1 ">上架</span>
					<span style="color: #ff4949;" v-if="scope.row.state === 2 ">下架</span>
				</template>
			</el-table-column> -->
			<el-table-column prop="createTime" label="创建时间" width="160">
			</el-table-column>
			<el-table-column label="操作" prop="id" width="200" fixed='right' align="center">
				<template slot-scope="scope">
					<el-button style="margin:5px;" size="mini" type="primary" icon="document"
						@click="shopBtn(scope.row)">型号列表
					</el-button>
					
					<el-button style="margin:5px;" size="mini" type="primary" :disabled="!isAuth('locality:update')"
						@click="choiCompile(scope.row)">修改
					</el-button>
					<el-button style="margin:5px;" size="mini" type="warning" :disabled="!isAuth('locality:update')"
						@click="putongfuyongBtn(scope.row)" v-if="scope.row.isRecovery === 1 ">普通复用
					</el-button>
					<el-button style="margin:5px;" size="mini" type="warning" plain :disabled="!isAuth('locality:update')"
						@click="huihsoufuyongBtn(scope.row)" v-else>回收复用
					</el-button>
					<el-button style="margin:5px;" size="mini" type="danger" :disabled="!isAuth('locality:delete')"
						@click="choidelete(scope.row)">删除
					</el-button>
				</template>
			</el-table-column>
		</el-table>
		<div style="text-align: center;margin-top: 10px;float:right">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="choicenData.total">
			</el-pagination>
		</div>
		<!-- 添加品牌弹框 -->
		<el-dialog :title="renwuTitles" customClass="customWidth" :visible.sync="dialogFormVisible5" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">普通/回收类型：</span>
				<el-radio-group v-model="isRecovery" @change="animeDat4()" :disabled="renwuTitles != '添加'">
					<el-radio :label="1">回收类型</el-radio>
					<el-radio :label="0">普通类型</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;" >
				<span style="width: 200px;display: inline-block;text-align: right;">商品类型：</span>
				<el-select v-model="labelId" filterable placeholder="请选择商品类型" style="width:65%;"  :disabled="renwuTitles != '添加'">
					<el-option v-for="item in guangaoData.records" :key="item.labelId" :label="item.label"
						:value="item.labelId">
					</el-option>
				</el-select>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">品牌名称：</span>
				<el-input v-model="brandName" style="width:65%;" placeholder="请输入品牌名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;display:flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">品牌图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload  v-model="img" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess5">
						<img v-if="img!=''" :src="img" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus iconss"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input v-model="sort" style="width:65%;" type="number" :min="0" placeholder="请输入排序">
				</el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">是否热门品牌：</span>
				<el-radio-group v-model="isHot">
					<el-radio :label="1">是</el-radio>
					<el-radio :label="0">否</el-radio>
				</el-radio-group>
			</div>
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisible5 = false">取 消</el-button>
				<el-button type="primary" @click="addmissionNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 型号列表 -->
		<el-dialog title="型号列表" customClass="customWidth" :visible.sync="dialogFormVisible1" center width="80%">
			<div style="display: inline-block;">
				<div style="position: relative;display: inline-block;">
					<span>型号名称：</span>
					<el-input style="width: 200px;" @keydown.enter.native="shopSelectBtn" placeholder="请输入型号名称"
						v-model="shopName">
					</el-input>&nbsp;&nbsp;
				</div>
				<el-button style="margin:10px;" size="mini" type="primary" icon="document" @click="shopSelectBtn">查询
				</el-button>
				<el-button style="margin:10px;" size="mini" type="primary" icon="document" @click="shopCleans">重置
				</el-button>&nbsp;&nbsp;
				<el-button style="margin: 10px 0;" :disabled="!isAuth('locality:add')" size="mini" type="primary"
					icon="document" @click="shopaddNotice()">添加</el-button>&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<el-table v-loading="tableDataLoading" :data="shopsData.list">
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<!-- <el-table-column prop="labelName" label="商品类型">
				</el-table-column> -->
				<el-table-column prop="name" label="型号名称">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="180">
				</el-table-column>
				<el-table-column label="操作" prop="id" width="240">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('locality:update')"
							style="margin: 3px;" @click="xinjiuCompile(scope.row)">新旧度列表
						</el-button>
						<el-button size="mini" type="primary" :disabled="!isAuth('locality:update')"
							style="margin: 3px;" @click="shopaddNotice(scope.row)">修改
						</el-button>
						<el-button size="mini" type="primary" :disabled="!isAuth('locality:update')"
							style="margin: 3px;" plain @click="guigeCompile(scope.row)">规格列表
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('locality:delete')" style="margin: 3px;"
							@click="shopdelete(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size1" :current-page="page1"
					layout="total,sizes, prev, pager, next,jumper" :total="shopsData.total">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 添加/修改型号类型 -->
		<el-dialog :title="renwuTitles" customClass="customWidth" :visible.sync="dialogFormVisible2" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">型号名称：</span>
				<el-input v-model="name" style="width:65%;" placeholder="请输入型号名称"></el-input>
			</div>
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisible2 = false">取 消</el-button>
				<el-button type="primary" @click="shopNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 规格列表 -->
		<el-dialog title="规格列表" customClass="customWidth" :visible.sync="dialogFormVisible3" center width="80%">
			<div style="float: right;margin-right:2%;">
				<el-button style="margin: 10px 0;" size="mini" type="primary" plain icon="document"
					@click="animeDat2()">刷新</el-button>
				<el-button style="margin: 10px 0;" :disabled="!isAuth('locality:add')" size="mini" type="primary"
					icon="document" @click="guigeNotice()">添加</el-button>&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<el-table v-loading="tableDataLoading2" :data="guigeData.list">
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="attributeName" label="规格名称">
				</el-table-column>
				<el-table-column prop="attributes" label="规格属性值">
					<template slot-scope="scope">
						<div style="display:flex;flex-wrap: wrap;" v-if="scope.row.attributes">
							<el-popover placement="top-start" title="" trigger="hover">
								<div slot="reference">
									<div style="margin: 2px;" v-for="(item,index) in scope.row.attributes" :key="index">
										<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
											>
											{{item.id}}.{{item.attName}}
										</div>
									</div>
								</div>
								<div style="margin: 2px;" v-for="(item,index) in scope.row.attributes" :key="index">
									<div style="width: 500px;height: auto;">
										{{item.id}}.属性名：{{item.attName}};&nbsp;&nbsp;属性价格：{{item.attPrice}};&nbsp;&nbsp;
										<img v-if="item.img" :src="item.img" style="width: 50px;height: 50px;"/>
									</div>
								</div>
							</el-popover>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="price" label="价格">
				</el-table-column>
				<el-table-column prop="specImg" label="图片">
					<template slot-scope="scope">
						<img v-if="scope.row.specImg &&scope.row.specImg!=''" :src="scope.row.specImg" width="40"
							height="40" />
						<span v-else>暂无图片</span>
					</template>
				</el-table-column>
				<el-table-column prop="typeStatus" label="是否多选" width="100">
					<template slot-scope="scope">
						<span style="color: #13ce66;" v-if="scope.row.typeStatus == 1">是</span>
						<span style="color: #ff4949;" v-else>否</span>
					</template>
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
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size2" :current-page="page2"
					layout="total,sizes, prev, pager, next,jumper" :total="guigeData.total">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 添加/修改规格 -->
		<el-dialog :title="renwuTitles" customClass="customWidth" :visible.sync="dialogFormVisible4" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">规格名称：</span>
				<el-input v-model="attributeName" style="width:65%;" placeholder="请输入规格名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">属性值：</span>
				<el-button type="primary" class="tj" size="mini" icon="el-icon-plus" @click="btnAdd()">添加
				</el-button>
				<el-table :data="attributeValue" style="width: 64%;display: block;margin-left: 200px;">
					<el-table-column prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="attName" label="属性名称">
					</el-table-column>
					<el-table-column prop="attPrice" label="属性价格" width="120">
					</el-table-column>
					<el-table-column prop="img" label="属性图片">
						<template slot-scope="scope">
							<img v-if="scope.row.img!=''" :src="scope.row.img" width="40" height="40" />
							<span v-else>暂无图片</span>
						</template>
					</el-table-column>
					<el-table-column label="操作" width="120">
						<template slot-scope="scope">
							<el-button @click.native.prevent="btnAdd(scope.row,scope.row.id)" type="text" size="small"> 修改
							</el-button>
							<el-button @click.native.prevent="clear2(scope.$index)" type="text" size="small">移除
							</el-button>
						</template>
					</el-table-column>
				</el-table>
				<!-- <span class="bqList" v-for="(item,index) in attributeValue" :key="index">{{item}}
					<span class="delss">
						<i class="el-icon-delete" @click="clear2(index)"></i>
					</span>
				</span> -->
				<!-- <el-input v-model="bq" style="width:120px;" placeholder="请输入属性值"
					onkeyup="this.value=this.value.replace(/[, ]/g,'')" @keydown.enter.native="btnTj"></el-input> -->

				<div v-if="dialog" style="width: 60%;border: 1px solid #efefef;margin: 10px 200px;padding: 10px;">
					<div style="margin-bottom: 10px;">
						<span style="width: 200px;display: inline-block;text-align: right;">属性名称：</span>
						<el-input v-model="attName" style="width:50%;" placeholder="请输入属性名称"></el-input>
					</div>
					<div style="margin-bottom: 10px;">
						<span style="width: 200px;display: inline-block;text-align: right;">属性价格：</span>
						<el-input v-model="attPrice" style="width:50%;" type="number" placeholder="请输入属性价格"></el-input>
					</div>
					<div style="margin-bottom: 10px;display:flex;">
						<span style="width: 200px;display: inline-block;text-align: right;">属性图片：</span>
						<!-- <el-input v-model="attImg" style="width:50%;" placeholder="请输入属性图片"></el-input> -->
						<div
							style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
							<el-upload v-model="attImg"
								:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
								:on-success="handleAvatarSuccess1">
								<img v-if="attImg!=''" :src="attImg" class="avatar"
									style="border-radius: 6px;width: 148px;height: 148px;" />
								<i v-else class="el-icon-plus iconss"></i>
							</el-upload>
						</div>
					</div>
					<div style="margin-top: 30px;text-align: center;">
						<el-button @click="dialog = false">取 消</el-button>
						<el-button type="primary" @click="btnTj()">确 定</el-button>
					</div>
				</div>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">价格：</span>
				<el-input v-model="price" style="width:65%;" type="number" placeholder="请输入价格"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">是否多选：</span>
				<el-radio-group v-model="typeStatus">
					<el-radio :label="1">是</el-radio>
					<el-radio :label="0">否</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;display:flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload v-model="specImg" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess2">
						<img v-if="specImg!=''" :src="specImg" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus iconss"></i>
					</el-upload>
				</div>
			</div>
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisible4 = false">取 消</el-button>
				<el-button type="primary" @click="ggNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 新旧度列表 -->
		<el-dialog title="新旧度列表" customClass="customWidth" :visible.sync="dialogFormVisible6" center width="80%">
			<div style="float: right;margin-right:2%;">
				<el-button style="margin: 10px 0;" size="mini" type="primary" plain icon="document"
					@click="animeDat3()">刷新</el-button>
				<el-button style="margin: 10px 0;" :disabled="!isAuth('locality:add')" size="mini" type="primary"
					icon="document" @click="xinjiuNotice()">添加</el-button>&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<el-table v-loading="tableDataLoading2" :data="xinjiuData.records">
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="degreeName" label="名称">
				</el-table-column>
				<el-table-column prop="sort" label="排序">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="180">
				</el-table-column>
				<el-table-column label="操作" prop="id" width="240" fixed='right' align="center">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('locality:update')"
							@click="xjCompile(scope.row)">修改
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('locality:delete')"
							@click="xjdelete(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange3" @current-change="handleCurrentChange3"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size3" :current-page="page3"
					layout="total,sizes, prev, pager, next,jumper" :total="xinjiuData.total">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 添加/修改规格 -->
		<el-dialog :title="renwuTitles" customClass="customWidth" :visible.sync="dialogFormVisible7" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
				<el-input v-model="attributeName" style="width:65%;" placeholder="请输入名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input v-model="sort" style="width:65%;" placeholder="请输入排序"></el-input>
			</div>
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisible7 = false">取 消</el-button>
				<el-button type="primary" @click="xjNoticeTo()">确 定</el-button>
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

				size: 10,
				page: 1,
				size1: 10,
				page1: 1,
				size2: 10,
				page2: 1,
				size3: 10,
				page3: 1,
				state: '',
				openValue: 1,
				closeValue: 0,
				tableDataLoading: true,
				tableDataLoading1: true,
				tableDataLoading2: true,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				dialogFormVisible3: false,
				dialogFormVisible4: false,
				dialogFormVisible5: false,
				dialogFormVisible6: false,
				dialogFormVisible7: false,
				choicenData: {},
				search: '',
				labelIdT: '',
				statusId: '',
				statuss: [{
						id: '',
						title: '全部'
					},
					{
						id: 1,
						title: '上架'
					},
					{
						id: 2,
						title: '下架'
					},
					
				],
				shopType:1,
				shopTypes:[
					{
						id: 1,
						title: '普通类型'
					},
					{
						id: 2,
						title: '回收类型'
					},
				],
				isRecoveryT:0,
				isRecovery:0,
				isType:1,
				// 品牌信息
				brandName: '', //名称
				img: '', //封面图
				sort: '', //排序
				isHot: 1,
				id: '', //id
				labelId: '',
				renwuTitles: '添加',
				guangaoData: {},

				shopId: '',
				shopsData: {},
				shopName: '',
				guigeData: {},
				attributeName: '',
				attributeValue: [],
				specImg: '',
				price: '',
				bq: '',
				name: '',
				goodId: '',
				xinjiuData: {},
				specImg: '',
				typeStatus: '', //是否多选规格 0是  1否
				// 规格值
				attName: '',
				attPrice: '',
				attImg: '',
				attId: '',
				dialog: false,
				ggIndex:'',

			}
		},
		methods: {

			handleSizeChange(val) {
				this.size = val
				this.InformationSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.InformationSelect()
			},
			handleSizeChange1(val) {
				this.size1 = val
				this.shopSelect()
			},
			handleCurrentChange1(val) {
				this.page1 = val
				this.shopSelect()
			},
			handleSizeChange2(val) {
				this.size2 = val
				this.guigeSelect()
			},
			handleCurrentChange2(val) {
				this.page2 = val
				this.guigeSelect()
			},
			handleSizeChange3(val) {
				this.size3 = val
				this.xinjiuSelect()
			},
			handleCurrentChange3(val) {
				this.page3 = val
				this.xinjiuSelect()
			},
			// 商品类型 数据
			guangaoSelect() {
				this.$http({
					url: this.$http.adornUrl('admin/labelType/getLabelTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'isRecovery': this.isRecoveryT,
						'isType':this.isType,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.guangaoData = returnData
				})
			},
			// 筛选信息
			animeDat() {
				this.page = 1
				if(this.shopType==1){
					this.isType = 1
					this.isRecoveryT = 0
				}else{
					this.isType = 0
					this.isRecoveryT = 1
				}
				this.labelIdT = ''
				this.guangaoSelect()
				this.InformationSelect()
			},
			animeDat4() {
				if(this.isRecovery==1){
					this.isType = 0
					this.isRecoveryT = 1
				}else{
					this.isType = 1
					this.isRecoveryT = 0
				}
				this.labelId = ''
				this.guangaoSelect()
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
				this.isType = 1
				this.shopType = 1
				this.isRecoveryT = 0
				this.page = 1
				this.InformationSelect()
			},
			// 品牌数据
			InformationSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/brand/getBrandList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						// 'isHot':'',
						'labelId': this.labelIdT,
						'brandName': this.search,
						'status': this.statusId,
						'isRecovery': this.isRecoveryT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.choicenData = returnData
				})
			},
			// 品牌图片上传
			handleAvatarSuccess5(file) {
				this.img = file.data;
			},
			// 属性图片上传
			handleAvatarSuccess1(file) {
				this.attImg = file.data;
			},
			handleAvatarSuccess2(file) {
				this.specImg = file.data;
			},

			//添加品牌
			choiaddNotice() {
				this.id = '';
				this.renwuTitles = '添加'
				this.brandName = ''
				this.img = ''
				this.sort = ''
				this.isHot = 1
				this.labelId = ''
				this.isType = 1
				this.isRecovery = 0
				this.dialogFormVisible5 = true
				
			},
			// 修改盲盒
			choiCompile(row) {
				this.renwuTitles = '修改'
				this.brandName = row.brandName
				this.img = row.img
				this.sort = row.sort
				this.isHot = row.isHot
				this.id = row.id
				this.isRecovery = row.isRecovery
				this.state = Number(row.state)
				this.labelId = row.labelId
				this.guangaoSelect()
				this.dialogFormVisible5 = true
			},
			// 确定添加/修改
			addmissionNoticeTo() {

				if (this.labelId == '' || this.labelId == null) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择商品类型',
						type: 'warning'
					});
					return
				}
				if (this.brandName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入品牌名称',
						type: 'warning'
					});
					return
				}
				if (this.img == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传品牌图片',
						type: 'warning'
					});
					return
				}

				this.$http({
					url: this.$http.adornUrl('admin/brand/addBrand'),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'brandName': this.brandName,
						'sort': this.sort,
						'img': this.img,
						'isHot': this.isHot,
						'id': this.id,
						'classify': 2,
						'state': this.state,
						'labelId': this.labelId,
						'isRecovery':this.isRecovery,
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

			// 删除
			choidelete(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`admin/brand/deleteBrand?id=${row.id}`),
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
						'brandName': row.brandName,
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
			// 详情跳转
			updatesvideo(userId) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userId
					}
				})
			},
			// 商品列表 弹框
			shopBtn(row) {
				this.shopId = row.id
				this.labelId = row.labelId
				this.page1 = 1
				this.shopName = ''
				this.shopSelect()
				this.dialogFormVisible1 = true
			},
			// 品牌商品数据
			shopSelect() {
				this.tableDataLoading1 = true
				this.$http({
					url: this.$http.adornUrl('admin/goodsRecovery/getGoodsRecoveryList'),
					method: 'get',
					params: this.$http.adornParams({
						'pageNum': this.page1,
						'pageSize': this.size1,
						// 'labelId': this.labelId,
						'name': this.shopName,
						'brandId': this.shopId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data
					this.shopsData = returnData
				})
			},
			shopSelectBtn() {
				this.page1 = 1
				this.shopSelect()
			},
			shopCleans() {
				this.page1 = 1
				this.shopName = ''
				this.shopSelect()
			},
			//添加/修改 型号
			shopaddNotice(row) {
				if (row) {
					this.renwuTitles = '修改'
					this.name = row.name
					this.id = row.id
					this.labelId = row.labelId
					this.dialogFormVisible2 = true
				} else {
					this.renwuTitles = '添加'
					this.id = '';
					this.name = ''
					this.dialogFormVisible2 = true
				}
			},
			// 确定添加/修改 型号
			shopNoticeTo() {
				if (this.name == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入型号名称',
						type: 'warning'
					});
					return
				}

				this.$http({
					url: this.$http.adornUrl('admin/goodsRecovery/saveGoodsRecovery'),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'name': this.name,
						'id': this.id,
						'labelId': this.labelId,
						'brandId': this.shopId,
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
								this.shopSelect()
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
			shopdelete(row) {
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
									this.shopSelect()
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
			// 规格列表
			guigeCompile(row) {
				this.page2 = 1
				this.recoveryId = row.id
				this.guigeSelect()
				this.dialogFormVisible3 = true
			},
			// 筛选信息
			animeDat2() {
				this.page2 = 1
				this.guigeSelect()
			},
			// 获取规格数据
			guigeSelect() {
				this.tableDataLoading2 = true
				this.$http({
					url: this.$http.adornUrl('admin/goodsSpecifications/getSpecificationsList'),
					method: 'get',
					params: this.$http.adornParams({
						'pageNum': this.page2,
						'pageSize': this.size2,
						'recoveryId': this.recoveryId,
						'attributeName': '',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading2 = false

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
				this.typeStatus = 0
				this.specImg = ''
				this.dialog = false
				this.dialogFormVisible4 = true
			},
			// 修改
			ggCompile(row) {
				this.renwuTitles = '修改'
				this.id = row.id
				this.attributeName = row.attributeName
				if (row.attributes) {
					this.attributeValue = row.attributes
				} else {
					this.attributeValue = []
				}
				this.price = row.price
				if (row.typeStatus) {
					this.typeStatus = row.typeStatus
				} else {
					this.typeStatus = 0
				}
				if (row.specImg) {
					this.specImg = row.specImg
				} else {
					this.specImg = ''
				}
				this.dialog = false
				this.dialogFormVisible4 = true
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
				if (this.attributeValue.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请添加属性值',
						type: 'warning'
					});
					return
				}
				if (this.renwuTitles == '添加') {
					var url = 'admin/goodsSpecifications/saveSpecifications'
				} else {
					var url = 'admin/goodsSpecifications/updateSpecifications'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						// params: this.$http.adornParams({
						'recoveryId': this.recoveryId,
						'attributeName': this.attributeName,
						'attributeValueJson': this.attributeValue,
						'id': this.id,
						'price': this.price,
						'typeStatus': this.typeStatus,
						'specImg': this.specImg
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
								this.dialogFormVisible4 = false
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
						url: this.$http.adornUrl(`admin/goodsSpecifications/deleteSpecifications?id=${row.id}`),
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
			// 添加属性框
			btnAdd(row,index) {
				console.log('--',index)
				if(index!=undefined){
					this.ggIndex = index
				}else{
					this.ggIndex =''
				}
				if (row) {
					this.attName = row.attName
					this.attPrice = row.attPrice
					this.attImg = row.img
					this.attId = row.id
				} else {
					this.attName = ''
					this.attPrice = ''
					this.attImg = ''
					this.attId = (this.attributeValue.length) + 1
				}

				this.dialog = true
			},
			// 添加标签
			btnTj() {
				if (this.attName == '' || this.attName == ' ') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入属性名称',
						type: 'warning'
					});
					return
				}
				if (this.attPrice === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入属性价格',
						type: 'warning'
					});
					return
				}
				var datas = {}
				datas.attName = this.attName
				datas.attPrice = this.attPrice
				datas.img = this.attImg
				datas.id = this.attId
				console.log('datas', datas)
				if(this.ggIndex!=''){
					var rowsValue = JSON.parse(JSON.stringify(this.attributeValue));
					for(var i in this.attributeValue){
						if(this.attributeValue[i].id==this.attId){
							rowsValue[i]=datas
						}
					}
					this.attributeValue = rowsValue
				}else{
					this.attributeValue.push(datas)
				}
				
				console.log('this.attributeValue----', this.attributeValue)
				this.attName = ''
				this.attPrice = ''
				this.attImg = ''
				this.attId = (this.attributeValue.length) + 1
			},
			// 新旧列表
			xinjiuCompile(row) {
				this.page3 = 1
				this.recoveryId = row.id
				this.xinjiuSelect()
				this.dialogFormVisible6 = true
			},
			// 筛选信息
			animeDat3() {
				this.page3 = 1
				this.xinjiuSelect()
			},
			// 获取规格数据
			xinjiuSelect() {
				this.tableDataLoading2 = true
				this.$http({
					url: this.$http.adornUrl('admin/goodsDegree/getGoodsDegreeList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page3,
						'limit': this.size3,
						'recoveryId': this.recoveryId,
						'degreeName': '',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading2 = false
					let returnData = data.data
					this.xinjiuData = returnData
				})
			},
			//添加
			xinjiuNotice() {
				this.renwuTitles = '添加'
				this.id = '';
				this.attributeName = ''
				this.attributeValue = []
				this.sort = ''
				this.dialogFormVisible7 = true
			},
			// 修改
			xjCompile(row) {
				this.renwuTitles = '修改'
				this.id = row.id
				this.attributeName = row.degreeName

				this.sort = row.sort
				this.dialogFormVisible7 = true
			},
			// 确定添加/修改 新旧度
			xjNoticeTo() {
				if (this.attributeName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入名称',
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
					var url = 'admin/goodsDegree/addGoodsDegree'
				} else {
					var url = 'admin/goodsDegree/addGoodsDegree'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'recoveryId': this.recoveryId,
						'degreeName': this.attributeName,
						'id': this.id,
						'sort': this.sort,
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
								this.dialogFormVisible7 = false
								this.xinjiuSelect()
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
			xjdelete(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`admin/goodsDegree/delGoodsDegree?id=${row.id}`),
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
									this.xinjiuSelect()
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
			// 复用到普通商品分类
			putongfuyongBtn(row) {
				this.$confirm(`确定复用该分类到普通商品分类?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/brand/copyBrandListByRecycle'),
						method: 'get',
						params: this.$http.adornParams({
							'labelId':row.labelId,
							'brandId':row.id,
						})
					}).then(({
						data
					}) => {
						if (data && data.code == 0) {
							this.$message({
								message: '操作成功',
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
			// 回收复用
			huihsoufuyongBtn(row) {
				this.$confirm(`确定复用该分类到回收商品分类?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/brand/copyBrandListByOrdinary'),
						method: 'get',
						params: this.$http.adornParams({
							'labelId':row.labelId,
							'brandId':row.id,
						})
					}).then(({
						data
					}) => {
						if (data && data.code == 0) {
							this.$message({
								message: '操作成功',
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