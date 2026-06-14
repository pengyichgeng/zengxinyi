<template>
	<view class="my_exchange_deail">
		<view class="back"></view>
		<view class="content">
			<v-card>
				<view class="flex-c">
					<view class="title f32 c000" style="font-weight: 700;">投诉内容</view>
				</view>
				<view class="order_rows ">
					<view class="radius"
						style="color:#8d8d8d;background-color: #eaeaea;margin-top: 30rpx;font-size: 24rpx;padding: 20rpx;">
						{{complaintInfo.wrongExplain}}
					</view>
				</view>
				<view class="flex-c pt30" v-if="complaintInfo.complaintImg">
					<view class="title f32 c000" style="font-weight: 700;">附件</view>
				</view>
				<view class="" v-if="complaintInfo.complaintImg">
					<view class="grid_item">
						<image :src="item" mode="" v-for="item in complaintInfo.complaintImg.split(',')"></image>
					</view>
				</view>
			</v-card>
		</view>
		<view class="contact">
			<view class=" f28 c333 " @click="navigate('/mine/mytousu/complain?complaintId='+complaintId)"
				style="text-align: center;line-height: 70rpx;background-color:#27AE60;width: calc(100% - 120rpx);margin: auto;border-radius: 40rpx;margin-top: 25rpx;">
				立即申诉</view>
		</view>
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
				complaintInfo: {}
			}
		},
		onLoad(option) {
			this.complaintId = option.complaintId
			this.getOrdersDetail()
		},
		onShow() {},
		methods: {
			// 获取订单详情
			getOrdersDetail() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					complaintId: this.complaintId,
					userId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/orders/findComplaint', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							this.complaintInfo = res.data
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
		background-color: #27AE60;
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
			// background:  #27AE60;
			// z-index: 0;
		}

		.content {
			margin-top: -35%;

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