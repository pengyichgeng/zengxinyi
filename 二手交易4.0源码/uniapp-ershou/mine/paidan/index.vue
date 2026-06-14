<template>
	<view class="my_exchange container">
		<view class="flex alic sb pl32 pr32 pt24 bf">
			<view style="width: 100%;">
				<u-search placeholder="输入订单号" v-model="shearchText" :show-action="false" :clearabled="false"
					:inputStyle="{ fontSize: '24rpx' }" @search="getFanList"></u-search>
			</view>
		</view>
		<view class="bf">
			<custom-tabs :data="tabItem" :current="tabIndex" @changeTab="onclickItem" scroll-into-view :paidan="paidan"
				:value="value">
			</custom-tabs>
		</view>
		<!-- <u-badge :type="type" max="99" :value="value" numberType="limit"></u-badge> -->
		<view class="exchange_card pt28 pl32 pr32 mt24 mb24 bf pb28" v-if="list&&list.length>0"
			v-for="(detail, index) in list" :key="index" @click="navigate('/mine/paidan/paidanDet?orderId='+detail.orderId)">
			<view class="" style="display: flex;padding-bottom: 20rpx;">
				<view class="" style="width: 140rpx;height: 140rpx;border-radius: 12rpx;margin-right: 20rpx;">
					<image :src="detail.brandImg" mode="" style="width: 100%;height: 100%;border-radius: 12rpx;"></image>
				</view>
				<view class="" style="padding-bottom: 20rpx;">
					<view class="u-font-16  text-bold " style="font-size: 32rpx;font-weight: bold;padding-bottom: 18rpx;">
						{{detail.label||''}} {{detail.recoveryName||''}}
					</view>
					<view class="hidden" style="font-size: 26rpx;color: #999999;width: 450rpx;">回收地址:{{detail.addressDetail}}
					</view>
					<view class="" style="font-size: 26rpx;color: #999999;">取件时间:{{detail.deliveryTime}}</view>
				</view>
			</view>
			<view class="operate" style="border-top: 1rpx solid #E6E6E6;padding-top: 30rpx;">
				<!-- 1可申诉；2申诉中；3申诉未通过；4申诉通过；5用户发起投诉；6用户投诉被拒绝 -->
				<view class=""
					style="color: #30312C;background-color: #FFFBDE;width: 120rpx;height: 46rpx;line-height: 50rpx;border-radius: 8rpx;font-size: 24rpx;text-align: center;">
					{{orderStatusText(detail.status)}}
				</view>
				<view class="flex" v-if="detail.status != 7">
					<v-button type="inactive" @click="callUser(detail.sellerPhone)"
						style="margin-right: 10rpx;color: #666666;">联系TA</v-button>
					<v-button type="active" @click="open(detail.orderId)"
						style="margin-right: 10rpx;color: #2D2D2D;">修改金额</v-button>
					<v-button type="active" v-if="detail.status == 8" @click="goQrsh(detail)"
						style="margin-right: 10rpx;margin-left: auto;">确认收货</v-button>
				</view>
			</view>
		</view>
		<empty v-if="list.length == 0"></empty>
		<!-- 修改金额 -->
		<u-popup :show="showPopup" mode="bottom" @close="close">
			<!-- <view class="popupTitle">商品留言</view> -->
			<view class="fabBtn_">
				<u--input placeholder="输入修改金额~" border="surround" v-model="commentText" @change="change" class="input"
					type="number"></u--input>
				<view class="fabBtn" @click="modifyInfo">确定</view>
			</view>
		</u-popup>
	</view>
</template>


<script>
	export default {
		data() {
			return {
				showPopup: false,
				commentText: '',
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
					// {
					// 	name: '待回收',
					// 	id: '6'
					// },
					{
						name: '待收货',
						id: '8'
					},
					{
						name: '已回收 ',
						id: '7'
					},
					// {
					// 	name: '已取消',
					// 	id: '5'
					// }
				],
				shearchText: '',
				orderId: '',
				statusId: '',
				type: "warning",
				value: '',
				paidan: 1,
				time: ''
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
			uni.showLoading({
				title: '加载中...'
			})
			this.getFanList();
			this.getCountpd();
			this.time = setInterval(d => { //定时器，定时去调取聊天未读消息
				this.getCountpd();
				this.getFanList();
			}, 3000);
		},
		onUnload() {
			clearInterval(this.time)
		},
		methods: {
			getCountpd() {
				this.$Request.getT('/app/orders/countByRecycleUserId').then(
					red => { //审核状态通知
						if (red.code == 0) {
							this.value = red.data
						}
					})
			},
			goQrsh(item) {
				let that = this;
				uni.showModal({
					title: '提示',
					content: '是否确认收货？',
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
			close() {
				this.showPopup = false
			},
			open(orderId) {
				this.showPopup = true
				this.orderId = orderId
			},
			modifyInfo() {
				if (!this.commentText) {
					uni.showToast({
						title: '请输入修改金额',
						icon: 'none'
					})
					return
				}
				let data = {
					orderId: this.orderId,
					totalPrice: this.commentText
				}
				uni.showLoading({
					title: '修改中...'
				})
				this.$Request.postT('/app/orders/updateRecycleOrder', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '修改成功'
							})
							setTimeout(() => {
								this.getOrdersDetail()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						this.showPopup = false
						this.commentText = ''
					})
			},
			callUser(phone) {
				uni.makePhoneCall({
					phoneNumber: phone
				});
			},
			// 订单状态文字
			// 1可申诉；2申诉中；3申诉未通过；4申诉通过
			orderStatusText(val) {
				// if (val == 6) {
				// 	return "待回收"
				// } else 
				if (val == 7) {
					return "已回收 "
				} else if (val == 8) {
					return "待收货"
				}
			},
			onclickItem(val, index) {
				console.log(val, "aaaaaaaaaaaa")
				if (uni.getStorageSync('userId')) {
					this.page = 1
					this.list = []
					this.tabIndex = index
					this.statusId = val.id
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
			// 获取我的派单
			getFanList() {
				// uni.showLoading({
				// 	title: '加载中...'
				// })
				let data = {
					page: this.page,
					limit: 10,
					userId: uni.getStorageSync('userId'),
					status: this.statusId
				}
				if (this.shearchText) {
					data.orderNumber = this.shearchText
				}
				this.$Request.getT('/app/orders/getRecycleAppTbOrdersList', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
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
						// this.shearchText = ''
					})
			},
		}
	}
</script>


<style lang="scss" scoped>
	.exchange_card {
		width: calc(100% - 60rpx);
		margin: auto;
		border-radius: 20rpx;
		margin-top: 26rpx;
	}

	::v-deep.u-badge {
		position: fixed;
		bottom: 87%;
		left: 56%;
	}

	.fabBtn_ {
		width: calc(100% - 60rpx);
		margin: auto;
		display: flex;
		justify-content: space-between;
		align-items: center;
	}

	.fabBtn {
		background-color: #FFE60F;
		color: #333333;
		margin: 30rpx auto;
		padding: 0 30rpx;
		text-align: center;
		border-radius: 12rpx;
		// font-size: 30rpx;
		font-weight: 600;
		margin-left: 20rpx;
		line-height: 80rpx;
		height: 80rpx;
	}

	.input {
		width: calc(100% - 180rpx);
		margin: 50rpx auto;
	}

	.hidden {
		text-overflow: ellipsis;
		white-space: nowrap;
		overflow: hidden;
	}

	.operate {
		display: flex;
		justify-content: space-between;
		align-items: baseline;
	}

	::v-deep.tab-item {
		width: 130rpx;
		height: 60rpx;
		padding: 0 !important;
		margin-top: 20rpx;
		margin-bottom: 20rpx;
		text-align: center;
		line-height: 60rpx !important;
		background-color: #F2F2F2;
		border-radius: 40rpx;
		color: #999999;
	}

	::v-deep.active {
		background-color: #FFE60F !important;
	}

	::v-deep.custom-tabs .left-tab .tab-item::after {
		background-color: transparent;
	}

	::v-deep.tab_list {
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

	::v-deep.u-cell__body {
		padding: 0 !important;
	}

	.type_1 {
		::v-deep.u-tabs__wrapper__nav__item {
			padding-left: 60rpx;
			padding-right: 60rpx;
		}
	}
</style>