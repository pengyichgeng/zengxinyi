<template>
	<view class="u-skeleton">
		<view class="padding">
			<view class="bg u-fillet-skeleton" style="border-radius: 25rpx 25rpx 0 0;">
				<view class="" style="padding: 30rpx 25rpx 0rpx 25rpx;">
					<view class=" u-flex" style="justify-content: space-between;"
						@click="navigate('/mine/address/index?choose=choose')">
						<view class="u-flex-1 text-white margin-left-xs">
							<view v-if="Object.keys(this.currentAddress).length == 0" class="padding-tb"
								style="font-weight: 600;font-size: 30rpx;">请选择地址</view>
							<view v-else>
								<view class="u-font-16  text-bold"> {{currentAddress.province||''}} {{currentAddress.city||''}}
									{{currentAddress.district||''}}{{currentAddress.addressDetail||''}}
								</view>
								<view class="u-font-14 margin-top-sm u-tips-color flex justify-between">
									<view style="color: #333333;">{{currentAddress.userName||''}}<text
											class="margin-left-sm">{{currentAddress.userPhone||''}}</text>
									</view>
								</view>
							</view>
						</view>
						<u-icon name="arrow-right" color="#999999"></u-icon>
					</view>
				</view>
				<view style="position: relative;top: 5upx;">
					<image src="/static/images/line.png" style="width: 100%;height: 8rpx;"></image>
				</view>
			</view>
			<view class=" bg radius u-skeleton-fillet margin-top " style="padding: 25rpx;border-radius: 26rpx;">
				<view class=" u-flex" style="position: relative;">
					<view class="u-m-r-10" style="width: 120rpx;height: 120rpx;margin-right: 20rpx;">
						<image :src="goodInfo.coverImg" mode="" style="width: 100%;height: 100%;border-radius: 12rpx;"></image>
					</view>
					<view class="u-flex-1 text-white margin-left-xs">
						<view class="u-font-16  text-bold u-line-1" style="width: 480rpx;font-size: 32rpx;">
							{{goodInfo.goodTitle||''}}
						</view>
						<view class="goods_description_tags flex"
							style="flex-wrap: nowrap;margin-bottom: 8rpx;padding-top: 10rpx;align-items: center;">
							<view class="tag nowrap">{{goodInfo.brandName || ''}}</view>
							<view class="tag nowrap" v-if="goodInfo.degreeName">{{ goodInfo.degreeName || ''}}</view>
						</view>
						<view class="" :style="{fontSize:goodInfo.goodPrice == '0'?'34rpx':'38rpx'}"><text style="font-size: 28rpx;"
								v-if="goodInfo.goodPrice">￥</text>{{goodInfo.goodPrice?goodInfo.goodPrice:'面议'}}
						</view>
					</view>

				</view>
			</view>
			<view class="padding bg margin-top radius u-skeleton-fillet" style="border-radius: 26rpx;">
				<view class="flex justify-between ">
					<view class="text-lg" style="color: #1E1F31;font-size: 30rpx;">配送方式
					</view>
					<!-- 0--邮寄 1--包邮 2--自取 -->
					<view class="text-white">{{(goodInfo.delivery == 0?'邮寄':(goodInfo.delivery == 2?'自提':'包邮'))||'暂无'}}</view>
				</view>
				<view class="flex justify-between margin-top-lg" v-if="goodInfo.delivery == 0">
					<view class="text-lg" style="color: #1E1F31;font-size: 30rpx;">邮费
					</view>
					<view class="text-white">{{goodInfo.freeMoney || ''}}元</view>
				</view>
				<view class="flex justify-between  margin-top-lg">
					<view class="text-lg" style="color: #1E1F31;font-size: 30rpx;">价格
					</view>
					<view class="text-white" v-if="goodInfo.goodPrice">
						{{Number(goodInfo.goodPrice).toFixed(2) || '0'}}元
					</view>
				</view>
				<view class="flex justify-between  margin-top-lg" v-if="ticketList && ticketList.length>0"
					style="align-items: center;">
					<view class="text-lg" style="color: #1E1F31;font-size: 30rpx;">优惠劵</view>
					<view class="text-white"
						style="display: flex;justify-content: space-between;margin-right: -10rpx;align-items: center;"
						@click="navigate(`/mine/ticket/myList?price=`+goodInfo.goodPrice+'&couponId='+discountId)">
						{{discountAmount?discountAmount:'立即使用'}}<text v-if="discountAmount">元</text>
						<u-icon name="arrow-right" color="#999999"></u-icon>
					</view>
				</view>
			</view>
			<view class="padding bg margin-top radius u-skeleton-fillet" style="border-radius: 26rpx;">
				<view class="flex justify-between">
					<view class="text-lg" style="color: #1E1F31;margin-right: 20upx;font-size: 30rpx;">备注说明</view>
					<textarea v-model="remark" class="text-white text-df flex-sub" placeholder="选填,请先和商家协商一致"
						placeholder-style="text-align: right;" style="height: 200upx;text-align: right;"></textarea>
				</view>
			</view>
		</view>
		<view class="text-white flex justify-between cu-bar foot bg padding-lr" style="color: #333333;">
			<view>
				实付：<text>￥</text><text style="font-size: 38upx;margin-top: 8upx;font-weight: 600;">{{totalPirce||'0'}}</text>
			</view>
			<view class="" style="width: 200rpx;">
				<u-button class="custom-style" @click="orderpay" shape="circle" :hairline="false">立即支付
				</u-button>
			</view>
		</view>
		<u-popup :show="showPay" mode="bottom" border-radius="14" :closeable="true" @close="close">
			<view
				style="width: 100%;text-align: center;font-size:38rpx;font-weight: bold;margin-top:15rpx;margin-bottom: 80rpx;">
				选择支付方式
			</view>
			<view style="display: flex;height: 100upx;align-items: center;padding: 20upx 30rpx;"
				v-for="(item,index) in payList" :key='index'>
				<view style="display: flex;width:80%;align-items: center;">
					<image :src="item.image" style="width: 55upx;height: 55upx;border-radius: 50upx;"></image>
					<view style="font-size: 30upx;margin-left: 20upx;width: 70%;">{{item.name}}
					</view>
				</view>
				<view style="width: 20%;display: flex;justify-content: flex-end;">
					<radio-group name="payWay" style="margin-left: 20upx;" @tap='selectWay(item.id)'>
						<label class="tui-radio">
							<radio color="#FFE60F" :checked="payWay === item.id ? true : false" />
						</label>
					</radio-group>
				</view>
			</view>
			<view style="display: flex;height: 100upx;align-items: center;padding: 20upx 30rpx;" v-if="balance > 0">
				<view style="display: flex;width:80%;align-items: center;">
					<image src="/static/order/lingqian.png" style="width: 55upx;height: 55upx;border-radius: 50upx;"></image>
					<view style="font-size: 30upx;margin-left: 20upx;width: 70%;">余额
					</view>
				</view>
				<view style="width: 20%;display: flex;justify-content: flex-end;">
					<radio-group name="payWay" style="margin-left: 20upx;" @tap='selectWay(1)'>
						<label class="tui-radio">
							<radio color="#FFE60F" :checked="payWay === 1 ? true : false" />
						</label>
					</radio-group>
				</view>
			</view>
			<view
				style="width: 690rpx;height: 80rpx;background:#FFE60F;text-align: center;line-height: 80rpx;border-radius: 50rpx;margin: 30rpx;"
				@tap="addOrder()">确认支付</view>
		</u-popup>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				currentAddress: {}, //地址
				goodId: '',
				goodInfo: {},
				goodPrice: '', //商品价格加邮费
				ticketList: [], //优惠券
				discountAmount: '', //优惠券金额
				sfPrice: '', //最终实付金额
				discountId: '', //优惠券Id
				buyNum: 1,
				remark: '',
				id: '',
				order: {},
				price: 0,
				totalprice: 0,
				isVip: false,
				mobile: '',
				name: '',
				cityaddress: '',
				detailaddress: '',
				latitude: '',
				longitude: '',
				province: '',
				city: '',
				district: '',
				startTime: '',
				show: false,
				params: {
					year: true,
					month: true,
					day: true,
					hour: true,
					minute: false,
					second: false
				},
				minNum: 1,
				disabled: false,
				addressId: '',
				showPay: false,
				payWay: 0,
				payList: [],
				serviceTimeId: '',
				paySel: false,
				showYouhuijuan: false,
				youhuiList: [],
				couponId: '',
				couponName: '',
				youhuiMoney: 0,
				page: 1,
				limit: 10,
				ordersId: '',
				balance: 0, //余额
				disableMinu: true,
				// totalPirce: '0'
			}
		},
		onLoad(option) {
			let that = this
			console.log(option)
			this.goodId = option.goodId
			this.isVip = uni.getStorageSync('isVIP')
			this.getGoodsById()
			this.getMyList();
			this.getUserAddress()
			// #ifdef MP-WEIXIN
			this.payList = [{
				image: '/static/images/wx.png',
				name: '微信',
				id: 2
			}]
			this.payWay = 2;
			// #endif
			// #ifdef APP
			this.payList = [{
				image: '/static/images/wx.png',
				name: '微信',
				id: 2
			}, {
				image: '../../mine/static/zhifubao.png',
				name: '支付宝',
				id: 3
			}]
			this.payWay = 2;
			// #endif
			// #ifdef H5
			//公众号是否自动登录  237
			this.$Request.get('/app/common/type/108').then(res => {
				if (res.data && res.data.value && res.data.value == '是') {
					let ua = navigator.userAgent.toLowerCase();
					console.log(ua.indexOf('micromessenger'), "ua.indexOf('micromessenger')")
					if (ua.indexOf('micromessenger') !== -1) {
						this.payList = [{
							image: '/static/images/wx.png',
							name: '微信',
							id: 2
						}];
						this.payWay = 2;
					} else {
						this.payList = [{
							image: '../../mine/static/zhifubao.png',
							name: '支付宝',
							id: 3
						}];
						this.payWay = 3;
					}
				} else {
					this.payList = [{
						image: '../../mine/static/zhifubao.png',
						name: '支付宝',
						id: 3
					}];
					this.payWay = 3;
				}
			})
			// #endif
		},
		onShow() {
			uni.$once('getUserAddress', data => {
				this.currentAddress = data
			})
			uni.$once('getDiscountId', data => {
				this.discountId = data.discountId
				this.discountAmount = data.price
			})
			this.getUserInfo()
		},
		computed: {
			totalPirce() {
				let price = 0;
				price = Number(this.discountAmount).toFixed(2) ? Number(this.goodPrice - this.discountAmount).toFixed(2) :
					Number(this.goodPrice).toFixed(2);
				if (Number(price) <= 0) {
					price = 0
				}
				return price
				console.log(price, "priceprice")
			}
		},
		methods: {
			// 数量加减
			valChange(e) {
				if (e.value > 1) {
					this.disableMinu = false
				}
				console.log('当前值为: ' + e.value)
			},
			getUserInfo() {
				let data = {
					userId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/user/selectUserByUserId', data).then(res => {
					if (res.code == 0) {
						this.balance = res.data.balance
					}
				})
			},
			close() {
				this.showPay = false
			},
			// 生成订单
			addOrder() {
				let data = {
					sellerId: this.goodInfo.userId, //卖方用户id
					buyerId: uni.getStorageSync('userId'), //买方用户id
					couponId: this.discountId, //优惠券id
					couponMoney: this.discountAmount, //优惠券金额
					buyNum: '1', //商品数量
					goodId: this.goodInfo.goodId,
					totalPrice: this.goodPrice, //总价
					payWay: this.payWay,
					retrieveType: '1', //是否回收订单：0回收订单  1不是回收订单
					addressId: this.currentAddress.addressId,
					remarks: this.remark,
				}
				if (!this.currentAddress.addressId) {
					uni.showToast({
						title: "请选择收货地址",
						icon: 'none'
					})
					return
				}
				if (!this.payWay) {
					uni.showToast({
						title: "请选择支付方式",
						icon: 'none'
					})
					return
				}
				this.showPay = false
				this.$Request.postT('/app/orders/placeOrder', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						// * 分类（ 1app  2微信二维码支付  3微信小程序 公众号支付 4支付宝APP支付 5支付宝H5支付）
						let payData = {
							orderId: res.data
						}
						if (this.payWay == 2) { //微信小程序
							// #ifdef MP-WEIXIN
							payData.classify = '3'
							this.wxPay(payData)
							// #endif
							// #ifdef H5
							payData.classify = '2'
							this.wxPayH5(payData)
							// #endif
							// #ifdef APP
							payData.classify = '1'
							this.wxPaApp(payData)
							// #endif
						} else if (this.payWay == 3) { //zfb
							// #ifdef H5
							payData.classify = '5'
							this.zhfPay(payData)
							// #endif
							// #ifdef APP
							payData.classify = '4'
							this.zhfPayApp(payData)
							// #endif
						} else if (this.payWay == 1) {
							this.lqPay(payData)
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 3000
						})
					}
				})
			},
			// 零钱支付
			lqPay(payData) {
				uni.showLoading({
					title: '支付中'
				})
				this.$Request.postT('/app/userMoney/moneyPayIndent', payData).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '支付成功',
							icon: 'none'
						});
						setTimeout(function() {
							uni.redirectTo({
								url: '/subpackage/my_activity/my_exchange?type=3'
							})
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					uni.hideLoading();
				})
			},
			// 微信app支付
			wxPaApp(payData) {
				let that = this;
				uni.showLoading({
					title: '支付中'
				})
				this.$Request.postT('/app/wxPay/payOrder', payData).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							console.log(JSON.stringify(res.data), "JSON.stringify(red.data)")
							that.setPayment('wxpay', JSON.stringify(res.data));
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
			setPayment(name, order) {
				let that = this;
				uni.requestPayment({
					provider: name,
					orderInfo: order, //微信、支付宝订单数据
					success: function(res) {
						// uni.removeStorageSync('EditAddress')
						uni.showLoading({
							title: '支付成功',
							icon: 'none'
						});
						uni.hideLoading();
						setTimeout(function() {
							uni.redirectTo({
								url: '/subpackage/my_activity/my_exchange?type=3'
							})
						}, 500)
						console.log("成功成功")
					},
					fail: function(err) {
						uni.hideLoading();
						console.log(err, "失败失败")
					}
				});
			},
			// 微信H5支付
			wxPayH5(payData) {
				let that = this;
				uni.showLoading({
					title: '支付中'
				})
				this.$Request.postT('/app/wxPay/payOrder', payData).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							that.callPay(res.data);
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
			callPay: function(response) {
				if (typeof WeixinJSBridge === "undefined") {
					if (document.addEventListener) {
						document.addEventListener('WeixinJSBridgeReady', this.onBridgeReady(response), false);
					} else if (document.attachEvent) {
						document.attachEvent('WeixinJSBridgeReady', this.onBridgeReady(response));
						document.attachEvent('onWeixinJSBridgeReady', this.onBridgeReady(response));
					}
				} else {
					this.onBridgeReady(response);
				}
			},
			onBridgeReady: function(response) {
				console.log('response', response)
				let that = this;
				if (!response.package) {
					return;
				}
				WeixinJSBridge.invoke(
					'getBrandWCPayRequest', {
						"appId": response.appid, //公众号名称，由商户传入
						"timeStamp": response.timestamp, //时间戳，自1970年以来的秒数
						"nonceStr": response.noncestr, //随机串
						"package": response.package,
						"signType": response.signType, //微信签名方式：
						"paySign": response.sign //微信签名
					},
					function(res) {
						if (res.err_msg === "get_brand_wcpay_request:ok") {
							console.log('2222')
							// 使用以上方式判断前端返回,微信团队郑重提示：
							//res.err_msg将在用户支付成功后返回ok，但并不保证它绝对可靠。
							// uni.removeStorageSync('EditAddress')
							uni.showLoading({
								title: '支付成功',
								icon: 'none'
							});
							uni.hideLoading();
							setTimeout(function() {
								uni.redirectTo({
									url: '/subpackage/my_activity/my_exchange?type=3'
								})
							}, 500)
						} else {
							uni.hideLoading();
						}
						WeixinJSBridge.log(response.err_msg);
					}
				);
			},
			// 微信支付小程序
			wxPay(payData) {
				uni.showLoading({
					title: '支付中'
				})
				this.$Request.postT('/app/wxPay/payOrder', payData).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							let paymentParams = res.data
							console.log(res.data, "2222")
							// 发起支付
							uni.requestPayment({
								appId: paymentParams.appid,
								timeStamp: paymentParams.timestamp.toString(),
								nonceStr: paymentParams.noncestr,
								package: paymentParams.package,
								signType: paymentParams.signType,
								paySign: paymentParams.sign,
								success: function(res) {
									console.log('支付成功');
									setTimeout(function() {
										uni.redirectTo({
											url: '/subpackage/my_activity/my_exchange?type=3'
										})
									}, 500)
								},
								fail: function(err) {
									console.log('支付失败', err);
								}
							});
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
			// 支付宝APP支付
			zhfPayApp(payData) {
				let that = this;
				uni.showLoading({
					title: '支付中'
				})
				this.$Request.postT('/app/aliPay/payOrder', payData).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							that.setPayment('alipay', res.data);
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
			// 支付宝H5支付
			zhfPay(payData) {
				uni.showLoading({
					title: '支付中'
				})
				this.$Request.postT('/app/aliPay/payOrder', payData).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							const div = document.createElement('div')
							div.innerHTML = res.data //此处form就是后台返回接收到的数据
							document.body.appendChild(div)
							document.forms[0].submit()
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
			// 获取用户优惠券
			getMyList() {
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.getT('/app/couponUser/getMyCouponList?page=1&limit=10&status=0').then(res => {
					if (res.code == 0) {
						uni.hideLoading()
						let data = res.data.records
						for (var i = 0; i < data.length; i++) {
							if (data[i].expirationTime) {
								data[i].expirationTime = data[i].expirationTime.substring(0, 10)
							}
						}
						this.ticketList = res.data.records;
					}
				});
			},
			selectWay: function(id) {
				this.payWay = id;
			},
			// 获取用户地址
			getUserAddress() {
				// addressDefault：非默认   1：默认
				this.$Request.getT('/app/address/getAddressList', {
					page: 1,
					limit: 10
				}).then(res => {
					res.data.records.map(item => {
						if (item.addressDefault == 1) {
							this.currentAddress = item
						}
					})
					// this.currentAddress = ''
					console.log(this.currentAddress, "this.currentAddress")
				})
			},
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
							let freeMoney = this.goodInfo.freeMoney ? this.goodInfo.freeMoney : 0
							this.goodPrice = this.goodInfo.goodPrice + freeMoney
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						console.log(res, "ddddddddddd")
					})
			},
			orderpay() {
				let address = Object.keys(this.currentAddress)
				if (address.length == 0) {
					uni.showToast({
						title: '请添加地址',
						icon: 'none',
						duration: 1000
					})
					return
				}
				this.showPay = true
			},
		},
	}
</script>

<style lang="less" scoped>
	.custom-style {
		width: 300upx;
		background-color: #FFE60F;
		border: none;
	}

	::v-deep .uicon-minus {
		font-size: 20rpx !important;
		line-height: 20rpx !important;
	}

	::v-deep .u-number-box__minus {
		width: 40rpx !important;
		height: 40rpx !important;
	}

	::v-deep .u-number-box__plus {
		width: 40rpx !important;
		height: 40rpx !important;
	}

	::v-deep .uicon-plus {
		font-size: 20rpx !important;
		line-height: 20rpx !important;
	}

	::v-deep .u-number-box__input {
		height: 40rpx !important;
		font-weight: normal;
		font-size: 22rpx !important;
	}

	::v-deep .u-button--info {
		background-color: #FFE60F !important;
		width: 200rpx;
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

	page {
		background-color: #F5F5F5;
	}

	.bg {
		background-color: #FFFFFF;
	}

	.box {
		width: 100%;
		height: 162vh;
		background: rgba(0, 0, 0, 0.7);
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		z-index: 99;

	}

	.paybox {
		width: 750upx;
		height: 857upx;
		background: #FFFFFF;
		border-radius: 32upx 32upx 0upx 0upx;
		position: fixed;
		bottom: 0upx;
		left: 0;
		right: 0;
		z-index: 999;
	}

	.list {
		display: flex;
		flex-wrap: wrap;
		margin-top: 30upx;

		.box1 {
			text-align: center;
			padding: 30upx 20upx;
			background: #F2F2F2;
			color: #000;
			margin-right: 20upx;
			border-radius: 16upx;
			margin-bottom: 20rpx;

			.sel-on {
				color: #45AEFF;

			}
		}

		.active1 {
			border: 1rpx solid #51B5FF;
			background: #EBF7FF;
		}
	}


	.scroll-view {
		width: 100%;
		// height: 100upx;
		white-space: nowrap;
		background: #ffffff;
		// padding-left: 30upx;
	}

	.scroll-item {
		display: inline-block;
		width: 130upx;
		// height: 0upx;
		padding: 25upx 10upx;
		background: #F7F7F7;
		margin-right: 30upx;
		border-radius: 16upx;
		text-align: center;
		// line-height: 60upx;
	}

	.active {
		background: #EBF7FF;
		color: #51B5FF;

	}

	.listbox {
		/* background: #FFFFFF; */
		background: #F5F5F5;
		margin: 30rpx 30rpx;
		border-radius: 24rpx;
		padding: 30rpx 0;
	}

	.btn {
		color: #FD3C44;
		border: 1rpx solid #FD3C44;
		border-radius: 55upx;
		padding: 8upx 25upx;
	}

	.noyouhui {
		color: #FD3C44;
		border: 1rpx solid #FD3C44;
		border-radius: 15upx;
		display: inline-block;
		padding: 5rpx 20rpx;
	}
</style>