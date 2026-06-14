<template>
	<view class="message container">
		<view class="">
			<!-- #ifdef MP-WEIXIN -->
			<view class="" style="padding-top: 2%;">
			<!-- #endif -->
				<!-- #ifdef APP -->
				<view class="" style="padding-top: 2%;">
				<!-- #endif -->
					<!-- #ifdef H5 -->
					<view class="" style="padding-top: 2%;">
					<!-- #endif -->
						<view class="flex radius padding-lr" @click="userToken?goMsg():noLogin()">
							<v-card>
								<view class="message_bar flex sb alic">
									<view class="user flex alic">
										<!-- <view class="user_cover" v-if="msgList.avatar">
											<u-image :src="msgList.avatar" width="88rpx" height="88rpx" shape="circle"></u-image>
										</view> -->
										<view class="user_cover">
											<image src="/static/images/msg/msg.png" mode=""
												style="width: 88rpx;height: 88rpx;border-radius: 50%;">
											</image>
										</view>
										<view class="user_info flex-c">
											<text class="f26"
												style="color: #333;font-weight: 600;">{{ msgList.title?msgList.title: '系统消息' }}</text>
											<text class="f24 c999">{{msgList.content?msgList.content:'暂无消息'}}</text>
										</view>
									</view>
									<!-- <u-badge numberType="limit" :type="type" max="99" :value="value"></u-badge> -->
									<view class="item_dian" v-if="value > 0">
										{{value < 99 ?value:value+'+'}}
									</view>
								</view>
							</v-card>
						</view>
					</view>
					<view class="" v-if="list&&list.length > 0" style="padding-bottom: 16%;">
						<v-card v-for="(item, index) in list" :key="index" @click="goIM(item)">
							<view class="message_bar flex sb alic">
								<view class="user flex alic">
									<view class="user_cover">
										<u-image :src="item.avatar || '/static/logo.png'" width="88rpx" height="88rpx" shape="circle"
											v-if="item.avatar&&item.avatar!=''&&item.avatar != undefined"></u-image>
									</view>
									<view class="user_info flex-c">
										<text class="f28 c333 bold">{{ item.userName }}</text>
										<view class="text-grey" v-if="item.messageType == 1">{{ item.content || ''}}</view>
										<view class="text-grey" v-if="item.messageType == 2">[图片]</view>
										<view class="text-grey" v-if="item.messageType == 3">[语音]</view>
										<view class="text-grey" v-if="item.messageType == 4">[表情]</view>
										<text class="f24 c999">{{ item.messageTime  || ''}}</text>
									</view>
								</view>
								<view class="item_dian" v-if="item.contentCount > 0">
									{{item.contentCount < 99 ?item.contentCount:item.contentCount+'+'}}
								</view>
							</view>
						</v-card>
						<!-- <message-bar v-for="(item, index) in list" :key="index" :message="item"
					@click="navigate('/pages/message/dialogBox')"></message-bar> -->
						<!-- <publish-panel :show="publishShow" /> -->
					</view>
					<!-- #ifndef H5 -->
					<view class="listbox"></view>
					<!-- #endif -->
					<!-- Tabbar 导航 -->
					<tabbar index="3" :messageCount="AllchatCount"></tabbar>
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
				</view>
			</view>
</template>
<!-- createAt -->
<script>
	import Tabbar from '@/components/Tabbar.vue'
	import hideTabbar from '@/mixins/hideTabbar'
	// import PublishPanel from '@/components/PublishPanel.vue'
	// import MessageBar from './components/MessageBar.vue'
	import {
		mapGetters
	} from 'vuex'
	export default {
		mixins: [hideTabbar],
		data() {
			return {
				type: "warning",
				value: '', //系统消息
				list: [],
				page: 1,
				GoodsList: [],
				commitotal: 0,
				nickName: '',
				msgList: {
					title: '',
					content: '',
				},
				userToken: uni.getStorageSync('token'),
				iStatusBarHeight: '',
				goodsShow: false, //商品弹窗
				getDatajqb: '',
				goodsInfo: {},
				goodsIdData: {},
				time: '',
				messageCount: 0,
				AllchatCount: 0,
				arr: [],
				showModal: true,
			}
		},
		components: {
			// PublishPanel,
			Tabbar,
			// MessageBar
		},
		computed: {
			// ...mapGetters(['publishShow'])
		},
		onLoad() {
			let that = this
			this.iStatusBarHeight = uni.getSystemInfoSync().statusBarHeight;
			let userId = uni.getStorageSync('userId')
			if (userId) {
				that.getFootprintList()
				that.getChatList()
			}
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
		},
		onShow() {
			let that = this;

			let userId = uni.getStorageSync('userId')
			if (userId) {
				that.getMsgcount()
				that.page = 1
				that.getChatList()
				that.time = setInterval(function() {
					that.getFootprintList()
					that.$nextTick(function() {
						// that.value = uni.getStorageSync('messageCount')
						that.getMsgcount()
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
				if (!uni.getStorageSync('sendindexMsg')) {
					that.openMsg()
				}
			}
			// #endif
		},
		onHide() {
			clearInterval(this.time)
		},
		onPullDownRefresh() {
			this.page = 1
			this.getChatList()
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				this.getChatList()
			}
		},
		methods: {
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
			getMsgcount() {
				this.$Request.getT('/app/chat/selectChatCount').then(res => {
					if (res.code === 0) {
						console.log('消息')
						let messageCount = res.data.messageCount
						this.AllchatCount = parseInt(parseInt(res.data.chatCount) + parseInt(res.data.messageCount))
						this.value = res.data.messageCount
						uni.setStorageSync('AllchatCount', this.AllchatCount)
						uni.setStorageSync('messageCount', messageCount)
					}
				});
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
			goMsg() {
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
					uni.navigateTo({
						url: '/pages/message/messageList'
					})
				}
			},
			getChatList() {
				let data;
				if (this.nickName) {
					data = {
						nickName: this.nickName
					}
				} else {
					data = {
						page: this.page,
						limit: 10,
						userId: uni.getStorageSync('userId'),
					}
				}
				this.$Request.getT("/app/chat/selectChatConversationPage", data).then(res => {
					if (res.code == 0) {
						if (this.page == 1) {
							this.list = res.data.records
						} else {
							this.list = [...this.list, ...res.data.records]
						}
						this.commitotal = res.data.total
					}
				});
			},
			getFootprintList() {
				let data = {
					// page: this.page,
					// limit: 10,
					userId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/message/getUserMessageInfoListLimit1', data).then(
					res => {
						if (res.data) {
							this.msgList = res.data
						}
					})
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
			goIM(e) {
				let userId = this.$queue.getData('userId');
				let byNickName = ''
				userId = e.userId
				byNickName = e.userName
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
					uni.navigateTo({
						url: '/pages/message/chat?chatConversationId=' + e.chatConversationId + '&byUserId=' + userId +
							'&byNickName=' + byNickName + '&goodId=' + e.goodId
					})
				} else {
					this.noLogin();
				}
			},
		}
	}
</script>

<style lang="scss" scoped>
	// .box {
	// 	width: 100px;
	// 	height: 100px;
	// 	// background-color: #909193;
	// 	border-radius: 15px;
	// }
	.listbox {
		height: 100rpx;
	}

	.item_dian {
		// position: absolute;
		// right: 23%;
		// top: 0;
		// z-index: 9;
		padding: 0rpx 2rpx;
		background: #1ABC9C;
		border-radius: 50rpx;
		width: 50rpx;
		height: 30rpx;
		color: #fff;
		text-align: center;
		line-height: 30rpx;
		font-size: 22rpx;
		// margin-right: auto;
	}

	.message_bar {
		.user {
			&_cover {
				width: 88rpx;
				height: 88rpx;
				margin-right: 12rpx;
			}

			&_info {}
		}

		.good {
			width: 160rpx;
			height: 160rpx;
			border-radius: 24rpx;
			overflow: hidden;
		}
	}

	.top_bar {
		position: fixed;
		// z-index: 2;
		top: 0rpx;
		padding: 20rpx 0;
		width: 100%;
	}
</style>