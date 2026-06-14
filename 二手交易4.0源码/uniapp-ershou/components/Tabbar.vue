<template>
	<view class="ynq-tabbar">
		<view class="ynq-tabbar-bg-box" v-if="!show">
			<view class="ynq-mid-icon add flex jc alic" @tap="midClick">
				<u-icon name="plus" :bold="true" color="#000" size="30"></u-icon>
			</view>
			<view class="ynq-tabbar-box">
				<view class="ynq-tabbar-item" v-for="tab,index in data" :key="index" @tap="tabbarItemClick(tab,index)">
					<image class="ynq-tabbar-icon" :src="tabbarIndex==index?tab.selectedIconPath:tab.iconPath" mode="aspectFill">
					</image>
					<view class="ynq-tabbar-text" :class="tabbarIndex==index?'ynq-tabbar-text-select':''">{{tab.text}}
					</view>
				</view>
				<view class="item_dian" v-if="messageCount>0">{{messageCount < 99 ?messageCount:messageCount+'+'}}
				</view>
			</view>
		</view>
		<!-- IOS安全距离START -->
		<view class="ynq-ios-aq"></view>
		<!-- IOS安全距离END -->
	</view>
</template>

<script>
	import {
		mapGetters
	} from 'vuex'
	export default {
		name: "tabbar",
		props: ["index","messageCount"],
		data() {
			return {
				show: false,
				tabbarIndex: 0,
				data: [{
						text: "首页",
						iconPath: "/static/tabbar-green/home.png",
						selectedIconPath: "/static/tabbar-green/home_active.png",
						pagePath: '/pages/index/index'
					},
					{
						text: "趣超市",
						iconPath: "/static/tabbar-green/dynamic.png",
						selectedIconPath: "/static/tabbar-green/dynamic_active.png",
						pagePath: '/pages/dynamic/dynamic'
					},
					{
						text: "",
						iconPath: "",
						selectedIconPath: "",
						pagePath: "/pages/publishpanel/publishpanel"
					},
					{
						text: "消息",
						iconPath: "/static/tabbar-green/message.png",
						selectedIconPath: "/static/tabbar-green/message_active.png",
						pagePath: '/pages/message/message'
					},
					{
						text: "我的",
						iconPath: "/static/tabbar-green/mine.png",
						selectedIconPath: "/static/tabbar-green/mine_active.png",
						pagePath: '/pages/mine/mine'
					},
				],
				
			};
		},
		mounted() {
			this.tabbarIndex = this.index
			uni.hideTabBar()
			// setInterval(d => { //定时器，定时去调取聊天未读消息
			// 	let userId = uni.getStorageSync('userId')
			// 	if (userId) {
			// 		this.messageCount = uni.getStorageSync('AllchatCount')
			// 	} else {
			// 		this.messageCount = 0
			// 	}
			// }, 2000);
			// console.log(uni.getStorageSync('AllchatCount'), "uni.getStorageSync('AllchatCount')")
		},
		methods: {
			tabbarItemClick(tab, index) {
				console.log(tab, index, "this.tabbarIndex")
				uni.switchTab({
					url: tab.pagePath
				})
			},
			cancel() {
				this.show = false
			},
			midClick() {
				// this.show = true
				uni.navigateTo({
					url: '/pages/publishpanel/publishpanel'
				})
				console.log("点击了中间");
			},
			toPage(url) {
				if (uni.getStorageSync('token')) {
					if (uni.getStorageSync('userInfo').isAuth == 0) {
						uni.showToast({
							title: '请先实名认证',
							icon: 'none'
						})
					} else if (uni.getStorageSync('userInfo').isAuth == 1) {
						if (uni.getStorageSync('userInfo').status1 == 0) {
							uni.showToast({
								title: '实名认证信息审核中...',
								icon: 'none'
							})
						} else if (uni.getStorageSync('userInfo').status1 == 2) {
							uni.showToast({
								title: '实名认证信息未通过',
								icon: 'none'
							})
						} else {
							this.navigate(url)
						}
					}
				} else {
					this.cancel()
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
		}
	}
</script>

<style lang="scss" scoped>
	@keyframes rotateBtn {
		from {
			background: linear-gradient(135deg, #27AE60, #1E8449);
			transform: rotate(0deg);
		}
		to {
			background: #E8E8E8;
			transform: rotate(225deg);
		}
	}

	.item_dian {
		position: absolute;
		right: 10rpx;
		top: 0;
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

	@keyframes rotateBtnBack {
		from {
			background: #EBEBEB;
			transform: rotate(225deg);
		}

		to {
			background: #27AE60;
			transform: rotate(0deg);
		}
	}

	.show {
		transform: translateY(0) !important;
	}

	.pointEventNon {
		pointer-events: none;
		// opacity: 0;
	}

	.animation {
		animation: rotateBtn .4s linear forwards;
	}

	.animation_back {
		animation: rotateBtnBack .4s linear forwards;
	}

	.hidden {
		opacity: 0;
	}

	.publish_panel {
		height: 90vh;
		z-index: 99;
		background-color: #FFFFFF;

		.panel {
			padding: 32rpx;

			.p_c {
				// position: absolute;
				width: 137rpx;
				height: 218rpx;
				top: 145rpx;
				left: 181rpx;
			}

			.fn {
				width: 686rpx;
				height: 180rpx;
				margin: 0 auto;
				border-radius: 24rpx;
				margin-bottom: 30rpx;

				image {
					width: 100%;
					height: 100%;
				}
			}
		}
	}

	.cancel {
		width: 100rpx;
		height: 100rpx;
		border-radius: 50%;
		background-color: #eeeeee;
		margin: auto;
	}

	.animation_btn {
		margin-top: 8%;
	}

	.add {
		width: 104rpx;
		height: 104rpx;
		border-radius: 50%;
		background: linear-gradient(135deg, #27AE60, #1E8449);
		box-shadow: 0 4rpx 20rpx rgba(39, 174, 96, 0.35);
	}

	.ynq-tabbar {
		width: 100%;
		position: fixed;
		bottom: 0;
		left: 0;
		background-color: #FFFFFF;
		border-radius: 32rpx 32rpx 0 0;
		box-shadow: 0 -4rpx 20rpx rgba(0, 0, 0, 0.04);

		.ynq-ios-aq {
			height: env(safe-area-inset-bottom);
			background-color: #FFFFFF;
		}

		.ynq-tabbar-bg-box {
			width: 100%;
			height: 118rpx;
			position: relative;

			.ynq-tabbar-bg {
				width: 100%;
				height: 100%;
			}

			.ynq-mid-icon {
				position: absolute;
				top: 0;
				left: 50%;
				border-radius: 50%;
				width: 116rpx;
				height: 116rpx;
				background: linear-gradient(135deg, #27AE60, #1E8449);
				box-shadow: 0 6rpx 24rpx rgba(39, 174, 96, 0.35);
				z-index: 10;
				transform: scale(0.72) translate(-72%, -18%);
				transition: all 0.2s ease;

				image {
					width: 100%;
					height: 100%;
					transform: scale(0.9);
				}
			}


			.ynq-tabbar-box {
				width: 100%;
				height: 96rpx;
				position: absolute;
				bottom: 0;
				left: 0;
				display: flex;

				.ynq-tabbar-item {
					flex: 1;
					height: 100%;
					display: flex;
					flex-direction: column;
					align-items: center;
					justify-content: center;

					.ynq-tabbar-icon {
						width: 46rpx;
						height: 46rpx;
						padding: 2px;
						/*  */
					}

					.ynq-tabbar-text {
						color: #999;
						margin-top: 6rpx;
						line-height: 1;
						font-size: 20rpx;
					}

					.ynq-tabbar-text-select {
						color: #27AE60;
					}
				}
			}
		}
	}
</style>