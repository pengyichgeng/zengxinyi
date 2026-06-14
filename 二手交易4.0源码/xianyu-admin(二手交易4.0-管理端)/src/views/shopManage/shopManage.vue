<template>
	<div>
		<el-tabs v-model="activeName" @tab-click="handleClick">
			<el-tab-pane label="商品列表" name="first">
				<!-- <div style="margin:5px;display: inline-block;">
					<span>是否是回收商品:</span>
					<el-select v-model="goodStatusT" placeholder="请选择" @change="animeDat">
						<el-option v-for="item in goodStatusList" :key="item.value" :label="item.label"
							:value="item.value">
						</el-option>
					</el-select>
				</div> -->
				<div style="position: relative;display: inline-block;">
					<span>商品类型：</span>
					<el-select v-model="labelIdT" filterable placeholder="请选择商品类型" style="width:200px;"
						@change="selectT1">
						<el-option v-for="item in guangaoData.records" :key="item.labelId" :label="item.label"
							:value="item.labelId">
						</el-option>
					</el-select>
				</div>
				<div style="position: relative;display: inline-block;">
					<span>一级商品分类：</span>
					<el-select v-model="YtypeIdT" filterable placeholder="请选择一级商品分类" style="width:200px;"
						:disabled="labelIdT==''" @change="selectT2">
						<el-option v-for="item in YtypeList" :key="item.typeId" :label="item.typeName"
							:value="item.typeId">
						</el-option>
					</el-select>
				</div>
				<div style="position: relative;display: inline-block;">
					<span>二级商品分类：</span>
					<el-select v-model="typeIdT" filterable placeholder="请选择二级商品分类" style="width:200px;"
						:disabled="YtypeIdT==''" @change="select">
						<el-option v-for="item in typeList" :key="item.typeId" :label="item.typeName"
							:value="item.typeId" style="width: 60%;">
						</el-option>
					</el-select>
				</div>
				<div style="position: relative;display: inline-block;">
					<span>商品品牌：</span>
					<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入商品品牌"
						v-model="recoveryIdT"></el-input>

					<!-- <el-select v-model="recoveryIdT" filterable placeholder="请选择商品品牌" style="width:200px;"  :disabled="labelIdT==''"
						@change="select">
						<el-option v-for="item in brandList" :key="item.id" :label="item.brandName" :value="item.id">
						</el-option>
					</el-select> -->
				</div>
				<div style="margin:5px;display: inline-block;">
					<span>是否推荐:</span>
					<el-select v-model="isRecommendT" placeholder="请选择" @change="select">
						<el-option v-for="item in goodStatusList" :key="item.value" :label="item.label"
							:value="item.value">
						</el-option>
					</el-select>
				</div>
				<div style="margin:5px;display: inline-block;">
					<span>用户昵称:</span>
					<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入用户昵称"
						v-model="userNameT"></el-input>
				</div>
				<!-- <div style="margin:5px;display: inline-block;">
					<span>手机号:</span>
					<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入手机号"
						v-model="phoneT"></el-input>
				</div> -->
				<div style="margin:5px;display: inline-block;">
					<span>商品描述:</span>
					<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入商品描述"
						v-model="shopNameT"></el-input>
				</div>
				<div style="margin:5px;display: inline-block;">
					<span>城市:</span>
					<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入城市"
						v-model="cityT"></el-input>
				</div>
				<div style="margin:5px;display: inline-block;">
					<span>上下架状态:</span>
					<el-select v-model="isEnableT" placeholder="请选择" @change="select">
						<el-option v-for="item in isEnableList" :key="item.value" :label="item.label"
							:value="item.value">
						</el-option>
					</el-select>
				</div>
				<div style="margin:5px;display: inline-block;">
					<span>状态:</span>
					<el-select v-model="statusT" placeholder="请选择" @change="select">
						<el-option v-for="item in statusList" :key="item.value" :label="item.label" :value="item.value">
						</el-option>
					</el-select>
				</div>
				<div style="display: inline-block;">
					<el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="select">查询
					</el-button>
					<el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="cleans">重置
					</el-button>
					<el-button size="mini" type="primary" @click="updateShop()" style="margin: 3px;" :disabled="!isAuth('shopManage:add')">添加</el-button>
				</div>
				<el-table v-loading="tableDataLoading" :data="tableData.records">
					<el-table-column prop="goodId" label="编号" fixed width="80"></el-table-column>
					<el-table-column fixed="left" prop="isRecommend" label="是否推荐">
						<template slot-scope="scope">
							<el-switch v-model="scope.row.isRecommend" v-if="scope.row.status==1"
								@change="changeTj(scope.row.isRecommend,scope.row)" :active-value="1"
								:inactive-value="0" active-color="#13ce66" inactive-color="#ff4949">
							</el-switch></br>
							<span style="color: #13ce66;" v-if="scope.row.isRecommend==1">推荐</span>
							<span style="color: #ff4949;" v-else>不推荐</span>
						</template>
					</el-table-column>
					<el-table-column fixed="left" prop="isTop" label="是否置顶">
						<template slot-scope="scope">
							<el-switch v-model="scope.row.isTop" v-if="scope.row.status==1"
								@change="changeZd(scope.row.isTop,scope.row)" :active-value="1" :inactive-value="0"
								active-color="#13ce66" inactive-color="#ff4949">
							</el-switch></br>
							<span style="color: #13ce66;" v-if="scope.row.isTop==1">是</span>
							<span style="color: #ff4949;" v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column label="用户昵称" prop="realName">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row)">{{
									scope.row.userName ? scope.row.userName : '未绑定'
								}}</span>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="goodStatus" label="是否是回收商品">
						<template slot-scope="scope">
							<span style="color: green;" v-if="scope.row.goodStatus==1">是</span>
							<span style="color: green;" v-else>否</span>
						</template>
					</el-table-column> -->
					<el-table-column prop="label" label="商品类型"></el-table-column>
					<el-table-column prop="firstTypeName" label="一级商品分类"></el-table-column>
					<el-table-column prop="typeName" label="二级商品分类"></el-table-column>
					<el-table-column prop="brandName" label="品牌名称">
					</el-table-column>
					<el-table-column prop="degreeName" label="新旧程度">
					</el-table-column>
					<!-- <el-table-column prop="goodName" label="商品名称" width="200"></el-table-column> -->
					<el-table-column prop="goodTitle" label="商品描述" width="200" fixed></el-table-column>
					<el-table-column prop="coverImg" label="封面图" width="150">
						<template slot-scope="scope">
							<div style="display:flex;flex-wrap: wrap;">

								<div style="margin: 2px;" v-if="scope.row.coverImg">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="scope.row.coverImg" alt=""
											slot="reference">
										<img style="width: 300px; height: 300px" :src="scope.row.coverImg" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="descImg" label="描述图" width="200">
						<template slot-scope="scope">
							<div style="display:flex;flex-wrap: wrap;" v-if=" scope.row.descImg">
								<div style="margin: 2px;" v-for="(item,index) in scope.row.descImg.split(',')"
									:key="index">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
										<img style="width: 300px; height: 300px" :src="item" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="视频地址" prop="videos" width="160">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" v-if="scope.row.videos" style="margin: 5px;"
								@click="playVideo(scope.row.videos)">播放视频
							</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="stock" label="库存" width="180">
						<template slot-scope="scope">
							<span>{{scope.row.inventory}}</span>
							<div style="position: relative;display: inline-block;">
								<el-input style="width: 160px;" :disabled="scope.row.isStock!=2"
									@keydown.enter.native="kcselect(scope.row,scope.row.stock)" clearable
									placeholder="请输入修改库存" v-model="scope.row.stock" type="number" :min="0">
								</el-input>
								<span @click="kcselect(scope.row,scope.row.stock)"
									style="position: absolute;right: 18px;top:8px;">
									<icon-svg name="bianji" class="site-sidebar__menu-icon"></icon-svg>
								</span>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="province" label="省" width="100"></el-table-column>
					<el-table-column prop="city" label="市" width="100"></el-table-column>
					<el-table-column prop="district" label="区" width="100"></el-table-column>
					<el-table-column prop="address" label="详细地址" width="200"></el-table-column>
					<el-table-column prop="lng" label="经度" width="200"></el-table-column>
					<el-table-column prop="lat" label="纬度" width="200"></el-table-column>
					<el-table-column prop="goodPrice" label="标价" width="200">
					</el-table-column>
					<el-table-column prop="stock" label="库存" width="200">
					</el-table-column>
					<el-table-column prop="delivery" label="是否包邮" width="200">
						<template slot-scope="scope">
							<span style="color: green;" v-if="scope.row.delivery==2">自取</span>
							<span style="color: green;" v-else-if="scope.row.delivery==1">是</span>
							<span style="color: green;" v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column prop="freeMoney" label="邮费">
						<template slot-scope="scope">
							<span style="color: green;">{{scope.row.freeMoney?scope.row.freeMoney:0}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="outStock" label="销量">
					</el-table-column>
					<el-table-column prop="browseCount" label="浏览量">
					</el-table-column>
					<el-table-column prop="needCount" label="想要人数量">
					</el-table-column>
					<el-table-column prop="remark" label="审核理由" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.remark?scope.row.remark:'暂无'}}</span>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="banRemark" label="封禁原因" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.banRemark?scope.row.banRemark:'暂无'}}</span>
						</template>
					</el-table-column> -->
					<el-table-column prop="topStartTime" label="置顶开始时间" width="160"></el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
					<el-table-column fixed="right" prop="isStock" label="是否有库存" width="50">
						<template slot-scope="scope">
							<span style="color: #13ce66;" v-if="scope.row.isStock==2">是</span>
							<span style="color: #ff4949;" v-else-if="scope.row.isStock==1">否</span>
						</template>
					</el-table-column>
					<el-table-column fixed="right" prop="isEnable" label="是否上架">
						<template slot-scope="scope">
							<el-switch v-model="scope.row.isEnable" @change="change2(scope.row)"
								:active-value="openValue" :inactive-value="closeValue" active-color="#13ce66"
								inactive-color="#ff4949">
							</el-switch>
						</template>
					</el-table-column>
					<el-table-column fixed="right" prop="status" label="状态">
						<template slot-scope="scope">
							<span style="color: green;" v-if="scope.row.status==0">待审核</span>
							<span style="color: green;" v-if="scope.row.status==1">审核通过</span>
							<span style="color: red;" v-if="scope.row.status==2">审核未通过</span>
							<span style="color: red;" v-if="scope.row.status==3">已售空</span>
							<span style="color: red;" v-if="scope.row.status==4">已封禁</span>
						</template>
					</el-table-column>
					<el-table-column fixed="right" label="操作" width="160">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" :disabled="!isAuth('shopManage:updata')"
								@click="updateShop(scope.row)" style="margin: 3px;">修改</el-button>
							<el-button size="mini" type="danger" v-if="scope.row.status==1" plain
								:disabled="!isAuth('shopManage:ban')" @click="updateBans(scope.row)"
								style="margin: 3px;">封禁</el-button>
							<el-button size="mini" type="warning" v-if="scope.row.status==0"
								:disabled="!isAuth('shopManage:examine')" @click="updateExamine(scope.row)"
								style="margin: 3px;">审核</el-button>
							<el-button size="mini" type="danger" plain v-if="scope.row.status==4"
								:disabled="!isAuth('shopManage:ban')" @click="jiejinBtn(scope.row)" plain
								style="margin: 3px;">解禁</el-button>
							<el-button size="mini" type="danger" :disabled="!isAuth('shopManage:delete')"
								@click="shopdelete(scope.row)">删除
							</el-button>
							<el-button size="mini" type="warning"   @click="liuyanBtn(scope.row)"
								style="margin: 3px;">留言列表</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
						:page-sizes="[5, 10, 15, 20]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="tableData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
		</el-tabs>
		<el-dialog :title="titles" :visible.sync="dialogVisible" width="80%" center>
			<el-form label-width="auto" ref="form" :model="shopInfo">
				<el-form-item label="发布用户" :label-width="formLabelWidth">
					<el-input v-model="userName" placeholder="请选择发布用户" style="width: 60%;" @focus="select3"></el-input>
				</el-form-item>
				
				
				
				<el-form-item label="商品类型" :label-width="formLabelWidth">
					<el-select v-model="shopInfo.labelId" placeholder="请选择" @change="select2" style="width: 60%;">
						<el-option v-for="item in labelList" :key="item.labelId" :label="item.label"
							:value="item.labelId">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="一级商品分类" :label-width="formLabelWidth" v-if="shopInfo.goodStatus===0">
					<el-select v-model="shopInfo.YtypeId" placeholder="请选择" @change="select7"
						:disabled="shopInfo.labelId==''" style="width: 60%;">
						<el-option v-for="item in YtypeList" :key="item.typeId" :label="item.typeName"
							:value="item.typeId">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="二级商品分类" :label-width="formLabelWidth" v-if="shopInfo.goodStatus===0">
					<el-select v-model="shopInfo.typeId" placeholder="请选择" :disabled="shopInfo.YtypeId==''"
						style="width: 60%;">
						<el-option v-for="item in typeList" :key="item.typeId" :label="item.typeName"
							:value="item.typeId" style="width: 60%;">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="品牌" :label-width="formLabelWidth">
					<el-select v-model="shopInfo.brandId" placeholder="请选择" @change="select4"
						:disabled="shopInfo.labelId==''" style="width: 60%;">
						<el-option v-for="item in brandList" :key="item.id" :label="item.brandName" :value="item.id">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="品牌商品" :label-width="formLabelWidth">
					<el-select v-model="shopInfo.recoveryId" placeholder="请选择" @change="select5(1)"
						:disabled="shopInfo.brandId==''" style="width: 60%;">
						<el-option v-for="item in recoveryList" :key="item.id" :label="item.name" :value="item.id">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="新旧程度" :label-width="formLabelWidth">
					<el-select v-model="shopInfo.degreeId" placeholder="请选择" :disabled="shopInfo.recoveryId==''"
						style="width: 60%;">
						<el-option v-for="item in degreeList" :key="item.id" :label="item.degreeName" :value="item.id">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item label="规格选项" :label-width="formLabelWidth" v-if="ggrkIndex==1">
					<div :key="index" v-for="(item,index) in skuList" v-if="shopInfo.recoveryId!=''">
						<el-tag type="success">
							{{item.attributeName}}
						</el-tag>：
						<span v-if="item.typeStatus==1">
							<el-checkbox-group v-model="dataJsonVel[index].skuId1" size="mini"
								style="display: inline-block;">
								<el-checkbox border v-for="(ite,ind) in item.attributes" :key="ind" :label="ite"
									@change="select8(item,ite)">{{ite.attName}}</el-checkbox>
							</el-checkbox-group>
						</span>
						<span v-else>
							<el-radio-group v-model="dataJsonVel[index].skuId2" size="mini"
								style="display: inline-block;" @change="select9(item)">
								<el-radio border v-for="(ite,ind) in item.attributes" :key="ind"
									:label="ite">{{ite.attName}}</el-radio>
							</el-radio-group>
						</span>
					</div>
					<!-- <div>
						<el-button type="primary" v-if="skuList.length!=0" @click="shengcheng()">生成属性</el-button>
					</div> -->
				</el-form-item>
				<el-form-item label="商品属性" :label-width="formLabelWidth" v-if="ggrkIndex==2 &&guigeXqData.length!=0">
					<div :key="index" v-for="(item,index) in guigeXqData">
						<el-tag type="success">
							{{item.attributeName}}
						</el-tag>：
						<span v-for="(ite,ind) in item.attributes" :key="ind" style="margin: 0px 5px;">
							<el-tag type="primary">
								{{ite.attName}}
							</el-tag>
						</span>
					</div>
				</el-form-item>
				
				<el-form-item label="商品描述" :label-width="formLabelWidth">
					<el-input type="textarea" :rows="3" placeholder="请输入商品描述" v-model="shopInfo.goodTitle"
						style="width: 60%;">
					</el-input>
				</el-form-item>
				<el-form-item label="封面图" :label-width="formLabelWidth">
					<el-upload class="avatar-uploader" :action="this.$http.adornUrlUp('alioss/upload')" accept="image/png, image/jpeg, image/jpg, image/gif, image/JPG, image/JPEG, image/PNG, image/GIF, image/bmp"
						:show-file-list="false" :on-success="handleAvatarSuccess">
						<img v-if="shopInfo.coverImg" :src="shopInfo.coverImg" class="avatar">
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</el-form-item>
				<el-form-item label="描述图" :label-width="formLabelWidth">
					<div style="display:flex;flex-wrap: wrap;">
						<div class="imgs" v-for="(item,index) in descImg" :key="index">
							<img width="100%" style="border-radius: 6px;" class="images" height="100%" :src="item"
								alt="">
							<span class="dels">
								<i class="el-icon-delete" @click="dels(index)"></i>
							</span>
						</div>
						<div class="imgs" style="width: 50%;">
							<el-upload :action="$http.adornUrlUp('alioss/upload')" list-type="picture-card" accept="image/png, image/jpeg, image/jpg, image/gif, image/JPG, image/JPEG, image/PNG, image/GIF, image/bmp"
								:show-file-list="false" :on-success="handleRemove" :on-progress="onprogress">
								<el-progress v-if="percentage>0 && percentage<100" type="circle"
									:percentage="percentage">
								</el-progress>
								<i v-else class="el-icon-plus"></i>
							</el-upload>
						</div>
					</div>
				</el-form-item>
				<el-form-item label="视频" :label-width="formLabelWidth">
					<div style="display: inline-block;">
						<el-upload class="upload-demo" v-model="shopInfo.videos"
							:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
							:on-success="videoSuccess1" :before-upload="beforeVideoUpload"
							:on-progress="handlePreviewV">
							<el-button size="small" type="primary" v-loading="tableDataLoading5">点击上传</el-button>
							<el-input v-if="shopInfo.videos" v-model="shopInfo.videos" style="width:300px;">
							</el-input>
						</el-upload>
					</div>
				</el-form-item>
				<el-form-item label="精选推荐" :label-width="formLabelWidth">
					<el-radio-group v-model="shopInfo.isRecommend">
						<el-radio :label="1">是</el-radio>
						<el-radio :label="0">否</el-radio>
					</el-radio-group>
				</el-form-item>

				<!-- <el-form-item label="发货方式" :label-width="formLabelWidth" @change="select6">
					<el-radio-group v-model="shopInfo.delivery"> isFreeMail
						<el-radio :label="1">包邮</el-radio>
						<el-radio :label="0">邮寄</el-radio>
						<el-radio :label="2">自取</el-radio>
					</el-radio-group>
				</el-form-item> -->
				<el-form-item label="是否包邮" :label-width="formLabelWidth" @change="select6">
					<el-radio-group v-model="shopInfo.delivery">
						<el-radio :label="1">是</el-radio>
						<el-radio :label="0">否</el-radio>
						<el-radio :label="2">自取</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-form-item label="邮费" :label-width="formLabelWidth" v-if="shopInfo.delivery==0">
					<el-input v-model="shopInfo.freeMoney" type="number" :min="1" placeholder="请输入邮费" style="width: 60%;"></el-input>
				</el-form-item>
				<el-form-item label="是否有库存" :label-width="formLabelWidth">
					<el-radio-group v-model="shopInfo.isStock" @change="isStockBtn()">
						<el-radio :label="2">是</el-radio>
						<el-radio :label="1">否</el-radio>
					</el-radio-group>
				</el-form-item>
				<el-form-item label="库存" :label-width="formLabelWidth">
					<el-input v-model="shopInfo.stock" placeholder="请输入库存" type="number" :min="0" style="width: 60%;"></el-input>
				</el-form-item>
				<el-form-item label="标价" :label-width="formLabelWidth">
					<el-input v-model="shopInfo.goodPrice" placeholder="请输入标价" type="number" :min="0" style="width: 60%;"></el-input>
				</el-form-item>
				<el-form-item label="地址" :label-width="formLabelWidth">
					<el-cascader size="large" :options="options" ref="cascaderAddr" v-model="storeAddress"
						style="width: 60%;" :placeholder="citysss" @change="handleChange">
					</el-cascader>
				</el-form-item>
				<el-form-item label="详细地址" :label-width="formLabelWidth">
					<el-input @keydown.enter.native="selects" type="text" placeholder="请输入详细地址" style="width: 60%;"
						v-model="shopInfo.address">
					</el-input>
					<el-button type="primary" @click="selects()">获取经纬度</el-button>
				</el-form-item>
				<el-form-item label="经度" :label-width="formLabelWidth">
					<el-input :disabled="true" v-model="shopInfo.lng" placeholder="请选择经度"
						style="width: 60%;"></el-input>
				</el-form-item>
				<el-form-item label="纬度" :label-width="formLabelWidth">
					<el-input :disabled="true" v-model="shopInfo.lat" placeholder="请选择纬度"
						style="width: 60%;"></el-input>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<div class="map" id="maps" style="width: 100%;height: 500px;">
				</div>
				<el-button @click="dialogVisible = false">取 消</el-button>
				<el-button type="primary" @click="uploudShop()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="封禁" :visible.sync="dialogVisibleBan" width="50%" center>
			<el-form ref="form" label-width="80px">
				<el-form-item label="封禁理由">
					<el-input v-model="banRemark" type="textarea" :rows="3" placeholder="请输入封禁理由"></el-input>
				</el-form-item>

			</el-form>
			<span slot="footer" class="dialog-footer">
				<el-button @click="dialogVisibleBan = false">取 消</el-button>
				<el-button type="primary" @click="updateBan()">确 定</el-button>
			</span>
		</el-dialog>
		<el-dialog title="审核" :visible.sync="dialogVisibleExa" width="50%" center>
			<el-form ref="form" label-width="80px">
				<el-form-item label="审核">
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
		<!-- 用户列表 -->
		<el-dialog title="用户列表" :visible.sync="dialogFormVisible3" center width="70%">
			<div style="margin:2% 0;display: inline-block;">
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入手机号"
					v-model="phone1"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入昵称"
					v-model="nickName2"></el-input>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclick">
					查询
				</el-button>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclose">
					重置
				</el-button>
			</div>
			<el-table width="780px" v-loading="tableDataLoading4" :data="userIds.records">
				<el-table-column prop="userId" width="80" label="编号">
				</el-table-column>
				<el-table-column prop="nickName" label="昵称">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.userName ? scope.row.userName : '未设置'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号">
					<template slot-scope="scope">
						<span>{{scope.row.phone ? scope.row.phone : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" width="220" label="创建时间">
				</el-table-column>
				<el-table-column label="操作" fixed='right' width="120">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="confirm(scope.row)">确定
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
					:page-sizes="[5, 10, 15, 20]" :page-size="limitU" :current-page="pageU"
					layout="total,sizes, prev, pager, next,jumper" :total="userIds.total">
				</el-pagination>
			</div>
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
		<!-- 留言列表 -->
		<el-dialog title="留言列表" :visible.sync="dialogFormVisibleLy" center width="70%">
			<div style="margin:2% 0;display: inline-block;">
				
				<span>昵称</span>
				<el-input style="width: 150px;" @keydown.enter.native="liuyanclick" clearable placeholder="请输入昵称"
					v-model="nickName2"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				<span>内容</span>
				<el-input style="width: 150px;" @keydown.enter.native="liuyanclick" clearable placeholder="请输入内容"
					v-model="phone1"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="liuyanclick">
					查询
				</el-button>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="liuyanclose">
					重置
				</el-button>
			</div>
			<!-- <el-button size="mini" type="primary" @click="confirmAdd()" :disabled="!isAuth('shopManage:add')">添加
			</el-button> -->
			<el-table width="780px" v-loading="tableDataLoading4" :data="userIds.records">
				<el-table-column prop="messageId" width="80" label="编号">
				</el-table-column>
				<el-table-column prop="nickName" label="昵称" width="160">
					<template slot-scope="scope">
						<span style="color: #f56c6c;cursor: pointer;" @click="updates(scope.row)">{{scope.row.userName ? scope.row.userName : '未设置'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="title" label="用户头像" width="150">
					<template slot-scope="scope">
						<div v-if="scope.row.avatar == null || scope.row.avatar == ''">
							暂无图片
						</div>
						<div v-else>
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px" :src="scope.row.avatar" alt=""
									slot="reference">
								<img style="width: 200px; height: 200px" :src="scope.row.avatar" alt="">
							</el-popover>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="messageContent" label="内容">
				</el-table-column>
				<el-table-column prop="createTime" width="220" label="创建时间">
				</el-table-column>
				<el-table-column label="操作" fixed='right' width="120">
					<template slot-scope="scope">
						<!-- <el-button style='margin:5px;' size="mini" type="primary" @click="confirmAdd(scope.row)" :disabled="!isAuth('shopManage:updata')">修改
						</el-button> -->
						<el-button size="mini" type="primary" plain @click="talkAboutEr(scope.row)"
							style="margin: 5px;">回复列表
						</el-button>
						<el-button style="margin: 5px;" size="mini" type="danger" icon="document" :disabled="!isAuth('shopManage:delete')" @click="confirmDel(scope.row)">
							删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeyl" @current-change="handleCurrentChangeyl"
					:page-sizes="[5, 10, 15, 20]" :page-size="limitU" :current-page="pageU"
					layout="total,sizes, prev, pager, next,jumper" :total="userIds.total">
				</el-pagination>
			</div>
		</el-dialog>
		<el-dialog title="留言" :visible.sync="dialogVisibleLy" width="50%" center>
			<el-form ref="form" label-width="80px">
				
				<el-form-item label="留言内容">
					<el-input v-model="messageContent" type="textarea" :rows="3" placeholder="请输入留言内容"></el-input>
				</el-form-item>
		
			</el-form>
			<span slot="footer" class="dialog-footer">
				<el-button @click="dialogVisibleLy = false">取 消</el-button>
				<el-button type="primary" @click="updateExamines()">确 定</el-button>
			</span>
		</el-dialog>
		<!-- 回复列表 -->
		<el-dialog title="回复列表" :visible.sync="dialogFormVisibleHf" center width="80%">
			<el-table v-loading="tableDataLoadingHf" :data="pinglunDataHf.records">
				<el-table-column fixed prop="messageId" label="编号" width="80"></el-table-column>
				<el-table-column prop="userName" label="回复用户" width="100">
					<template slot-scope="scope">
						<span style="color: #4f9dec;cursor: pointer;"
							@click="updates(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="avatar" label="用户头像" width="100">
					<template slot-scope="scope">
						<img v-if="scope.row.avatar" :src="scope.row.avatar" alt="" width="60px"
							height="60">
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
						<img v-if="scope.row.byAvatar" :src="scope.row.byAvatar" alt="" width="60px"
							height="60">
					</template>
				</el-table-column>
				<el-table-column prop="messageContent" label="回复内容">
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
	</div>
</template>

<script>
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
import { number } from 'echarts';
	var map;
	export default {
		data() {
			return {
				formLabelWidth: '200px',
				openValue: 1,
				closeValue: 0,
				storeAddress: [],
				options: regionData,
				percentage: 0,
				fileList: [],
				remark: '',
				dialogVisible: false,
				userNameT: '',
				phoneT: '',
				shopNameT: '',
				cityT: '',
				phone: '',
				limit: 10,
				page: 1,
				activeName: 'first',
				tableDataLoading: true,
				tableData: [],
				id: '',
				// 1待审核 2审核通过 3审核未通过 4已下架
				statusList: [{
						label: '全部',
						value: ''
					},
					{
						label: '待审核',
						value: 0
					},
					{
						label: '审核通过',
						value: 1
					},
					{
						label: '审核未通过',
						value: 2
					},
					{
						label: '已售空',
						value: 3
					},
					{
						label: '已封禁',
						value: 4
					},
				],
				statusT: '', //状态 1待审核 2审核通过 3审核未通过 4已封禁
				shopInfo: {
					goodId: '', //商品id
					goodName: '', //商品名称
					labelId: '', //商品类型Id
					userId: '', //用户id
					goodTitle: '', //商品描述
					coverImg: '', //封面图
					descImg: [], //描述图
					lng: '', //经度
					lat: '', //纬度
					province: '', //省
					city: '', //市
					district: '', //区
					address: '', //详细地址
					goodPrice: '', //标价,
					stock: '', //库存
					outStock: '', //销量
					browseCount: '', //浏览量
					dataJson: [], //商品规格
					status: '', //状态 0待审核 1审核通过 2审核未通过 3已售空 4已封禁
					isEnable: '', //上下架状态 0下架 1上架
					isFreeMail: '', //是否包邮 0否 1是
					delivery: '', //
					needCount: '', //统计有多少人想要这件商品
					taskId: '', //任务表id
					isRecommend: '', //精选推荐：0不推荐  1推荐
					skuId: '', //商品规格id
					brandId: '', //品牌id
					recoveryId: '', //品牌商品id
					goodStatus: '', //是否回收商品：1是  0否
					degreeId: '', //新旧程度表id
					YtypeId: '', //一级商品分类id
					typeId: '', //二级商品分类id
					freeMoney: '', //邮费
					skuList: [],
					videos: '',
					isStock:2,

				}, //店铺信息
				inputVisible: false,
				inputValue: '',
				citysss: '选择省市区',
				dialogVisibleBan: false,
				banRemark: '',
				shopId: '',
				remarks: '', //审核原因
				dialogVisibleExa: false,
				res: 2, //审核类型
				// 商品数据
				goodId: '', //商品id
				goodName: '', //商品名称
				labelId: '', //商品类型Id
				userId: '', //用户id
				goodTitle: '', //商品描述
				coverImg: '', //封面图
				descImg: [], //描述图
				lng: '', //经度
				lat: '', //纬度
				province: '', //省
				city: '', //市
				district: '', //区
				address: '', //详细地址
				goodPrice: '', //标价,
				stock: '', //库存
				outStock: '', //销量
				browseCount: '', //浏览量
				dataJson: [], //商品规格
				status: '', //状态 0待审核 1审核通过 2审核未通过 3已售空 4已封禁
				isEnable: '', //上下架状态 0下架 1上架
				isFreeMail: '', //是否包邮 0否 1是
				delivery: '',
				needCount: '', //统计有多少人想要这件商品
				taskId: '', //任务表id
				isRecommend: '', //精选推荐：0不推荐  1推荐
				skuId: '', //商品规格id
				brandId: '', //品牌id
				goodStatus: '', //是否回收商品：1是  0否
				degreeId: '', //新旧程度表id
				YtypeId: '', //一级商品分类id
				typeId: '', //二级商品分类id
				freeMoney: '', //邮费
				recoveryId: '', //品牌商品id

				titles: '添加',
				labelList: [], //商品类型
				YtypeList: [], //一级商品分类
				typeList: [], //二级商品分类
				brandList: [], //品牌
				recoveryList: [], //品牌商品
				degreeList: [], //新旧程度
				skuList: [], //商品规格
				dataJsonList: [], //规格值列表

				dataJsonVel: [{
						skuId1: [],
						skuId2: ''
					}, {
						skuId1: [],
						skuId2: ''
					}, {
						skuId1: [],
						skuId2: ''
					}, {
						skuId1: [],
						skuId2: ''
					},
					{
						skuId1: [],
						skuId2: ''
					}, {
						skuId1: [],
						skuId2: ''
					}, {
						skuId1: [],
						skuId2: ''
					}, {
						skuId1: [],
						skuId2: ''
					},
					{
						skuId1: [],
						skuId2: ''
					}, {
						skuId1: [],
						skuId2: ''
					}, {
						skuId1: [],
						skuId2: ''
					}, {
						skuId1: [],
						skuId2: ''
					},
					{
						skuId1: [],
						skuId2: ''
					}
				], //商品规格
				skuIdList: [],
				userName: '',

				dialogFormVisible3: false,
				tableDataLoading4: false,
				phone1: '',
				nickName2: '',
				limitU: 10,
				pageU: 1,
				userIds: {},
				nickName1: '',
				userIdss: '',
				guangaoData: {},
				isRecoveryT: 0,
				isType: 1,
				goodStatusT: 1,
				labelIdT: '',
				isRecommendT: '',
				isEnableT: '',
				YtypeIdT: '',
				typeIdT: '',
				recoveryIdT: '',
				goodStatusList: [{
						label: '全部',
						value: ''
					},
					{
						label: '是',
						value: 1
					},
					{
						label: '否',
						value: 0
					},

				],
				isEnableList: [{
						label: '全部',
						value: ''
					},
					{
						label: '上架',
						value: 1
					},
					{
						label: '下架',
						value: 0
					},
				],
				guigeXqData: [], //规格详情
				tableDateUrl: false,
				videoUrls: '',
				tableDataLoading5: false,
				videos: '',
				ggrkIndex: 1,
				dialogFormVisibleLy:false,
				dialogVisibleLy:false,
				messageContent:'',
				messageId:'',
				
				dialogFormVisibleHf:false,
				tableDataLoadingHf: false,
				pinglunDataHf: {},
				pageHf: 1,
				sizeHf: 10,
				parentId: 0,

			}
		},
		methods: {
			// 详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			//审核
			updateExamines() {
				if (this.res == 2 && !this.remarks) {
					this.$message({
						message: '请输入审核理由',
						type: 'warning'
					});
					return
				}
				let that = this
				that.$http({
					url: that.$http.adornUrl('admin/goods/authGoods'),
					method: 'get',
					params: that.$http.adornParams({
						'goodId': this.shopId,
						'status': this.res,
						'authRemark': this.remarks
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: that.res == 2 ? '审核通过' : '已拒绝',
							type: 'success'
						});
						that.dialogVisibleExa = false
						that.dataSelect()
					} else {
						this.$message.error(data.msg);
					}
				})
			},
			//打开审核弹窗
			updateExamine(row) {
				this.shopId = row.goodId
				this.remarks = ''
				this.res = 1
				this.dialogVisibleExa = true
			},
			//打开封禁店铺弹窗
			updateBans(row) {
				this.shopId = row.goodId
				this.banRemark = ''
				this.dialogVisibleBan = true

			},
			//封禁店铺
			updateBan() {
				if (!this.banRemark) {
					this.$message({
						message: '请输入封禁理由',
						type: 'warning'
					});
					return
				}
				let that = this
				that.$confirm('确定封禁该商品吗？', '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					that.$http({
						url: that.$http.adornUrl('admin/goods/banGoods'),
						method: 'get',
						params: that.$http.adornParams({
							'goodId': that.shopId,
							'authRemark': that.banRemark
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							that.$message({
								message: '操作成功',
								type: 'success'
							});
							that.dialogVisibleBan = false
							that.dataSelect()
						} else {
							that.$message.error(data.msg);
						}
					})
				}).catch(() => {
					that.$message({
						type: 'info',
						message: '已取消'
					});
				});
			},
			//修改商品
			uploudShop() {
				var skuLists = []
				if (this.skuIdList.length > 0) {
					for (var i in this.skuIdList) {
						var datas = {
							skuId: '',
							skuValue: []
						}
						skuLists.push(datas)
						skuLists[i].skuId = this.skuIdList[i].id
						skuLists[i].skuValue = []
						if (this.skuIdList[i].typeStatus == 1) {
							for (var j in this.dataJsonVel[i].skuId1) {
								if (this.skuIdList[i].id == Number(this.dataJsonVel[i].skuId1[j].specId)) {
									skuLists[i].skuValue.push(Number(this.dataJsonVel[i].skuId1[j].id))
								}
							}
						} else {
							skuLists[i].skuValue.push(Number(this.dataJsonVel[i].skuId2.id))
						}
						skuLists[i].skuValue = skuLists[i].skuValue.toString()
					}

				}
				console.log('this.skuIdList', this.skuIdList)
				console.log(skuLists)
				
				
				
				
				if(this.shopInfo.isStock==2){
					if (Number(this.shopInfo.stock)==0|| this.shopInfo.stock== ' '||  this.shopInfo.stock ==null) {
						this.$message({
							message: '请输入库存',
							type: 'warning'
						});
						return
					}
					if (Number(this.shopInfo.stock)<0) {
						this.$notify({
							message: '库存不能为负数',
							type: 'warning'
						});
						return
					}
				}else{
					if (Number(this.shopInfo.stock)<0) {
						this.$notify({
							message: '库存不能为负数',
							type: 'warning'
						});
						return
					}
				}
				if(this.shopInfo.delivery==0){
					if (Number(this.shopInfo.freeMoney)==0|| this.shopInfo.freeMoney== ' '||  this.shopInfo.freeMoney ==null) {
						this.$message({
							message: '请输入邮费',
							type: 'warning'
						});
						return
					}
					if (Number(this.shopInfo.freeMoney)<0) {
						this.$notify({
							message: '邮费不能为负数',
							type: 'warning'
						});
						return
					}
				}
				if (Number(this.shopInfo.goodPrice)==0|| this.shopInfo.goodPrice== ' '||  this.shopInfo.goodPrice ==null) {
					this.$notify({
						message: '请输入标价',
						type: 'warning'
					});
					return
				}
				if (Number(this.shopInfo.goodPrice)<0) {
					this.$notify({
						message: '标价不能为负数',
						type: 'warning'
					});
					return
				}
				
				// return
				// if (!this.shopInfo.shopName) {
				// 	this.$notify({
				// 		message: '请输入店铺名称',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (!this.shopInfo.businessData) {
				// 	this.$notify({
				// 		message: '请输入营业时间',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (!this.shopInfo.statTime) {
				// 	this.$notify({
				// 		message: '请选择每天开始营业时间',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (!this.shopInfo.entTime) {
				// 	this.$notify({
				// 		message: '请选择每天结束营业时间',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (this.shopInfo.shopLabel.length == 0) {
				// 	this.$notify({
				// 		message: '请输入店铺标签',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (!this.shopInfo.introduce) {
				// 	this.$notify({
				// 		message: '请输入店铺介绍',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (!this.shopInfo.shopTitleImg) {
				// 	this.$notify({
				// 		message: '请上传店铺主图',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (this.shopInfo.shopImg.length == 0) {
				// 	this.$notify({
				// 		message: '请上传店铺轮播图',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (!this.shopInfo.shopAddress) {
				// 	this.$notify({
				// 		message: '请选择店铺详细地址',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// let datas = JSON.parse(JSON.stringify(this.shopInfo))
				// datas.shopLabel = datas.shopLabel.join(',')
				
				// if(Number(this.shopInfo.stock)>0){
				// 	this.shopInfo.isStock = 2
				// }else{
				// 	this.shopInfo.isStock =1
				// }
				this.shopInfo.descImg = this.descImg.toString()
				this.shopInfo.skuList = skuLists
				this.$http({
					url: this.$http.adornUrl('admin/goods/saveGoods'),
					method: 'post',
					data: this.$http.adornData(this.shopInfo)
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success'
						});
						this.dialogVisible = false
						this.dataSelect()
					} else {
						this.$message.error(data.msg);
					}
				})
			},
			selects() {
				
				
				
				let that = this
				// this.address = this.province+ this.city+this.district+this.address
				var addr = that.shopInfo.province + that.shopInfo.city + that.shopInfo.district + that.shopInfo.address

				jsonp('https://apis.map.qq.com/ws/geocoder/v1/?address=' + addr +
					'&key=ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75&get_poi=1&output=jsonp', {
						myCustomUrlParam: 'veryNice'
					}).then(response => {
					// handle success
					console.log('response', response)
					that.shopInfo.lng = response.result.location.lng; // 经度
					that.shopInfo.lat = response.result.location.lat; // 纬度
					// that.address = response.result.title
					console.log(that.shopInfo.lat, '1111111')
					that.setMap()
				}).catch(error => {
					// handle error
				}).then(() => {
					// always executed
				});
			},
			//初始化地图
			setMap() {
				let that = this
				//设置地图中心点 
				if(that.shopInfo.lat==''||that.shopInfo.lat==null||that.shopInfo.lng==''||that.shopInfo.lng==null){
					var myLatlng = new qq.maps.LatLng(that.lat, that.lng);
				}else{
					var myLatlng = new qq.maps.LatLng(that.shopInfo.lat, that.shopInfo.lng);
				}
				
				//定义map变量 调用 qq.maps.Map() 构造函数   获取地图显示容器
				var map = new qq.maps.Map(document.getElementById("maps"), {
					center: myLatlng, // 地图的中心地理坐标。
					zoom: 13, // 地图的中心地理坐标。
					mapTypeId: qq.maps.MapTypeId.ROADMAP //设置地图样式详情参见MapType
				});
				//给定位的位置添加图片标注
				var marker = new qq.maps.Marker({
					position: myLatlng,
					map: map
				});
				//添加监听事件
				qq.maps.event.addListener(map, 'click', function(event) {
					//获取点击的位置经纬度赋值给表单
					that.shopInfo.lat = event.latLng.lat
					that.shopInfo.lng = event.latLng.lng
					//给地图添加点击的点标注（只能添加一个）
					if (!marker) {
						marker = new qq.maps.Marker({
							position: event.latLng,
							map: map
						});
						return;
					}
					marker.setPosition(event.latLng);

					// 使用经纬度获取详细地址
					jsonp('https://apis.map.qq.com/ws/geocoder/v1/?location=' + event.latLng.getLat() + ',' + event
						.latLng
						.getLng() + '&key=ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75&get_poi=1&output=jsonp', {
							myCustomUrlParam: 'veryNice'
						}).then(response => {
						that.shopInfo.province = response.result.address_component.province //省
						that.shopInfo.city = response.result.address_component.city //市
						that.shopInfo.district = response.result.address_component.district //区
						that.shopInfo.shopAddress = response.result.formatted_addresses.recommend
						that.citysss = that.shopInfo.province + '/' + that.shopInfo.city + '/' + that
							.shopInfo.district
						console.log(that.citysss, '11111111')
					}).catch(error => {
						// handle error
					}).then(() => {
						// always executed
					});

				});
				this.dialogVisible = true
			},
			handleChange(value) {
				value = this.$refs['cascaderAddr'].currentLabels
				this.shopInfo.province = value[0]
				this.shopInfo.city = value[1]
				this.shopInfo.district = value[2]
				if (this.shopInfo.city == '市辖区') {
					this.shopInfo.city = this.shopInfo.province
				}
			},
			// 删除详情图
			dels(index) {
				this.descImg.splice(index, 1);
			},
			//上传详情图
			handleRemove(file) {
				this.descImg.push(file.data);
			},
			//上传进度条
			onprogress(event, file, fileList) {
				console.log('详情图上传进度', parseInt(event.percent))
				this.percentage = parseInt(event.percent)
			},
			//上传详情图
			handleAvatarSuccessimgs(e) {
				this.shopInfo.shopImg.push(e.data)
			},
			//上传店铺主图
			handleAvatarSuccess(e) {
				this.shopInfo.coverImg = e.data
			},
			//删除标签
			handleClose(index) {
				this.shopInfo.shopLabel.splice(index, 1);
			},
			videoSuccess1(file) {
				console.log(file)
				this.shopInfo.videos = file.data;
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
			//点击添加显示输入框
			showInput() {
				this.inputVisible = true;
				this.$nextTick(_ => {
					this.$refs.saveTagInput.$refs.input.focus();
				});
			},
			//确认标签
			handleInputConfirm() {
				let inputValue = this.inputValue;
				if (inputValue) {
					this.shopInfo.shopLabel.push(inputValue)
				}
				this.inputVisible = false;
				this.inputValue = '';
			},
			//储存店铺信息显示修改店铺弹窗
			updateShop(row) {
				if (row) {
					this.titles = '修改'
					if (row.descImg) {
						this.descImg = row.descImg.split(',')
					} else {
						this.descImg = []
					}
					this.shopInfo = {
						goodId: row.goodId, //商品id
						goodName: row.goodName, //商品名称
						labelId: row.labelId, //商品类型Id
						userId: row.userId, //用户id
						goodTitle: row.goodTitle, //商品描述
						coverImg: row.coverImg, //封面图
						descImg: row.descImg, //描述图
						lng: row.lng, //经度
						lat: row.lat, //纬度
						province: row.province, //省
						city: row.city, //市
						district: row.district, //区
						address: row.address, //详细地址
						goodPrice: row.goodPrice, //标价,
						stock: row.stock, //库存
						outStock: row.outStock, //销量
						browseCount: row.browseCount, //浏览量
						// dataJson:row.dataJson.split(','),//商品规格
						status: row.status, //状态 0待审核 1审核通过 2审核未通过 3已售空 4已封禁
						isEnable: row.isEnable, //上下架状态 0下架 1上架
						isFreeMail: row.isFreeMail, //是否包邮 0否 1是
						delivery: row.delivery,
						needCount: row.needCount, //统计有多少人想要这件商品
						taskId: row.taskId, //任务表id
						isRecommend: row.isRecommend, //精选推荐：0不推荐  1推荐
						skuId: row.skuId, //商品规格id
						brandId: Number(row.brandId), //品牌id
						recoveryId: row.recoveryId, //品牌商品id
						goodStatus: row.goodStatus, //是否回收商品：1是  0否
						degreeId: row.degreeId, //新旧程度表id
						YtypeId: row.firstTypeId, //一级商品分类id
						typeId: row.typeId, //二级商品分类id
						freeMoney: row.freeMoney, //邮费
						videos: row.videos,
						isStock:row.isStock,
						// skuList:row.skuList.split(','),
					}
					this.userName = row.userName
					this.skuList = []
					this.skuIdList = []
					this.dataJsonVel = [{
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						},
						{
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						},
						{
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}
					]
					if(this.shopInfo.province){
						this.storeAddress = [this.shopInfo.province, this.shopInfo.province, this.shopInfo.district]
						this.citysss = this.shopInfo.province + '/' + this.shopInfo.province + '/' + this.shopInfo.district
					}else{
						this.storeAddress = []
						this.citysss = '选择省市区'
					}
					if (this.shopInfo.lat == '' || this.shopInfo.lng == ''||this.shopInfo.lat == null || this.shopInfo.lng == null) {
						let data = {
							key: "ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75", //申请的密钥
							output: "jsonp",
						};
						let url = "https://apis.map.qq.com/ws/location/v1/ip"
						this.$jsonp(url, data).then(res => {
							console.log('获取Ip定位成功----', res.result.location)
							this.lng = res.result.location.lng
							this.lat = res.result.location.lat
							this.setMap()
					
						}).catch(err => {
							this.$toast('获取Ip定位失败--', err.message)
						})
					}else{
						this.setMap()
					}
					this.select1()
					this.guigeXqSelect()
					
				} else {
					this.titles = '添加'
					this.shopInfo = {
						goodId: '', //商品id
						goodName: '', //商品名称
						labelId: '', //商品类型Id
						userId: '', //用户id
						goodTitle: '', //商品描述
						coverImg: '', //封面图
						descImg: [], //描述图
						lng: '', //经度
						lat: '', //纬度
						province: '', //省
						city: '', //市
						district: '', //区
						address: '', //详细地址
						goodPrice: '', //标价,
						stock: '', //库存
						outStock: '', //销量
						browseCount: '', //浏览量
						dataJson: [], //商品规格
						status: '', //状态 0待审核 1审核通过 2审核未通过 3已售空 4已封禁
						isEnable: '', //上下架状态 0下架 1上架
						isFreeMail: '', //是否包邮 0否 1是
						delivery: '',
						needCount: '', //统计有多少人想要这件商品
						taskId: '', //任务表id
						isRecommend: '', //精选推荐：0不推荐  1推荐
						skuId: '', //商品规格id
						brandId: '', //品牌id
						recoveryId: '', //品牌商品id
						goodStatus: 0, //是否回收商品：1是  0否
						degreeId: '', //新旧程度表id
						YtypeId: '', //一级商品分类id
						typeId: '', //二级商品分类id
						freeMoney: '', //邮费
						skuList: [],
						videos: '',
						isStock:2,
					}
					this.descImg = []
					this.userName = ''
					this.skuList = []
					this.skuIdList = []
					this.storeAddress = []
					this.citysss = '选择省市区'
					if (this.shopInfo.lat == '' || this.shopInfo.lng == '') {
						let data = {
							key: "ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75", //申请的密钥
							output: "jsonp",
						};
						let url = "https://apis.map.qq.com/ws/location/v1/ip"
						this.$jsonp(url, data).then(res => {
							console.log('获取Ip定位成功----', res.result.location)
							this.lng = res.result.location.lng
							this.lat = res.result.location.lat
							this.setMap()

						}).catch(err => {
							this.$toast('获取Ip定位失败--', err.message)
						})
					}
					this.dataJsonVel = [{
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						},
						{
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						},
						{
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}, {
							skuId1: [],
							skuId2: ''
						}
					]
					this.select1()
				}
			},
			//分页
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},

			//重置
			cleans() {
				this.page = 1
				this.limit = 10
				this.userNameT = ''
				this.phoneT = ''
				this.shopNameT = ''
				this.cityT = ''
				this.statusT = ''
				this.goodStatusT = 1
				this.labelIdT = ''
				this.isRecommendT = ''
				this.isEnableT = ''
				this.YtypeIdT = ''
				this.typeIdT = ''
				this.recoveryIdT = ''
				this.dataSelect()
				this.guangaoSelect()
			},
			//查询
			select() {
				this.page = 1
				this.dataSelect()
			},
			// 列表商品类型筛选
			selectT1() {
				// 一级商品分类
				this.$http({ //YtypeId
					url: this.$http.adornUrl('admin/goodsType/getGoodsTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'parentId': 0,
						'labelId': this.labelIdT,

					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.YtypeList = data.data.records
					}
				})
				// 品牌
				// this.$http({
				// 	url: this.$http.adornUrl('admin/brand/getBrandList'),
				// 	method: 'get',
				// 	params: this.$http.adornParams({
				// 		'labelId': this.labelIdT,
				// 	})
				// }).then(({
				// 	data
				// }) => {
				// 	let returnData = data.data
				// 	this.brandList = returnData.records
				// })
				// 筛选列表
				this.YtypeIdT = ''
				this.typeIdT = ''
				// this.recoveryIdT = ''
				this.page = 1
				this.dataSelect()

			},
			// 列表 一级商品分类筛选
			selectT2() {
				this.$http({
					url: this.$http.adornUrl('admin/goodsType/getGoodsTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'parentId': this.YtypeIdT,

					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.typeList = data.data.records
					}
				})
			},
			//
			handleClick() {},
			// 获取店铺数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/goods/getAdminGoodsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userName': this.userNameT,
						// 'phone': this.phoneT,
						'goodTitle': this.shopNameT,
						'status': this.statusT,
						'city': this.cityT,
						'goodStatus': 0,
						'labelId': this.labelIdT,
						'isRecommend': this.isRecommendT,
						'isEnable': this.isEnableT,
						// 'YtypeId': this.YtypeIdT,
						'typeId': this.typeIdT,
						'brandName': this.recoveryIdT,



					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData
				})
			},
			// 是否启用
			change2(row) {
				this.$http({
					url: this.$http.adornUrl('admin/goods/updateStatus'),
					method: 'get',
					params: this.$http.adornParams({
						// data: this.$http.adornData({
						'goodId': row.goodId,
						'isEnable': row.isEnable,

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
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}
				})
			},
			// 是否推荐
			changeTj(val, row) {
				this.$http({
					url: this.$http.adornUrl('admin/goods/saveGoods'),
					method: 'post',
					data: this.$http.adornData({
						// data: this.$http.adornData({
						'goodId': row.goodId,
						'isRecommend': row.isRecommend,
						'isStock':row.isStock,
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
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}
				})
			},
			// 是否置顶
			changeZd(val, row) {
				this.$http({
					url: this.$http.adornUrl('admin/goods/adminIsTopGoods'),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'goodId': row.goodId,
						// 'isRecommend': row.isRecommend,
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
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}
				})
			},
			// 解禁
			jiejinBtn(row) {
				var that = this
				that.$confirm('确定解禁该商品吗？', '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					that.$http({
						url: that.$http.adornUrl('admin/goods/banGoods'),
						method: 'get',
						params: that.$http.adornParams({
							'goodId': row.goodId,
							'authRemark': '解禁'
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							that.$message({
								message: '操作成功',
								type: 'success'
							});
							that.dataSelect()
						} else {
							that.$message.error(data.msg);
						}
					})
				}).catch(() => {
					that.$message({
						type: 'info',
						message: '已取消'
					});
				});
			},
			// 删除
			shopdelete(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`admin/goods/deleteGoodsById?goodId=${row.goodId}`),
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
			// 获取商品类型 goodStatus
			select1() {
				if (this.titles == '添加') {
					this.shopInfo.labelId = ''
					this.shopInfo.YtypeId = ''
					this.shopInfo.typeId = ''
					this.shopInfo.recoveryId = ''
					this.shopInfo.degreeId = ''
					this.shopInfo.skuId = ''
					this.shopInfo.brandId = ''
					this.skuList = []
				}

				var isRecovery = ''
				var isType = ''
				if (this.shopInfo.goodStatus == 1) {
					isRecovery = 1
					isType = ''
				} else {
					isRecovery = ''
					isType = 1
				}
				this.$http({
					url: this.$http.adornUrl('admin/labelType/getLabelTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'isRecovery': isRecovery,
						'isType': isType,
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
					this.shopInfo.YtypeId = ''
					this.shopInfo.typeId = ''
					this.shopInfo.recoveryId = ''
					this.shopInfo.degreeId = ''
					this.shopInfo.skuId = ''
					this.shopInfo.brandId = ''
					this.skuList = []
				}
				// 一级商品分类
				this.$http({ //YtypeId
					url: this.$http.adornUrl('admin/goodsType/getGoodsTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'parentId': 0,
						'labelId': this.shopInfo.labelId,

					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.YtypeList = data.data.records
						if (this.titles == '修改') {
							this.select7()
						}
					}
				})
				// 品牌
				this.$http({
					url: this.$http.adornUrl('admin/brand/getBrandList'),
					method: 'get',
					params: this.$http.adornParams({
						'labelId': this.shopInfo.labelId,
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
			select7() {
				if (this.titles == '添加') {
					this.shopInfo.typeId = ''
					this.shopInfo.recoveryId = ''
					this.shopInfo.degreeId = ''
					this.shopInfo.skuId = ''
					this.shopInfo.brandId = ''
					this.skuList = []
				}
				this.$http({ //admin/goodsType/getGoodsTypeList?parentId=5
					url: this.$http.adornUrl('admin/goodsType/getGoodsTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'parentId': this.shopInfo.YtypeId,

					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.typeList = data.data.records
					}
				})
			},

			// 获取品牌商品
			select4() {
				if (this.titles == '添加') {
					this.shopInfo.recoveryId = ''
					this.shopInfo.degreeId = ''
					this.shopInfo.skuId = ''
					this.skuList = []
				}
				this.$http({
					url: this.$http.adornUrl('admin/goodsRecovery/getGoodsRecoveryList'),
					method: 'get',
					params: this.$http.adornParams({
						'pageNum': -1,
						'pageSize': 10,
						'brandId': this.shopInfo.brandId,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.recoveryList = returnData.list
					if (this.titles == '修改') {
						this.select5(2)
					}
				})
			},
			// 获取新旧程度/商品规格
			select5(index) {
				this.ggrkIndex = index
				if (this.titles == '添加') {
					this.shopInfo.degreeId = ''
					this.shopInfo.skuId = ''
					this.skuList = []

				}
				this.skuIdList = []
				// 新旧程度
				this.$http({
					url: this.$http.adornUrl('admin/goodsDegree/getGoodsDegreeList'),
					method: 'get',
					params: this.$http.adornParams({
						// 'page': this.page2,
						// 'limit': this.size2,
						'recoveryId': this.shopInfo.recoveryId,
						// 'degreeName': '',
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.degreeList = returnData.records
				})
				// 商品规格
				this.$http({
					url: this.$http.adornUrl('admin/goodsSpecifications/getSpecificationsList'),
					method: 'get',
					params: this.$http.adornParams({
						'pageNum': -1,
						'pageSize': 10,
						'recoveryId': this.shopInfo.recoveryId,
					})
				}).then(({
					data
				}) => {
					this.shopInfo.skuList = []

					let returnData = data.data
					this.skuList = returnData.list
				})
			},
			// 是否包邮
			select6() {
				this.shopInfo.freeMoney = ''
			},
			select8(e, e2) {
				console.log('this.skuIdList', this.skuIdList)
				if (this.skuIdList.includes(e) == false) {
					this.skuIdList.push(e)
				}
			},
			select9(e) {
				console.log('this.skuIdList=====', this.skuIdList)
				if (this.skuIdList.includes(e) == false) {
					this.skuIdList.push(e)
				}
			},
			isStockBtn(){
				if(this.shopInfo.isStock==1){
					this.shopInfo.stock = ''
				}
				
			},
			// 获取用户列表
			select3() {

				this.dialogFormVisible3 = true
				this.pageU = 1
				this.nickName2 = ''
				this.phone1 = ''
				this.userClass()
			},
			// 获取用户列表
			userClass() {

				this.tableDataLoading4 = true
				this.$http({
					url: this.$http.adornUrl('user/selectUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageU,
						'limit': this.limitU,
						'isVip': '',
						'userName': this.nickName2,
						'phone': this.phone1,
						'platform': '',
						'userType': '',
						'inviterCode': '',
					})

				}).then(({
					data
				}) => {
					this.tableDataLoading4 = false
					let returnData = data.data
					this.userIds = returnData
				})
			},
			// 查询用户列表
			userclick() {
				this.pageU = 1
				this.tableDataLoading4 = true
				this.userClass()
			},
			// 重置用户列表数据
			userclose() {
				this.pageU = 1
				this.phone1 = ''
				this.nickName2 = ''
				this.tableDataLoading4 = true
				this.userClass()
			},
			// 确定用户
			confirm(row) {
				this.shopInfo.userId = row.userId
				this.userName = row.userName
				// this.phone = row.phone
				this.dialogFormVisible3 = false
			},
			handleSizeChange2(val) {
				this.limitU = val
				this.userClass()
			},
			handleCurrentChange2(val) {
				this.pageU = val
				this.userClass()
			},

			dataSelect1() {
				if (this.$route.query.status!=null) {
					this.statusT = Number(this.$route.query.status)
				} else {
					this.statusT = ''
				}
				if (this.$route.query.titles) {
					this.shopNameT = this.$route.query.titles
				} else {
					this.shopNameT = ''
				}
				this.dataSelect()
			},
			// 商品类型 数据
			guangaoSelect() {
				this.$http({
					url: this.$http.adornUrl('admin/labelType/getLabelTypeList'),
					method: 'get',
					params: this.$http.adornParams({
						'isRecovery': this.isRecoveryT,
						'isType': this.isType,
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
				if (this.goodStatusT == 1) {
					this.isType = 1
					this.isRecoveryT = 0
				} else {
					this.isType = 0
					this.isRecoveryT = 1
				}
				this.labelIdT = ''
				this.guangaoSelect()
				this.page = 1
				this.dataSelect()
			},
			// 获取商品规格详情
			guigeXqSelect() {
				this.$http({
					url: this.$http.adornUrl('admin/goods/getGoodsIdBySpec'),
					method: 'get',
					params: this.$http.adornParams({
						'goodId': this.shopInfo.goodId,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.guigeXqData = returnData.data
				})
			},
			// 生成属性
			shengcheng() {
				var skuLists = []
				if (this.skuIdList.length > 0) {
					for (var i in this.skuIdList) {
						var datas = {
							skuId: '',
							skuValue: []
						}
						skuLists.push(datas)
						skuLists[i].skuId = this.skuIdList[i].id
						skuLists[i].skuValue = []
						if (this.skuIdList[i].typeStatus == 1) {
							for (var j in this.dataJsonVel[i].skuId1) {
								if (this.skuIdList[i].id == Number(this.dataJsonVel[i].skuId1[j].specId)) {
									skuLists[i].skuValue.push(Number(this.dataJsonVel[i].skuId1[j].id))
								}
							}
						} else {
							skuLists[i].skuValue.push(Number(this.dataJsonVel[i].skuId2.id))
						}
						skuLists[i].skuValue = skuLists[i].skuValue.toString()
					}

				}
				console.log('=============', this.skuList)
				this.guigeXqData = this.skuList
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
			// 修改库存
			kcselect(row, kucun) {
				console.log('修改库存', row, kucun)
				// if(Number(kucun)>0){
				// 	row.isStock = 2
				// }else{
				// 	row.isStock =1
				// }
				if (row.isStock == 1) {
					this.$notify({
						title: '提示',
						duration: 3000,
						message: '是否有库存的状态为否，不可修改库存量',
						type: 'warning'
					})
					return
				}
				this.$http({
					url: this.$http.adornUrl('admin/goods/saveGoods'),
					method: 'post',
					data: this.$http.adornData({
						'goodId': row.goodId,
						'stock': kucun,
						'isStock':row.isStock,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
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

			},
			//留言列表 弹框
			liuyanBtn(row) {
				this.pageU = 1
				this.phone1 = ''
				this.nickName2 = ''
				this.shopId = row.goodId
				this.liuyanSelect()
				this.dialogFormVisibleLy = true
			},
			// 查询用户列表
			liuyanclick() {
				this.pageU = 1
				this.liuyanSelect()
			},
			// 重置用户列表数据
			liuyanclose() {
				this.pageU = 1
				this.phone1 = ''
				this.nickName2 = ''
				this.liuyanSelect()
			},
			// 商品类型 数据
			liuyanSelect() {
				this.tableDataLoading4 = true
				this.$http({
					url: this.$http.adornUrl('admin/goodsMessage/getGoodsMessageList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageU,
						'limit': this.limitU,
						'goodId':this.shopId,
						'messageContent':this.phone1,
						'userName':this.nickName2
						
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading4 = false
					let returnData = data.data
					this.userIds = returnData
				})
			},
			handleSizeChangeyl(val) {
				this.limitU = val
				this.liuyanSelect()
			},
			handleCurrentChangeyl(val) {
				this.pageU = val
				this.liuyanSelect()
			},
			// confirmAdd(row){
			// 	if(row){
			// 		this.messageContent = row.messageContent
			// 		this.messageId = row.messageId
			// 	}else{
					
			// 	}
			// 	dialogVisibleLy:false,
				
			// },
			confirmDel(row){
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/goodsMessage/deleteGoodsMessageById'),
						method: 'post',
						params: this.$http.adornParams({
							'messageId':row.messageId
						})
					}).then(({
						data
					}) => {
						if (data && data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.liuyanSelect()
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
			// 回复弹框
			talkAboutEr(row) {
				// this.talkId = row.talkId
				this.parentId = row.messageId
				this.pinglunSelectHf()
				this.dialogFormVisibleHf = true
			},
			// 获取回复数据
			pinglunSelectHf() {
				let gambitId = this.$route.query.gambitId
				this.tableDataLoadingHf = true
				this.$http({
					url: this.$http.adornUrl('admin/goodsMessage/getReplyGoodsMessageList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageHf,
						'limit': this.sizeHf,
						'messageId': this.parentId,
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
						url: this.$http.adornUrl('admin/goodsMessage/deleteGoodsMessageById'),
						method: 'post',
						params: this.$http.adornParams({
							'messageId': row.messageId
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
		mounted() {
			if (this.$route.query.status!=null) {
				this.statusT = Number(this.$route.query.status)
			} else {
				this.statusT = ''
			}
			if (this.$route.query.titles) {
				this.shopNameT = this.$route.query.titles
			} else {
				this.shopNameT = ''
			}

			this.dataSelect()
			this.animeDat()
		},
		watch: {
			'$route': 'dataSelect1'
		}
	}
</script>
<style>
	.el-upload--picture-card {
		width: 178px !important;
		height: 178px !important;
		line-height: 178px !important;
	}

	.el-dialog__body {
		padding: 30px 20px 0 20px !important;
	}
</style>
<style scoped="scoped">
	.imgs {
		position: relative;
		border-radius: 6px;
		width: 178px !important;
		height: 178px !important;
		margin-right: 10px;
		display: inline-block;
		margin-bottom: 10px;
		border-radius: 6px;
	}

	.dels {
		position: absolute;
		top: 0;
		left: 0;
		display: none;
	}

	.dels .el-icon-delete {
		line-height: 178px;
		padding-left: 78px;
		font-size: 25px;
		color: #fff;
	}

	.imgs:hover .dels {
		width: 100%;
		height: 100%;
		background: #000;
		display: block;
		opacity: 0.5;
		border-radius: 6px;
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

	.el-tag+.el-tag {
		margin-left: 10px;
	}

	.button-new-tag {
		margin-left: 10px;
		height: 32px;
		line-height: 30px;
		padding-top: 0;
		padding-bottom: 0;
	}

	.input-new-tag {
		width: 90px;
		margin-left: 10px;
		vertical-align: bottom;
	}

	.el-upload {
		border: 1px dashed #d9d9d9;
		border-radius: 6px;
		cursor: pointer;
		position: relative;
		overflow: hidden;
	}

	.avatar-uploader {
		border: 1px dashed #d9d9d9;
		border-radius: 6px;
		cursor: pointer;
		position: relative;
		overflow: hidden;
		border-color: #409EFF;
		width: 178px;
		height: 178px;
	}

	.el-upload:hover {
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

	.el-button+.el-button {
		margin-left: 0 !important;
		margin-top: 5px !important;
	}
</style>