<template>
	<div>
		<div style="display: inline-block;">
			<div style="display: inline-block;margin-bottom: 6px;">
				<span>状态：</span>
				<el-select v-model="status" style="width:150px;margin-left: 10px;" @change="timeDate2()">
					<el-option v-for="item in statesnum" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin-bottom: 6px;">
				<span>下单用户：</span>
				<el-input style="width: 200px;" @keydown.enter.native="timeDate2" placeholder="请输入下单用户"
					v-model="nickName"></el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin-bottom: 6px;">
				<span>订单编号：</span>
				<el-input style="width: 200px;" @keydown.enter.native="timeDate2" placeholder="请输入订单编号"
					v-model="orderNumberT"></el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin-bottom: 6px;">
				<span>下单用户手机号：</span>
				<el-input style="width: 200px;" @keydown.enter.native="timeDate2" placeholder="请输入下单用户手机号"
					v-model="phone"></el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin-bottom: 6px;">
				<span>商品名称：</span>
				<el-input style="width: 200px;" @keydown.enter.native="timeDate2" placeholder="请输入商品名称"
					v-model="recoveryName"></el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin-bottom: 6px;">
				<span>快递单号：</span>
				<el-input style="width: 200px;" @keydown.enter.native="timeDate2" placeholder="请输入快递单号"
					v-model="trackingNumberT"></el-input>&nbsp;&nbsp;
			</div>
			<div style="display: inline-block;margin-bottom: 6px;">
				<span>回收类型：</span>
				<el-select v-model="classify" style="width:150px;margin-left: 10px;" @change="timeDate2()">
					<el-option v-for="item in typeNum" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<div style="display: inline-block;margin-bottom: 6px;">
				<span>是否出具质检报告：</span>
				<el-select v-model="recycledStatus" style="width:150px;margin-left: 10px;" @change="timeDate2()">
					<el-option v-for="item in recycledNum" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			
			<span>开始时间：</span>
			<el-date-picker style="width: 160px;margin-left: 10px;" v-model="startTime" align="right" type="date"
				format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
			</el-date-picker>&nbsp;&nbsp;&nbsp;
			<span>截止时间：</span>
			<el-date-picker style="width: 160px;margin-left: 10px;" v-model="endTime" align="right" type="date"
				format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
			</el-date-picker>
			<el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="timeDate2">
				查询</el-button>
			<el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="cleaes">
				重置</el-button>
		</div>
		<el-table v-loading="tableDataLoading" :data="tableData.records" height="600px">
			<el-table-column prop="orderId" label="编号" width="50" fixed="left"></el-table-column>
			<el-table-column prop="userName" label="下单用户"  fixed="left">
				<template slot-scope="scope">
					<span style="color: #f56c6c;cursor:pointer"
						@click="updates(scope.row.sellerId)">{{ scope.row.userName }}</span>
				</template>
			</el-table-column>
			<el-table-column prop="buyerName" label="上门员工"  fixed="left">
				<template slot-scope="scope">
					<span style="color: #f56c6c;cursor:pointer"
						@click="updates(scope.row.buyerId)">{{ scope.row.buyerName }}</span>
				</template>
			</el-table-column>
			<el-table-column prop="phone" label="下单用户手机号"></el-table-column>
			<el-table-column prop="orderNumber" label="订单编号" width="200"></el-table-column>
			<el-table-column label="回收类型"  width="100"  align="center">
				<template slot-scope="scope">
					<span style="cursor: pointer;" v-if="scope.row.deliveryStatus == 1">自取</span>
					<span style="color: red;cursor: pointer;" v-if="scope.row.deliveryStatus == 2">快递</span>
					<el-button size="mini" :disabled="!isAuth('recoveryOrder:updateJe')" v-if="scope.row.status == 6"
						style="color: #4f9dec;background: #fff;border: none;"
						@click="leixingBtn(scope.row)">修改</el-button>
				</template>
			</el-table-column>
			<el-table-column prop="orderMoney" label="预估金额">
				<template slot-scope="scope">
					<span style="color: #f56c6c;">{{ scope.row.orderMoney?scope.row.orderMoney:0 }}</span>
				</template>
			</el-table-column>
			<el-table-column prop="totalPrice" label="实付金额" align="center">
				<template slot-scope="scope">
					<span style="color: #f56c6c;" v-if="scope.row.status == 7||scope.row.status == 8||scope.row.status == 9">{{scope.row.totalPrice?scope.row.totalPrice:0 }}</span>
					<span style="color: #f56c6c;" v-else>-</span> 
					<el-button size="mini" :disabled="!isAuth('recoveryOrder:updateJe')" v-if="scope.row.status == 8"
						style="color: #4f9dec;background: #fff;border: none;"
						@click="rechargenone(scope.row)">修改</el-button>
				</template>
			</el-table-column>
			<el-table-column prop="label" label="商品类型"></el-table-column>
			<!-- <el-table-column prop="typeName" label="商品分类"></el-table-column> -->
			<el-table-column prop="brandName" label="品牌名称">
			</el-table-column>
			<el-table-column prop="recoveryName" label="商品信息" width="300">
				<template slot-scope="scope">
					<div>
						<img :src="scope.row.brandImg" style="width: 60px;height: 60px;float: left;"/>
						<div style="display: inline-block;width: 70%;margin-left: 10px;">
							<div style="font-size: 16px;color: #666;font-weight: 600;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 1;overflow: hidden;max-height:30px;">{{scope.row.recoveryName}}</div>
							<div style="font-size: 12px;color: #999;line-height: 20px;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 2;overflow: hidden;max-height:50px;">{{scope.row.formName}}</div>
						</div>
					</div>
				</template>
			</el-table-column>
			<el-table-column label="状态" fixed="right">
				<template slot-scope="scope">
					<!-- <span v-if="scope.row.status == 0">待支付</span>
					<span style="cursor: pointer;" v-if="scope.row.status == 1">待发货</span>
					<span style="color: red;cursor: pointer;" v-if="scope.row.status == 2">待收货</span>
					<span style="color: red;cursor: pointer;" v-if="scope.row.status == 3">待评价</span>
					<span style="color: red;cursor: pointer;" v-if="scope.row.status == 4">已完成</span> -->
					<span style="color: red;cursor: pointer;" v-if="scope.row.status == 5">已取消</span>
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.deliveryStatus ==2 &&scope.row.status == 6">待发货</span>
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.deliveryStatus == 1&&scope.row.status == 6">待回收</span>
					<span style="color: red;cursor: pointer;" v-if="scope.row.status == 7">已回收</span>
					<span style="color: #999;cursor: pointer;" v-if="scope.row.deliveryStatus == 2&&scope.row.status == 8">待收货</span>
					<span style="color: #999;cursor: pointer;" v-if="scope.row.deliveryStatus == 1&&scope.row.status == 8">待取货</span>
					<!-- <span style="color: #999;cursor: pointer;" v-if="scope.row.deliveryStatus == 1&&scope.row.status == 9">回收人员已收货</span> -->
				</template>
			</el-table-column>
			<el-table-column prop="sellerName" label=" 发货人姓名" width="140">
			</el-table-column>
			<el-table-column prop="sellerPhone" label="发货人电话" width="160">
			</el-table-column>
			<el-table-column prop="addressDetail" label="发货地址" width="200">
			</el-table-column>
			<el-table-column prop="trackingNumber" label="快递单号" width="180">
				<template slot-scope="scope">
					<span style="color: #f56c6c;">{{ scope.row.trackingNumber?scope.row.trackingNumber:'-' }}</span>
					<el-button size="mini" type="primary" v-if="scope.row.trackingNumber"  style="margin: 3px;" plain
						:disabled="!isAuth('recoveryOrder:updateStatus')" @click="colonelClick(scope.row,1)">修改
					</el-button>
				</template>
			</el-table-column>
			<el-table-column prop="expressCompany" label="快递公司" width="170">
				<template slot-scope="scope">
					<span style="color: #f56c6c;">{{ scope.row.expressCompany?scope.row.expressCompany:'-' }}</span>
					<el-button size="mini" type="primary" v-if="scope.row.expressCompany"  style="margin: 3px;" plain
						:disabled="!isAuth('recoveryOrder:updateStatus')" @click="colonelClick(scope.row,1)">修改
					</el-button>
				</template>
			</el-table-column>
			<el-table-column prop="recycledStatus" fixed="right" label="是否出具质检报告" width="80">
				<template slot-scope="scope">
					<span style="color: red;" v-if="scope.row.recycledStatus == 1">是</span>
					<span style="color: #999;" v-else>否</span>
				</template>
			</el-table-column>
			
			<el-table-column prop="recycledImg" label="质检图片" width="250">
				<template slot-scope="scope">
					<div v-if="scope.row.recycledImg == null || scope.row.recycledImg == ''">
						暂无图片
					</div>
					<div v-if="scope.row.recycledImg">
						<el-popover v-for="(item,index) in scope.row.recycledImg.split(',')" :key="index"
							placement="top-start" style="margin-right: 5px" title="" trigger="hover">
							<img slot="reference" :src="item" alt=""
								style="width: 50px; height: 50px;margin: 3px;">
							<img :src="item" alt="" style="width: 200px; height: auto">
						</el-popover>
					</div>
				</template>
				
			</el-table-column>
			<el-table-column prop="sendTime" label="快递发货时间" width="170">
			</el-table-column>
			<el-table-column prop="deliveryTime" label="预约取货时间" width="170">
			</el-table-column>
			<el-table-column prop="dealTime" label="完成时间" width="170">
			</el-table-column>
			<el-table-column prop="cancelTime" label="取消时间" width="170">
			</el-table-column>
			<el-table-column prop="createTime" label="创建时间" width="170">
			</el-table-column>
			<el-table-column prop="isEvaluate" label="是否已评论" width="80">
				<template slot-scope="scope">
					<span style="color: red;" v-if="scope.row.isEvaluate == 1">是</span>
					<span style="color: #999;" v-else>否</span>
				</template>
			</el-table-column>
			<el-table-column fixed="right" label="操作" width="120">
				<template slot-scope="scope">
					<el-button size="mini" type="primary" v-if="scope.row.deliveryStatus == 2&&scope.row.status == 6"  style="margin: 3px;"
						:disabled="!isAuth('recoveryOrder:updateStatus')" @click="colonelClick(scope.row,2)">立即发货
					</el-button>
					<el-button size="mini" type="primary" style="margin: 3px;" v-if="scope.row.deliveryStatus == 2&&scope.row.status != 6&&scope.row.status != 5" :disabled="!scope.row.trackingNumber"
						@click="wuliuBtn(scope.row)">查看物流
					</el-button>
					<el-button size="mini" type="primary" style="margin: 3px;" plain
						:disabled="!isAuth('recoveryOrder:updateStatus')||scope.row.deliveryStatus != 1" v-if="scope.row.status == 6||scope.row.status == 8 "
						@click="paisongBtn(scope.row)">
						{{scope.row.status == 6?'指派员工':'转派员工'}}
					</el-button>
					<el-button size="mini" type="info" style="margin: 3px;" :disabled="!isAuth('recoveryOrder:updateStatus')"
						v-if="scope.row.status == 6||scope.row.status ==8 " @click="batchQx(scope.row,5)">
						取消订单
					</el-button>
					<el-button size="mini" type="primary" style="margin: 3px;" plain
						:disabled="!isAuth('recoveryOrder:updateStatus')" v-if="scope.row.status == 6 &&scope.row.deliveryStatus == 1"
						@click="batchQx(scope.row,8)">
						去取货
					</el-button>
					<el-button size="mini" type="warning" style="margin: 3px;"
						:disabled="!isAuth('recoveryOrder:updateStatus')" v-if="scope.row.status == 8&&scope.row.deliveryStatus == 2"
						@click="batchQx(scope.row,7)">
						已回收
					</el-button>
					<!-- <el-button size="mini" type="warning" style="margin: 3px;"
						:disabled="!isAuth('recoveryOrder:updateStatus')" v-if="scope.row.status == 9&&scope.row.deliveryStatus == 1"
						@click="batchQx(scope.row,7)">
						回收人员已收货
					</el-button> -->
					<el-button size="mini" type="primary" @click="talkAbout(scope.row)" style="margin: 3px;">评论列表
					</el-button>
					
					<el-button size="mini" type="warning" style="margin: 3px;" :disabled="!isAuth('recoveryOrder:updateStatus')"
						@click="addNotice(scope.row)">
						上传质检图片
					</el-button>
				</template>
			</el-table-column>
		</el-table>
		<div style="color: #B94A48;font-size: 20px;margin-top: 10px;display: inline-block;">
			本页累计总交易统计：{{totalMoney.toFixed(2)}}元; </div>
		<div style="text-align: center;margin-top: 10px;">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="tableData.total">
			</el-pagination>
		</div>
		<el-dialog :title="title" :visible.sync="dialogFormVisible" center waiting="80%">
			<div style="margin-bottom: 10px;display: flex;align-items: center;">
				<span style="width: 200px;display: inline-block;text-align: right;">质检图片：</span>
				<div style="display: flex;flex-wrap: wrap;">
					<div class="imgs" v-for="(item,index) in memberImg" :key="index">
						<img width="100%" class="images" height="100%" :src="item" alt="">
						<span class="dels">
							<i class="el-icon-delete" @click="clear1(index)"></i>
						</span>
					</div>
					<div class="imgs">
						<el-upload :action="$http.adornUrlUp('alioss/upload')" :multiple="true"
							list-type="picture-card" :show-file-list="false" :on-success="handleAvatarSuccess"
							:on-progress="onprogress1">
							<el-progress v-if="percentage1>0 && percentage1<100" type="circle"
								:percentage="percentage1"></el-progress>
							<i v-else class="el-icon-plus"></i>
						</el-upload>
					</div>
				</div>
			
			</div>
			<!-- <div style="margin-bottom: 10px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">质检图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="memberImg" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess">
						<img v-if="memberImg" :src="memberImg" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div> -->
			<!-- <div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
				<el-input style="width:50%;" v-model="memberName" placeholder="请输入名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input style="width:50%;" v-model="sort" placeholder="请输入排序"
					onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')"></el-input>
			</div> -->
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="addNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 回收员工用户列表 -->
		<el-dialog title="回收员工用户列表" :visible.sync="dialogFormVisibleY" center width="80%">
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
						<el-button size="mini" type="primary" v-if="buyerId!==scope.row.userId" @click="confirm(scope.row)">确定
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
		<!-- 发货弹框 -->
		<el-dialog :title="types==1?'修改':'发货'" :visible.sync="dialogFormVisibleFh" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">快递公司：</span>
				<el-input style="width:50%;" v-model="expressName" placeholder="请输入快递公司"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">快递单号：</span>
				<el-input style="width: 50%;" v-model="expressNumber" placeholder="请输入快递单号"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleFh = false">取 消</el-button>
				<el-button type="primary" @click="deliverNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="物流信息" :visible.sync="dialogVisible" width="60%" >
			<!-- <div class="shxx">物流信息</div> -->
			<div class="block" v-if="wuliuDate&&wuliuDate.list.length>0">
				 <el-steps direction="vertical" :active="1" :reverse="reverse">
				    <el-step v-for="(activity, index) in wuliuDate.list" :key="index" :title="activity.time" :description="activity.status"></el-step>
				  </el-steps>
			</div>
			<div class="block" v-else>
				暂无物流信息
			</div>
		</el-dialog>
		<!-- 修改 金额 -->
		<el-dialog title="修改金额" :visible.sync="dialogFormVisibleJe" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">金额：</span>
				<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
					placeholder="请输入金额"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleJe = false">取 消</el-button>
				<el-button type="primary" @click="StairNoticeTo1()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 修改 金额 -->
		<el-dialog title="修改回收类型" :visible.sync="dialogFormVisible2" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">回收类型：</span>
				<el-radio-group v-model="money">
					<el-radio :label="1">自取</el-radio>
					<el-radio :label="2">快递</el-radio>
				</el-radio-group>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible2 = false">取 消</el-button>
				<el-button type="primary" @click="StairNoticeTo2()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 评论列表 -->
		<el-dialog title="评论列表" :visible.sync="dialogFormVisible1" center width="80%">
			<div style="text-align: right;margin-right: 20px;">
				<el-button style="margin-left:15px;" size="mini" plain type="primary" icon="document"
					@click="selectPl">刷新
				</el-button>
			</div>
			<el-table v-loading="tableDataLoading1" :data="pinglunData.records">
				<el-table-column prop="evaluateId" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="用户昵称" width="150">
					<template slot-scope="scope">
						<span style="color: #4f9dec;cursor: pointer;"
							@click="updates(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="avatar" label="头像" width="100">
					<template slot-scope="scope">
						<img :src="scope.row.avatar" alt="" width="60" height="60">
					</template>
				</el-table-column>
				<el-table-column prop="indentNumber" label="订单号" width="160">
				</el-table-column>
				<el-table-column prop="satisfactionFlag" label="评级" width="100">
					<template slot-scope="scope">
						<span v-if="scope.row.satisfactionFlag == 5">非常满意</span>
						<span v-if="scope.row.satisfactionFlag == 1">非常差</span>
						<span v-if="scope.row.satisfactionFlag == 2">差</span>
						<span v-if="scope.row.satisfactionFlag == 3">一般</span>
						<span v-if="scope.row.satisfactionFlag == 4">满意</span>
					</template>
				</el-table-column>
				<el-table-column prop="evaluateMessage" label="评论内容">
				</el-table-column>
				<el-table-column prop="evaluateImg" label="评论图片" width="200">
					<template slot-scope="scope">
						<div style="display:flex;flex-wrap: wrap;" v-if=" scope.row.evaluateImg">
							<div style="margin: 2px;" v-for="(item,index) in scope.row.evaluateImg.split(',')"
								:key="index">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
									<img style="width: 300px; height: 300px" :src="item" alt="">
								</el-popover>
							</div>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="feedbackContent" label="审核内容" width="180"></el-table-column>
				<el-table-column prop="feedbackStatus" label="状态" width="80">
					<template slot-scope="scope">
						<span v-if="scope.row.feedbackStatus == 0">待审核</span>
						<span v-if="scope.row.feedbackStatus == 1">已通过</span>
						<span v-if="scope.row.feedbackStatus == 2">已驳回</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="180">
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
					:page-sizes="[10, 20, 30, 40]" :page-size="size1" :current-page="page1"
					layout="total,sizes, prev, pager, next,jumper" :total="pinglunData.total">
				</el-pagination>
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
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: [],
				memberName: '',
				memberImg: [],
				memberId: '',
				sort: '',
				title: '添加',
				startTime: '',
				endTime: '',
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
				},
				totalMoney: 0,
				status: '',
				statesnum: [{
						value: '',
						label: '全部'
					},
					// {
					// 	value: 0,
					// 	label: '待支付'
					// },
					// {
					// 	value: 1,
					// 	label: '待发货'
					// },
					// {
					// 	value:2,
					// 	label: '待收货'
					// },
					// {
					// 	value:3,
					// 	label: '待评价'
					// },
					// {
					// 	value:4,
					// 	label: '已完成'
					// },
					{
						value: 6,
						label: '待回收/待发货'
					},
					{
						value: 8,
						label: '待收货/待取货'
					},
					// {
					// 	value: 9,
					// 	label: '回收人员已收货'
					// },
					
					{
						value: 7,
						label: '已回收'
					},
					{
						value: 5,
						label: '已取消'
					},

				],
				type: '',
				typeNum: [{
						value: '',
						label: '全部'
					},
					{
						value: 1,
						label: '自取'
					},
					{
						value: 2,
						label: '快递'
					},
					


				],
				recycledStatus:'',
				recycledNum:[
					{
							value: '',
							label: '全部'
						},
						{
							value: 1,
							label: '是'
						},
						{
							value: 2,
							label: '否'
						},
				],
				nickName: '',
				orderNumberT: '',
				recoveryName:'',
				phone: '',
				trackingNumberT:'',
				classify: '',
				classifyNum: [{
						value: '',
						label: '全部'
					},
					{
						value: 1,
						label: '否'
					},
					{
						value: 0,
						label: '是'
					},

				],
				dialogFormVisibleY:false,
				tableDataLoading4: false,
				phone1: '',
				nickName2: '',
				limitU: 10,
				pageU: 1,
				userIds: {},
				nickName1: '',
				userIdss: '',
				orderId:'',
				buyerId:'',
				dialogFormVisibleFh:false,
				expressName: '',
				expressNumber: '',
				dialogVisible: false,
				wuliuDate:{
					list:[],
				},
				reverse:true,
				dialogFormVisible1:false,
				money:'',
				types:2,
				dialogFormVisible2:false,
				dialogFormVisibleJe: false,
				pinglunData: {},
				page1: 1,
				size1: 10,
				talkId:'',
				tableDataLoading1:false,
				sellerId:'',
				percentage1:0,
			}
		},
		methods: {
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() //得到月份
				var date = now.getDate() //得到日期
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			//处理默认选中当前日期
			getNowTime2() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() - now.getMonth() //得到月份
				var date = now.getDate() - now.getDate() + 1 //得到日期
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			// 详情跳转
			updates(userId) {
				if(userId){
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: userId
						}
					})
				}
				
			},
			// 获取数据列表
			dataSelect() {
				this.totalMoney = 0
				this.tableDataLoading = true
				if (this.endTime == '') {
					this.endTime = this.info.stockDate
				}
				if (this.startTime == '') {
					this.startTime = this.info2.stockDate2
				}
				this.$http({
					url: this.$http.adornUrl('admin/orders/selectTbOrdersListByType'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'endTime': this.endTime,
						'startTime': this.startTime,
						'retrieveType': this.type,
						'status': this.status,
						'userName': this.nickName,
						'payWay': '',
						'orderNumber': this.orderNumberT,
						'phone': this.phone,
						'recoveryName':this.recoveryName,
						'deliveryStatus':this.classify,
						'trackingNumber':this.trackingNumberT,
						'recycledStatus':this.recycledStatus,
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						console.log('会员列表', data)
						this.tableDataLoading = false
						for (var i in data.data.records) {
							if (data.data.records[i].totalPrice) {
								this.totalMoney = this.totalMoney + data.data.records[i].totalPrice
							}
						}
						let returnData = data.data;
						this.tableData = returnData;
					}

				})
			},
			timeDate2() {
				this.page = 1
				this.dataSelect()
			},
			cleaes() {
				this.page = 1
				this.endTime = ''
				this.startTime = ''
				this.type = ''
				this.status = ''
				this.nickName = ''
				this.classify = ''
				this.orderNumberT = ''
				this.recoveryName = ''
				this.trackingNumberT = ''
				this.phone = ''
				this.recycledStatus = ''
				this.dataSelect()
			},
			//上传成功
			handleAvatarSuccess(file) {
				this.memberImg.push(file.data)
			},
			// 删除轮播图
			clear1(index) {
				this.memberImg.splice(index, 1);
			},
			onprogress1(event, file, fileList) {
				this.percentage1 = parseInt(event.percent)
			},
			addNotice(row) {
				this.orderId = row.orderId
				this.sellerId = row.sellerId
				this.title = '上传图片'
				if(row.recycledImg){
					this.memberImg = row.recycledImg.split(',')
				}else{
					this.memberImg = []
				}
				
				this.dialogFormVisible = true
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			// 添加banner图
			addNoticeTo() {
				// if (this.memberImg.length == 0) {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请上传图片',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (this.memberName == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请输入名称',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (this.title == '添加') {
				// 	var url = 'member/insertMember'
				// } else {
				// 	var url = 'member/updateMember'
				// }
				this.$http({
					url: this.$http.adornUrl('admin/orders/updateOrderByImg'),
					method: 'post',
					params: this.$http.adornParams({
						'orderId': this.orderId,
						'recycledImg': this.memberImg.toString(),
						'sellerId':this.sellerId,
						
					})
					
					
					// url: this.$http.adornUrl(url),
					// method: 'post',
					// data: this.$http.adornData({
					// 	'recycledImg': this.memberImg,
					// 	// 'memberId': this.memberId,
					// 	// 'memberName': this.memberName,
					// 	// 'sort': this.sort
					// })
				}).then(({
					data
				}) => {
					if(data.code==0){
						this.dialogFormVisible = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}else {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
								}
							})
							return
						}
					
				})
			},
			// 修改
			amendBanner(index, rows, a) {
				if (a == 1) {
					this.pl = 1
				} else {
					this.pl = 0
				}
				this.dialogFormVisible = true
				this.id = rows.id
				this.memberImg = rows.memberImg
				this.memberId = rows.memberId
				this.sort = rows.sort
				this.memberName = rows.memberName
				this.title = '修改'
			},
			// 修改
			amendNoticeTo() {
				this.$http({
					url: this.$http.adornUrl(
						`?memberId=${this.memberId}&memberImg=${this.memberImg}&sort=${this.sort}&memberName=${this.memberName}`
					),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					this.dialogFormVisible = false
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dataSelect()
						}
					})
				})
			},
			//删除一级
			deletes(row) {
				let delid = row.memberId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/orders/deleteTbOrders'),
						method: 'post',
						params: this.$http.adornParams({
							'orderId': row.orderId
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
							return
						} else {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							return
						}
					})
				}).catch(() => {})
			},
			//退款
			batch(row) {
				this.$confirm(`确定要退款?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/payDetails/refundPayDetails'),
						method: 'post',
						params: this.$http.adornParams({
							'orderId': row.orderId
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
							return
						} else {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							return
						}
					})
				})
			},
			// 取消订单
			batchQx(row, status) {
				this.orderId = row.orderId
				if (status == 5) {
					var texts = '确定要取消订单?'
				}
				if (status == 7) {
					var texts = '确定商品已回收?'
					// this.addNotice()
					// return
				}
				if (status == 8) {
					var texts = '确定去取货?'
				}
				this.$confirm(texts, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/orders/updateOrder'),
						method: 'post',
						params: this.$http.adornParams({
							'orderId': row.orderId,
							'status': status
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
							return
						} else {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							return
						}
					})
				})
			},
			// 派送员工弹框
			paisongBtn(row){
				this.orderId = row.orderId
			this.dialogFormVisibleY = true
				this.pageU = 1
				this.nickName2 = ''
				this.phone1 = ''
				this.buyerId = row.buyerId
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
						'recycleStatus':1,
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
				
				this.$http({
					url: this.$http.adornUrl('admin/orders/assignRecycleUser'),
					method: 'post',
					params: this.$http.adornParams({
						'orderId': this.orderId,
						'userId': row.userId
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
								this.dialogFormVisibleY = false
							}
						})
						return
					} else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
						return
					}
				})
				
				
			},
			handleSizeChange2(val) {
				this.limitU = val
				this.userClass()
			},
			handleCurrentChange2(val) {
				this.pageU = val
				this.userClass()
			},
			// 发货
			colonelClick(rows,index) {
				this.types = index
				if(index==1){
					this.expressName = rows.expressCompany
					this.expressNumber = rows.trackingNumber
				}else{
					this.expressName = ''
					this.expressNumber = ''
				}
				
				this.orderId = rows.orderId
				this.dialogFormVisibleFh = true
					
				
			},
			deliverNoticeTo() {
				if (this.expressName == '') {
					this.$message({
						message: '请输入快递公司',
						type: 'error',
						duration: 1500
					})
					return
				}
				if (this.expressNumber == '') {
					this.$message({
						message: '请输入快递单号',
						type: 'error',
						duration: 1500
					})
					return
				}
				if(this.types==1){
					var url = 'admin/orders/updateRecycleOrder'
					this.$http({
						url: this.$http.adornUrl('admin/orders/getLogistics'),
						method: 'get',
						params: this.$http.adornParams({
							'trackingNumber': this.expressNumber,
						})
					}).then(({
						data
					}) => {
						if (data.code == 0&&data.status=='0') {
							var that = this
							that.$http({
								url: that.$http.adornUrl(url),
								method: 'post',
								params: that.$http.adornParams({
									'orderId': that.orderId,
									'expressCompany': that.expressName,
									'trackingNumber': that.expressNumber
								})
							}).then(({
								data
							}) => {
								if (data.code == 0) {
									that.dialogFormVisibleFh = false
									let returnData = data.data;
									that.$message({
										message: '操作成功',
										type: 'success',
										duration: 1500,
										onClose: () => {
											that.dataSelect()
										}
									})
								}else{
									that.$message({
										message: data.msg,
										type: 'error',
										duration: 1500
									})
								}
							})
						}else{
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500
							})
						}
					})
				}else{
					var url = 'admin/orders/sendGoods'
					this.$http({
						url: this.$http.adornUrl(url),
						method: 'post',
						params: this.$http.adornParams({
							'orderId': this.orderId,
							'expressCompany': this.expressName,
							'trackingNumber': this.expressNumber
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.dialogFormVisibleFh = false
							let returnData = data.data;
							this.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						}else{
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500
							})
						}
					})
				}
				
				
			},
			// 查看物流
			wuliuBtn(row){
				var arr =  row.trackingNumber.split(':')
				if(arr.length==1){
					var trackingNumber = row.trackingNumber+':' + row.sellerPhone.substring(7, 11)
					this.wuliuLisr(trackingNumber)
				}else{
					var trackingNumber = row.trackingNumber
					this.wuliuLisr(trackingNumber)
				}
				
			},
			wuliuLisr(trackingNumber){
				this.$http({
					url: this.$http.adornUrl('admin/orders/getLogistics'),
					method: 'get',
					params: this.$http.adornParams({
						'trackingNumber': trackingNumber,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.wuliuDate = data.result;
						this.dialogVisible = true
					}else{
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500
						})
					}
				})
			},
			// 不可提现金额支付
			rechargenone(rows) {
				this.orderId = rows.orderId
				this.money = ''
				this.dialogFormVisibleJe = true
			},
			StairNoticeTo1() {
				
				if (this.money == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入数值',
						type: 'warning'
					})
					return
				}
				
					this.$http({
						url: this.$http.adornUrl('admin/orders/updateRecycleOrder'),
						method: 'post',
						// data: this.$http.adornData({
						params: this.$http.adornParams({
							'orderId':this.orderId,
							'totalPrice':this.money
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
							this.dialogFormVisibleJe = false
						} else {
							this.$message.error(data.msg)
						}
					
					})
					
				
				
			},
			// 修改回收类型
			leixingBtn(rows) {
				this.orderId = rows.orderId
				this.money = rows.deliveryStatus
				this.dialogFormVisible2 = true
			},
			StairNoticeTo2() {
					this.$http({
						url: this.$http.adornUrl('admin/orders/updateOrderByAdmin'),
						method: 'post',
						// data: this.$http.adornData({
						params: this.$http.adornParams({
							'orderId':this.orderId,
							'deliveryStatus':this.money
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
							this.dialogFormVisible2 = false
						} else {
							this.$message.error(data.msg)
						}
					
					})
			},
			handleSizeChange1(val) {
				this.size1 = val
				this.pinglunSelect(this.talkId)
			},
			handleCurrentChange1(val) {
				this.page1 = val
				this.pinglunSelect(this.talkId)
			},
			// 谈论列表
			talkAbout(row) {
				this.talkId = row.orderNumber
				this.page1 = 1
				this.pinglunSelect(this.talkId)
				this.dialogFormVisible1 = true
			},
			selectPl() {
				this.page1 = 1
				this.pinglunSelect(this.talkId)
			},
			// 获取评论数据
			pinglunSelect(talkId) {
				// let gambitId = this.$route.query.gambitId
				this.tableDataLoading1 = true
				this.$http({
					url: this.$http.adornUrl('admin/orders/getEvaluateList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.size1,
						'userName': this.userName,
						'evaluateMessage': '',
						'indentNumber': this.talkId,
						'satisfactionFlag':'',
						'type':2,
					})
					
					// url: this.$http.adornUrl('gambit/selectCommentPageAdmin'),
					// method: 'get',
					// params: this.$http.adornParams({
					// 	'page': this.page1,
					// 	'limit': this.size1,
					// 	'talkId': talkId,
					// 	'parentId': 0
					// })
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data
					this.pinglunData = returnData
				})
			},
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style>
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
</style>