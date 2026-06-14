<template>
	<view class="my_exchange container">
		<!-- <view class="flex alic sb pl32 pr32 pt24 bf">
			<view style="width: 100%;">
				<u-search placeholder="搜索我的商品" v-model="shearchText" :show-action="false" :clearabled="false"
					:inputStyle="{ fontSize: '24rpx' }" @search="getFanList"></u-search>
			</view>
		</view> -->
		<view class="bf">
			<custom-tabs :data="tabItem" :current="tabIndex" @changeTab="onclickItem" scroll-into-view>
			</custom-tabs>
		</view>
		<view class="exchange_card pt28 pl32 pr32 mt24 mb24 bf" v-if="list&&list.length>0" v-for="(detail, index) in list"
			:key="index" style="padding-bottom: 20rpx;">
			<view style="padding-bottom: 22rpx;display: flex;justify-content: space-between;">
				<view>{{orderStatusText(detail.status)}}</view>
				<view>创建时间：{{detail.createTime||''}}</view>
			</view>
			<view class="good_info flex" style="padding-bottom: 22rpx;align-items: flex-end;">
				<view style="width: 150rpx;height: 150rpx;">
					<image :src="detail.brandImg" v-if="detail" style="border-radius: 12rpx;width: 100%;height: 100%;" mode="">
					</image>
				</view>
				<view class="flex-c sb ml24" style="height: 100%;width:calc(100% - 150rpx);margin-top: -40rpx;"
					@click="navigate('/subpackage/my_activity/hs_det?orderId='+detail.orderId)">
					<u-cell-group :border="false">
						<u-cell :border="false">
							<text slot="title"
								class="f30 c333 bold">{{ detail.brandName||'' }}&nbsp;{{detail.recoveryName||''}}</text>
							<view slot="label" class="tags flex sb alic" style="padding: 0;width: 100%;">
								<view class="goods_description_tags flex" style="flex-wrap: nowrap;padding: 10rpx 0;">
									<view class="tag">{{detail.ggList.join('/')}}</view>
								</view>
							</view>
						</u-cell>
					</u-cell-group>
					<view class="price f32 bold"><text
							style="color: #999999;font-size: 26rpx;">预估价：</text>￥{{ detail.orderMoney||''}}
					</view>
					<!-- <view class="price f32 bold"><text
							style="color: #999999;font-size: 26rpx;">实付金额：</text>￥{{ detail.orderMoney}}</view> -->
				</view>
			</view>
			<view class="operate flex" style="justify-content: flex-end;">
				<!-- 是否评价isEvaluate 0--否  1--是 -->
				<v-button type="active" v-if="detail.status == 7&&detail.isEvaluate == 0"
					@click="navigate('/subpackage/my_activity/feedback?orderId='+detail.orderId)"
					style="margin-right: 10rpx;">待评价</v-button>
				<v-button type="active" v-if="detail.status == 6 || detail.status == 8" @click="cancelOrder(detail)"
					style="margin-right: 10rpx;">取消订单</v-button>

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
					<u--input type="number" placeholder="请填写快递单号" border="none" v-model="fhInfo.orderNumber"
						style="font-size: 28rpx;" fontSize="14"></u--input>
				</view>
				<view class="fhBtn" @click="sendGoods">提交</view>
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
						name: '待回收',
						id: '6'
					}, {
						name: '待收货',
						id: '8'
					}, {
						name: '已回收',
						id: '7'
					},
					{
						name: '已取消',
						id: '5'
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
			// 回收确认收货文案
			this.$Request.getT('/app/common/type/826').then(res => {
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
				this.$Request.postT('/app/orders/appCancelOrderByType', data).then(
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
			// 确认收货
			goQrsh(item) {
				let that = this;
				uni.showModal({
					title: '提示',
					content: that.tipsText,
					success: function(res) {
						if (res.confirm) {
							console.log('用户点击确定');
							uni.showLoading({
								title: '请稍后...'
							})
							that.$Request.postT('/app/orders/appReceived', {
								orderId: item.orderId
							}).then(res => {
								uni.hideLoading()
								if (res.code == 0) {
									uni.showToast({
										title: '确认收货成功！',
										icon: 'none',
										duration: 1000
									})
									setTimeout(() => {
										this.page = 1
										that.getFanList()
									}, 500)
								} else {
									uni.showToast({
										title: res.msg,
										icon: 'none'
									})
								}
								that.commentText = ''
							})
						} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				})
			},
			// 订单状态文字
			// 0 待支付 1 待发货 2 待收货 3 待评价 4 已完成 5 已取消
			orderStatusText(val) {
				if (val == 6) {
					return "待回收"
				} else if (val == 7) {
					return "已回收"
				} else if (val == 8) {
					return "待收货"
				} else if (val == 5) {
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
			// 确认发货
			sendGoods() {
				uni.showLoading({
					title: '请稍后...'
				})
				let data = {
					orderId: this.orderId,
					trackingNumber: this.fhInfo.orderNumber
				}
				this.$Request.postT('/app/orders/appSendGoods', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '发货信息提交成功,请等待买家收货!'
							})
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
						retrieveType: '0'
					}
				} else {
					data = {
						page: this.page,
						limit: 10,
						status: this.statusId,
						retrieveType: '0'
					}
				}
				if (this.shearchText) {
					data.orderNumber = this.shearchText
				}
				this.$Request.getT('/app/orders/getTbOrdersList', data).then(
					res => {
						uni.hideLoading()
						// * 0：待付款
						// * 1：待发货
						// * 2：待收货
						// * 3：待评价(已完成)
						if (res.code == 0) {
							if (this.page == 1) {
								this.list = res.data.records
							} else {
								this.list = [...this.list, ...res.data.records]
							}

							this.list.map(item => {
								item.ggList = []
								item.specifications.map(itm => {
									itm.attributes.map(itm => {
										item.ggList.push(itm.attName)
									})
								})
							})
							console.log(this.list, 'this.list')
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
	::v-deep .activebtn {
		width: 180rpx !important;
	}

	.footer_weixin {
		display: flex;
		align-items: center;
		justify-content: center;
		font-size: 24upx;
		color: #999999;
		margin: 4% auto;
	}

	.pay {
		display: flex;
		height: 100upx;
		align-items: center;
		padding: 20upx 30rpx;
		border-radius: 24rpx;
		background-color: #FFFFFF;
		width: calc(100% - 60rpx);
		margin: auto;
		padding: 25rpx;
		margin-top: 20rpx;
	}

	.sjaddress {
		border-radius: 24rpx;
		background-color: #FFFFFF;
		width: calc(100% - 60rpx);
		margin: auto;
		padding: 25rpx;
		display: flex;
		align-items: center;
	}

	.addressTag {
		color: #000;
		background-color: #FFE60F;
		border-radius: 6rpx;
		font-size: 24rpx;
		padding: 10rpx 0;
		width: 120rpx;
		text-align: center;
	}

	.pay_ {
		display: flex;
		height: 100upx;
		align-items: center;
		padding: 20upx 30rpx;
		border-radius: 24rpx;
		background-color: #FFFFFF;
		width: calc(100% - 60rpx);
		margin: auto;
		padding: 25rpx;
		margin-top: 20rpx;
	}

	.btnQrgh {
		background-color: #FFE60F;
		color: #000;
		width: calc(100% - 90rpx);
		margin: 30rpx auto;
		font-size: 26rpx;
		height: 88rpx;
		border-radius: 44rpx;
		text-align: center;
		line-height: 88rpx;
	}

	::v-deep .tab_list {
		width: 100%;
		justify-content: space-between !important;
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
		width: calc(100% - 120rpx);
		margin: 30rpx auto;
		background-color: #FFE60F;
		padding: 30rpx 0;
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