<template>
	<view class="my_exchange_deail">
		<view class="back"></view>
		<view class="content">
			<view class="order_status flex alic">
				<image src="" style="width: 73rpx;height: 73rpx;margin-right: 20rpx;" mode="scaleToFill"
					src="../../static/order/ywc.png" />
				<view class="flex-c">
					<view class="title f34 c000" style="font-weight: bold;">{{orderStatusText(orderInfo.status)}}</view>
					<view class="label f26 c000">订单{{orderStatusText(orderInfo.status)}}，感谢您的支持</view>
				</view>
			</view>
			<v-card v-if="orderInfo&&goodInfo">
				<u-cell-group :border="false">
					<u-cell @click="navigate('/subpackage/goodDetail/goodDetail?goodId=' + goodInfo.goodId)">
						<view slot="icon" style="width: 160rpx;height: 160rpx;border-radius: 16rpx;overflow: hidden;" class="mr24">
							<u-image width="160rpx" height="160rpx" :src="goodInfo.coverImg" v-if="goodInfo.coverImg"></u-image>
							<template v-else-if="goodInfo.videos&&goodInfo.videos!=null&&goodInfo.videoShow == false"
								style="border-radius: 12rpx;width: 100%;height: 100%;">
								<image src="/static/images/sp.png" mode="" style="border-radius: 12rpx;width: 100%;height: 100%;"
									@click.stop="childShowVideo($event)">
								</image>
							</template>
							<template v-if="goodInfo.videoShow == true" style="border-radius: 12rpx;width: 100%;height: 100%;">
								<video id="myVideo" :src="goodInfo.videos.split(',')[0]" controls
									style="border-radius: 12rpx;width: 100%;height: 100%;"></video>
							</template>
						</view>
						<view slot="title" class="f32 c333 bold text_hid" style="line-height: 48rpx;width: 420rpx;">
							{{goodInfo.goodTitle || ''}}
						</view>
						<view slot="label" class="flex sb alic">
							<text class="f28 c333">X{{orderInfo.buyNum || '0'}}</text>
							<text class="f34 c333 bold">￥{{goodInfo.goodPrice || '0'}}</text>
						</view>
					</u-cell>
				</u-cell-group>
				<view class="order_rows pt30">
					<view class="flex sb alic" style="margin-bottom: 15rpx;">
						<text class="f28 c333">寄件方式</text>
						<text class="f26 c666">{{orderInfo.delivery == 0?'邮寄':(orderInfo.delivery == 1?'包邮':'自取')}}</text>
					</view>
					<view class="flex sb alic" style="margin-bottom: 15rpx;" v-if="orderInfo.delivery == 0">
						<text class="f28 c333">运费</text>
						<text class="f26 c666">{{goodInfo.freeMoney || '0'}}元</text>
					</view>
					<view class="flex sb alic" style="margin-bottom: 15rpx;" v-if="orderInfo.couponMoney">
						<text class="f28 c333">优惠券</text>
						<text class="f26 c666">满减{{orderInfo.couponMoney || '0'}}元</text>
					</view>
					<view class="flex sb alic" style="margin-bottom: 15rpx;" v-if="orderInfo.remarks">
						<text class="f28 c333">备注</text>
						<text class="f26 c666">{{orderInfo.remarks}}</text>
					</view>
					<view class="flex sb alic">
						<text class="nowrap f26 c333">合计</text>
						<text style="color:#FF0000;" class="f38 bold">￥{{orderInfo.totalPrice || '0'}}</text>
					</view>
				</view>
			</v-card>
			<v-card v-if="orderInfo">
				<view class="order_bcard">
					<view class="flex sb alic">
						<text class="f28 c333 nowrap">订单编号: </text>
						<view class="flex alic">
							<text class="f28 c999 nowrap">{{orderInfo.orderNumber || ''}}</text>
							<view class="f24 c333 copy" @click="copyHref(0)">复制</view>
						</view>
					</view>
					<view class="flex sb alic" v-if="orderInfo.trackingNumber&&orderInfo.trackingNumber!=null">
						<text class="f28 c333 nowrap">快递单号: </text>
						<view class="flex alic">
							<text class="f28 c999 nowrap">{{orderInfo.trackingNumber || ''}}</text>
							<view class="f24 c333 copy" @click="copyHref(1)">复制</view>
						</view>
					</view>
					<view class="flex sb" v-if="addressInfo" style="margin-right: 10rpx;">
						<text class="f28 c333 nowrap">收货地址: </text>
						<view class="" style="display: flex;justify-content: flex-end;">
							<view class="" style="width: 76%;">
								<view class="f28 c999 " style="width: 100%;">
									{{addressInfo.province}}{{addressInfo.city}}{{addressInfo.district}}{{addressInfo.addressDetail}}
								</view>
								<view class="f28 c999" style="padding-top: 6rpx;">{{addressInfo.userName}} {{addressInfo.userPhone}}
								</view>
							</view>
							<view class="f24 c333 copy" @click="copyHref(2)" style="height: 38rpx;margin-right: -8rpx;">复制</view>
						</view>
					</view>
					<view class="flex sb alic" v-if="type == 3">
						<text class="f28 c333 nowrap">卖家昵称: </text>
						<text class="f28 c999 nowrap">{{orderInfo.sellerName || ''}}</text>
					</view>
					<view class="flex sb alic" v-else>
						<text class="f28 c333 nowrap">买家昵称: </text>
						<text class="f28 c999 nowrap">{{orderInfo.buyerName|| ''}}</text>
					</view>
					<view class="flex sb alic" v-if="orderInfo.createTime">
						<text class="f28 c333 nowrap">下单时间: </text>
						<text class="f28 c999 nowrap">{{orderInfo.createTime|| ''}}</text>
					</view>
					<view class="flex sb alic" v-if="orderInfo.payTime">
						<text class="f28 c333 nowrap">付款时间: </text>
						<text class="f28 c999 nowrap">{{orderInfo.payTime || '暂无'}}</text>
					</view>
					<view class="flex sb alic" v-if="orderInfo.status == 1&&orderInfo.sendTime">
						<text class="f28 c333 nowrap">发货时间: </text>
						<text class="f28 c999 nowrap">{{orderInfo.sendTime|| '等待卖家发货'}}</text>
					</view>
					<view class="flex sb alic" v-if="orderInfo.status == 1&&orderInfo.dealTime">
						<text class="f28 c333 nowrap">成交时间: </text>
						<text class="f28 c999 nowrap">{{orderInfo.dealTime|| '暂无'}}</text>
					</view>
					<view class="flex sb alic" v-if="orderInfo.status == 5&&orderInfo.cancelTime">
						<text class="f28 c333 nowrap">取消时间: </text>
						<text class="f28 c999 nowrap">{{orderInfo.cancelTime|| '暂无'}}</text>
					</view>
				</view>
			</v-card>
		</view>
		<view class="" style="height: 120rpx;"></view>
		<view class="contact flex alic jce" v-if="orderInfo">
			<v-button type="inactive" v-if="type == 3"
				@click="navigate('/pages/message/chat?goodId='+orderInfo.goodId+'&byNickName='+orderInfo.sellerName+'&byUserId='+orderInfo.sellerId)">联系卖家</v-button>
			<v-button type="inactive" v-else
				@click="navigate('/pages/message/chat?goodId='+orderInfo.goodId+'&byNickName='+orderInfo.buyerName+'&byUserId='+orderInfo.buyerId)">联系买家</v-button>
			<v-button type="active" v-if="orderInfo.trackingNumber&&(orderInfo.status != 0 || orderInfo.status != 5)"
				@click="takeWl()">查看物流</v-button>
			<v-button type="active" v-if="type == 3&&orderInfo.status == 0" @click="goPay()">立即支付</v-button>
			<v-button type="active"
				v-if="(orderInfo.status == 1||orderInfo.status == 0|| (orderInfo.status == 2&&orderInfo.delivery == 2))&&type == 3"
				@click="cancelOrder()">取消订单</v-button>
			<v-button type="active"
				v-if="(orderInfo.status == 1|| (orderInfo.status == 2&&orderInfo.delivery == 2))&&type == 2"
				@click="cancelOrder()">取消订单</v-button>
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
				style="width: 690rpx;height: 80rpx;background:#FFE60F;color:#FFFFFF;text-align: center;line-height: 80rpx;border-radius: 50rpx;margin: 30rpx;"
				@tap="addOrder()">确认支付</view>
		</u-popup>
		<u-popup :show="showPopup" mode="bottom" @close="close">
			<!-- <view class="popupTitle">商品留言</view> -->
			<view class="fabBtn_">
				<u--input placeholder="说点什么吧~" border="surround" v-model="commentText" @change="change"
					class="input"></u--input>
				<view class="fabBtn" @click="saveGoodsMessage">发布</view>
			</view>
		</u-popup>
	</view>
</template>


<script>
	export default {
		data() {
			return {
				orderInfo: {},
				orderId: '',
				type: '', //买到的标识
				goodInfo: {},
				addressInfo: {},
				showPay: false,
				payWay: 0,
				payList: [],
				showPopup: false, //留言弹框
				commentText: '', //留言内容
				balance: ''
			}
		},
		onLoad(option) {
			this.orderId = option.orderId
			this.type = option.type
			// #ifdef MP-WEIXIN
			this.payList = [
				// {
				// 	name: '余额', //1余额 2微信 3支付宝
				// 	id: 1
				// },
				{
					image: '/static/images/wx.png',
					name: '微信',
					id: 2
				}
			]
			this.payWay = 2;
			// #endif
			// #ifdef H5
			this.payList = [
				// {
				// 	name: '余额', //1余额 2微信 3支付宝
				// 	id: 1
				// },
				{
					image: '../../mine/static/zhifubao.png',
					name: '支付宝',
					id: 3
				}
			]
			this.payWay = 3;
			// #endif
			// #ifdef APP
			this.payList = [
				// {
				// 	name: '余额', //1余额 2微信 3支付宝
				// 	id: 1
				// },
				{
					image: '/static/images/wx.png',
					name: '微信',
					id: 2
				}, {
					image: '../../mine/static/zhifubao.png',
					name: '支付宝',
					id: 3
				}
			]
			this.payWay = 2;
			// #endif
			this.getOrdersDetail()
			this.getUserInfo()
		},
		methods: {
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
			// 查看物流
			takeWl() {
				this.$queue.showLoading('查询中...');
				var expressNumber = this.orderInfo.trackingNumber;
				if (this.orderInfo.trackingNumber) {
					var exNum = this.orderInfo.trackingNumber.slice(0, 2)
					var phNum = this.addressInfo.userPhone.slice(7, 11)
					if (exNum == 'SF') {
						expressNumber = this.orderInfo.trackingNumber + ':' + phNum
					} else {
						expressNumber = this.orderInfo.trackingNumber + ':' + phNum
					}
				}
				this.$Request.getT('/app/orders/getLogistics', {
					trackingNumber: expressNumber
				}).then(res => {
					if (res.code == 0) {
						this.$queue.setData('selectOption', res.result);
						// if (res.result.list.length == 0) {
						// 	uni.showToast({
						// 		title: '物流单号有误请联系发货人',
						// 		icon: "none",
						// 		duration: 3000
						// 	})
						// } else {
						uni.navigateTo({
							url: './search'
						});
						// }
					} else {
						uni.showToast({
							title: res.msg,
							icon: "none"
						})
					}
					console.log(res, "查看物流")
					uni.hideLoading();
				})
			},
			childShowVideo(event, detail, type) {
				// 原生方法阻止事件冒泡
				event.stopPropagation();
				this.goodInfo.videoShow = true
			},
			cancelOrder() {
				let data = {
					orderId: this.orderInfo.orderId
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
								this.getOrdersDetail()
							}, 50)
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
			change(e) {
				console.log('change', e);
			},
			// 添加/修改商品留言
			saveGoodsMessage() {
				if (!this.commentText) {
					uni.showToast({
						title: '请输入留言内容',
						icon: 'none'
					})
					return
				}
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					userId: uni.getStorageSync('userId'),
					goodId: this.goodId, //this.goodId
					messageContent: this.commentText
				}
				this.$Request.postJson('/app/goodsMessage/saveGoodsMessage', data).then(res => {
					this.showPopup = false
					uni.hideLoading()
					if (res.code == 0) {
						setTimeout(() => {
							this.getGoodsMessageList()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					this.commentText = ''
				})
			},
			close() {
				this.showPay = false
			},
			selectWay: function(id) {
				this.payWay = id;
			},
			goPay() {
				this.showPay = true
			},
			addOrder() {
				let payData = {
					orderId: this.orderInfo.orderId,
					totalPrice: this.orderInfo.totalPrice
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
							uni.navigateBack();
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
							uni.navigateBack();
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
								uni.navigateBack();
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
										uni.navigateBack();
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
			// 订单状态文字
			// 0 待支付 1 待发货 2 待收货 3 待评价 4 已完成 5 已取消
			orderStatusText(val) {
				if (val == 0) {
					//1--从发布好物进入 2--从我发布的  3我买到的页面
					// if (this.type == '3') {

					// }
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
			// 复制
			copyHref(type) {
				let data;
				if (type == 0) {
					data = this.orderInfo.orderNumber
				} else if (type == 1) {
					data = this.orderInfo.trackingNumber
				} else {
					data = this.addressInfo.province + this.addressInfo.city + this.addressInfo.district + this.addressInfo
						.addressDetail +
						this.addressInfo.userName + this.addressInfo.userPhone
				}
				uni.setClipboardData({
					data: data,
					success: r => {
						this.$queue.showToast('复制成功');
					}
				});
			},
			//获取地址详情
			getAddressInfo() {
				this.$Request.getT('/app/address/getAddressInfo?addressId=' + this.orderInfo.addressId).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							this.addressInfo = res.data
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
							this.getGoodsById()
							this.getAddressInfo()
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
			// 获取商品详情
			getGoodsById() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					goodId: this.orderInfo.goodId, //this.goodId
					loginUserId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/goods/getGoodsById', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							let videoShow;
							res.data.data.videoShow = false
							this.goodInfo = res.data.data
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						console.log(res, "ddddddddddd")
					})
			},
		}
	}
</script>


<style lang="scss" scoped>
	.order_status {
		margin: 20rpx 0 40rpx 60rpx;
	}

	// ::v-deep.u-cell__title {

	// 	text-overflow: ellipsis;
	// 	white-space: nowrap;
	// 	overflow: hidden;
	// 	width: 20%;
	// 	border: solid;
	// }

	.text_hid {
		text-overflow: ellipsis;
		white-space: nowrap;
		overflow: hidden;
		// width: 20%;
		// border: solid;
	}

	::v-deep.uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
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
			background: #FFE60F;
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