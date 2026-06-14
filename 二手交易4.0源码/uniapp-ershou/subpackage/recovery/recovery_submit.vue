<template>
	<view class="recovery_submit container">
		<v-navbar back-text="提交订单" bg-color="transparent"></v-navbar>
		</u-navbar>
		<view class="back"></view>
		<view class="content">
			<v-card>
				<view class="obj_info">
					<view class="f32 c000" style="margin-bottom: 16rpx;">{{goodInfo.brandName}} {{goodInfo.recoveryName}}</view>
					<view class="f24 c999">{{allAttributes.join('+')}}</view>
				</view>
				<view class="flex alic sb" style="padding-top: 16rpx;">
					<view class="flex alib">
						<text style="font-size: 40rpx;color: #000;">￥<text
								style="font-size: 66rpx;font-weight: 550;margin-right: 10rpx;">{{totalPrice}}</text></text>
						<text class="f26 c666">预估回收价</text>
					</view>
					<v-button type="inactive" height="66rpx"
						@click="navigate('/subpackage/recovery/recovery_category')">重新估价</v-button>
				</view>
			</v-card>
			<v-card>
				<view class="step">
					<view class="step_item flex jc alic current_step">1.估价下单</view>
					<view class="step_item flex jc alic">2.上门/到店</view>
					<view class="step_item flex jc alic">3.专业质检</view>
					<view class="step_item flex jc alic">4.收款到账</view>
				</view>
				<u-cell-group :border="false">
					<u-cell title="回收方式">
						<scroll-view slot="label" :scroll-x="true" style="width:100%">
							<u-radio-group v-model="checkboxValue1" placement="row" shape="circle" active-color="#FFE60F"
								icon-size="24rpx">
								<u-radio :customStyle="{ marginBottom: '8px' }" v-for="(item, index) in checkboxList" :key="index"
									:label="item.name" :name="item.name" @change="checkboxChange($event,item)">
								</u-radio>
							</u-radio-group>
						</scroll-view>
					</u-cell>
					<u-cell title="取件时间" :border="false">
						<view slot="label">
							<u-cell-group :border="false">
								<u-cell :is-link="true">
									<view slot="title" class="f28 c333" @click="show = true">{{smhsdate || '取件时间'}}</view>
								</u-cell>
							</u-cell-group>
						</view>
					</u-cell>
					<view class="clear_p">
						<u-cell title="上门地址" :border="false">
							<view slot="label" class="label_serve">
								<u-cell-group :border="false" :customStyle="{ paddingBottom: '0' }">
									<u-cell :label="address.province+address.city+address.district+address.addressDetail" :is-link="true"
										:border="false" v-if="Object.keys(address).length"
										@click="navigate('/mine/address/index?choose=choose')">
										<view slot="title" class="f28 c333" style="font-weight: 500;color: #333333;">{{address.userName}}
											{{address.userPhone}}
										</view>
									</u-cell>
									<u-cell label="选择上门地址" :is-link="true" :border="false" v-else
										@click="navigate('/mine/address/index?choose=choose')">
									</u-cell>
								</u-cell-group>
							</view>
						</u-cell>
					</view>
				</u-cell-group>
			</v-card>
			<v-card>
				<view class="flex sb serve">
					<view class="flex">
						<view class="serve_text f32 bold flex-c alic">
							<text class="nowrap">服务</text>
							<text class="nowrap">承诺</text>
						</view>
						<u-icon name="arrow-right" color="#AC693F"></u-icon>
					</view>
					<view class="serve_icon grid_3">
						<view class="flex-c alic">
							<image
								src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/d98079f1e8c8829e4b3693abd57d2770.png"
								mode="scaleToFill" />
							<text class="f24 c333">无忧退</text>
						</view>
						<view class="flex-c alic">
							<image
								src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/1cddd3f092d8263f941ac3cbc701de86.png"
								mode="scaleToFill" />
							<text class="f24 c333">护隐私</text>
						</view>
						<view class="flex-c alic">
							<image
								src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/83be4d4ce9793de669a891e49953d45e.png"
								mode="scaleToFill" />
							<text class="f24 c333">无差价</text>
						</view>
					</view>
				</view>
			</v-card>

			<view class="footer_weixin">
				<image v-if="showAgree" @tap="isShowAgree"
					src="https://api.shengqianxiong.com.cn/img/20201112/669aa8946cfb4ebdb459d57193c0ebca.png"
					style="width: 36upx;height: 36upx;"></image>
				<image v-else @tap="isShowAgree"
					src="https://api.shengqianxiong.com.cn/img/20201112/1e9102fc891f4d86a13c7b2ba6921cba.png"
					style="width: 36upx;height: 36upx;"></image>
				<text style="margin-left: 10upx;margin-right: 0;">我已阅读并同意</text>
				<navigator url="/mine/setting/xieyi?type=511" open-type="navigate" style="color: #FFE60F;">《平台信用回收用户须知》
				</navigator>
			</view>
			<view class="flex jc">
				<v-button type="active" width="686rpx" height="100rpx" font-size="32rpx" @click="confirmQrtj">确认提交</v-button>
			</view>
		</view>
		<!-- 取件时间 -->
		<u-datetime-picker :show="show" v-model="value1" :minDate="todayData" mode="datetime" @confirm="confirmDate"
			@cancel="cancelDate"></u-datetime-picker>
	</view>
</template>


<script>
	import icons from './importIcon'
	export default {
		data() {
			return {
				showAgree: false, //协议是否选择
				show: false,
				value1: Number(new Date()),
				checkboxValue1: '上门取件',
				smhsdate: '', //上门回收时间
				checkboxValue2: '',
				checkboxList: [{
						name: '上门取件',
						id: '1'
					},
					{
						name: '快递邮寄',
						id: '2'
					},
					// {
					// 	name: '自行邮寄',
					// 	id: '3'
					// },
				],
				icons: Object.freeze(icons),
				address: {},
				goodId: '',
				goodInfo: {},
				allAttributes: [], //规格
				deliveryStatus: '1', //取件方式ID
				deliveryTime: '', //取件时间给后端传的（年月日时分秒）
				todayData: '',
				totalPrice: ''
			}
		},
		onLoad(option) {
			this.totalPrice = option.totalPrice
			this.goodId = option.goodId
			this.getAddlist()
			this.getGoodsById()
		},
		onShow() {
			uni.$once('getUserAddress', data => {
				this.address = data
			})
			this.todayData = Date.now() + 3600000;
			console.log(this.todayData, "this.todayData")
		},
		methods: {
			// 获取商品详情
			getGoodsById() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					goodId: this.goodId, //this.goodId
					loginUserId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/goods/getGoodsById', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							this.goodInfo = res.data.data
							this.goodInfo.specifications.map(item => {
								item.attributes.map(itm => {
									this.allAttributes.push(itm.attName)
								})
							})
							console.log(this.allAttributes, "allAttributes")
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						console.log(res, "ddddddddddd")
					})
			},
			// 取件时间
			confirmDate(e) {
				console.log(e, "eeeeeeeeeee")
				this.show = false
				this.convertDateStringToTimestamp(e.value)
			},
			// 时间戳转日期+时分
			convertDateStringToTimestamp(dateString) {
				var time = new Date(dateString);
				var y = time.getFullYear();
				var M = time.getMonth() + 1;
				var d = time.getDate() < 10 ? '0' + time.getDate() : time.getDate()
				var h = time.getHours() < 10 ? '0' + time.getHours() : time.getHours();
				var m = time.getMinutes() < 10 ? '0' + time.getMinutes() : time.getMinutes();
				var s = time.getSeconds() < 10 ? '0' + time.getSeconds() : time.getSeconds();
				this.smhsdate = M + '月' + d + '日' + ' ' + h + ':' + '00'
				this.deliveryTime = y + '-' + M + '-' + d + ' ' + h + ':' + m + ':' + s
				console.log(this.deliveryTime, "this.deliveryTime")
			},
			cancelDate() {
				this.show = false
			},
			checkboxChange(e, item) {
				this.deliveryStatus = item.id
				console.log(item, "444444444444");
			},
			checkboxChange_protocol(e) {
				console.log(e, "333333333333333");
			},
			// 获取用户地址
			getAddlist() {
				this.$Request.getT('/app/address/getAddressList').then(res => {
					if (res.code == 0) {
						res.data.records.map(item => {
							if (item.addressDefault = 1) {
								this.address = item
							}
						})
						console.log(this.address, "this.address")
					} else {}
				})
			},
			// 提交估价
			confirmQrtj() {
				let data = {
					goodId: this.goodId, //商品ID
					addressId: this.address.addressId, //地址ID
					deliveryTime: this.deliveryTime, //取件时间
					deliveryStatus: this.deliveryStatus, //取件方式
					retrieveType: '0',
					orderMoney: this.totalPrice
				}
				if (this.showAgree != true) {
					uni.showToast({
						title: '请已阅读并同意《平台信用回收用户须知》',
						icon: 'none'
					})
					return
				}
				if (!this.deliveryTime) {
					uni.showToast({
						title: '请选择取件时间',
						icon: 'none'
					})
					return
				}
				if (!this.address.addressId) {
					uni.showToast({
						title: '请选择取件地址',
						icon: 'none'
					})
					return
				}
				this.$Request.postT('/app/orders/placeOrder', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.showToast({
							title: '提交估价成功'
						})
						setTimeout(() => {
							uni.reLaunch({
								url: '/pages/index/index'
							})
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			isShowAgree() {
				this.showAgree = !this.showAgree
			},
		}
	}
</script>


<style lang="scss" scoped>
	::v-deep.u-navbar--fixed {
		z-index: 9;
	}

	.recovery_submit {
		.back {
			position: fixed;
			left: 0;
			right: 0;
			top: 0;
			height: 400rpx;
			background: linear-gradient(#FFF3BF 70%, transparent 100%);
			z-index: 0;
		}

		.content {
			position: relative;
			z-index: 1;
			padding: 30rpx 0;

			.obj_info {
				padding: 20rpx 0;
				padding-bottom: 30rpx;
				position: relative;

				&::before {
					content: '';
					position: absolute;
					width: 100%;
					height: 2rpx;
					background: #f0f0f0;
					bottom: 0;
					left: 0;
				}
			}

			.step {
				display: flex;
				position: relative;
				height: 50rpx;

				.current_step {
					background: #FFE60F !important;
					font-weight: bold;
				}

				.step_item {
					$item_distance: 150rpx;

					position: absolute;
					min-width: 176rpx;
					height: 50rpx;
					font-size: 24rpx;
					background: #F5F5F5;
					clip-path: polygon(0 0, 159rpx 0, 176rpx 25rpx, 159rpx 50rpx, 0 50rpx, 17rpx 25rpx);

					&:first-child,
					&:last-child {
						min-width: 162rpx;
					}

					&:first-child {
						left: 0;
						clip-path: polygon(0 0, 145rpx 0, 162rpx 25rpx, 145rpx 50rpx, 0 50rpx);
					}

					&:last-child {
						right: 0;
						clip-path: polygon(0 0, 100% 0, 100% 100%, 0 100%, 10% 50%);
					}

					&:nth-child(2) {
						left: $item_distance;
					}

					&:nth-child(3) {
						right: $item_distance;
					}
				}
			}

			.serve {
				position: relative;
				padding: 0 24rpx;

				&::before {
					content: '';
					position: absolute;
					left: 175rpx;
					top: 50%;
					transform: translateY(-50%);
					height: 66rpx;
					width: 2rpx;
					background: #ebebeb;
				}

				&_text {
					width: 66rpx;
					color: #AC693F;
					letter-spacing: 4rpx;
					margin-right: 22rpx;
				}

				&_icon {
					image {
						width: 48rpx;
						height: 48rpx;
						margin-bottom: 12rpx;
					}
				}
			}

			.grid_3 {
				// @include grid-layout(3, 82rpx)
				display: grid;
				grid-template-columns: repeat(3, 1fr);
				grid-column-gap: 82rpx;
				grid-row-gap: 0rpx;
				// grid-layout($col, $colGap, $rowGap: 0rpx)
				// @include grid-layout(3, 40rpx, 40rpx);
			}

			.clear_p {
				::v-deep.u-cell__body {
					padding: 0 !important;
				}

				.label_serve {
					::v-deep.u-cell__body {
						padding-top: 16rpx !important;
					}
				}
			}

			::v-deep.u-cell__title-text {
				font-size: 30rpx !important;
				color: #333 !important;
				font-weight: bold;
			}

			::v-deep.u-cell__body {
				padding-left: 0 !important;
				padding-right: 0 !important;
			}

			::v-deep.u-checkbox {
				margin-top: 12rpx;
				margin-bottom: 0rpx !important;
				margin-right: 56rpx;
			}
		}
	}

	.check_active {
		::v-deep.u-icon__icon {
			color: #000 !important;
		}
	}

	::v-deep.u-radio__text {
		font-size: 28rpx !important;
	}

	::v-deep.u-radio-group {
		padding-top: 12rpx;
		justify-content: space-between;

		.u-radio {
			margin-bottom: 0 !important;
		}
	}

	.footer_weixin {
		display: flex;
		align-items: center;
		justify-content: center;
		font-size: 24upx;
		color: #999999;
		margin: 4% auto;
	}
</style>