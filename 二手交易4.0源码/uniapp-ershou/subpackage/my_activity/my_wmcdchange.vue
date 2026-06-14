<template>
	<view class="my_exchange container">
		<!-- <view class="flex alic sb pl32 pr32 pt24 bf">
			<view style="width: 100%;">
				<u-search placeholder="搜索我的商品" v-model="shearchText" :show-action="false" :clearabled="false"
					:inputStyle="{ fontSize: '24rpx' }" @search="getFanList"></u-search>
			</view>
		</view> -->
		<view class="bf" v-if="type == 1">
			<custom-tabs :data="tabItem" :current="tabIndex" @changeTab="onclickItem" scroll-into-view>
			</custom-tabs>
		</view>

		<view class="exchange_card pt28 pl32 pr32 mt24 mb24 bf" v-if="list&&list.length>0" v-for="(detail, index) in list"
			:key="index">
			<view class="" style="padding-bottom: 22rpx;display: flex;justify-content: space-between;">
				<view class="">{{orderStatusText(detail.status)}}</view>
				<view v-if="detail.payTime&&detail.status!=5">付款时间：{{detail.payTime.slice(0, 16)}}</view>
				<view v-if="detail.cancelTime&&detail.status==5">时间：{{detail.cancelTime.slice(0, 16)}}</view>
			</view>
			<view class="good_info flex alic">
				<!-- 0待支付 1待发货 2待收货 3待评价 4已完成 5已取消 -->
				<view style="width: 150rpx;height: 150rpx;">
					<template v-if="detail.goods&&detail.goods.coverImg&&detail.goods.coverImg!=null">
						<image :src="detail.goods.coverImg" style="border-radius: 12rpx;width: 100%;height: 100%;" mode=""></image>
					</template>
					<template v-else-if="detail.goods&&detail.goods.videos&&detail.goods.videos!=null&&detail.videoShow == false"
						style="border-radius: 12rpx;width: 100%;height: 100%;">
						<image src="/static/images/sp.png" mode="" style="border-radius: 12rpx;width: 100%;height: 100%;"
							@click.stop="childShowVideo($event,detail,1)">
						</image>
					</template>
					<template v-if="detail.goods&&detail.goods.videos&&detail.goods.videos!=null&&detail.videoShow == true"
						style="border-radius: 12rpx;width: 100%;height: 100%;">
						<video id="myVideo" :src="detail.goods.videos.split(',')[0]" controls
							style="border-radius: 12rpx;width: 100%;height: 100%;"></video>
					</template>
				</view>
				<view class="flex-c sb ml24" style="height: 100%;width:75%;margin-top: -40rpx;"
					@click="navigate('/subpackage/my_activity/my_exchange_detail?orderId='+detail.orderId+'&buyerId='+detail.buyerId+'&type=2')">
					<view class="">
						<view class="f30 c333 bold text_hid" v-if="detail.goods">{{ detail.goods.goodTitle||''}}</view>
						<view class="tags flex sb alic" style="padding: 0;width: 100%;">
							<view class="goods_description_tags flex" style="flex-wrap: nowrap;"
								v-if="detail.brandName || detail.degreeName">
								<view class="tag nowrap">{{detail.brandName || ''}}</view>
								<view class="tag nowrap">{{ detail.degreeName || ''}}</view>
							</view>
							<view style="margin-left:auto;text-align: end;font-size: 12px;color: #999;padding-right: 10rpx;">
								{{ detail.needCount ||'0'}}人想要
							</view>
						</view>
					</view>
					<view class="price f32 bold"><text
							v-if="detail.totalPrice">￥</text>{{ detail.totalPrice?detail.totalPrice:'面议'}}</view>
				</view>
			</view>
			<view class="seller_info pt24 pb24 flex alic sb">
				<!-- 个人商品不展示头像和用户名 -->
				<view class="seller flex alic">
					<view style="width: 40rpx;height: 40rpx;">
						<u-image width="40rpx" height="40rpx" shape="circle"
							:src="detail.avatar || '../../static/logo.png'"></u-image>
					</view>
					<text class="f24 c999 ml8">{{ detail.buyerName || ''}}</text>
				</view>
				<view class="operate flex">
					<template>

						<v-button type="active" @click="fhBtn(detail.orderId)"
							v-if="detail.status == 1&&detail.delivery != 2">去发货</v-button>
						<!-- <v-button type="active" v-if="detail.status == 3">待评价</v-button> -->
						<v-button type="active"
							@click="navigate('/pages/message/chat?goodId='+detail.goodId+'&byNickName='+detail.buyerName+'&byUserId='+detail.buyerId)"
							v-if="detail.status == 4 || detail.status == 2 ||detail.status == 0 ||detail.status == 5">联系买家</v-button>
						<v-button type="active" v-if="detail.status == 1 || (detail.status == 2&&detail.delivery == 2)"
							@click="cancelOrder(detail)" style="margin-left: 20rpx;">取消订单</v-button>
					</template>
				</view>
			</view>
		</view>
		<empty v-if="list.length == 0"></empty>
		<!-- 发货弹框 -->
		<u-popup :show="fhShow" @close="close" @open="open">
			<view>
				<view class="fhTitle">填写发货信息</view>
				<!-- <view class="name inputClass">
					<view class="" style="font-size: 30rpx;font-weight: 700;margin:0 20rpx;width: 27%;">收货人姓名</view>
					<u--input placeholder="请填写收货人姓名" border="none" v-model="fhInfo.name" style="font-size: 28rpx;"
						fontSize="14"></u--input>
				</view>
				<view class="name inputClass">
					<view class="" style="font-size: 30rpx;font-weight: 700;margin:0 20rpx;width: 27%;">收货人手机号</view>
					<u--input placeholder="请填写收货人手机号" border="none" v-model="fhInfo.name" style="font-size: 28rpx;"
						fontSize="14"></u--input>
				</view> -->
				<view class="name inputClass">
					<view class="" style="font-size: 30rpx;font-weight: 700;margin:0 20rpx;width: 27%;">快递单号</view>
					<u--input type="text" placeholder="请填写快递单号" border="none" v-model="fhInfo.orderNumber"
						style="font-size: 28rpx;" fontSize="14"></u--input>
				</view>
				<view class="" style="color: #ffc234;text-align: center;padding: 10rpx 18rpx 0 18rpx;font-size: 28rpx;">
					{{tipsText}}
				</view>
				<view class="fhBtn">
					<view class="fhBtn_" @click="sendGoods">提交</view>
					<view class="fhBtn_" @click="sendGoodsno">无需单号发货</view>
				</view>
			</view>
		</u-popup>
	</view>
</template>


<script>
	// import exchangeCard from './components/exchangeCard.vue'

	export default {
		components: {
			// exchangeCard
		},
		data() {
			return {
				fhInfo: {
					orderNumber: ''
				}, //发货信息
				fhShow: false,
				type: 1,
				tabIndex: 0,
				wmcdCurrent: '',
				page: 1,
				list: [],
				commitotal: 0,
				tabList: [
					// {
					// 	name: '待付款',
					// 	id: '0'
					// },
					{
						name: '待发货',
						id: '1'
					}, {
						name: '待收货',
						id: '2'
					},
					{
						name: '待评价',
						id: '3'
					},
					{
						name: '已完成',
						id: '4'
					},
					// {
					// 	name: '已取消',
					// 	id: '5'
					// }
				],
				shearchText: '',
				orderId: '',
				tipsText: ''
			}
		},
		computed: {
			tabItem() {
				return [{
					name: '全部',
					id: ''
				}, ...this.tabList.map(item => ({
					name: item.name,
					id: item.id
				}))]
			}
		},
		onPullDownRefresh() {
			this.page = 1
			this.getFanList()
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				this.getFanList()
			}
		},
		onLoad() {
			// 卖家发货提示文字
			this.$Request.getT('/app/common/type/820').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.tipsText = res.data.value
					}
				}
			});
		},
		onShow() {
			this.getFanList()
		},
		methods: {
			cancelOrder(item) {
				let data = {
					orderId: item.orderId
				}
				uni.showLoading({
					title: '正在取消订单'
				})
				this.$Request.postT('/app/orders/appCancelOrder', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '取消成功'
							})
							setTimeout(() => {
								this.page = 1
								this.getFanList()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						this.fhShow = false
						this.fhInfo.orderNumber = ''
					})
			},
			childShowVideo(event, detail, type) {
				// 原生方法阻止事件冒泡
				event.stopPropagation();
				detail.videoShow = true
				console.log(detail.videoShow, "detail.videoShow")
			},
			// 订单状态文字
			// 0 待支付 1 待发货 2 待收货 3 待评价 4 已完成 5 已取消
			orderStatusText(val) {
				if (val == 0) {
					return "待付款"
				} else if (val == 1) {
					return "待发货"
				} else if (val == 2) {
					return "待收货"
				} else if (val == 3) {
					return "待评价"
				} else if (val == 4) {
					return "已完成"
				} else {
					return "已取消"
				}
			},
			// 发货弹出层
			open() {
				// console.log('open');
			},
			close() {
				this.fhShow = false
				// console.log('close');
			},
			fhBtn(orderId) {
				this.fhShow = true
				this.orderId = orderId
			},
			// 不填写单号发货
			sendGoodsno() {
				uni.showLoading({
					title: '请稍后...'
				})
				let data = {
					orderId: this.orderId
				}
				this.$Request.postT('/app/orders/appSendGoods', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '提交成功,请等待买家收货!',
								icon: 'none'
							})
							setTimeout(() => {
								this.page = 1
								this.getFanList()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						this.fhShow = false
						this.fhInfo.orderNumber = ''
					})
			},
			// 确认发货
			sendGoods() {
				uni.showLoading({
					title: '请稍后...'
				})
				if (!this.fhInfo.orderNumber) {
					uni.showToast({
						title: '请填写快递单号',
						icon: 'none'
					})
					return
				}
				let data = {
					orderId: this.orderId,
					trackingNumber: this.fhInfo.orderNumber
				}
				this.$Request.postT('/app/orders/appSendGoods', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '发货信息提交成功,请等待买家收货!',
								icon: 'none'
							})
							setTimeout(() => {
								this.page = 1
								this.getFanList()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						this.fhShow = false
						this.fhInfo.orderNumber = ''
					})
			},
			// 筛选
			// shearchBtn() {
			// 	this.getFanList()
			// 	console.log(this.shearchText, "shearchTextshearchText")
			// },
			// 点击顶部tab
			onclickItem(val, index) {
				console.log(val, "aaaaaaaaaaaa")
				if (uni.getStorageSync('userId')) {
					this.tabIndex = index
					this.statusId = val.id
					this.page = 1
					this.getFanList()
				} else {
					uni.showModal({
						title: '提示',
						content: '您还未登录,请先登录',
						success: function(res) {
							if (res.confirm) {
								console.log('用户点击确定');
								uni.reLaunch({
									url: '/pages/public/login'
								})
							} else if (res.cancel) {
								console.log('用户点击取消');
							}
						}
					})
				}
			},
			// 获取我卖出的商品列表
			getFanList() {
				uni.showLoading({
					title: '加载中...'
				})
				let data;
				if (this.tabIndex == 0) {
					data = {
						page: this.page,
						limit: 10,
						orderNumber: this.shearchText
					}
				} else {
					data = {
						page: this.page,
						limit: 10,
						status: this.statusId,
						orderNumber: this.shearchText
					}
				}
				this.$Request.getT('/app/orders/getTbOrdersList', data).then(
					res => {
						uni.hideLoading()
						// * 0：待付款
						// * 1：待发货
						// * 2：待收货
						// * 3：待评价(已完成)
						if (res.code == 0) {
							res.data.records.map(item => {
								let videoShow;
								item.videoShow = false
							})
							if (this.page == 1) {
								this.list = res.data.records
							} else {
								this.list = [...this.list, ...res.data.records]
							}
							this.commitotal = res.data.total
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						this.shearchText = ''
					})
			},
		}
	}
</script>


<style lang="scss" scoped>
	::v-deep .tab_list {
		width: 100%;
		justify-content: space-between !important;
	}

	.text_hid {
		white-space: nowrap;
		overflow: hidden;
		text-overflow: ellipsis;
		width: 100%;
	}

	::v-deep .uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	.fhTitle {
		padding: 30rpx 0;
		text-align: center;
		font-size: 34rpx;
		font-weight: 700;
	}

	.inputClass {
		display: flex;
		align-items: baseline;
		padding: 30rpx 0;
		width: calc(100% - 60rpx);
		margin: auto;
		border-bottom: 1rpx #f1f2f4 solid;
		// margin-bottom: 20rpx;
	}

	.fhBtn {
		width: calc(100% - 70rpx);
		margin: 30rpx auto;
		display: flex;
		justify-content: space-between;
	}

	.fhBtn_ {
		width: calc((100% - 30rpx)/2);
		background-color: #27AE60;
		padding: 20rpx 0;
		border-radius: 20rpx;
		text-align: center;
		font-size: 32rpx;
		font-weight: 600;
	}

	.tag {
		font-size: 24rpx;
		color: #999;
		position: relative;

		&:not(:first-child) {
			margin-left: 30rpx;

			&::before {
				content: '';
				position: absolute;
				width: 2rpx;
				height: 20rpx;
				left: -14rpx;
				top: 50%;
				transform: translateY(-50%);
				background: #999;
			}
		}
	}

	.my_exchange {
		background: #F5F5F5;
	}

	.inactive {
		margin-right: 30rpx;
	}

	.active {
		// margin-right: 30rpx;
	}

	::v-deep .u-cell__body {
		padding: 0 !important;
	}

	.type_1 {
		::v-deep .u-tabs__wrapper__nav__item {
			padding-left: 60rpx;
			padding-right: 60rpx;
		}
	}
</style>