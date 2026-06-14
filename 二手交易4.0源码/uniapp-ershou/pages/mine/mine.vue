<template>
	<view class="container mine">
		<v-navbar :tabbar-page="true" back-text="我的" bg-color="#2ECC71"></v-navbar>
		<view class="back"></view>
		<u-cell-group :border="false">
			<u-cell :border="false">
				<view slot="icon" class="mr14" style="width: 80rpx;height: 80rpx;"
					@click="routerUrlTab('/pages/mine/userinfo')">
					<u-image width="80rpx" height="80rpx" shape="circle" :src="userInfo.avatar || '/static/logo.png'"
						mode="scaleToFill" />
				</view>
				<view slot="title" class="info_title flex alic f36 c000 bold">
					<view class="" v-if="userInfo.userId">
						<text>{{userInfo.userName}}</text>
						<template v-if="isAuthOpen == '否'">
							<text class="tag f26 c000" v-if="userInfo.isAuth == 0"
								@click="routerUrlTab('/subpackage/authentication/authentication')">未认证</text>
							<text class="" v-else>
								<text class="tag f26 c000" @click="routerUrlTab('/subpackage/authentication/authentication')"
									v-if="userInfo.status1 == 2">未通过</text>
								<text class="tag f26 c000" @click="routerUrlTab('/subpackage/authentication/authentication')"
									v-if="userInfo.status1 == 0">待审核</text>
								<text class="tag f26 c000" @click="routerUrlTab('/subpackage/authentication/authentication')"
									v-if="userInfo.status1 == 1">已通过</text>
							</text>
						</template>
						<template v-if="isAuthOpen == '是'">
							<text class="tag f26 c000">已通过</text>
						</template>
					</view>
					<view v-else @click="navigate('/pages/public/login')">登录</view>
				</view>

				<view slot="label" class="info_label flex" style="margin-top: 6rpx;">
					<view class="f26 c000 bold" @click="routerUrlTab('/subpackage/my_activity/my_follow')">关注
						{{userDataInfo.followCount|| '0'}}
					</view>
					<view class="f26 c000 bold" @click="routerUrlTab('/subpackage/my_activity/my_fans')">
						粉丝{{userDataInfo. fansCount|| '0'}}</view>
					<view class="f26 c000 bold" @click="routerUrlTab('/subpackage/signin/gold_detail')">金币
						{{userDataInfo.goldCount|| '0'}}
					</view>
				</view>
				<view slot="value" class="signin_btn bf flex jc alic f26 c000"
					@click="routerUrlTab('/subpackage/signin/signin')">
					<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/d30db1f71e67f46944698b35bd462117.png"
						mode="scaleToFill" />
					<text>签到</text>
				</view>
			</u-cell>
		</u-cell-group>
		<view class="grid_4_single flex sa alic">
			<view class="item flex-c alic" @click="routerUrlTab('/subpackage/my_activity/my_collect')">
				<text class="c000 f34 bold">{{userDataInfo.followGoodsCount || '0'}}</text>
				<text class="c000 f26">收藏</text>
			</view>
			<view class="flex-c alic" @click="routerUrlTab('/subpackage/my_activity/my_footprint')">
				<text class="c000 f34 bold">{{userDataInfo.footprintCount|| '0'}}</text>
				<text class="c000 f26">足迹</text>
			</view>
			<view class="flex-c alic" @click="routerUrlTab('/mine/ticket/ticket')">
				<text class="c000 f34 bold">{{userDataInfo.couponCount|| '0'}}</text>
				<text class="c000 f26">优惠券</text>
			</view>
			<view class="flex-c alic">
				<text class="c000 f34 bold"
					@click="routerUrlTab('/subpackage/my_activity/my_dynamic')">{{userDataInfo.trendsCount || '0'}}</text>
				<text class="c000 f26">动态</text>
			</view>
		</view>
		<v-card title="我的交易" class="wdjy">
			<view class="exchange">
				<view class="flex-c alic exchange_" v-for="(item, index) in exchangeList" :key="index"
					style="position: relative;" @click="routerUrlTab(item.url)">
					<!-- :style="{width:index == 3?'60rpx':'54rpx',height:index == 3?'60rpx':'54rpx'}" -->
					<image :src="item.icon" mode="widthFix" style="width:54rpx;height:54rpx;" />
					<text class="f26 c333 nowrap">{{ item.name }} {{ item.num }}</text>
				</view>
				<!-- <u-badge :type="type" max="99" :value="value"></u-badge> -->
			</view>
		</v-card>
		<view class="" style="position: relative;width: 686rpx;height: 147rpx;margin: 10rpx auto 20rpx auto; ">
			<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/745975f4a7dd1bd9bd4e9a205cd98717.png"
				style="width: 100%;height: 100%; display: block;margin-bottom: 24rpx;"></image>
			<view class="" style="position: absolute;top:13%;left: 6%;">
				<view class="" style="font-size: 34rpx;color: #1ABC9C;">您的信用分<text
						style="font-weight: 800;font-size: 40rpx;">{{userDataInfo.creditScore}}</text></view>
				<view class="" style="font-size: 30rpx;color: #1ABC9C;">
					您已超越<text>{{userDataInfo.creditScorePercentile}}</text>用户
				</view>
			</view>
		</view>
		<v-card title="常用工具" class="cygjBox">
			<view class="grid_4">
				<view v-if="recycleStatus == 1" style="position: relative;">
					<view class="flex-c alic" @click="routerUrl('11','/mine/paidan/index')">
						<image src="/static/images/pd.png" mode="scaleToFill" />
						<text class="f24 c333 nowrap">我的派单</text>
					</view>
					<view class="item_dian" v-if="value>0">{{value < 99 ?value:value+'+'}}
					</view>
				</view>
				<view class="flex-c alic" v-for="(item, index) in utilList" :key="index" @click="routerUrl(index,item.url)"
					v-if="item.isShow == true">
					<image :src="item.icon" mode="scaleToFill" style="width: 50rpx;height: 50rpx;"
						:style="{width:index==10?'60rpx':'50rpx',height:index==10?'55rpx':'50rpx'}" />
					<text class="f24 c333 nowrap" :style="{marginTop:index==10?'-5rpx':'0'}">{{ item.name }}</text>
				</view>
			</view>
		</v-card>
		<!-- #ifdef MP-WEIXIN -->
		<view class="" style="height: 180rpx;"></view>
		<!-- #endif -->
		<!-- #ifndef MP-WEIXIN -->
		<view class="" style="height: 130rpx;"></view>
		<!-- #endif -->
		<!-- <publish-panel /> -->
		<!-- Tabbar 导航 -->
		<tabbar index="4" :messageCount="AllchatCount"></tabbar>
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
						style="background-color:#27AE60;text-align: center;width: 100%;margin: auto;border-radius: 40rpx;padding: 15rpx 0;margin-top: 25rpx;">
						立即查看</view>
				</view>
				<image src="/static/images/guanbi.png" mode="" @click="close"
					style="position: absolute;width: 50rpx;height: 50rpx;top: 108%;left: 0;right: 0;margin: auto;">
				</image>
			</view>
		</u-popup>
		<u-popup :show="isShowTips" mode="top">
			<view class="tips">
				申请(拨打电话)权限，便于您使用该功能用于联系客服
			</view>
		</u-popup>
	</view>
</template>

<script>
	import Tabbar from '@/components/Tabbar.vue'
	// import PublishPanel from '@/components/PublishPanel.vue'
	import hideTabbar from '@/mixins/hideTabbar'
	import icons from './importIcon'
	import {
		mapGetters
	} from 'vuex'

	export default {
		mixins: [hideTabbar],
		data() {
			return {
				type: "warning",
				value: 100,
				userInfo: {},
				userDataInfo: {},
				recycleStatus: '',
				exchangeList: [{
						icon: 'https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/425dbfefc82699250c853eb3b87c8b0b.png',
						name: '我的发布',
						num: 0,
						url: '/subpackage/my_activity/my_exchange?type=2'
					},
					{
						icon: 'https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/724e83de3b620a45f86801d3a794f994.png',
						name: '我卖出的',
						num: 0,
						url: '/subpackage/my_activity/my_wmcdchange'
					},
					{
						icon: 'https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/58a240a291dc7f5b1723ed2a37d546a7.png',
						name: '我买到的',
						num: 0,
						url: '/subpackage/my_activity/my_exchange?type=3'
					}, {
						icon: 'https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/008ab9211cbeb5cad636c813f5811c47.png',
						name: '我的回收',
						num: 0,
						url: '/subpackage/my_activity/my_huishou'
					}
				],
				utilList: [{
						icon: 'https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/8535cd01d4ea085acb036fe5ef5cfc02.png',
						name: '邀请好友',
						url: '/pages/mine/invitationUser',
						isShow: true
					}, {
						icon: '/static/icon_mine_wdfx.png',
						name: '输入传承码',
						url: '/subpackage/legacy/unlock',
						isShow: true
					}, {
						icon: '/static/images/my/qb.png',
						name: '我的余额',
						url: '/mine/wallet/index',
						isShow: true
					}, {
						icon: '/static/icon_mine_kfzx.png',
						name: '客服中心',
						isShow: true,
						url: '/mine/kefu/kefu'
					},
					{
						icon: '/static/icon_mine_wdfx.png',
						name: '地址管理',
						url: '/mine/address/index',
						isShow: true
					},
					{
						icon: '/static/icon_mine_wdyhq.png',
						name: '我的优惠券',
						url: '/mine/ticket/myList',
						isShow: true
					},
					{
						icon: '/static/icon_mine_wdtd.png',
						name: '我的团队',
						url: '/mine/team/team',
						isShow: true
					}, {
						icon: '/static/images/my/ts.png',
						name: '我的投诉',
						url: '/mine/mytousu/index',
						isShow: true
					}, {
						icon: '/static/images/msg/hmd.png',
						name: '我的黑名单',
						url: '/mine/blacklist/index',
						isShow: true
					},
					{
						icon: '/static/icon_mine_bzzx.png',
						name: '帮助中心',
						url: '/mine/setting/help',
						isShow: true
					},
					{
						icon: '/static/icon_mine_yjfk.png',
						name: '意见反馈',
						url: '/mine/feedback/index',
						isShow: true
					}, {
						icon: '/static/images/my/aqzx.png',
						name: '安全中心',
						url: '/mine/setting/anquan',
						isShow: true
					},
					{
						icon: '/static/icon_mine_szzx.png',
						name: '设置中心',
						url: '/mine/setting/index',
						isShow: true
					}
				],
				showModal: true,
				arr: [],
				goodsShow: false, //商品弹窗
				getDatajqb: '',
				goodsInfo: {},
				goodsIdData: {},
				kefuType: '',
				type: "warning",
				value: '',
				AllchatCount: 0,
				isAuthOpen: '是',
				isShowTips: false,
				inputInviterCode: ''
			}
		},
		components: {
			// PublishPanel,
			Tabbar
		},
		computed: {
			// ...mapGetters(['allow_ani'])
		},
		onLoad() {
			let that = this
			this.isAuthOpen = uni.getStorageSync('isAuthOpen')
			let userId = uni.getStorageSync('userId')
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
			let that = this
			let userId = uni.getStorageSync('userId')
			if (userId) {
				that.time = setInterval(function() {
					that.$nextTick(function() {
						that.AllchatCount = uni.getStorageSync('AllchatCount')
					})
				}, 2000)
			}
			this.recycleStatus = uni.getStorageSync('recycleStatus')
			if (userId) {
				this.getUserInfo()
				this.getDataInfo()
				this.getCountpd()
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
			this.$Request.getT('/app/common/type/296').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						uni.setStorageSync('kefuType', res.data.value)
						this.kefuType = res.data.value
					}
				}
			});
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
									uni.requestSubscribeMessage({
										tmplIds: that.arr,
										success(re) {
											// console.log(re,'**********')
											var datas = JSON.stringify(re);
											if (datas.indexOf("accept") != -1) {
												console.log(re)

											}
										},
										fail: (res) => {
											console.log(res)
										}
									})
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
			getCountpd() {
				this.$Request.getT('/app/orders/countByRecycleUserId').then(
					red => { //审核状态通知
						if (red.code == 0) {
							this.value = red.data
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
			routerUrlTab(url) {
				let that = this;
				if (uni.getStorageSync('token')) {
					uni.navigateTo({
						url: url
					})
				} else {
					this.noLogin()
				}
			},
			navigate(url) {
				uni.navigateTo({
					url: url
				})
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
									content: '您是否允许转卖申请(拨打电话)权限，便于您使用该功能用于联系客服',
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
			// 常用工具跳转
			routerUrl(index, url) {
				if (uni.getStorageSync('token')) {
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
					if (index == 2) {
						if (this.kefuType == 1) {

							this.callPhone()
						} else if (this.kefuType == 3) {
							uni.navigateTo({
								url: url
							})
						} else {
							// uni.showToast({
							// 	title:''
							// })
							// #ifdef MP-WEIXIN
							let that = this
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
					} else {
						console.log(url, "dsdddddddddddddd")
						uni.navigateTo({
							url: url
						})
					}
				} else {
					this.noLogin()
				}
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
			// 获取用户信息
			getUserInfo() {
				let data = {
					userId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/user/selectUserByUserId', data).then(res => {
					if (res.code == 0) {
						this.userInfo = res.data
						if (res.data.divideScale > 0) {
							this.utilList[5].isShow = true
						} else {
							this.utilList[5].isShow = false
						}
						uni.setStorageSync('invitation', res.data.invitationCode)
						uni.setStorageSync('status1', res.data.status1)
						uni.setStorageSync('isAuth', res.data.isAuth)
						uni.setStorageSync('recycleStatus', res.data.recycleStatus ? res.data.recycleStatus : '0')
					} else {
						this.userInfo = {}
						// uni.showToast({
						// 	title: res.msg,
						// 	icon: 'none'
						// })
					}
				})
			},
			// 获取我的页面统计数据
			getDataInfo() {
				let data = {
					userId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/dataCenter/getDataInfo', data).then(res => {
					if (res.code == 0) {
						this.userDataInfo = res.data
						uni.setStorageSync('goldCount', this.userDataInfo.goldCount)
						this.exchangeList[0].num = res.data.releaseCount
						this.exchangeList[1].num = res.data.sellCount
						this.exchangeList[2].num = res.data.buyCount
						this.exchangeList[3].num = res.data.recycleCount
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	.slot-content {
		width: 100%;
	}

	.confirm {
		color: #333333;
		background-color: #2ECC71;
		border-radius: 30rpx;
		padding: 15rpx 80rpx;
	}

	.cancel {
		color: #999999;
		background-color: #F0F0F0;
		border-radius: 30rpx;
		padding: 15rpx 80rpx;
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
		height: 100rpx;
		padding-top: 100rpx;
		padding-bottom: 50rpx;
	}

	::v-deep .cygjBox .headerBorder::before {
		background-color: transparent;
	}

	.item_dian {
		position: absolute;
		right: 1%;
		top: -12rpx;
		z-index: 9;
		padding: 0rpx 2rpx;
		background: #1ABC9C;
		border-radius: 50rpx;
		width: 50rpx;
		height: 30rpx;
		color: #fff;
		text-align: center;
		line-height: 30rpx;
		font-size: 22rpx;
	}

	.wdjy {
		::v-deep .card_content {
			padding: 0 24rpx 24rpx 24rpx !important;
		}
	}

	/* #ifdef MP-WEIXIN */
	::v-deep .card .headerBorder::before {
		background-color: transparent !important;
	}

	/* #endif */
	::v-deep .card .headerBorder::before {
		background-color: transparent !important;
	}

	::v-deep .cygjBox .card_header {
		height: auto;
	}

	::v-deep .cygjBox .card_content {
		padding: 0 24rpx 24rpx 24rpx !important;
	}

	.mine {
		position: relative;

		.back {
			position: fixed;
			width: 100%;
			top: 0;
			height: 500rpx;
			background: linear-gradient(to bottom, #27AE60 0%, #A8E6CF 100%);
		}

		.grid_4_single {
			position: relative;
			padding: 24rpx 0;
			margin: 0 24rpx;
			background: #fff;
			border-radius: 16rpx;
			box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.04);
		}

		.grid_4 {
			// @include grid-layout(4, 74rpx, 74rpx);
			display: grid;
			grid-template-columns: repeat(4, 1fr);
			grid-column-gap: 74rpx;
			grid-row-gap: 32rpx;
			// grid-layout($col, $colGap, $rowGap: 0rpx)
			// @include grid-layout(3, 40rpx, 40rpx);
			padding: 24rpx 0;

			image {
				width: 45rpx;
				height: 45rpx;
				margin-bottom: 20rpx;
			}
		}

		.grid_3 {
			// @include grid-layout(3, 0);
			display: grid;
			grid-template-columns: repeat(3, 1fr);
			grid-column-gap: 0;
			// grid-row-gap: 0;
			// grid-layout($col, $colGap, $rowGap: 0rpx)
			// @include grid-layout(3, 40rpx, 40rpx);
		}

		.info {
			&_title {
				.tag {
					border: 1rpx solid #ccc;
					padding: 2rpx 12rpx;
					border-radius: 10rpx;
					margin-left: 14rpx;
					font-size: 22rpx;
					color: #666;
				}
			}

			&_label {
				&>view {
					position: relative;

					&:not(:first-child) {
						margin-left: 28rpx;

						&::before {
							content: '';
							position: absolute;
							left: -13rpx;
							top: 50%;
							transform: translateY(-50%);
							width: 2rpx;
							height: 60%;
							background: #333;
						}
					}
				}
			}
		}

		.signin_btn {
			width: 160rpx;
			height: 64rpx;
			border-radius: 32rpx;
			background: linear-gradient(135deg, #27AE60, #1E8449);
			box-shadow: 0 4rpx 12rpx rgba(39, 174, 96, 0.25);

			image {
				width: 40rpx;
				height: 40rpx;
				margin-right: 8rpx;
			}
			
			text {
				color: #fff;
				font-weight: 600;
			}
		}

		.exchange {
			padding: 10rpx 0;
			padding-bottom: 30rpx;
			display: flex;
			justify-content: space-between;

			image {
				width: 54rpx;
				height: 54rpx;
				margin-bottom: 17rpx;
			}
		}
	}

	.exchange_ {
		width: calc((100% / 3) - 50rpx);
	}

	::v-deep .card {
		.card_header {
			font-size: 32rpx !important;
			padding-top: 32rpx !important;
		}

		.card_content {
			padding-bottom: 10rpx !important;
		}
	}
</style>