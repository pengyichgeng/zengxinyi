<template>
	<view class="my_exchange_deail">
		<view class="back"></view>
		<view class="content">
			<v-card>
				<view class="flex-c">
					<view class="" style="font-weight: 800;color: #333333;font-size: 38rpx;text-align: center;">
						{{orderStatusText(orderInfo.status)}}...
					</view>
				</view>
			</v-card>
			<v-card>
				<view class="" style="display: flex;align-items: center;">
					<view class="">
						<image src="/mine/static/dz.png" mode="" style="width: 36rpx;height: 39rpx;margin-right: 30rpx;"></image>
					</view>
					<view class="" style="width: 80%;margin-right: 30rpx;">
						<view class="u-font-16 text-bold "> {{addressInfo.province}} {{addressInfo.city}}
							{{addressInfo.district}}{{addressInfo.addressDetail}}
						</view>
						<view class="u-font-14 margin-top-sm u-tips-color flex justify-between">
							<view style="color: #333333;">{{addressInfo.userName||''}}<text
									class="margin-left-sm">{{addressInfo.userPhone||''}}</text>
							</view>
						</view>
					</view>
					<view class="" style="border-left: 1rpx solid #E6E6E6;padding:0 0rpx 0 30rpx;" @tap="bindGps()">
						<image src="/mine/static/dh.png" mode="" style="width: 46rpx;height: 46rpx;"></image>
					</view>
				</view>
			</v-card>
			<v-card>
				<view class="" style="display: flex;align-items: center;">
					<view class="">
						<image :src="orderInfo.brandImg" mode=""
							style="width: 140rpx;height: 140rpx;margin-right: 20rpx;border-radius: 16rpx;"></image>
					</view>
					<view class="hidden" style="">
						<view class="u-font-16  text-bold " style="font-size: 32rpx;font-weight: bold;padding-bottom: 18rpx;">
							{{orderInfo.label||''}} {{orderInfo.recoveryName||''}}
						</view>
						<view class="" style="font-size: 26rpx;color: #999999;padding-bottom: 10rpx;">{{allAttributes.join('/')}}
						</view>
						<view class="" style="font-size: 26rpx;color: #999999;">取件时间:{{orderInfo.deliveryTime||''}}</view>
					</view>
				</view>
			</v-card>
			<v-card>
				<view class="order_bcard">
					<view class="flex sb" style="align-items: baseline;">
						<view class="f30 c333">其他信息 </view>
					</view>
					<view class="flex sb alic">
						<text class="f28 c999 nowrap">预估价: </text>
						<text class="f28 c999 nowrap">{{orderInfo.orderMoney||'0'}}元</text>
					</view>
					<view class="flex sb alic" v-if="orderInfo.status == 7">
						<text class="f28 c999 nowrap">实付金额: </text>
						<text class="f28 c999 nowrap">{{orderInfo.totalPrice||'0'}}元</text>
					</view>
					<view class="flex sb alic">
						<text class="f28 c999 nowrap">订单号: </text>
						<view class="flex alic">
							<text class="f28 c999 nowrap">{{orderInfo.orderNumber||'暂无'}}</text>
							<view class="f24 c999 copy" @click="copyHref()">复制</view>
						</view>
					</view>
					<view class="flex sb alic">
						<text class="f28 c999 nowrap">下单时间: </text>
						<text class="f28 c999 nowrap">{{orderInfo.createTime||'0'}}</text>
					</view>
				</view>
			</v-card>
		</view>
		<view class="" style="display: flex;justify-content: space-evenly;" v-if="orderInfo.status != 7">
			<view class=" f28 c333 " @click="callUser()"
				style="text-align: center;line-height: 70rpx;background-color:#E6E6E6;width:300rpx;border-radius: 40rpx;margin-top: 25rpx;">
				联系TA</view>
			<view class=" f28 c333 " @click="showPopup = true"
				style="text-align: center;line-height: 70rpx;background-color:#FFE60F;width:300rpx;border-radius: 40rpx;margin-top: 25rpx;">
				修改金额
			</view>
		</view>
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
				show: false,
				value1: Number(new Date()),
				orderInfo: {},
				complaintId: '',
				type: '', //买到的标识
				goodInfo: {},
				addressInfo: {},
				showPay: false,
				payWay: 0,
				payList: [],
				showPopup: false, //留言弹框
				commentText: '', //留言内容
				fhShow: false,
				callShopHs: '', //联系服务商电话
				allAttributes: [],
				deliveryTime: '',
				smhsdate: '',
				complaintInfo: {},
				address: ''
			}
		},
		onLoad(option) {
			this.orderId = option.orderId
			this.getOrdersDetail()
		},
		onShow() {},
		methods: {
			// 复制
			copyHref() {
				uni.setClipboardData({
					data: this.orderInfo.orderNumber,
					success: r => {
						this.$queue.showToast('复制成功');
					}
				});
			},
			close() {
				this.showPopup = false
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
					orderId: this.orderInfo.orderId,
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
					phoneNumber: this.orderInfo.sellerPhone
				});
			},
			// 一键导航
			bindGps(latitude, longitude, name, detailsadd) {
				console.log(latitude, longitude, name, detailsadd)
				let that = this
				uni.openLocation({
					latitude: that.addressInfo.lat - 0, //要去的纬度-地址       
					longitude: that.addressInfo.lng - 0, //要去的经度-地址
					name: this.address, //地址名称
					address: this.addressInfo.addressDetail, //详细地址名称
					success: function() {
						console.log('导航成功');
					},
					fail: function(error) {
						console.log(error)
					}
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
			//获取地址详情
			getAddressInfo() {
				this.$Request.getT('/app/address/getAddressInfo?addressId=' + this.orderInfo.addressId).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							this.addressInfo = res.data
							this.address = res.data.province + res.data.city
							res.data.district
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
			// 获取订单详情
			getOrdersDetail() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					orderId: this.orderId,
					userId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/orders/getAppOrdersDetail', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							this.orderInfo = res.data
							this.orderInfo.specifications.map(item => {
								item.attributes.map(itm => {
									this.allAttributes.push(itm.attName)
								})
							})
							this.getAddressInfo()
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
		}
	}
</script>


<style lang="scss" scoped>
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
		white-space: nowrap;
		overflow: hidden;
		text-overflow: ellipsis;
	}

	::v-deep.u-cell__title {
		height: 160rpx;
		justify-content: space-evenly;
	}

	.grid_item {
		display: flex;
		width: 100%;
		margin: 30rpx 0;
		flex-wrap: wrap;

		image {
			width: calc((100%/3) - 20rpx);
			height: 220rpx;
			border-radius: 12rpx;
			margin-right: 10rpx;
			margin-bottom: 10rpx;
		}
	}

	.order_status {
		margin: 20rpx 0 40rpx 60rpx;
	}

	.fhTitle {
		padding: 30rpx 0;
		text-align: center;
		font-size: 34rpx;
		border-bottom: solid 1rpx #ebebeb;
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

	.my_exchange_deail {
		background: #F5F5F5;
		position: relative;

		.back {
			// position: absolute;
			// top: 0;
			// left: 0;
			width: 100%;
			height: 321rpx;
			// background:  #FFE60F;
			// z-index: 0;
		}

		.content {
			margin-top: -40%;

			// position: absolute;
			// top: 0;
			// // left: 0;
			.order_rows {
				&>view {
					&:not(:last-child) {
						margin-bottom: 42rpx;
					}
				}
			}

			.order_bcard {
				&>view {
					&:not(:last-child) {
						margin-bottom: 24rpx;
					}
				}
			}

			.copy {
				border: 2rpx solid #999;
				padding: 0 6rpx;
				border-radius: 6rpx;
				margin-left: 12rpx;
			}

		}

		.contact {
			box-sizing: border-box;
			position: fixed;
			bottom: 0;
			left: 0;
			width: 100%;
			height: 120rpx;
			background: #fff;
			padding: 0 30rpx;

			::v-deep.btn {
				margin-left: 38rpx;
			}
		}
	}

	::v-deep.u-cell__body {
		padding: 0 !important;
		padding-bottom: 36rpx !important;
	}

	::v-deep.card_content {
		padding: 36rpx !important;
	}
</style>