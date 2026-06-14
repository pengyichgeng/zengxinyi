<template>
	<view class="container">
		<v-navbar back-text="提交结果" bg-color="#fff"></v-navbar>

		<view class="result_content" v-if="result">
			<!-- 结果状态 -->
			<view class="result_card">
				<!-- 通过 -->
				<view class="result_status flex-c alic" v-if="result.status === 'pass'">
					<view class="result_icon pass_icon flex jc alic">
						<text class="result_icon_text">✓</text>
					</view>
					<text class="f36 bold" style="color: #27AE60;">审核通过</text>
					<text class="f28 c666 mt16">恭喜你寻宝成功！</text>
				</view>

				<!-- 未通过 -->
				<view class="result_status flex-c alic" v-if="result.status === 'fail'">
					<view class="result_icon fail_icon flex jc alic">
						<text class="result_icon_text">✗</text>
					</view>
					<text class="f36 bold" style="color: #E74C3C;">审核未通过</text>
					<text class="f26 c999 mt16" v-if="result.reason">{{ result.reason }}</text>
				</view>

				<!-- 待审核 -->
				<view class="result_status flex-c alic" v-if="result.status === 'pending'">
					<view class="result_icon pending_icon flex jc alic">
						<u-icon name="clock" color="#F39C12" size="48"></u-icon>
					</view>
					<text class="f36 bold" style="color: #F39C12;">审核中</text>
					<text class="f26 c999 mt16">您的提交正在审核中，请耐心等待</text>
				</view>

				<!-- 通过时显示奖项 -->
				<view class="prize_info flex-c alic" v-if="result.status === 'pass' && result.prizeLevel">
					<view class="prize_tag">{{ prizeLevelText }}</view>
					<view class="flex alic mt24">
						<text class="f28 c666">获得积分</text>
						<text class="f40 bold ml10" style="color: #27AE60;">+{{ result.points || 0 }}</text>
					</view>
				</view>
			</view>

			<!-- 按钮 -->
			<view class="result_btns flex sb">
				<view class="result_btn result_btn_outline flex jc alic" @click="goHome">
					<text class="f28">返回首页</text>
				</view>
				<view class="result_btn result_btn_primary flex jc alic" @click="goContinue">
					<text class="f28" style="color: #fff;">继续寻宝</text>
				</view>
			</view>
		</view>

		<empty v-if="!result" :height="emptyHeight"></empty>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				emptyHeight: '60vh',
				result: null
			}
		},
		computed: {
			prizeLevelText() {
				if (!this.result || !this.result.prizeLevel) return ''
				let map = { '1': '一等奖', '2': '二等奖', '3': '三等奖' }
				return map[this.result.prizeLevel] || this.result.prizeLevel + '等奖'
			}
		},
		onLoad() {
			this.getMySubmission()
		},
		methods: {
			getMySubmission() {
				uni.showLoading({ title: '加载中...' })
				this.$Request.getT('/app/funMarket/getMySubmissions').then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						let list = res.data.records || res.data || []
						if (list.length > 0) {
							let latest = list[0]
							// 映射状态
							if (latest.auditStatus == '1' || latest.auditStatus == 1) {
								latest.status = 'pass'
							} else if (latest.auditStatus == '2' || latest.auditStatus == 2) {
								latest.status = 'fail'
							} else {
								latest.status = 'pending'
							}
							this.result = latest
						} else {
							this.result = { status: 'pending' }
						}
					} else {
						uni.showToast({ title: res.msg, icon: 'none' })
					}
				}).catch(() => {
					uni.hideLoading()
				})
			},
			goHome() {
				uni.switchTab({
					url: '/pages/index/index'
				})
			},
			goContinue() {
				uni.switchTab({
					url: '/pages/dynamic/dynamic'
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	.container {
		background: #f5f5f5;
		min-height: 100vh;
	}

	.result_content {
		padding: 24rpx 24rpx 60rpx;
	}

	.result_card {
		background: #fff;
		border-radius: 16rpx;
		padding: 60rpx 24rpx 40rpx;
		text-align: center;
	}

	.result_status {
		margin-bottom: 30rpx;
	}

	.result_icon {
		width: 140rpx;
		height: 140rpx;
		border-radius: 50%;
		margin-bottom: 24rpx;
	}

	.pass_icon {
		background: #A8E6CF;
	}

	.fail_icon {
		background: #FADBD8;
	}

	.pending_icon {
		background: #FDEBD0;
	}

	.result_icon_text {
		font-size: 64rpx;
		font-weight: bold;
		color: #27AE60;

		.fail_icon & {
			color: #E74C3C;
		}
	}

	.prize_info {
		margin-top: 20rpx;
		padding-top: 30rpx;
		border-top: 1rpx solid #f0f0f0;
	}

	.prize_tag {
		background: linear-gradient(135deg, #F39C12, #E67E22);
		color: #fff;
		padding: 8rpx 32rpx;
		border-radius: 30rpx;
		font-size: 28rpx;
		font-weight: bold;
	}

	.result_btns {
		margin-top: 40rpx;
	}

	.result_btn {
		width: calc(50% - 12rpx);
		height: 88rpx;
		border-radius: 44rpx;
	}

	.result_btn_outline {
		border: 2rpx solid #27AE60;
		color: #27AE60;
	}

	.result_btn_primary {
		background: linear-gradient(135deg, #27AE60, #2ECC71);
	}
</style>
