<template>
	<view class="unlock container" style="min-height: 100vh; background: #f5f5f5;">
		<view class="unlock-content" style="padding: 40rpx 30rpx;">
			<!-- 页面图标 -->
			<view class="flex-c alic" style="padding: 60rpx 0 40rpx 0;">
				<view style="width: 140rpx; height: 140rpx; background: #27AE60; border-radius: 50%; display: flex; align-items: center; justify-content: center;">
					<u-icon name="lock-open" color="#fff" size="70rpx"></u-icon>
				</view>
				<text class="f36 bold c333" style="margin-top: 30rpx;">解锁物品故事</text>
				<text class="f26 c999" style="margin-top: 16rpx;">输入传承码，探索物品的独特故事</text>
			</view>

			<!-- 输入传承码 -->
			<view class="form-card" style="background: #fff; border-radius: 20rpx; padding: 40rpx 30rpx; margin-bottom: 30rpx;">
				<view class="form-item" style="margin-bottom: 30rpx;">
					<view class="f28 c333 bold" style="margin-bottom: 16rpx;">传承码</view>
					<u--input
						v-model="code"
						placeholder="请输入8位传承码"
						border="surround"
						:maxlength="8"
						:disabled="locked"
						style="font-size: 32rpx; letter-spacing: 8rpx;"
						:customStyle="{ textAlign: 'center', fontSize: '32rpx' }"
					/>
				</view>

				<!-- 锁定状态倒计时 -->
				<view v-if="locked" style="text-align: center; padding: 20rpx 0;">
					<text class="f26" style="color: #FF5A5A;">已被锁定 {{ countdownText }}</text>
				</view>

				<view class="btn-wrapper" style="margin-top: 40rpx;" @click="unlockCode">
					<view class="unlock-btn flex jc alic"
						:style="{ background: locked ? '#ccc' : '#27AE60' }">
						<text class="f30 bold cfff">{{ locked ? '已锁定' : '解锁' }}</text>
					</view>
				</view>
			</view>

			<!-- 提示信息 -->
			<view class="tips-section" style="text-align: center;">
				<text class="f24 c999">传承码由发布者生成并分享，输入后可查看物品历史和故事</text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				code: '',
				locked: false,
				countdownSeconds: 0,
				countdownTimer: null,
				countdownText: ''
			}
		},
		onUnload() {
			if (this.countdownTimer) {
				clearInterval(this.countdownTimer)
			}
		},
		methods: {
			unlockCode() {
				if (!this.code || this.code.trim() === '') {
					uni.showToast({
						title: '请输入传承码',
						icon: 'none'
					})
					return
				}
				if (this.locked) {
					return
				}

				let data = {
					code: this.code.trim()
				}
				this.$Request.postT('/app/legacy/unlockCode', data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '解锁成功',
							icon: 'success'
						})
						setTimeout(() => {
							uni.redirectTo({
								url: '/subpackage/legacy/storyDetail?code=' + this.code.trim()
							})
						}, 800)
					} else {
						if (res.data && res.data.locked) {
							this.locked = true
							let lockSeconds = res.data.lockSeconds || 600
							this.countdownSeconds = lockSeconds
							this.startCountdown()
							uni.showToast({
								title: '已被锁定10分钟',
								icon: 'none'
							})
						} else {
							let remaining = res.data && res.data.remainingAttempts !== undefined
								? res.data.remainingAttempts
								: 0
							uni.showToast({
								title: '传承码不正确，还剩下' + remaining + '次尝试机会',
								icon: 'none'
							})
						}
					}
				})
			},
			startCountdown() {
				this.updateCountdownText()
				this.countdownTimer = setInterval(() => {
					this.countdownSeconds--
					if (this.countdownSeconds <= 0) {
						this.locked = false
						clearInterval(this.countdownTimer)
						this.countdownTimer = null
						this.countdownText = ''
						uni.showToast({
							title: '锁定已解除，请重新尝试',
							icon: 'none'
						})
					} else {
						this.updateCountdownText()
					}
				}, 1000)
			},
			updateCountdownText() {
				let minutes = Math.floor(this.countdownSeconds / 60)
				let seconds = this.countdownSeconds % 60
				this.countdownText = minutes + '分' + seconds + '秒'
			}
		}
	}
</script>

<style lang="scss" scoped>
	.unlock-btn {
		width: 100%;
		height: 90rpx;
		border-radius: 45rpx;
	}

	::v-deep .u-input {
		text-align: center !important;
	}

	::v-deep .uni-input-input {
		text-align: center !important;
		letter-spacing: 8rpx;
	}
</style>
