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
			<v-card>
				<u-cell-group :border="false">
					<u-cell>
						<view slot="icon" style="width: 160rpx;height: 160rpx;border-radius: 16rpx;overflow: hidden;" class="mr24">
							<u-image width="160rpx" height="160rpx" :src="orderInfo.brandImg"></u-image>
						</view>
						<text slot="title" class="f32 c333 bold"
							style="line-height: 48rpx;">{{orderInfo.label||''}}{{orderInfo.recoveryName||''}}</text>
						<view slot="label" class="flex sb alic">
							{{allAttributes.join(',')}}
							<text class="f26 c333"></text>
						</view>
					</u-cell>
				</u-cell-group>
				<view class="order_rows pt30">
					<view class="flex alic" style="margin-bottom: 0rpx;">
						<text class="f28 c333">取件时间</text>
						<text class="f26 c666" style="margin-left: 28rpx;">{{orderInfo.deliveryTime||''}}</text>
					</view>
					<view class="flex" style="align-items: baseline;">
						<text class="f28 c333">取件地址</text>
						<view class="" style="width: 78%;margin-left: auto;">
							<view class="f26 margin-top-sm u-tips-color flex justify-between c666">
								<view>{{addressInfo.userName||''}}<text class="margin-left-sm">{{addressInfo.userPhone||''}}</text>
								</view>
							</view>
							<view class="f26 c666"> {{addressInfo.province||''}} {{addressInfo.city||''}}
								{{addressInfo.district||''}}{{addressInfo.addressDetail||''}}
							</view>
						</view>
					</view>
					<view class=" f30 c333 margin-top-sm" @click="fhShow = true"
						style="border: solid 1rpx #e8e8e8;width: 250rpx;text-align: center;padding: 10rpx 0;border-radius: 40rpx;"
						v-if="orderInfo.status == 6 || orderInfo.status == 8">
						修改时间/地址</view>
				</view>
			</v-card>
			<v-card>
				<view class="order_rows">
					<view class="flex sb alic" style="margin-bottom: 15rpx;">
						<text class="f28 c999">预估价</text>
						<text class="f26 c999">￥{{orderInfo.orderMoney||''}}元</text>
					</view>
					<view class="flex sb alic" style="margin-bottom: 15rpx;" v-if="orderInfo.status == 7">
						<text class="f28 c333">实付金额</text>
						<text class="f26 c666">￥{{orderInfo.totalPrice||''}}元</text>
					</view>
				</view>
			</v-card>
			<v-card>
				<view class="order_bcard">
					<view class="flex sb" style="align-items: baseline;">
						<view class="f30 c333">订单信息 </view>
						<view class=" f28 c333 margin-top-sm" @click="callShop"
							style="border: solid 1rpx #e8e8e8;width: 180rpx;text-align: center;padding: 10rpx 0;border-radius: 40rpx;">
							联系客服</view>
					</view>
					<view class="flex sb alic">
						<text class="f28 c999 nowrap">订单编号: </text>
						<view class="flex alic">
							<text class="f28 c999 nowrap">{{orderInfo.orderNumber||''}}</text>
							<view class="f24 c999 copy" @click="copyHref()">复制</view>
						</view>
					</view>
					<view class="flex sb alic">
						<text class="f28 c999 nowrap">取件方式: </text>
						<text class="f28 c999 nowrap">{{orderInfo.deliveryStatus == 1?'上门取件':'快递邮寄'}}</text>
					</view>
					<view class="flex sb alic" v-if="orderInfo.deliveryStatus == 2&&orderInfo.trackingNumber">
						<text class="f28 c999 nowrap">物流单号: </text>
						<text class="f28 c999 nowrap">{{orderInfo.trackingNumber||''}}</text>
					</view>
					<view class="flex sb alic">
						<text class="f28 c999 nowrap">创建时间: </text>
						<text class="f28 c999 nowrap">{{orderInfo.createTime||''}}</text>
					</view>
				</view>
			</v-card>
		</view>
		<view class="image_zj" v-if="orderInfo.recycledStatus == 1&&orderInfo.recycledImg">
			<view class="f30 c333" style="padding: 30rpx 0 20rpx 30rpx;font-weight: bold;text-align: center;">质检报告</view>
			<view class="container_image">
				<!-- 当数组长度 <= 2 时，展示为大图或视频 -->
				<view v-if="orderInfo.recycledImg&&orderInfo.recycledImg.length <= 2" class="item-large-container">
					<view v-for="(item, index) in orderInfo.recycledImg" :key="index" class="item-large">
						<image :src="item" class="image-large" mode="aspectFill" @click="previewImage(index)" />
					</view>
				</view>
				<!-- 当数组长度 > 2 时，第一张为大图或视频，剩余为小图或视频网格展示 -->
				<view v-else class="item-grid-container">
					<view class="item-large" v-if="orderInfo.recycledImg">
						<image :src="orderInfo.recycledImg[0]" class="image-large" mode="aspectFill" @click="previewImage(0)" />
					</view>
					<view class="item-grid">
						<!-- 从第二张开始，展示为网格形式 -->
						<view v-for="(row, rowIndex) in itemRows" :key="rowIndex" class="item-row"
							:style="{'grid-template-columns': `repeat(${row.length}, ${100 /row.length}%)`}">
							<view v-for="(item, index) in row" :key="index" class="item-small">
								<image :src="item" class="image-small" mode="aspectFill"
									@click="previewImage(rowIndex * 3 + index + 1)" />
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>
		<view style="height: 140rpx;"></view>
		<view class="contact">
			<view class=" f28 c333 " @click="cancelOrder()"
				:class="orderInfo.deliveryStatus == 2&&orderInfo.trackingNumber?'qxddBtn':'qxddBtn_'"
				v-if="orderInfo.status == 6 || orderInfo.status == 8" style="">
				取消订单</view>
			<view class=" f28 c333 " @click="takeWl()" v-if="orderInfo.deliveryStatus == 2&&orderInfo.trackingNumber"
				:class="orderInfo.deliveryStatus == 2&&orderInfo.trackingNumber?'qxddBtn_':'qxddBtn'"
				style="text-align: center;line-height: 70rpx;border-radius: 40rpx;margin-top: 25rpx;height: 70rpx;background-color: #27AE60;">
				查看物流</view>
		</view>
		<!-- 修改地址/时间弹框 -->
		<u-popup :show="fhShow" @close="close" @open="open" :round="10" :closeable="true">
			<view>
				<view class="fhTitle">修改时间/地址</view>
				<v-card>
					<view class="order_rows ">
						<view class="flex alic sb" style="margin-bottom: 0rpx;border-bottom: solid 1rpx #ebebeb; padding: 30rpx 0;"
							@click="show = true">
							<view class="flex alic ">
								<text class="f28 c666">取件时间</text>
								<text class="f26 c666" style="margin-left: 28rpx;">{{smhsdate}}</text>
							</view>
							<image src="/static/images/right.png" mode="" style="width: 18rpx;height: 26rpx;"></image>
						</view>
						<view class="flex alic sb" style="align-items: baseline;padding: 30rpx 0;"
							@click="navigate('/mine/address/index?choose=choose')">
							<view class="flex alic sb">
								<text class="f28 c666">取件地址</text>
								<view class="" style="width: 75%;">
									<view class="f26 margin-top-sm u-tips-color flex justify-between c666">
										<view>{{addressInfo.userName||''}}<text class="margin-left-sm">{{addressInfo.userPhone||''}}</text>
										</view>
									</view>
									<view class="f26 c666"
										style="text-overflow: ellipsis;white-space: nowrap;overflow: hidden;width: 100%;">
										{{addressInfo.province||''}} {{addressInfo.city||''}}
										{{addressInfo.district||''}}{{addressInfo.addressDetail||''}}
									</view>
								</view>
							</view>
							<image src="/static/images/right.png" mode="" style="width: 18rpx;height: 26rpx;"></image>
						</view>
					</view>
				</v-card>
				<view class="fhBtn" style="padding: 20rpx 0;font-size: 30rpx;border-radius: 40rpx;" @click="modifyInfo">
					确定修改时间/地址
				</view>
			</view>
		</u-popup>
		<!-- 时间弹框 -->
		<u-datetime-picker ref="datetimePicker" :show="show" v-model="value1" mode="datetime" @cancel="cancelDate"
			:formatter="formatter" @confirm="confirmDate"></u-datetime-picker>
		<!-- <u-popup :show="isShowTips" zIndex="99999999" :round="10" :closeable="true" @close="closeTips">
			<view class="tips">
				申请(拨打电话)权限，便于您使用该功能用于联系客服
			</view>
		</u-popup> -->

		<u-popup :show="isShowTips" mode="top">
			<view class="tips">
				申请(拨打电话)权限，便于您使用该功能用于联系客服
			</view>
		</u-popup>
		<u-popup :show="isShowTipcc" mode="top" :closeOnClickOverlay="true">
			<view class="tips">
				申请(获取相册储存)权限，便于您使用该功能用于保存商品图片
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
				orderId: '',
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
				isShowTips: false,
				isShowTipcc: false
			}
		},
		computed: {
			// 将剩余的项目分配到多行，每行最多 3 个项目
			itemRows() {
				const rows = [];
				let currentRow = [];
				let images = this.orderInfo.recycledImg ? this.orderInfo.recycledImg : ''
				for (let i = 1; i < images.length; i++) {
					currentRow.push(images[i]);
					if (currentRow.length === 3) {
						rows.push(currentRow);
						currentRow = [];
					}
				}
				if (currentRow.length) {
					rows.push(currentRow); // 如果最后一行不足 3 个项目，剩下的放在最后一行
				}
				return rows;
			}
		},
		onReady() {
			// 微信小程序需要用此写法
			this.$refs.datetimePicker.setFormatter(this.formatter)
		},
		onLoad(option) {
			this.orderId = option.orderId
			this.$Request.getT('/app/common/type/510').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.callShopHs = res.data.value
					}
				}
			});
			this.getOrdersDetail()
		},
		onShow() {
			uni.$once('getUserAddress', data => {
				this.addressInfo = data
			})
		},
		methods: {
			previewImage(index) {
				// //预览图片
				let that = this;
				const urls = this.orderInfo.recycledImg;
				// #ifdef APP
				// 在弹出选择弹框之前先判断一下是否获取了相册权限
				const sysInfo = uni.getSystemInfoSync()
				if (sysInfo.osName == 'ios') { //ios

				} else { //安卓
					console.log('走这里了')
					var Manifest = plus.android.importClass("android.Manifest");
					var MainActivity = plus.android.runtimeMainActivity();
					let flag = MainActivity.checkSelfPermission(Manifest.permission
						.READ_EXTERNAL_STORAGE)
					console.log(flag); // 查看是否拥有相机权限 -1/0
					if (flag == -1) { //没有授权
						that.isShowTipcc = true
						plus.android.requestPermissions(['android.permission.READ_EXTERNAL_STORAGE'], (
							success) => {
							if (success.deniedAlways && success.deniedAlways.length > 0) {
								that.isShowTipcc = true
								uni.showModal({
									title: '获取您的储存信息',
									content: '您是否允许码兄申请(获取相册储存)权限，便于您使用该功能用于保存商品图片',
									success: function(res) {
										if (res.confirm) {
											uni.openAppAuthorizeSetting({
												success(res) {
													console.log(res)
												}
											})
										} else if (res.cancel) {
											// console.log('用户点击取消');
										}
										that.isShowTipcc = false
									}
								});

							} else {
								that.isShowTipcc = false
							}
						}, (err) => {
							console.log(err)
							that.isShowTipcc = false
						})
						return
					} else {
						that.isShowTipcc = false
					}
				}
				that.isShowTipcc = false
				uni.previewImage({
					current: urls[index], // 当前显示图片的http链接
					urls: urls, // 需要预览的图片http链接列表
				});
				// #endif
				// #ifndef APP
				uni.previewImage({
					current: urls[index], // 当前显示图片的http链接
					urls: urls, // 需要预览的图片http链接列表
				});
				// #endif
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
				console.log(expressNumber, "expressNumberexpressNumber")
				this.$Request.getT('/app/orders/getLogistics', {
					trackingNumber: expressNumber
				}).then(res => {
					if (res.code == 0) {
						this.$queue.setData('selectOption', res.result);
						uni.navigateTo({
							url: './search'
						});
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
			formatter(type, value) {
				if (type === 'year') {
					return `${value}年`
				}
				if (type === 'month') {
					return `${value}月`
				}
				if (type === 'day') {
					return `${value}日`
				}
				if (type === 'hour') {
					return `${value}时`
				}
				if (type === 'minute') {
					return `${value}分`
				}
				return value
			},
			// 发货弹出层
			open() {
				// console.log('open');
			},
			close() {
				this.fhShow = false
				console.log('close');
			},
			closeTips() {
				this.isShowTips = false
			},
			callPhone() {
				let that = this;
				// 首先检查是否已经有权限
				// #ifdef APP
				// 在弹出选择弹框之前先判断一下是否获取了相册权限
				const sysInfo = uni.getSystemInfoSync()
				if (sysInfo.osName == 'ios') { //ios
				} else { //安卓
					console.log('走这里了')
					var Manifest = plus.android.importClass("android.Manifest");
					var MainActivity = plus.android.runtimeMainActivity();
					let flag = MainActivity.checkSelfPermission(Manifest.permission
						.CALL_PHONE)
					console.log(flag); // 查看是否拥有相机权限 -1/0
					if (flag == -1) { //没有授权
						that.isShowTips = true
						plus.android.requestPermissions(['android.permission.CALL_PHONE'], (
							success) => {
							if (success.deniedAlways && success.deniedAlways.length > 0) {
								that.isShowTips = true
								uni.showModal({
									title: '获取您的拨打电话信息',
									content: '您是否允许码兄申请(拨打电话)权限，便于您使用该功能用于联系客服',
									success: function(res) {
										if (res.confirm) {
											uni.openAppAuthorizeSetting({
												success(res) {
													console.log(res)
												}
											})
										} else if (res.cancel) {
											// console.log('用户点击取消');
										}
										that.isShowTips = false
									}
								});
							} else {
								that.isShowTips = false
							}
						}, (err) => {
							console.log(err)
							that.isShowTips = false
						})
						return
					} else {
						that.isShowTips = false
					}
				}
				that.isShowTips = false
				uni.makePhoneCall({
					phoneNumber: uni.getStorageSync('kefuPhone')
				});
				// #endif
				uni.makePhoneCall({
					phoneNumber: uni.getStorageSync('kefuPhone')
				});
			},
			// 联系服务商
			callShop() {
				let that = this;
				// 获取客服
				if (uni.getStorageSync('kefuType') == 1) {
					that.callPhone()
				} else if (uni.getStorageSync('kefuType') == 3) {
					uni.navigateTo({
						url: '/mine/kefu/kefu'
					})
				} else {
					// #ifdef MP-WEIXIN
					try {
						wx.openCustomerServiceChat({
							extInfo: {
								url: that.$queue.getData('kefuUrl')
							},
							corpId: that.$queue.getData('kefuAppId'),
							success(res) {},
							fail(res) {
								console.error(res)
							}
						})
					} catch (error) {
						console.error("catchcatch" + error)
						uni.showToast({
							title: '请更新至微信最新版本'
						});
					}
					// #endif
					// #ifndef MP-WEIXIN
					let url = this.$queue.getData('kefuUrl');
					if (url.indexOf('/pages/') !== -1 || url.indexOf('/my/') !== -1) {
						uni.navigateTo({
							url
						});
					} else {
						//#ifndef H5
						uni.navigateTo({
							url: '/pages/index/webView?url=' + url
						});
						//#endif
						//#ifdef H5
						window.location.href = url;
						//#endif
					}
					// #endif
				}
			},
			// 修改地址和时间
			modifyInfo() {
				let data = {
					orderId: this.orderInfo.orderId,
					deliveryTime: this.deliveryTime,
					addressId: this.addressInfo.addressId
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
						this.fhShow = false
					})
			},
			// 取消订单
			cancelOrder() {
				let data = {
					orderId: this.orderInfo.orderId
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
								this.getOrdersDetail()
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
			change(e) {
				console.log('change', e);
			},
			selectWay: function(id) {
				this.payWay = id;
			},
			goPay() {
				this.showPay = true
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
			// 复制
			copyHref() {
				let data = this.orderInfo.orderNumber;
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
							this.smhsdate = this.orderInfo.deliveryTime
							this.orderInfo.specifications.map(item => {
								item.attributes.map(itm => {
									this.allAttributes.push(itm.attName)
								})
							})
							this.orderInfo.recycledImg = this.orderInfo.recycledImg.split(',')
							console.log(this.allAttributes, "this.allAttributes")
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
	.item-grid-container {
		display: flex;
		flex-direction: column;
		border-radius: 10px;
		/* 给大图或视频添加圆角 */
		overflow: hidden;
		/* 确保内容不会溢出容器 */
	}

	.item-grid {
		display: flex;
		flex-direction: column;
		gap: 1px;
		width: 99.5%;
	}

	.item-row {
		display: grid;
		gap: 1px;
	}

	.item-small {
		position: relative;
		height: 120px;
	}

	.image-small {
		width: 100%;
		height: 120px;
		object-fit: cover;
	}

	.tips {
		width: 100%;
		padding: 30rpx;
		font-size: 26rpx;
		color: #333333;
		position: fixed;
		top: 0rpx;
		left: 0;
		z-index: 99999 !important;
		background-color: #ffffff;
	}

	.image_zj {
		width: calc(100% - 60rpx);
		margin: auto;
		background-color: #ffffff;
		border-radius: 24rpx;
	}

	.container_image {
		padding: 10px;
		border-radius: 10px;
		/* 添加圆角 */
		overflow: hidden;
		/* 确保内容不会溢出容器 */
	}

	.item-large-container {
		display: flex;
		flex-direction: column;
		gap: 1px;
		border-radius: 10px;
		/* 给大图或视频添加圆角 */
		overflow: hidden;
		/* 确保内容不会溢出容器 */
	}

	.item-large {
		width: 100%;
		height: 300px;
		position: relative;
		margin-bottom: 1px;
	}

	.image-large {
		width: 100%;
		height: 100%;
		object-fit: cover;
	}

	::v-deep.u-cell__title {
		height: 160rpx;
		justify-content: space-evenly;
	}

	.qxddBtn {
		text-align: center;
		line-height: 70rpx;
		border: solid 1rpx #ebebeb;
		border-radius: 40rpx;
		margin-top: 25rpx;
		height: 70rpx;
		width: 45%;
	}

	.qxddBtn_ {
		text-align: center;
		line-height: 70rpx;
		border: solid 1rpx #ebebeb;
		border-radius: 40rpx;
		margin-top: 25rpx;
		height: 70rpx;
		width: 100%;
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
			background: #27AE60;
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
			display: flex;
			justify-content: space-between;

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