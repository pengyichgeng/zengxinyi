<template>
	<view class="my_exchange container">
		<!-- <view class="flex alic sb pl32 pr32 pt24 bf">
			<view style="width:100%;margin: auto;">
				<u-search placeholder="搜索我的商品" v-model="shearchText" :show-action="false" :clearabled="false"
					:inputStyle="{ fontSize: '24rpx' }" @search="getFanList"></u-search>
			</view>
		</view> -->
		<view class="bf" v-if="type == 2">
			<custom-tabs :data="tabItem" :current="tabIndex" @changeTab="onclickItem" scroll-into-view>
			</custom-tabs>
		</view>
		<view class="bf" v-else>
			<custom-tabs :data="mdtabItem" :current="tabIndex" @changeTab="onclickItem" scroll-into-view>
			</custom-tabs>
		</view>
		<view class="exchange_card pt28 pl32 pr32 mt24 mb24 bf" v-if="list&&list.length>0" v-for="(detail, index) in list"
			:key="index">
			<view style="display: flex;justify-content: space-between;" v-if="type != 2">
				<view class="" style="padding-bottom: 22rpx;" v-if="type != 2">{{orderStatusText(detail.status)}}</view>
				<view class="" style="padding-bottom: 22rpx;text-align: right;">
					<view v-if="detail.payTime&&type == 3&&detail.status != 5">付款时间：{{detail.payTime.slice(0, 16)}}</view>
					<view v-if="detail.cancelTime&&type == 3&&detail.status == 5">时间：{{detail.cancelTime.slice(0, 16)}}</view>
				</view>
			</view>
			<view v-if="type == 2">
				<view class="" style="padding-bottom: 22rpx;" v-if="(tabIndex == 3 || tabIndex == 4)&&detail.authRemark"><text
						style="color: red;">{{tabIndex =='3'? '拒绝原因':'封禁原因'}}：</text>{{detail.authRemark}}</view>
				<view style="display: flex;justify-content: space-between;align-items: baseline;">
					<view style="padding-bottom: 22rpx;" v-if="detail.createTime">
						发布时间：{{detail.createTime.slice(0, 16)}}</view>
					<view v-if="detail.isStock == 2" style="display: flex;align-items: center;">
						<view class="">库存：{{detail.stock||'0'}}</view>
						<view @click.stop="kcPopup(detail)" class="xiugKc">
							修改库存
						</view>
					</view>
				</view>

			</view>
			<view class="good_info flex alic" @click="chooseFf(detail)">
				<view style="width: 150rpx;height: 150rpx;" v-if="type == 2">
					<image :src="detail.coverImg" style="border-radius: 12rpx;width: 100%;height: 100%;" mode=""
						v-if="detail.coverImg">
					</image>
					<template v-else-if="detail.videos&&detail.videos!= ''&&detail.videoShow == false"
						style="border-radius: 12rpx;width: 100%;height: 100%;">
						<image src="/static/images/sp.png" mode="" style="border-radius: 12rpx;width: 100%;height: 100%;"
							@click.stop="childShowVideo($event,detail,1)">
						</image>
					</template>
					<template v-if="detail.videos&&detail.videos!=''&&detail.videoShow == true"
						style="border-radius: 12rpx;width: 100%;height: 100%;">
						<video id="myVideo" :src="detail.videos.split(',')[0]" controls
							style="border-radius: 12rpx;width: 100%;height: 100%;"></video>
					</template>
				</view>
				<view style="width: 150rpx;height: 150rpx;" v-else>
					<image :src="detail.goods.coverImg ||'/static/logo.png'"
						style="border-radius: 12rpx;width: 100%;height: 100%;" mode=""
						v-if="detail.goods&&detail.goods.coverImg&&detail.goods.coverImg != null">
					</image>
					<template v-else-if="detail.goods&&detail.goods.videos&&detail.goods.videos!=''&&detail.videoShow == false"
						style="border-radius: 12rpx;width: 100%;height: 100%;">
						<image src="/static/images/sp.png" mode="" style="border-radius: 12rpx;width: 100%;height: 100%;"
							@click.stop="childShowVideo($event,detail,2)">
						</image>
					</template>
					<template v-if="detail.goods&&detail.goods.videos!=''&&detail.videoShow == true"
						style="border-radius: 12rpx;width: 100%;height: 100%;">
						<video id="myVideo" :src="detail.goods.videos.split(',')[0]" controls
							style="border-radius: 12rpx;width: 100%;height: 100%;"></video>
					</template>
				</view>
				<view class="flex-c sb ml24" style="height: 100%;width:75%;margin-top: -20rpx;">
					<view class="">
						<view class="f30 c333 bold " style="display: flex;align-items: center;margin-bottom: 10rpx;">
							<view class="" v-if="detail.isTop == 1&&detail.status == 1"
								style="font-size: 24rpx;text-align: center;padding: 4rpx 0rpx;border-radius: 12rpx;color:#333;margin-right: 20rpx;background-color: #FFE60F;width: 100rpx;">
								置顶</view>
							<view class="text_hid" style="width: 95%;">
								{{detail.goods? detail.goods.goodTitle:detail.goodTitle}}
							</view>
						</view>
						<view class="tags flex sb alic" style="width: 100%;">
							<view class="goods_description_tags flex" style="flex-wrap: nowrap;"
								v-if="detail.brandName ||  detail.degreeName">
								<view class="tag nowrap">{{detail.brandName || ''}}</view>
								<view class="tag nowrap">{{ detail.degreeName || ''}}</view>
							</view>
							<view style="margin-left:auto;text-align: end;font-size: 12px;color: #999;padding-right: 10rpx;">
								{{ detail.needCount ||'0'}}人想要
							</view>
						</view>
					</view>
					<view class="price f32 bold" style="color: red;padding-top: 10rpx;" v-if="type == 3"><text
							v-if="detail.totalPrice">￥</text>{{ detail.totalPrice?detail.totalPrice:'面议'}}
					</view>
					<view class="price f32 bold" style="color: red;padding-top: 10rpx;" v-if="type == 2"><text
							v-if="detail.goodPrice">￥</text>{{ detail.goodPrice?detail.goodPrice:'面议'}}
					</view>
				</view>
			</view>
			<view class="seller_info pt24 pb24 flex alic sb">
				<!-- 个人商品不展示头像和用户名 -->
				<view class="seller flex alic" v-if="type == 3">
					<view style="width: 40rpx;height: 40rpx;">
						<u-image width="40rpx" height="40rpx" shape="circle" :src="detail.avatar || '/static/logo.png'"></u-image>
					</view>
					<text class="f24 c999 ml8">{{ detail.userName || detail.sellerName}}</text>
				</view>
				<view class="operate flex" style="margin-left: auto;">
					<template v-if="type == 3">
						<v-button type="inactive" style="margin-right: 20rpx;"
							@click="navigate('/pages/message/chat?goodId='+detail.goodId+'&byNickName='+detail.sellerName+'&byUserId='+detail.sellerId)">联系卖家</v-button>
						<!-- <v-button type="inactive" v-if="detail.status == 4" @click="">退款</v-button> -->
						<v-button type="active" v-if="detail.status == 3"
							@click="navigate('/subpackage/my_activity/feedback?orderId='+detail.orderId)">待评价</v-button>
						<v-button type="active" v-if="detail.status == 0" @click="goPay(detail)">立即支付</v-button>
						<!-- delivery  0--邮寄  1--包邮  2--自取 -->
						<v-button type="active" v-if="detail.status == 2 || (detail.status == 2&&detail.delivery == 2)"
							@click="goQrsh(detail)" style="margin-right: 10rpx;">确认收货</v-button>
						<v-button type="active"
							v-if="detail.status == 1 || detail.status == 0|| (detail.status == 2&&detail.delivery == 2)"
							@click="cancelOrder(detail)" style="margin-left: 20rpx;">取消订单</v-button>
					</template>
					<template v-if="type == 2 && tabIndex == 0">
						<v-button type="inactive" @click="updateStatus(detail.goodId)" style="margin-right: 20rpx;">下架</v-button>
						<v-button type="active"
							@click="navigate('/subpackage/publish/modifyPublish?goodId='+detail.goodId+'&typeId='+detail.typeId+'&typeName='+detail.typeName)">编辑</v-button>
						<!-- isTop是否置顶 0否 1是-->
						<v-button type="active" style="margin-left: 20rpx;" v-if="detail.isTop == 0&&detail.status == 1"
							@click="topGoods(detail)">置顶</v-button>
					</template>
					<template v-if="type == 2 && tabIndex == 1">
						<v-button type="inactive" @click="updateStatus(detail.goodId)">重新上架</v-button>
					</template>
					<template v-if="type == 2 && tabIndex == 2">
						<v-button type="inactive" @click="deleteGoodsById(detail.goodId)">删除</v-button>
						<v-button type="active"
							@click="navigate('/subpackage/publish/modifyPublish?goodId='+detail.goodId+'&typeId='+detail.typeId+'&typeName='+detail.typeName)">编辑</v-button>
					</template>
				</view>
			</view>
		</view>
		<empty v-if="list.length == 0"></empty>
		<u-popup :show="showPopup" mode="bottom" @close="close">
			<!-- <view class="popupTitle">商品留言</view> -->
			<view class="fabBtn_">
				<u--input placeholder="说点什么吧~" border="surround" v-model="commentText" @change="change"
					class="input"></u--input>
				<view class="fabBtn" @click="saveGoodsMessage">发布</view>
			</view>
		</u-popup>
		<!-- 修改库存弹框 -->
		<u-popup :show="kcShow" @close="closekc" :closeable="true">
			<view>
				<view class="fhTitle">填写发货信息</view>
				<view class="name inputClass">
					<view class="" style="font-size: 30rpx;font-weight: 700;margin:0 20rpx;width: 27%;">库存数量</view>
					<u--input type="text" placeholder="请填写库存数量" border="none" v-model="kcNumber" style="font-size: 28rpx;"
						fontSize="14"></u--input>
				</view>
				<view class="fhBtn">
					<view class="fhBtn_" @click="saveRelease">提交</view>
				</view>
			</view>
		</u-popup>
	</view>
</template>


<script>
	// import exchangeCard from './components/exchangeCard.vue'
	import customTabs from '@/components/custom-tabs/custom-tabs.vue'
	export default {
		components: {
			// exchangeCard,
			customTabs
		},
		data() {
			return {
				choose: false,
				shearchText: '', //搜索
				type: '', //1--从发布好物进入 2--从我发布的  3我买到的页面
				tabIndex: 0,
				fbtabIndex: 1, //tab状态
				wmcdCurrent: '',
				page: 1,
				list: [],
				commitotal: 0,
				wfbdTabs: [{
					name: '在卖',
					id: '1' //上下架状态 0下架 1上架--iseable
				}, {
					name: '已下架',
					id: '0'
				}, {
					name: '审核中', //---status
					id: '0'
				}, {
					name: '已拒绝',
					id: '2'
				}, {
					name: '被封禁',
					id: '4'
				}],
				// 0 待支付 1 待发货 2 待收货 3 待评价
				mdTabs: [{
						name: '待付款',
						id: '0'
					}, {
						name: '待发货',
						id: '1'
					}, {
						name: '待收货',
						id: '2'
					},
					// {
					// 	name: '已完成',
					// 	id: '4'
					// }
					{
						name: '待评价',
						id: '3'
					},
				],
				showPay: false,
				payWay: 0,
				payList: [],
				orderId: '',
				totalPrice: '',
				showPopup: false, //留言弹框
				commentText: '', //留言内容
				topGoldCoins: '', //置顶商品每分钟所消耗的金币
				kcShow: false,
				kcNumber: '',
				goodInfo: {},
				tipsText: ''
			}
		},
		computed: {
			tabItem() {
				return [...this.wfbdTabs.map(item => ({
					name: item.name,
					id: item.id
				}))]
			},
			mdtabItem() {
				return [{
					name: '全部',
					id: ''
				}, ...this.mdTabs.map(item => ({
					name: item.name,
					id: item.id
				}))]
			},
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
		onLoad(options) {
			this.type = options.type
			this.type == '2' ? uni.setNavigationBarTitle({
				title: '我的发布'
			}) : uni.setNavigationBarTitle({
				title: '我买到的'
			})
			if (options.choose === 'choose') {
				this.choose = true
			}
			// 用户确认收货提示文字
			this.$Request.getT('/app/common/type/825').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.tipsText = res.data.value
					}
				}
			});
		},
		onShow() {
			this.getFanList()
			// 置顶商品每分钟所消耗的金币
			this.$Request.getT('/app/common/type/518').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.topGoldCoins = res.data.value
					}
				}
			});
		},
		methods: {
			saveRelease() {
				if (!this.kcNumber) {
					uni.showToast({
						title: '请填写库存数量',
						icon: 'none'
					})
					return
				}
				if (Number(this.kcNumber) <= 0) {
					uni.showToast({
						title: '请填写库存数量',
						icon: 'none'
					})
					return
				}
				let data = {
					stock: this.kcNumber,
					goodId: this.goodInfo.goodId
				}
				uni.showLoading({
					title: '修改中....'
				})
				this.$Request.postT('/app/goods/updateByStock', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.showToast({
							title: '修改成功',
							icon: 'none'
						})
						setTimeout(() => {
							this.page = 1
							this.getFanList()
						}, 500)
						this.kcShow = false
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
						this.kcShow = false
					}
				})
			},
			closekc() {
				this.kcShow = false
			},
			// 修改库存
			kcPopup(detail) {
				this.goodInfo = detail
				this.kcShow = true
			},
			chooseFf(detail) {
				if (this.type == 2) {
					if (this.choose && this.type == 2) {
						this.chooseGoods(detail)
					} else {
						if (this.tabIndex == 0) {
							uni.navigateTo({
								url: '/subpackage/goodDetail/goodDetail?goodId=' + detail.goodId
							})
						}
					}
				} else {
					uni.navigateTo({
						url: "/subpackage/my_activity/my_exchange_detail?orderId=" + detail.orderId + '&type=' + this.type
					})
				}
			},
			close() {
				this.showPopup = false
			},
			topGoods(detail) {
				let that = this;
				let data = {
					goodId: detail.goodId
				}
				uni.showModal({
					title: '提示',
					content: '置顶商品' + this.topGoldCoins.split(',')[0] + '分钟需要消耗' + this.topGoldCoins.split(',')[1] + '个金币！',
					success: function(res) {
						if (res.confirm) {
							that.$Request.postT('/app/goods/isTopGoods', data).then(
								res => {
									uni.hideLoading()
									if (res.code == 0) {
										uni.showToast({
											title: '置顶成功'
										})
										setTimeout(() => {
											that.page = 1
											that.getFanList()
										}, 500)
									} else {
										uni.showToast({
											title: res.msg,
											icon: 'none'
										})
									}
								})
						} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				})
			},
			childShowVideo(event, detail, type) {
				// 原生方法阻止事件冒泡
				event.stopPropagation();
				detail.videoShow = true
				console.log(detail.videoShow, "detail.videoShow")
			},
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
										that.page = 1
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
			// goPj(item){

			// },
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
			goPay(item) {
				uni.navigateTo({
					url: '/subpackage/my_activity/my_exchange_detail?orderId=' + item.orderId + '&type=' + this.type
				})
			},
			addOrder() {
				let payData = {
					orderId: this.orderId,
					totalPrice: this.totalPrice
				}
				if (this.payWay == 2) { //微信小程序
					payData.classify = '3'
					this.wxPay(payData)
				} else if (this.payWay == 3) { //zfb
					payData.classify = '5'
					this.zhfPay(payData)
				}
			},
			// 删除审核中闲置
			deleteGoodsById(id) {
				uni.showLoading({
					title: '加载中'
				})
				this.$Request.postT('/app/goods/deleteGoodsById', {
					goodId: id
				}).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.showToast({
							title: '删除成功',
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
				})
			},
			// 订单状态文字
			// 0 待支付 1 待发货 2 待收货 3 待评价 4 已完成 5 已取消
			orderStatusText(val) {
				if (val == 0) {
					//1--从发布好物进入 2--从我发布的  3我买到的页面
					if (this.type == '2') {
						return "审核中"
					} else {
						return "待付款"
					}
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
			chooseGoods(item) {
				if (item.isEnable == 1) {
					uni.$emit('goodsInfo', item)
					uni.navigateBack()
					console.log(item, "sdfaffffffffffffff")
				} else {
					uni.showToast({
						title: '只能关联在卖中的商品',
						icon: 'none'
					})
				}

			},
			// 筛选
			// shearchBtn() {
			// 	this.getFanList()
			// 	console.log(this.shearchText, "shearchTextshearchText")
			// },
			// 点击顶部tab
			onclickItem(val, index) {
				if (uni.getStorageSync('userId')) {
					this.fbtabIndex = val.id
					this.tabIndex = index
					console.log(val, 'val')
					console.log(index, 'index')
					this.list = []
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
			// 下架商品
			updateStatus(goodId) {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					userId: uni.getStorageSync('userId'),
					goodId: goodId
				}
				this.$Request.getT('/app/goods/updateStatus', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: this.tabIndex == 0 ? '商品下架成功' : '商品上架成功',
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
					})
			},
			// 获取我发布的（在卖/已下架）商品列表
			getFanList() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					page: this.page,
					limit: 10,
					// userId: uni.getStorageSync('userId'),
				}
				let url;
				if (this.type == 2) {
					url = '/app/goods/getMyGoodsList'
					if (this.tabIndex == 2 || this.tabIndex == 3 || this.tabIndex == 4) {
						data.status = this.tabIndex == 2 ? '0' : (this.tabIndex == 3 ? '2' : '4')
						data.goodTitle = this.shearchText
					} else {
						data.isEnable = this.fbtabIndex
						data.goodTitle = this.shearchText
					}
				} else {
					url = '/app/orders/getAppTbOrdersList'
					if (this.tabIndex == 0) {
						data.orderNumber = this.shearchText
					} else {
						data.orderNumber = this.shearchText
						data.status = this.fbtabIndex
					}
				}
				this.$Request.getT(url, data).then(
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
							console.log(this.list, "dsaaaaaaaaaaaaaa")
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
	.xiugKc {
		background-color: #FFE60F;
		border-radius: 12rpx;
		padding: 0 15rpx;
		font-size: 22rpx;
		margin-left: 10rpx;
		height: 50rpx;
		line-height: 50rpx;
		text-align: center;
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

	.text_hid {
		white-space: nowrap;
		overflow: hidden;
		text-overflow: ellipsis;
		width: 100%;
	}

	.fhBtn {
		width: calc(100% - 70rpx);
		margin: 30rpx auto;
		display: flex;
		justify-content: space-between;
	}

	.fhBtn_ {
		width: 100%;
		background-color: #FFE60F;
		padding: 20rpx 0;
		border-radius: 20rpx;
		text-align: center;
		font-size: 32rpx;
		font-weight: 600;
	}

	::v-deep .tab_list {
		width: 100%;
		justify-content: space-between !important;
	}

	::v-deep .uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	::v-deep .uni-video-cover {
		z-index: 0;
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

	.inactive:last-child {
		margin-right: 0rpx;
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