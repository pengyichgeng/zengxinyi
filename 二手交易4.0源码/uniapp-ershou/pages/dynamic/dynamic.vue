<template>
	<view class="container">
		<view :style="[{ height: `${iStatusBarHeight}px` }]"></view>
		<!-- #ifdef MP-WEIXIN -->
		<view class="" style="position: fixed;top: 0rpx;z-index: 3;background-color: #fff;width: 100%;">
		<!-- #endif -->
			<!-- #ifdef APP -->
			<view class="" style="position: fixed;top: 0rpx;z-index: 3;background-color: #fff;width: 100%;">
			<!-- #endif -->
				<!-- #ifdef H5 -->
				<view class="" style="position: fixed;top: 0rpx;z-index: 3;background-color: #fff;width: 100%;">
				<!-- #endif -->
					<v-navbar :tabbar-page="true" @left-click="backCilck" style="background-color: #fff;">
						<!-- #ifdef MP-WEIXIN -->
						<view slot="center" class="nav_tabs" style="width: 100%;">
						<!-- #endif -->
							<!-- #ifndef MP-WEIXIN -->
							<view slot="center" class="nav_tabs" style="width: 100%;">
							<!-- #endif -->
								<u-tabs :list="categroyList" @click="categroyTabClick" lineColor="#FFE60F"></u-tabs>
							</view>
					</v-navbar>
				</view>
				<!-- 动态列表 -->
				<!-- #ifdef MP-WEIXIN -->
				<view class="" style="margin-top: 55px;padding-bottom: 70rpx;" v-if="allTrendsList&&allTrendsList.length > 0">
				<!-- #endif -->
					<!-- #ifndef MP-WEIXIN -->
					<view class="" style="margin-top: 110rpx;" v-if="allTrendsList&&allTrendsList.length > 0">
					<!-- #endif -->
						<v-card v-for="(detail,index) in allTrendsList" :key="index">
							<u-cell-group :border="false">
								<u-cell :label="detail.createTime" :border="false">
									<view slot="icon" style="width: 78rpx;height: 78rpx;" @click.stop="godtDet(detail)">
										<u-image width="78rpx" height="78rpx" shape="circle" :src="detail.avatar || '../../static/logo.png'"
											mode="scaleToFill" />
									</view>
									<view slot="title" @click.stop="godtDet(detail)">
										{{detail.userName}}
									</view>
									<view slot="value" v-if="detail.userId != userId">
										<!-- 是否互相关注isMutualFollow
							是否关注我isFollowedByMe
							我是否关注该用户isFollow -->
										<v-button type="active" v-if="detail.isFollow == 0" @click="followUser(detail.userId)">
											<view class="flex">
												<!-- <u-icon name="plus" color="#000" size="10"></u-icon> -->
												<text style="margin-left: 9rpx;">关注</text>
											</view>
										</v-button>
										<v-button type="inactive" v-if="detail.isFollow == 1" @click="followUser(detail.userId)">
											<view class="flex">
												<!-- <u-icon name="plus" color="#000" size="10"></u-icon> -->
												<text style="margin-left: 9rpx;">已关注</text>
											</view>
										</v-button>
									</view>
								</u-cell>
							</u-cell-group>
							<view class="">
								<view class="" @click="godtDet(detail)">
									<view class="desc" style="margin-top:20rpx ;">{{detail.trendsContent||''}}</view>
									<view class="grid_item">
										<template v-if="detail.trendsImage&&detail.trendsImage !== null">
											<image :src="item" mode="aspectFill" v-for="(item, index) in detail.trendsImage.split(',')"
												:key="index">
											</image>
										</template>
										<template v-if="detail.videoUrl&&detail.videoUrl !== null">
											<image src="/static/images/sp.png" mode="" v-for="(item, index) in detail.videoUrl.split(',')"
												:key="index"></image>
										</template>
									</view>
								</view>
								<view class=" " style="margin-top: 20rpx;background-color: #f7f7f7;padding:20rpx;border-radius: 20rpx;"
									v-if="detail.goodTitle">
									<view class="good_info flex alic" @click.stop="goGoodDet(detail)">
										<view style="width: 90rpx;height: 90rpx;">
											<image :src="detail.coverImg" style="border-radius: 12rpx;width: 100%;height: 100%;"
												v-if="detail.coverImg" mode="aspectFill">
											</image>
											<image src="/static/images/sp.png" mode="aspectFill"
												style="border-radius: 12rpx;width: 100%;height: 100%;" v-else>
											</image>
										</view>
										<view class="flex-c sb ml24" style="height: 100%;margin-top: -10rpx;width:calc(100% - 110rpx);">
											<u-cell-group :border="false">
												<u-cell :border="false">
													<text slot="title" class="f30 c333 bold text-cut"
														style="padding-bottom: 10rpx;">{{detail.goodTitle||''}}</text>
												</u-cell>
											</u-cell-group>
											<view class="price f32 bold" style="color: red;"
												:style="{fontSize:detail.goodPrice == '0'?'30rpx':'32rpx'}"><text
													v-if="detail.goodPrice">￥</text>{{ detail.goodPrice?detail.goodPrice:'面议'}}
											</view>
										</view>
									</view>
								</view>
								<view class="flex sb alic" style="margin-top:20rpx ;">
									<text class="label">浏览{{detail.browseCount ||'0'}}</text>
									<view class="flex">
										<view class="operate_item flex alic f24">
											<image src="../../static/d_comment.png" mode="scaleToFill" />
											<text>{{detail.commentsCount||'0'}}</text>
										</view>
										<view class="operate_item flex alic f24" @click="dzTrendsLike(detail.trendsId,detail.userId)">
											<image src="../../static/d_like.png" mode="scaleToFill" v-if="detail.isLike == 0"></image>
											<image src="/static/like_.png" mode="scaleToFill" v-else></image>
											<text>{{detail.likeCount||'0'}}</text>
										</view>
									</view>
								</view>
							</view>
						</v-card>
					</view>
					<empty v-if="allTrendsList.length == 0" :height="emptyHeigth"></empty>
					<view class="" style="height: 110rpx;"></view>
					<!-- Tabbar 导航 -->
					<tabbar index="1" :messageCount="AllchatCount"></tabbar>
					<!-- 粘贴获取的商品信息弹窗 -->
					<u-popup :show="goodsShow" mode="center" :round="15">
						<view style="padding: 30rpx;position: relative;">
							<view class="" style="text-align: center;">
								<view class="" style="color: #666666;font-size: 28rpx;text-align: center;padding-bottom: 20rpx;">
									好友给你分享了</view>
								<image :src="goodsInfo.coverImg" mode="aspectFill" v-if="goodsInfo.coverImg&&goodsInfo.coverImg!=''"
									style="width: 320rpx;height: 320rpx;border-radius: 16rpx;">
								</image>
								<view v-if="goodsInfo.videos&&goodsInfo.videos!=''"
									style="width:calc(100% - 60rpx);height: 300rpx;border-radius: 16rpx;margin: auto;">
									<video id="myVideo" :src="goodsInfo.videos.split(',')[0]" controls
										style="border-radius: 12rpx;width:100%;height: 300rpx;"></video>
								</view>
								<view class=""
									style="padding-top:20rpx;text-overflow: ellipsis;white-space: nowrap;overflow: hidden;width: 350rpx;">
									淘口令#快来捡漏【{{goodsInfo.goodTitle}}】</view>
								<view @click="checkBtn"
									style="background-color:#FFE60F;text-align: center;width: 100%;margin: auto;border-radius: 40rpx;padding: 15rpx 0;margin-top: 25rpx;">
									立即查看</view>
							</view>
							<image src="/static/images/guanbi.png" mode="" @click="close"
								style="position: absolute;width: 50rpx;height: 50rpx;top: 108%;left: 0;right: 0;margin: auto;">
							</image>
						</view>
					</u-popup>
				</view>
</template>

<script>
	import Tabbar from '@/components/Tabbar.vue'
	// import PublishPanel from '@/components/PublishPanel.vue'
	import hideTabbar from '@/mixins/hideTabbar'
	import {
		mapGetters
	} from 'vuex'
	export default {
		mixins: [hideTabbar],
		data() {
			return {
				emptyHeigth: '93vh',
				list: [],
				current: 0,
				categroyIndex: 0,
				categroyList: [{
						name: '推荐'
					},
					{
						name: '最新'
					},
					{
						name: '关注'
					}
				],
				tabList: [],
				activeStyle: {
					fontWeight: 'bold',
					fontSize: '32rpx',
					color: '#000'
				},
				inactiveStyle: {
					color: '#999',
					fontSize: '26rpx'
				},
				goodsList: [],
				page: 1,
				commitotal: 0,
				allTrendsList: [], //所有动态列表
				typeId: '',
				iStatusBarHeight: '',
				userId: uni.getStorageSync('userId'),
				selectBlackStatus: '',
				goodsShow: false, //商品弹窗
				getDatajqb: '',
				goodsInfo: {},
				goodsIdData: {},
				AllchatCount: 0,
				isAuthOpen: '是',
				showModal: true,
				arr: [],
			}
		},
		components: {
			// PublishPanel,
			Tabbar
		},
		computed: {
			// ...mapGetters(['publishShow'])
		},
		onLoad() {
			let that = this
			this.getTrendsList()
			this.iStatusBarHeight = uni.getSystemInfoSync().statusBarHeight;
			this.isAuthOpen = uni.getStorageSync('isAuthOpen')
			this.$Request.getT('/app/common/type/240').then(res => { //微信消息通知
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.arr.push(res.data.value)
					}
				}
			})
			this.$Request.getT('/app/common/type/236').then(res => { //退款通知
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.arr.push(res.data.value)
					}
				}
			})
		},
		onShow() {
			this.getTrendsList()
			let that = this
			let userId = uni.getStorageSync('userId')
			if (userId) {
				that.time = setInterval(function() {
					that.$nextTick(function() {
						that.AllchatCount = uni.getStorageSync('AllchatCount')
					})
				}, 2000)
			}
			// #ifdef APP

			if (uni.getStorageSync('showGoodInfoState') == true) {
				uni.getClipboardData({
					success: function(res) {
						let data = res.data.match(/[0-9a-f]+/i);
						that.getDatajqb = data
						that.goodsInfoShow()
						uni.removeStorageSync('showGoodInfoState')
					},
					fail: function(res) {
						console.log(JSON.stringify(res));
					}
				});
			}
			// #endif
			// #ifdef MP-WEIXIN
			//订阅
			if (userId) {
				if (!uni.getStorageSync('sendMsg')) {
					that.openMsg()
				}
			}
			// #endif
		},
		methods: {
			goGoodDet(detail) {
				uni.navigateTo({
					url: '/subpackage/goodDetail/goodDetail?goodId=' + detail.goodId
				})
				// #ifdef MP-WEIXIN
				if (uni.getStorageSync('sendMsg')) {
					console.log('授权+1')
					wx.requestSubscribeMessage({
						tmplIds: this.arr,
						success(re) {
							console.log(JSON.stringify(re), 111111111111)
							var datas = JSON.stringify(re);
							if (datas.indexOf("accept") != -1) {
								// console.log(re)
							}
						},
						fail: (res) => {
							// console.log(res)
						}
					})
				}
				// #endif
			},
			godtDet(detail) {
				uni.navigateTo({
					url: '/subpackage/dynamic/dynamicDetail?trendsId=' + detail.trendsId
				})
				// #ifdef MP-WEIXIN
				if (uni.getStorageSync('sendMsg')) {
					console.log('授权+1')
					wx.requestSubscribeMessage({
						tmplIds: this.arr,
						success(re) {
							console.log(JSON.stringify(re), 111111111111)
							var datas = JSON.stringify(re);
							if (datas.indexOf("accept") != -1) {
								// console.log(re)
							}
						},
						fail: (res) => {
							// console.log(res)
						}
					})
				}
				// #endif
			},
			openMsg() {
				var that = this
				console.log(that.arr, "that.arrthat.arr")
				wx.getSetting({
					withSubscriptions: true, //是否获取用户订阅消息的订阅状态，默认false不返回
					success(ret) {
						if (ret.subscriptionsSetting.itemSettings) {
							uni.setStorageSync('sendMsg', true)
							uni.openSetting({ // 打开设置页 
								success(rea) {
									console.log(rea.authSetting)
								}
							});
						} else { // 用户没有点击“总是保持以上，不再询问”则每次都会调起订阅消息
							uni.setStorageSync('sendMsg', false)
							uni.showModal({
								title: '提示',
								content: '为了更好的体验,请绑定消息推送',
								confirmText: '确定',
								cancelText: '取消',
								success: function(res) {
									if (res.confirm) {
										uni.requestSubscribeMessage({
											tmplIds: that.arr,
											success(re) {
												// console.log(re,'**********')
												var datas = JSON.stringify(re);
												if (datas.indexOf("accept") != -1) {
													console.log(re)
													uni.setStorageSync('sendMsg', true)
												}
											},
											fail: (res) => {
												console.log(res)
											}
										})
										that.showModal = false
									} else if (res.cancel) {
										that.showModal = true
									}
								}
							})
						}
					}
				})
			},
			checkBtn() {
				uni.navigateTo({
					url: '/subpackage/goodDetail/goodDetail?goodId=' + this.goodsIdData.goodId + '&invitationCode=' + this
						.goodsIdData.invitationCode + '&goodStatus=1'
					// goodStatus  1 通过分享弹框进入的商品判断商品是否下架
				})
				this.goodsShow = false
				uni.setClipboardData({
					data: '', // 设置为空字符串以清除剪切板内容
					showToast: false,
					success: function() {
						console.log('剪切板已清除');
					}
				});
			},
			// 获取商品信息弹框
			goodsInfoShow() {
				this.$Request.getT('/app/sharingEncryption/selectByEncryptLink?encryptLink=' + this.getDatajqb).then(
					red => { //审核状态通知
						if (red.code == 0) {
							this.goodsShow = true
							this.goodsIdData = red.data
							this.getGoodsById()
						}
					})
			},
			getGoodsById() {
				let data = {
					goodId: this.goodsIdData.goodId,
				}
				this.$Request.getT('/app/goods/getGoodsById', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							this.goodsInfo = res.data.data
						}
					})
			},
			close() {
				this.goodsShow = false
				uni.setClipboardData({
					data: '', // 设置为空字符串以清除剪切板内容
					showToast: false,
					success: function() {
						console.log('剪切板已清除');
					}
				});
			},
			childShowVideo(event, detail) {
				// 原生方法阻止事件冒泡
				event.stopPropagation();
				detail.videoShow = true
			},
			backCilck() {
				uni.navigateBack()
			},
			// 查看个人主页前,看是否被拉黑
			selectBlackByUserId(userId) {
				let data = {
					byUserId: userId
				}
				this.$Request.getT('/app/user/selectBlackByUserId', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.navigateTo({
							url: '/subpackage/dynamic/dynamic?userId=' + userId
						})
					} else {
						uni.showToast({
							title: '您已被拉黑不能查看该用户主页',
							icon: 'none'
						})
					}
				})
			},
			// 关注
			followUser(id) {
				// this.$Request.getT('/app/user/selectBlackByUserId', data).then(res => {
				// 	uni.hideLoading()
				// 	if (res.code == 0) {
				let data = {
					byId: id,
					classify: '3',
					userId: uni.getStorageSync('userId'),
				}
				this.$Request.postT('/app/scFollow/updateFollow', data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
						setTimeout(() => {
							this.page = 1
							this.getTrendsList()
						}, 800)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
				// } else {
				// 	uni.showToast({
				// 		title: '您已被拉黑不能关注该用户',
				// 		icon: 'none'
				// 	})
				// }
				// })
			},
			categroyTabClick(item) {
				this.categroyIndex = item.index
				this.allTrendsList = []
				this.page = 1
				this.getTrendsList()
				console.log(this.categroyIndex, "wwwwwwwwwww");
			},
			hanleTabClick(item) {
				console.log(item, "itemitemitemitemitemitemitemitemitem");
				this.typeId = item.id
				this.page = 1
				this.getTrendsList()
			},
			noLogin() {
				uni.showModal({
					title: '提示',
					content: '您还未登录,请先登录！',
					showCancel: false, // 是否显示取消按钮，默认为 true
					success: function(res) {
						if (res.confirm) {
							uni.redirectTo({
								url: '/pages/public/login'
							})
						}
					}
				});
			},
			// 获取动态列表
			getTrendsList() {
				if (uni.getStorageSync('token')) {

					let data = {
						page: this.page,
						limit: 10,
						searchType: '',
					}
					if (this.categroyIndex == 0) {
						data.searchType = 3
					} else if (this.categroyIndex == 2) {
						data.searchType = 1
					} else {
						data.searchType = 2
					}

					this.$Request.getT('/app/trends/getAllTrendsList', data).then(res => {
						if (res.code == 0) {
							res.data.records.map(item => {
								let videoShow;
								item.videoShow = false
							})
							if (this.page == 1) {
								this.allTrendsList = res.data.records
							} else {
								this.allTrendsList = [...this.allTrendsList, ...res.data.records]
							}
							this.commitotal = res.data.total
							console.log(this.allTrendsList, "this.allTrendsList")
							this.allTrendsList.map(item => {
								if (item.videoUrl) {
									console.log(item.videoUrl.length, "videoUrlvideoUrl")
								}
							})
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
				// else {
				// 	this.noLogin()
				// }
			},
			// 点赞动态
			dzTrendsLike(trendsId, byUserId) {
				let data = {
					userId: uni.getStorageSync('userId'),
					trendsId: trendsId,
					byUserId: byUserId //被点赞的用户id
				}
				this.$Request.postT('/app/trendsLike/saveTrendsLike', data).then(res => {
					if (res.code == 0) {
						setTimeout(() => {
							this.getTrendsList()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
		},
		watch: {
			current(newv) {
				if (newv === 2) {
					// 临时
					this.getGoodsListById(0)
				}
			}
		},
		onPullDownRefresh() {
			this.page = 1
			this.getTrendsList()
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				this.getTrendsList()
			}
		},
	}
</script>

<style lang="scss" scoped>
	// ::v-deep .u-cell__body__content {
	// 	width: calc(100% - 60rpx);
	// }

	/deep/ .u-cell__body__content {
		width: 100% !important;
	}

	/deep/ .u-cell__title {
		width: 100% !important;
	}

	::v-deep .u-cell__title {
		width: calc(100% - 60rpx);
	}

	::v-deep .uni-video-cover {
		z-index: 0;
	}

	::v-deep .u-tabs__wrapper__nav__item {
		padding: 0 35rpx !important;
	}

	::v-deep .u-tabs__wrapper__nav__line {
		bottom: 12rpx !important;
	}

	::v-deep .card {
		width: calc(100% - 30rpx) !important;
	}

	::v-deep .uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	.shopImage {
		width: 331rpx;
		height: 300rpx;
		border-radius: 8rpx;
	}

	.follow {
		padding: 10rpx 30rpx;
		background-color: #ebebeb;
		border-radius: 30rpx;
		font-size: 26rpx;
	}

	.grid_item {
		display: flex;
		width: 100%;
		margin: 30rpx 0;
		flex-wrap: wrap;

		image {
			width: calc((100%/3) - 20rpx);
			height: 220rpx;
			margin-right: 20rpx;
			border-radius: 12rpx;
			margin-bottom: 10rpx
		}

		video {
			width: calc((100%/3) - 20rpx);
			height: 220rpx;
			margin-right: 20rpx;
			border-radius: 12rpx;
			margin-bottom: 10rpx
		}
	}

	::v-deep .u-cell__body {
		padding: 0 !important;

		.u-cell__label {
			margin-top: 0;
		}
	}

	::v-deep .u-cell__title-text {
		font-size: 28rpx !important;
		font-weight: bold !important;
		color: #000 !important;
	}

	.label {
		font-size: 24rpx;
		color: #999;
	}

	.desc {
		font-size: 30rpx;
		color: #000;
	}

	v-card {
		.price_row {
			padding-top: 20rpx;
			padding-bottom: 26rpx;
		}
	}

	.operate_item {
		margin-left: 75rpx;

		image {
			width: 38rpx;
			height: 38rpx;
		}

		text {
			margin-left: 12rpx;
		}
	}

	.goods_container {
		width: calc(100% - 60rpx);
		margin: auto;
		display: flex;
		justify-content: space-between;
		flex-wrap: wrap;
		margin-top: 13%;
	}

	.tabs {
		margin: 10rpx 0;
		box-sizing: border-box;
		padding-right: 15rpx;
		position: fixed;
		top: 0px;
		right: 0px;

		.title {
			font-weight: bold;
			color: #000;
			font-size: 32rpx;
		}

		.label {
			font-size: 24rpx;
			color: #999;
		}
	}

	::v-deep .u-navbar__content__left {
		padding: 0 !important;
	}

	::v-deep .u-navbar__content {
		display: block;
		width: 50%;
	}

	@mixin fontStyle() {
		font-size: 24rpx;
		color: #999;
	}

	.goods {
		width: 331rpx;
		border-radius: 8rpx;
		background: #fff;
		margin-bottom: 26rpx;

		&_cover {
			width: 100%;
			height: 400rpx;
			border-radius: 8rpx;
		}

		&_description {
			padding: 20rpx 17rpx;

			&_title {
				font-size: 30rpx;
				margin-bottom: 16rpx;

				.is_free {
					padding: 4rpx 7rpx;
					background: #FFE60F;
					font-size: 24rpx;
					color: #000;
					margin-right: 13rpx;
				}

				.text {
					flex: 1;
				}
			}

			&_tags {
				margin-bottom: 20rpx;

				.tag {
					@include fontStyle;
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
			}

			&_price_row {
				margin-bottom: 23rpx;

				.price {
					font-size: 26rpx;
					font-weight: 800;
					color: #F93D3C;
				}

				.inclination {
					@include fontStyle;
				}
			}

			&_seller {
				.avatar {}

				.nickName {
					@include fontStyle;
					margin-left: 8rpx;
				}
			}
		}
	}
</style>