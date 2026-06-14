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
				<span>下单用户手机号：</span>
				<el-input style="width: 200px;" @keydown.enter.native="timeDate2" placeholder="请输入下单用户手机号"
					v-model="phone"></el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin-bottom: 6px;">
				<span>订单编号：</span>
				<el-input style="width: 200px;" @keydown.enter.native="timeDate2" placeholder="请输入订单编号"
					v-model="orderIdT"></el-input>&nbsp;&nbsp;
			</div>
			
			<div style="position: relative;display: inline-block;margin-bottom: 6px;">
				<span>快递单号：</span>
				<el-input style="width: 200px;" @keydown.enter.native="timeDate2" placeholder="请输入快递单号"
					v-model="trackingNumberT"></el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin-bottom: 6px;">
				<span>卖家用户：</span>
				<el-input style="width: 200px;" @keydown.enter.native="timeDate2" placeholder="请输入卖家用户"
					v-model="sellerNameT"></el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin-bottom: 6px;">
				<span>卖家用户手机号：</span>
				<el-input style="width: 200px;" @keydown.enter.native="timeDate2" placeholder="请输入卖家用户手机号"
					v-model="sellerPhoneT"></el-input>&nbsp;&nbsp;
			</div>
			<!-- 
			<div style="display: inline-block;margin-bottom: 6px;">
				<span>是否是回收订单：</span>
				<el-select v-model="type" style="width:150px;margin-left: 10px;" @change="timeDate2()">
					<el-option v-for="item in classifyNum" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;&nbsp;
			</div> -->
			<div style="display: inline-block;margin-bottom: 6px;">
				<span>支付类型：</span>
				<el-select v-model="classify" style="width:150px;margin-left: 10px;" @change="timeDate2()">
					<el-option v-for="item in typeNum" :key="item.value" :label="item.label" :value="item.value">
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
		<el-table v-loading="tableDataLoading" :data="tableData.records">
			<el-table-column prop="orderId" label="编号" width="50"></el-table-column>
			<el-table-column prop="userName" label="下单用户">
				<template slot-scope="scope">
					<span style="color: #f56c6c;cursor:pointer"
						@click="updates(scope.row.userId)">{{ scope.row.userName }}</span>
				</template>
			</el-table-column>
			<el-table-column prop="phone" label="下单用户手机号"></el-table-column>
			<el-table-column prop="sellerName" label="卖家用户">
				<template slot-scope="scope">
					<span style="color: #f56c6c;cursor:pointer"
						@click="updates(scope.row.sellerId)">{{ scope.row.sellerName }}</span>
				</template>
			</el-table-column>
			<el-table-column prop="sellerPhone" label="卖家用户手机号"></el-table-column>
			<el-table-column prop="orderNumber" label="订单编号" width="200"></el-table-column>
			<el-table-column prop="couponMoney" label="优惠券金额">
				<template slot-scope="scope">
					<span style="color: #f56c6c;">{{ scope.row.couponMoney?scope.row.couponMoney:0 }}</span>
				</template>
			</el-table-column>
			<el-table-column prop="orderMoney" label="订单金额">
				<template slot-scope="scope">
					<span style="color: #f56c6c;">{{ scope.row.orderMoney?scope.row.orderMoney:0 }}</span>
				</template>
			</el-table-column>
			<el-table-column prop="totalPrice" label="支付金额">
				<template slot-scope="scope">
					<span style="color: #f56c6c;">{{ scope.row.totalPrice?scope.row.totalPrice:0 }}</span>
				</template>
			</el-table-column>
			<el-table-column prop="userName" label="一级佣金">
				<template slot-scope="scope">
					<span style="color: #f56c6c;cursor:pointer"
						@click="updates(scope.row.firstUserId)">{{ scope.row.firstCommission?scope.row.firstCommission:0 }}</span>
				</template>
			</el-table-column>
			<el-table-column prop="userName" label="二级级佣金">
				<template slot-scope="scope">
					<span style="color: #f56c6c;cursor:pointer"
						@click="updates(scope.row.secondUserId)">{{ scope.row.secondCommission?scope.row.secondCommission:0 }}</span>
				</template>
			</el-table-column>
			<!-- === -->
			<!-- <el-table-column prop="isPay" label="是否支付">
				<template slot-scope="scope">
					<span style="color: #B94A48;" v-if="scope.row.isPay==1">是</span>
					<span style="color: green;" v-else>否</span>
				</template>
			</el-table-column> -->
			<!-- <el-table-column prop="retrieveType" label="是否是回收订单">
				<template slot-scope="scope">
					<span style="color: #B94A48;" v-if="scope.row.retrieveType===0">是</span>
					<span style="color: green;" v-else>否</span>
				</template>
			</el-table-column> -->
			<el-table-column prop="label" label="商品类型"></el-table-column>
			<el-table-column prop="typeName" label="商品分类"></el-table-column>
			<el-table-column prop="brandName" label="品牌名称">
			</el-table-column>
			<el-table-column prop="recoveryName" label="商品信息" width="300">
				<template slot-scope="scope">
					<div>
						<img v-if="scope.row.goods" :src="scope.row.goods.coverImg" style="width: 60px;height: 60px;float: left;"/>
						<div style="display: inline-block;width: 70%;margin-left: 10px;">
							<div style="font-size: 16px;color: #666;font-weight: 600;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 1;overflow: hidden;max-height:30px;">{{scope.row.goodTitle}}</div>
							<div style="font-size: 12px;color: #999;line-height: 20px;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 2;overflow: hidden;max-height:50px;">{{scope.row.formName}}</div>
						</div>
					</div>
				</template>
			</el-table-column>
			<el-table-column prop="trackingNumber" label="快递单号" width="160">
				<template slot-scope="scope">
					<span style="color: #f56c6c;">{{ scope.row.trackingNumber?scope.row.trackingNumber:'-' }}</span>
					<el-button size="mini" type="primary" v-if="scope.row.status == 2"  style="margin: 3px;" plain
						:disabled="!isAuth('recoveryOrder:updateStatus')" @click="colonelClick(scope.row,1)">修改
					</el-button>
				</template>
			</el-table-column>
			<el-table-column prop="expressCompany" label="快递公司" width="170">
				<template slot-scope="scope">
					<span style="color: #f56c6c;">{{ scope.row.expressCompany?scope.row.expressCompany:'-' }}</span>
					<el-button size="mini" type="primary" v-if="scope.row.status == 2"  style="margin: 3px;" plain
						:disabled="!isAuth('recoveryOrder:updateStatus')" @click="colonelClick(scope.row,1)">修改
					</el-button>
				</template>
			</el-table-column>
			<el-table-column prop="buyerName" label=" 收货人姓名" width="140">
			</el-table-column>
			<el-table-column prop="buyerPhone" label="收货人电话" width="160">
			</el-table-column>
			<el-table-column prop="addressDetail" label="收货地址" width="200">
			</el-table-column>
			<el-table-column prop="remarks" label="备注" width="200"></el-table-column>
			<!-- <el-table-column prop="coverImg" label="封面图" width="150">
				<template slot-scope="scope">
					<div style="display:flex;flex-wrap: wrap;">
						<div style="margin: 2px;">
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px" :src="scope.row.coverImg" alt=""
									slot="reference">
								<img style="width: 300px; height: 300px" :src="scope.row.coverImg" alt="">
							</el-popover>
						</div>
					</div>
				</template>
			</el-table-column> -->
			<!-- === -->
			
			<el-table-column label="支付类型">
				<template slot-scope="scope">
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.payWay == 1">app微信</span>
					<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 2">微信公众号</span>
					<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 3">微信小程序</span>
					<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 4">app支付宝</span>
					<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 5">支付宝H5</span>
					<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 6">余额</span>
					<span v-else>-</span>
				</template>
			</el-table-column>
			<el-table-column label="状态" fixed="right">
				<template slot-scope="scope">
					<span  v-if="scope.row.status == 0">待支付</span>
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.status == 1">待发货</span>
					<span style="color: red;cursor: pointer;" v-if="scope.row.status == 2">待收货</span>
					<span style="color: red;cursor: pointer;" v-if="scope.row.status == 3">待评价</span>
					<span style="color: red;cursor: pointer;" v-if="scope.row.status == 4">已完成</span>
					<span style="color: red;cursor: pointer;" v-if="scope.row.status == 5">已取消</span>
				</template>
			</el-table-column>
			<el-table-column prop="createTime" label="创建时间" width="170">
			</el-table-column>
			<el-table-column prop="payTime" label="支付时间" width="170">
			</el-table-column>
			<el-table-column prop="sendTime" label="发货时间" width="170">
			</el-table-column>
			<el-table-column prop="dealTime" label="成交时间" width="170">
			</el-table-column>
			<el-table-column prop="cancelTime" label="取消时间" width="170">
			</el-table-column>
			<el-table-column prop="isEvaluate" label="是否已评论" width="80">
				<template slot-scope="scope">
					<span style="color: red;" v-if="scope.row.isEvaluate == 1">是</span>
					<span style="color: #999;" v-else>否</span>
				</template>
			</el-table-column>
			<el-table-column fixed="right" label="操作" width="100">
				<template slot-scope="scope">
					<el-button size="mini" type="primary" style="margin: 3px;"
						:disabled="!isAuth('exchangeList:tuikuan')" v-if="scope.row.status == 1||scope.row.status ==2 "  @click="batchQx(scope.row)">
						取消订单
					</el-button>
					<el-button size="mini" type="warning" style="margin: 3px;"
						:disabled="!isAuth('exchangeList:tuikuan')" v-if="scope.row.status !== 0&&scope.row.status !=5 "  @click="batch(scope.row)">
						退款
					</el-button>
					<el-button size="mini" type="primary" @click="talkAbout(scope.row)" style="margin: 3px;">评论列表
					</el-button>
					<el-button size="mini" type="primary" plain style="margin: 3px;" :disabled="!scope.row.trackingNumber" v-if="scope.row.status != 1&&scope.row.status != 0&&scope.row.status != 5"
						@click="wuliuBtn(scope.row)">查看物流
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
		<el-dialog :title="title" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="memberImg"
						:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
						:on-success="handleAvatarSuccess">
						<img v-if="memberImg" :src="memberImg" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
				<el-input style="width:50%;" v-model="memberName" placeholder="请输入名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input style="width:50%;" v-model="sort" placeholder="请输入排序"
					onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="addNoticeTo()">确 定</el-button>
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
				<el-table-column prop="goodsTitle" label="商品标题" width="180"></el-table-column>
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
		<el-dialog title="物流信息" :visible.sync="dialogVisible" width="60%" >
			<!-- <div class="shxx">物流信息</div> -->
			<div class="block"  v-if="wuliuDate&&wuliuDate.list.length>0">
				
				 <el-steps direction="vertical" :active="1" :reverse="reverse">
				    <el-step v-for="(activity, index) in wuliuDate.list" :key="index" :title="activity.time" :description="activity.status"></el-step>
				    
				  </el-steps>
			</div>
			<div class="block" v-else>
				暂无物流信息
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
	</div>
</template>

<script>
	export default {
		data() {
			return {
				page: 1,
				limit: 10,
				tableDataLoading: false,
				tableDataLoading1:false,
				dialogFormVisible: false,
				tableData: [],
				memberName: '',
				memberImg: '',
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
				status:'',
				statesnum: [{
						value: '',
						label: '全部'
					},
					{
						value: 0,
						label: '待支付'
					},
					{
						value: 1,
						label: '待发货'
					},
					{
						value:2,
						label: '待收货'
					},
					{
						value:3,
						label: '待评价'
					},
					{
						value:4,
						label: '已完成'
					},
					{
						value:5,
						label: '已取消'
					},
					
				],
				type:'',
				typeNum: [{
						value: '',
						label: '全部'
					},
					{
						value: 1,
						label: 'app微信'
					},
					{
						value: 2,
						label: '微信公众号'
					},
					{
						value: 3,
						label: '微信小程序'
					},
					{
						value: 4,
						label: 'app支付宝'
					},
					{
						value: 5,
						label: '支付宝H5'
					},
					{
						value: 6,
						label: '余额'
					},
					
				],
				trackingNumberT:'',
				nickName:'',
				orderIdT:'',
				orderId:'',
				phone:'',
				classify:'',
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
				dialogFormVisible1: false,
				pinglunData: {},
				page1: 1,
				size1: 10,
				talkId:'',
				dialogVisible: false,
				wuliuDate:{
					list:[],
				},
				reverse:true,
				sellerNameT:'',
				sellerPhoneT:'',
				dialogFormVisibleFh:false,
				expressName: '',
				expressNumber: '',
				dialogVisible: false,
				types:1,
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
					url: this.$http.adornUrl('admin/orders/selectTbOrdersList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'endTime': this.endTime,
						'startTime': this.startTime,
						'retrieveType':this.type,
						'status':this.status,
						'userName':this.nickName,
						'payWay':this.classify,
						'orderNumber':this.orderIdT,
						'phone':this.phone,
						'trackingNumber':this.trackingNumberT,
						'sellerName':this.sellerNameT,
						'sellerPhone':this.sellerPhoneT,
						
						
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
			cleaes(){
				this.page = 1
				this.endTime = ''
				this.startTime = ''
				this.type = ''
				this.status = ''
				this.nickName = ''
				this.classify = ''
				this.orderIdT = ''
				this.trackingNumberT = ''
				this.phone = ''
				this.sellerNameT = ''
				this.sellerPhoneT = ''
				this.dataSelect()
			},
			//上传成功
			handleAvatarSuccess(file) {
				this.memberImg = file.data
			},
			addNotice() {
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
				if (this.memberImg == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传图片',
						type: 'warning'
					});
					return
				}
				if (this.memberName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入名称',
						type: 'warning'
					});
					return
				}
				if (this.title == '添加') {
					var url = 'member/insertMember'
				} else {
					var url = 'member/updateMember'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						'memberImg': this.memberImg,
						'memberId': this.memberId,
						'memberName': this.memberName,
						'sort': this.sort
					})
				}).then(({
					data
				}) => {
					this.dialogFormVisible = false
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.memberImg = ''
							this.memberId = ''
							this.memberName = ''
							this.sort = ''
							this.title = '添加'
							this.dataSelect()
						}
					})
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
							'orderId':row.orderId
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
						}else {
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
							'orderId':row.orderId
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
						}else {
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
			batchQx(row){
				this.$confirm(`确定要取消订单?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/orders/cancelOrder'),
						method: 'post',
						params: this.$http.adornParams({
							'orderId':row.orderId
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
						}else {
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
						'type':1,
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
			// 查看物流
			wuliuBtn(row){
				var arr =  row.trackingNumber.split(',')
				console.log(row.buyerPhone,'------------',arr ,row.buyerPhone.substring(7, 11))
				if(arr.length==1){
					var trackingNumber = row.trackingNumber+':' + row.buyerPhone.substring(7, 11)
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
				
				var url = 'admin/orders/modifyTrackingNumber'
				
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
				
			},
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style>
</style>
