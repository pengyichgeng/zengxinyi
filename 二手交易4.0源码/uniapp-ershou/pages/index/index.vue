<template>
	<view class="container">
		<!-- <view class="back"></view> -->
		<view class="back_1" :style="[{ height: `${content_top_height}px` }]"></view>
		<view class="content_top ">
			<!-- #ifdef MP-WEIXIN -->
			<view class="back" style="padding-top: 12%;position: fixed; z-index: 9;" ref="bgView"
				:style="{'background-color':`rgba(168, 230, 207,${opacity})`,'height':backHeight +'px'}">
			<!-- #endif -->
				<!-- #ifdef APP -->
				<view class="back" style="padding-top: 11%;position: fixed; z-index: 9;" ref="bgView"
					:style="{'background-color':`rgba(168, 230, 207,${opacity})`,'height':backHeight - 10 +'px'}">
				<!-- #endif -->
					<!-- #ifdef H5 -->
					<view class="back" style="position: fixed; z-index: 1;"
						:style="{'background-color':`rgba(168, 230, 207,${opacity})`,'height':'185rpx'}">
					<!-- #endif -->
						<view class="">
							<view class="" style="padding-left: 40rpx;">
								<view class="" style="display: flex;">
									<view class="" @click="tabsChange(0)" :class="current_top == 0?'inactiveStyle':'activeStyle'">推荐
									</view>
								</view>
							</view>
							<view class="search_bar flex sb alic">
								<view class="" @click="navigate('/pages/index/search/index?type=0')"
									style="width: 74%;background-color: #fff;padding: 12rpx 0;border: 1rpx solid #EBECEE;border-radius: 40rpx;box-shadow:0 2rpx 8rpx rgba(0,0,0,0.03);">
									<view style="display: flex;padding-left: 16rpx;align-items: center;color:#999;font-size:28rpx;"><u-icon name="search"
											size="20" color="#999"></u-icon>
										电动车</view>
								</view>
								<view class="singin flex jc alic f26" @click="goQd">
									<image
										src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/d30db1f71e67f46944698b35bd462117.png"
										mode="scaleToFill" />
									<text class="ml10">签到</text>
								</view>
							</view>
						</view>
					</view>
					<!-- banner图 -->
					<!-- #ifdef MP-WEIXIN -->
					<view class="banner" style="margin: auto;width: 95%;padding-top: 38%;">
					<!-- #endif -->
						<!-- #ifdef APP -->
						<view class="banner" style="margin: auto;width: 95%;padding-top: 36%;">
						<!-- #endif -->
							<!-- #ifdef H5 -->
							<view class="banner" style="margin: auto;width: 95%;padding-top: 25%;">
							<!-- #endif -->
								<swiper class="swiper radius" :autoplay="true" interval="2000" duration="500" :circular="true"
									style="width: 100%;height: 280rpx;">
									<swiper-item v-for="(item,index) in bannerList" @click="goBanner(item)" :key='index'>
										<image :src="item" class="radius" style="width: 100%;height: 280rpx;"></image>
									</swiper-item>
								</swiper>
							</view>
							<!-- 金刚区 -->
							<view class="container_">
								<view class="container_label" v-for="(item,index) in categoryList" :key="index"
									@click="routerPage(item.url)">
									<view>
										<image :src="item.imageUrl" mode="" style="width: 70rpx;height: 70rpx;margin: auto;display: block;">
										</image>
									</view>
									<view class="label">{{item.name}}</view>
								</view>
							</view>
							<blocks />
						</view>
						<view class="" style="height: 12rpx;background-color: #fff;"></view>
						<view style="top: 54%;padding-bottom: 100rpx;">
							<view class="tabs">
								<custom-tabs :data="tabItem" :current="current" @changeTab="tabChange" scroll-into-view>
								</custom-tabs>
							</view>
							<!-- 商品列表 -->
							<view class="goods_container" v-if="goodsList&&goodsList.length > 0">
								<view class="goods" v-for="(detail,index) in goodsList" :key="index" @click="goGoodDet(detail)">
									<view class="shopImage">
										<image :src="detail.coverImg" mode="aspectFill"
											style="width: 100%;height: 100%;border-radius: 16rpx;" v-if="detail.coverImg"></image>
										<view v-else-if="detail.videos&&detail.videos!=null&&detail.videoShow == false"
											@click.stop="childShowVideo($event,detail)"
											style="border-radius: 12rpx;width: 100%;height: 100%;">
											<image src="/static/images/sp.png" mode="aspectFill"
												style="border-radius: 12rpx;width: 100%;height: 100%;">
											</image>
										</view>
										<view v-if="detail.videos&&detail.videos!=null&&detail.videoShow == true"
											style="border-radius: 12rpx;width: 100%;height: 100%;">
											<video id="myVideo" :src="detail.videos.split(',')[0]" controls
												style="border-radius: 12rpx;width: 100%;height: 100%;"></video>
										</view>
									</view>
									<view class="goods_description">
										<view class="goods_description_title flex" style="margin-bottom: 8rpx;">
											<view class="is_free" v-if="detail.isFreeMail == 0">包邮</view>
											<view class="text ellipsis bold">{{ detail.goodTitle ||''}}</view>
										</view>
										<view class="goods_description_tags flex text-cut" style="flex-wrap: nowrap;margin-bottom: 8rpx;"
											v-if="detail.brandName || detail.degreeName">
											<view class="tag nowrap" v-if="detail.brandName != null">{{detail.brandName||''}}
											</view>
											<view class="tag nowrap" v-if="detail.degreeName != null">{{ detail.degreeName ||''}}</view>
										</view>
										<view class="goods_description_price_row flex sb alic" style="margin-bottom: 8rpx;">
											<view class="price">
												<text style="font-size: 30rpx;"
													v-if="detail.goodPrice">￥</text>{{ detail.goodPrice? detail.goodPrice:'面议' }}
											</view>
											<text class="inclination">{{ detail.needCount || '0' }}人想要</text>
										</view>
										<view class="goods_description_seller flex alic">
											<u-image class="avatar" :lazy-load="true" width="40rpx" height="40rpx" shape="circle"
												:src="detail.avatar||'../../static/logo.png'"></u-image>
											<text class="nickName">{{ detail.userName || '0' }}</text>
										</view>
									</view>
								</view>
							</view>

							<empty v-if="goodsList.length == 0" :height="emptyHeigth" :top="emptyTop"></empty>
							<!-- Tabbar 导航 -->
							<tabbar index="0" :messageCount="AllchatCount"></tabbar>
							<!-- 粘贴获取的商品信息弹窗 -->
							<u-popup :show="goodsShow" mode="center" :round="15" :maskCloseable="true" @close="close">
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
										<view @click="checkBtn()"
											style="background-color:#27AE60;text-align: center;width: 100%;margin: auto;border-radius: 40rpx;padding: 15rpx 0;margin-top: 25rpx;">
											立即查看</view>
									</view>
									<image src="/static/images/guanbi.png" mode="" @click="close"
										style="position: absolute;width: 50rpx;height: 50rpx;top: 108%;left: 0;right: 0;margin: auto;">
									</image>
								</view>
							</u-popup>
						</view>
					</view>
				</view>
</template>

<script>
	import Tabbar from '@/components/Tabbar.vue'
	import hideTabbar from '@/mixins/hideTabbar'
	// import SearchBar from './components/SearchBar.vue'
	import Blocks from './components/Blocks.vue'
	// import GoodsList from '@/components/GoodsList.vue'
	// import PublishPanel from '@/components/PublishPanel.vue'
	import {
		mapGetters
	} from 'vuex'

	export default {
		mixins: [hideTabbar],
		data() {
			return {
				// 服务器原图 → 本地青绿版映射
				greenIconMap: {
					'https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/04/a9552ca81b40ce5acaa586531faedfda.png': '/static/theme-green/category_shouji.png',
					'https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/0a8dde6274cb9dffd600e27afd95406d.png': '/static/theme-green/category_fushi.png',
					'https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/04/e23a63957e194404d0ebd1a50f49fb67.png': '/static/theme-green/category_shenghuo.png',
					'https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/5706823a5b2e68abc5e6f27d33f0c9df.png': '/static/theme-green/category_chongwu.png',
					'https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/5532ae4ba78f8e7c034f0631cd4c4763.png': '/static/theme-green/category_xiuxian.png',
					'https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/359d405fe35b44d7bba40fc0bb634e75.png': '/static/theme-green/category_canyin.png',
					'https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/b111d785c4e2b1f91ac98ea3d111e68d.png': '/static/theme-green/category_meizhuang.png',
					'https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/410eccca82983af15a61e968d96f8a6c.png': '/static/theme-green/category_zufang.png',
					'https://tcxx.xianmaxiong.com/file/uploadPath/2024/10/23/d8521ae98fc1d5dbaf12a06f093f6995.png': '/static/theme-green/category_quanbu.png',
					'https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/30d590230ba670758a5fb568a90bcfe0.png': '/static/theme-green/banner_blocks_1.png',
					'https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/f20782be26ba247a1db8a5d17fa04ac5.png': '/static/theme-green/banner_blocks_2.png',
				},
				// inactiveStyle: {
				// 	color: '#675912',
				// 	transform: 'scale(1)'
				// },
				emptyHeigth: '50vh',
				emptyTop: '0',
				shareInfo: {
					title: '这是分享的标题',
					path: '/pages/index/index',
					imageUrl: 'https://example.com/path/to/your/image.png'
				},
				opacity: 0,
				keyword: '', //搜索
				current_top: 0,
				content_top_height: 0,
				current: 0,
				goodsList: [],
				tabs: [{
						name: '推荐'
					},
					{
						name: '西安市'
					}
				],

				tabList: [],
				categoryList: [],
				lat: '',
				lng: '',
				labelId: '',
				page: 1,
				commitotal: 0,
				bannerList: [],
				iStatusBarHeight: '',
				city: "请选择位置",
				district: "",
				province: "",
				showModal: true,
				arr: [],
				invitationCode: uni.getStorageSync('invitation'),
				tgimage: '',
				goodsShow: false, //商品弹窗
				getDatajqb: '',
				goodsInfo: {},
				goodsIdData: {},
				backHeight: '',
				AllchatCount: 0
			}
		},
		components: {
			Tabbar,
			// SearchBar,
			Blocks,
			// PublishPanel
		},
		computed: {
			tabItem() {
				return [...this.tabList.map(item => ({
					name: item.name,
					labelId: item.labelId,
				}))]
			},
		},
		onUnload() {},
		onLoad(option) {
			let that = this
			let userId = uni.getStorageSync('userId')
			if (option.invitationCode) {
				// this.invitationCode = option.invitationCode
				uni.setStorageSync('invitationCode', option.invitationCode)
			}
			// #ifdef MP-WEIXIN
			if (option.scene) {
				const scene = decodeURIComponent(option.scene);
				that.$queue.setData('invitationCode', scene.split(',')[0]);
			}
			// #endif
			this.$Request.getT('/app/common/type/289').then(res => { //推广文案
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.tgimage = res.data.value
					}
				}
			})
			this.$Request.getT('/app/common/type/516').then(res => { //微信订单通知模板
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.arr.push(res.data.value)
					}
				}
			})
			this.$Request.getT('/app/common/type/517').then(res => { //商品名称、私聊内容通知模板
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.arr.push(res.data.value)
					}
				}
			})
			this.$Request.getT('/app/common/type/292').then(res => { //审核状态通知
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.arr.push(res.data.value)
					}
				}
			})
			this.iStatusBarHeight = uni.getSystemInfoSync().statusBarHeight + 15;

			this.Banner()
			this.getLabelList()
			this.getCategoryList()
			uni.getSystemInfo({
				success: function(info) {
					// let statusBarHeight = info.statusBarHeight;
					that.backHeight = info.statusBarHeight + 100
					console.log('状态栏的高度是：' + that.backHeight + 'px');
				}
			});
			// #ifndef APP
			// this.getShowLocation()
			// #endif
		},
		onPageScroll(e) {
			if (e.scrollTop <= 44) {
				this.opacity = e.scrollTop / 44 * 1
			} else if (e.scrollTop > 44) {
				this.opacity = 1
			}
		},
		onShow() {
			let that = this

			let userId = uni.getStorageSync('userId')
			if (userId) {
				that.time = setInterval(function() {
					that.$nextTick(function() {
						that.AllchatCount = uni.getStorageSync('AllchatCount')
					})
				}, 2000)
			}
			this.city = uni.getStorageSync('city') ? uni.getStorageSync('city') : '请选择位置'
			this.iStatusBarHeight = uni.getSystemInfoSync().statusBarHeight;
			// #ifdef MP-WEIXIN
			//订阅
			if (userId) {
				if (!uni.getStorageSync('sendindexMsg')) {
					that.openMsg()
				}

			}
			// #endif
			// 获取用户信息
			if (userId) {
				let data = {
					userId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/user/selectUserByUserId', data).then(res => {
					if (res.code == 0) {
						uni.setStorageSync('invitation', res.data.invitationCode)
						uni.setStorageSync('status1', res.data.status1)
						uni.setStorageSync('isAuth', res.data.isAuth)
						uni.setStorageSync('recycleStatus', res.data.recycleStatus ? res.data.recycleStatus : '0')
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			}
			this.city = uni.getStorageSync('city') ? uni.getStorageSync('city') : '请选择位置'
			this.getGoodsListById()
			// #ifdef APP
			console.log(uni.getStorageSync('showGoodInfoState'), "showGoodInfoStateshowGoodInfoState")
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
		},
		// 分享给朋友
		onShareAppMessage() {
			console.log(this.shareInfo, "shareInfo")
			return {
				title: '码兄二手闲置',
				path: '/pages/index/index?invitationCode=' + uni.getStorageSync('invitation'),
				imageUrl: this.tgimage
			}
		},
		// 分享到朋友圈
		onShareTimeline() {
			return {
				title: '码兄二手闲置',
				path: '/pages/index/index?invitationCode=' + uni.getStorageSync('invitation'),
				imageUrl: this.tgimage
			};
		},
		methods: {
			goGoodDet(detail) {
				uni.navigateTo({
					url: '/subpackage/goodDetail/goodDetail?goodId=' + detail.goodId
				})
				let token = this.$queue.getData('token');
				if (token) {
					// #ifdef MP-WEIXIN
					if (uni.getStorageSync('sendindexMsg')) {
						wx.requestSubscribeMessage({
							tmplIds: this.arr,
							success(re) {
								if (datas.indexOf("accept") != -1) {
									console.log(re)
								}
							},
							fail: (res) => {
								console.log(res)
							}
						})
					}
					// #endif
				}
			},
			// 跳转轮播图
			goBanner(item) {
				if ((item.name && item.name.indexOf('客服') !== -1) || (item.url && item.url.indexOf('客服') != -1) || (item
						.describess && item.describess.indexOf('客服') !== -1)) {
					this.goChat()
				} else if (item.url.indexOf('跳转小程序') !== -1) { //跳转小程序
					let url = item.url.substring(item.url.indexOf(',') + 1)
					uni.navigateToMiniProgram({
						appId: item.describess,
						path: url,
						envVersion: 'release',
						success(res) {
							// 打开成功
							console.log(res);
						}
					})
				} else { //不是客服，也不是跳转小程序
					if (uni.getStorageSync('token')) {
						// 判断是否是应用内链接
						if (item.url.indexOf('/pages/') !== -1 || item.url.indexOf('/my/') !== -1 || item.url.indexOf(
								'/subpackage/') !==
							-1) {
							uni.navigateTo({
								url: item.url
							});
						} else if (item.url.indexOf('http') !== -1) { //是否是外部链接
							//#ifndef H5
							uni.navigateTo({
								url: '/pages/index/webView?url=' + item.url
							})
							//#endif
							//#ifdef H5
							window.location.href = item.url;
							//#endif
						}
					} else { //未登录则跳转登录
						uni.navigateTo({
							url: '/pages/public/login'
						})
					}
				}
			},
			checkBtn() {
				uni.navigateTo({
					// goodStatus  1 通过分享弹框进入的商品判断商品是否下架
					url: '/subpackage/goodDetail/goodDetail?goodId=' + this.goodsIdData.goodId + '&invitationCode=' + this
						.goodsIdData.invitationCode + '&goodStatus=1'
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
						if (res.code == 0 && res.data && res.data.data) {
							this.goodsInfo = res.data.data
						} else {
							// 数据异常时关闭弹窗并提示
							this.goodsShow = false
							this.goodsInfo = {}
							uni.showToast({
								title: res.msg || '商品信息加载失败',
								icon: 'none'
							})
						}
					}).catch(() => {
					this.goodsShow = false
					this.goodsInfo = {}
				})
			},
			close() {
				this.goodsShow = false
				this.goodsInfo = {}
				// 只关闭弹窗，不再清除剪切板，避免触发额外的监听事件
			},
			// 分享给朋友
			setShareAppMessage(shareInfo) {
				return function() {
					return {
						title: shareInfo.title,
						path: shareInfo.path,
						imageUrl: shareInfo.imageUrl
					};
				};
			},

			// 分享到朋友圈
			setShareTimeline(shareInfo) {
				return function() {
					return {
						title: shareInfo.title,
						path: shareInfo.path,
						imageUrl: shareInfo.imageUrl
					};
				};
			},
			childShowVideo(event, detail) {
				// 原生方法阻止事件冒泡
				event.stopPropagation();
				detail.videoShow = true
			},
			openMsg() {
				var that = this
				console.log(that.arr, "that.arrthat.arr")
				wx.getSetting({
					withSubscriptions: true, //是否获取用户订阅消息的订阅状态，默认false不返回
					success(ret) {
						if (ret.subscriptionsSetting.itemSettings) {
							uni.setStorageSync('sendindexMsg', true)
							uni.openSetting({ // 打开设置页 
								success(rea) {
									console.log(rea.authSetting)
								}
							});
						} else { // 用户没有点击“总是保持以上，不再询问”则每次都会调起订阅消息
							uni.setStorageSync('sendindexMsg', false)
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
													uni.setStorageSync('sendindexMsg', true)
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
			//订阅消息
			getMsg() {
				if (uni.getStorageSync('sendindexMsg')) {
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
			},
			Showvideo(detail, index) {
				detail.videoShow = !detail.videoShow
				// goodsList
				console.log(detail.videoShow, "detail.videoShow")
				console.log(index, "indexindex")
			},
			// 顶部切换
			tabsChange(e) {
				// #ifdef MP-WEIXIN
				if (uni.getStorageSync('sendindexMsg')) {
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
				this.current_top = e
				this.page = 1
				this.goodsList = []
				this.getCategoryList()
				this.Banner()
				this.getLabelList()
				// this.getLabelList1()
			},
			// 金刚区
			getCategoryList() {
				this.$Request.getT('/app/banner/selectBannerList?classify=2&type=1').then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						// 替换为本地青绿色图标
						this.categoryList = (res.data || []).map(item => {
							let localIcon = this.greenIconMap[item.imageUrl]
							if (localIcon) {
								item.imageUrl = localIcon
							}
							return item
						})
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			Banner() {
				this.$Request.getT('/app/banner/selectBannerList?classify=1').then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						// 使用本地 theme-green 轮播图，按序号映射
						const localBannerMap = [
							'/static/theme-green/banner_carousel_1.png',
							'/static/theme-green/banner_carousel_2.png',
							'/static/theme-green/banner_carousel_3.png',
							'/static/theme-green/banner_carousel_4.png',
							'/static/theme-green/banner_carousel_5.png',
						]
						this.bannerList = (res.data || []).map((item, index) => {
							// 优先使用本地图片，如果本地图片不存在则使用服务器原图
							return index < localBannerMap.length ? localBannerMap[index] : item
								.imageUrl
						})
						console.log(this.bannerList, 'this.bannerList')
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			routerPage(url) {
				// #ifdef MP-WEIXIN
				if (uni.getStorageSync('sendindexMsg')) {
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
				uni.navigateTo({
					url: url
				})
			},
			noLogin() {
				let that = this;
				uni.showModal({
					title: '提示',
					content: '您还未登录,请先登录！',
					showCancel: false, // 是否显示取消按钮，默认为 true
					success: function(res) {
						if (res.confirm) {
							uni.redirectTo({
								url: '/pages/public/login?invitationCode=' + uni.getStorageSync('invitationCode')
							})
						}
					}
				});
			},
			goQd() {
				if (uni.getStorageSync('token')) {
					uni.navigateTo({
						url: '/subpackage/signin/signin'
					})
				} else {
					this.noLogin()
				}
			},
			// tab列表数据
			getLabelList() {
				// uni.showLoading({
				// 	title: '加载中...'
				// })
				this.$Request.getT('/app/labelType/getLabelTypeList', {
					page: this.page,
					limit: 999
				}).then(res => {
					// uni.hideLoading()
					if (res.code == 0) {
						res.data.records.map(item => {
							item.name = item.label
						})
						// 精选推荐tab
						this.tabList = res.data.records
						this.tabList.unshift({
							name: '精选推荐',
							labelId: '0'
						})
						this.labelId = this.tabList[0].labelId
						console.log(this.tabList[0].labelId, "this.tabList")
						this.goodsList = []
						// this.page = 1
						this.getGoodsListById(this.tabList[0].labelId)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 点击分类获取商品列表
			getGoodsListById(id) {
				// uni.showLoading({
				// 	title: "加载中..."
				// })
				let data = {
					page: this.page,
					limit: 10,
				}
				if (this.labelId == 0) {
					data.isRecommend = 1
				} else {
					data.labelId = this.labelId
				}
				if (this.keyword) {
					data.brandName = this.keyword
				}
				if (this.current_top == 1) {
					// data.lat = this.lat
					// data.lng = this.lng
					data.city = this.city
					// data.district = this.district
					// data.province = this.province
				}

				this.$Request.getT('/app/goods/getGoodsList', data).then(res => {
					// uni.hideLoading()
					if (res.code == 0) {
						res.data.records.map(item => {
							let videoShow;
							item.videoShow = false
						})
						if (this.page == 1) {
							this.goodsList = res.data.records
						} else {
							this.goodsList = [...this.goodsList, ...res.data.records]
						}
						this.commitotal = res.data.pages
						console.log(this.goodsList, "22222222222")
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 点击顶部tab
			tabChange(val, index) {
				this.current = index
				this.labelId = val.labelId
				this.goodsList = []
				this.page = 1
				this.getGoodsListById(val.labelId)
				console.log(val, "ssssssssss")
				console.log(index, "indexindex")
		},
	},
	onPullDownRefresh() {
			this.page = 1
			this.getGoodsListById()
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				this.getGoodsListById()
			}
		},
	}
</script>

<style lang="scss" scoped>
	.swiper {
		margin-bottom: 25rpx;
		width: calc(100% - 30rpx);

	}

	.inactiveStyle {
		padding: 30rpx 0;
		color: #303133;
		font-weight: 700;
		font-size: 36rpx;
	}

	.activeStyle {
		color: #27AE60;
		padding: 30rpx 0;
		font-size: 32rpx;
	}

	::v-deep.u-tabs__wrapper__nav__item-1 {
		margin-left: 80rpx;
	}

	::v-deep .uni-video-cover {
		z-index: 0;
	}

	::v-deep::webkit-media-controls-play-button {
		width: 30rpx;
		height: 30rpx;
	}

	::v-deep.uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	::v-deep.tabs {
		padding-bottom: 0rpx !important;
	}

	.search_bar {
		padding: 0 $p;
		margin-bottom: 24rpx;

		::v-deep.u-search {
			width: 495rpx;
			height: 70rpx;
		}

		.singin {
			background: linear-gradient(135deg, #27AE60, #1E8449);
			width: 160rpx;
			height: 64rpx;
			border-radius: 32rpx;
			box-shadow: 0 4rpx 12rpx rgba(39, 174, 96, 0.25);
			transition: all 0.2s ease;

			image {
				width: 40rpx;
				height: 40rpx;
			}
			
			text {
				color: #fff;
				font-weight: 600;
			}
		}
	}

	@mixin fontStyle() {
		font-size: 24rpx;
		color: #999;
	}

	.back {
		position: fixed;
		top: 0;
		width: 100%;
		height: 220rpx;
		background: linear-gradient(to bottom, #A8E6CF 50%, rgba(168, 230, 207, 0) 100%);
		// background-color: #A8E6CF;
		z-index: -1;
	}

	.container_ {
		width: 100%;
		margin: auto;
		display: flex;
		flex-wrap: wrap;
	}

	.container_label {
		width: 20%;
		margin-bottom: 24rpx;
	}

	.container_label:nth-child(5) {
		margin-right: 0 !important;
	}

	.container_label:nth-child(10) {
		margin-right: 0 !important;
	}

	.label {
		color: #333333;
		font-size: 24rpx;
		text-align: center;
		padding-top: 8rpx;
		font-weight: 500;
	}

	.back_1 {
		position: absolute;
		top: 0;
		width: 100%;
		z-index: 0;
	}

	.content {}

	.content_top {
		background-color: #ffffff;

		::v-deep.u-tabs__wrapper__nav {
			.u-tabs__wrapper__nav__item {
				position: relative;
			}

			// &>view {
			// 	&:nth-child(2) {
			// 		&::before {
			// 			content: '';
			// 			position: absolute;
			// 			width: 0;
			// 			height: 0;
			// 			border: 8rpx solid transparent;
			// 			border-top-color: rgb(96, 98, 102);
			// 			right: -5rpx;
			// 			top: 50%;
			// 			transform: translateY(-20%);
			// 		}
			// 	}
			// }
		}
	}

	.arrow_active {
		::v-deep.u-tabs__wrapper__nav {
			&>view {
				&:nth-child(2) {
					&::before {
						border-top-color: #000 !important;
					}
				}
			}
		}
	}

	.tabs {
		position: sticky;
		top: 0;
		// z-index: 9999;
		background: #F5F7FF;
		padding-bottom: 18rpx;

		::v-deep.u-tabs__wrapper__nav__item__text {
			font-size: 28rpx !important;
		}
	}

	::v-deep.goods_grid {
		padding-top: 0 !important;
	}

	.shopImage {
		width: 100%;
		height: 320rpx;
		border-radius: 12rpx;
		overflow: hidden;
	}

	.goods_container {
		width: calc(100% - 30rpx);
		margin: auto;
		display: flex;
		justify-content: space-between;
		flex-wrap: wrap;
		margin-top: 16rpx;
		/* #ifdef MP-WEIXIN */
		padding-bottom: 90rpx;
		/* #endif */
	}

	.goods {
		width: calc((100%/2) - 8rpx);
		border-radius: 16rpx;
		background: #fff;
		margin-bottom: 16rpx;
		box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.04);
		overflow: hidden;

		&_cover {
			width: 100%;
			height: 400rpx;
			border-radius: 8rpx;
		}

		&_description {
			padding: 18rpx 16rpx 20rpx;

			&_title {
				font-size: 28rpx;
				margin-bottom: 10rpx;
				color: #1A1A2E;

				.is_free {
					padding: 2rpx 10rpx;
					background: linear-gradient(135deg, #27AE60, #1E8449);
					font-size: 22rpx;
					color: #fff;
					margin-right: 10rpx;
					border-radius: 6rpx;
				}

				.text {
					flex: 1;
				}
			}

			&_tags {
				margin-bottom: 12rpx;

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
				margin-bottom: 14rpx;

				.price {
					font-size: 36rpx;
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