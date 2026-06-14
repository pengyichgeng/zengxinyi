<template>
	<view class="">
		<u-transition :show="show" mode="slide-up" duration="400">
			<view class="publish_panel">
				<view class="panel">
					<image class="p_c"
						src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/13/b9fc745527ade2237ec0d873a1334ac5.png"
						mode="scaleToFill" />
					<view class="f30" style="margin-bottom: 26rpx;">HI，很高兴见到你</view>
					<view class="f50 c000" style="margin-bottom: 76rpx;">请问你想？</view>
					<view class="fn" @click="toPage('/subpackage/publish/publish',0)">
						<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/13/15f96f2394bd75b03fe2ef9a91772f1b.png"
							mode="scaleToFill" />
					</view>
					<view class="fn" @click="toPage('/subpackage/recovery/recovery',1)">
						<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/13/e1cb776af89d66661ea2c2424f5a8a53.png"
							mode="scaleToFill" />
					</view>
					<!-- <view class="fn" @click="toPage('/subpackage/dynamic/publish?titType=1')"> -->
					<view class="fn" @click="toPage('/subpackage/dynamic/publish?titType=0',2)">
						<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2025/01/13/4ea4687f012181152b2476db122aa3ae.png"
							mode="scaleToFill" />
					</view>
				</view>
				<view class="animation_btn flex jc">
					<!-- :class="{ animation: show, animation_back: !show, hidden: !show }" -->
					<view class="cancel flex jc show" @click="cancel">
						<image src="/static/images/msg/close.png" mode="" style="width:40rpx;height: 40rpx;margin: auto;"></image>
					</view>
				</view>
			</view>
		</u-transition>
	</view>
</template>


<script>
	export default {
		data() {
			return {
				show: true,
				isAuthOpen: '是',
				fbxzText: '',
				hshwText: '',
				fbdtText: '',
				isAuth: '', //用户是否提交实名
				status1: '' //实名信息审核状态
			}
		},
		onLoad() {
			this.$Request.getT('/app/common/type/817').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.isAuthOpen = res.data.value
						uni.setStorageSync('isAuthOpen', res.data.value)
					}
				}
			});
			let userId = uni.getStorageSync('userId')
			// 发布闲置未实名提示文字
			this.$Request.getT('/app/common/type/821').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.fbxzText = res.data.value
					}
				}
			});
			// 回收好物未实名提示文字
			this.$Request.getT('/app/common/type/822').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.hshwText = res.data.value
					}
				}
			});
			// 发布动态未实名提示文字
			this.$Request.getT('/app/common/type/823').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.fbdtText = res.data.value
					}
				}
			});
			if (userId) {
				let data = {
					userId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/user/selectUserByUserId', data).then(res => {
					if (res.code == 0) {
						this.isAuth = res.data.isAuth
						this.status1 = res.data.status1
					} else {}
				})
			}
		},
		methods: {
			cancel() {
				uni.switchTab({
					url: '/pages/index/index'
				})
			},
			toPage(url, type) {
				if (uni.getStorageSync('token')) {
					if (this.isAuthOpen && this.isAuthOpen == '否') {
						if (this.isAuth == 0) {
							let textTips = '';
							if (type == 0) {
								textTips = this.fbxzText
							} else if (type == 1) {
								textTips = this.hshwText
							} else if (type == 2) {
								textTips = this.fbdtText
							}
							uni.showModal({
								title: '温馨提示',
								content: textTips,
								showCancel: true,
								cancelText: '取消',
								confirmText: '去认证',
								success: res => {
									if (res.confirm) {
										uni.navigateTo({
											url: '/subpackage/authentication/authentication'
										});
									}
								}
							});
						} else if (this.isAuth && this.isAuth == 1) {
							if (this.status1 && this.status1 == 0) {
								uni.showToast({
									title: '实名认证信息审核中...',
									icon: 'none'
								})
							} else if (this.status1 && this.status1 == 1) {
								uni.navigateTo({
									url: url
								})
							}
						} else if (this.isAuth && this.isAuth == 2) {
							// status1  0--待审核  1--已通过  2--未通过
							if (this.status1 && this.status1 == 2) {
								uni.showToast({
									title: '实名认证信息未通过,请重新提交',
									icon: 'none'
								})
							}
						}
					} else if (this.isAuthOpen == '是') {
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
		}
	}
</script>


<style lang="scss" scoped>
	page {
		background-color: #fff;
	}

	@keyframes rotateBtn {
		from {
			background: #27AE60;
			transform: rotate(0deg);
		}

		to {
			background: #EBEBEB;
			transform: rotate(225deg);
		}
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

		// z-index: 111111;
		// position: fixed;
		// left: 0;
		// top: 0;
		// right: 0;
		// bottom: 0;
		// background: #fff;
		// transform: translateY(100%);
		// transition: all .5s;
		margin-top: 10%;

		.panel {
			padding: 32rpx;
			position: relative;

			.p_c {
				position: absolute;
				width: 137rpx;
				height: 218rpx;
				top: 0;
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
		background-color: #EBEBEB;
		// margin-top: 30%;
		position: fixed;
		bottom: 100rpx;
	}

	.animation_btn {
		// position: fixed;
		// box-sizing: border-box;
		// padding-top: 12rpx;
		// left: 0;
		// right: 0;
		// bottom: 0;
		// z-index: 999999999999;
	}
</style>