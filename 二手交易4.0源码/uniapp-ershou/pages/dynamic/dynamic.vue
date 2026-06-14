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
				<view slot="center" class="nav_center flex alic jc">
					<text class="f32 bold c333">趣超市</text>
				</view>
			</v-navbar>
		</view>

		<!-- #ifdef MP-WEIXIN -->
		<view class="main_content" style="margin-top: 55px;padding-bottom: 140rpx;">
		<!-- #endif -->
		<!-- #ifndef MP-WEIXIN -->
		<view class="main_content" style="margin-top: 110rpx;padding-bottom: 140rpx;">
		<!-- #endif -->
			<!-- 周期倒计时横幅 -->
			<view class="countdown_banner" :class="{ 'countdown_urgent': countdownUrgent }">
				<view class="flex alic jc" v-if="countdownText">
					<u-icon name="clock" color="#fff" size="28" v-if="!countdownUrgent"></u-icon>
					<u-icon name="clock" color="#FF6B6B" size="28" v-else></u-icon>
					<text class="countdown_label">{{ countdownText }}</text>
				</view>
				<view class="flex alic jc" v-if="countdownTime">
					<text class="countdown_value">{{ countdownTime }}</text>
				</view>
				<view class="flex alic jc" v-if="!countdownText && !countdownTime">
					<text class="countdown_label">本期寻宝已结束，下期即将开始</text>
				</view>
			</view>

			<!-- 快捷入口 -->
			<view class="quick_entry flex sb">
				<view class="entry_item flex-c alic" @click="goCompare">
					<view class="entry_icon">
						<u-icon name="rmb-circle" color="#27AE60" size="36"></u-icon>
					</view>
					<text class="f24 c666">比价</text>
				</view>
				<view class="entry_item flex-c alic" @click="goRank">
					<view class="entry_icon">
						<u-icon name="medal" color="#F39C12" size="36"></u-icon>
					</view>
					<text class="f24 c666">排行榜</text>
				</view>
				<view class="entry_item flex-c alic" @click="goPoints">
					<view class="entry_icon">
						<u-icon name="red-packet" color="#E74C3C" size="36"></u-icon>
					</view>
					<text class="f24 c666">我的积分</text>
				</view>
			</view>

			<!-- 宝藏列表标题 -->
			<view class="section_title flex sb alic">
				<text class="f32 bold c333">本期宝藏</text>
				<text class="f24 c999">共{{ total }}个宝藏</text>
			</view>

			<!-- 宝藏列表 - 2列网格 -->
			<view class="treasure_grid" v-if="treasureList && treasureList.length > 0">
				<view class="treasure_item" v-for="(item, index) in treasureList" :key="index" @click="goDetail(item)">
					<view class="treasure_img_box">
						<image :src="item.productImage || '/static/logo.png'" mode="aspectFill" class="treasure_img_blur"></image>
						<view class="treasure_img_mask"></view>
						<image :src="item.productImage || '/static/logo.png'" mode="aspectFill" class="treasure_img_cover"></image>
						<view class="treasure_deadline" v-if="item.endTime">
							<text class="f20">截止 {{ formatDeadline(item.endTime) }}</text>
						</view>
					</view>
					<view class="treasure_info">
						<view class="flex alic mb10">
							<image v-if="item.brandLogo" :src="item.brandLogo" mode="aspectFill" class="brand_logo"></image>
							<text class="f22 c666 ellipsis" style="max-width: 200rpx;">{{ item.brandName || '' }}</text>
						</view>
						<text class="f28 c333 bold ellipsis">{{ item.productName || '神秘宝藏' }}</text>
					</view>
				</view>
			</view>

			<empty v-if="treasureList.length == 0 && !loading" :height="emptyHeight"></empty>

			<view class="" style="height: 110rpx;"></view>
			<!-- Tabbar 导航 -->
			<tabbar index="1" :messageCount="AllchatCount"></tabbar>
		</view>
	</view>
</template>

<script>
	import Tabbar from '@/components/Tabbar.vue'
	import hideTabbar from '@/mixins/hideTabbar'

	export default {
		mixins: [hideTabbar],
		data() {
			return {
				emptyHeight: '60vh',
				iStatusBarHeight: '',
				AllchatCount: 0,
				treasureList: [],
				page: 1,
				total: 0,
				loading: false,
				countdownText: '',
				countdownTime: '',
				countdownUrgent: false,
				countdownTimer: null,
				periodEndTime: ''
			}
		},
		components: {
			Tabbar
		},
		onLoad() {
			this.iStatusBarHeight = uni.getSystemInfoSync().statusBarHeight
			this.getTreasureList()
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
		},
		onUnload() {
			if (this.countdownTimer) {
				clearInterval(this.countdownTimer)
				this.countdownTimer = null
			}
			if (this.time) {
				clearInterval(this.time)
				this.time = null
			}
		},
		methods: {
			backCilck() {
				uni.navigateBack()
			},
			getTreasureList() {
				this.loading = true
				let data = {
					page: this.page,
					limit: 10
				}
				this.$Request.getT('/app/funMarket/getTreasureList', data).then(res => {
					this.loading = false
					if (res.code == 0) {
						if (this.page == 1) {
							this.treasureList = res.data.records || []
							// 取第一项的end_time设置倒计时
							if (this.treasureList.length > 0 && this.treasureList[0].endTime) {
								this.periodEndTime = this.treasureList[0].endTime
								this.startCountdown()
							}
						} else {
							this.treasureList = [...this.treasureList, ...(res.data.records || [])]
						}
						this.total = res.data.total || 0
					} else {
						uni.showToast({ title: res.msg, icon: 'none' })
					}
				}).catch(() => {
					this.loading = false
				})
			},
			startCountdown() {
				if (this.countdownTimer) {
					clearInterval(this.countdownTimer)
				}
				this.updateCountdown()
				this.countdownTimer = setInterval(() => {
					this.updateCountdown()
				}, 10000)
			},
			updateCountdown() {
				if (!this.periodEndTime) {
					this.countdownText = ''
					this.countdownTime = ''
					return
				}
				let now = new Date().getTime()
				let end = new Date(this.periodEndTime.replace(/-/g, '/')).getTime()
				let diff = end - now
				if (diff <= 0) {
					this.countdownText = '本期寻宝已结束，下期即将开始'
					this.countdownTime = ''
					this.countdownUrgent = false
					return
				}
				let days = Math.floor(diff / (1000 * 60 * 60 * 24))
				let hours = Math.floor((diff % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60))
				let minutes = Math.floor((diff % (1000 * 60 * 60)) / (1000 * 60))
				this.countdownText = '本期寻宝剩余'
				this.countdownTime = days + '天' + hours + '时' + minutes + '分'
				this.countdownUrgent = diff < 3600000 // 最后1小时变红
			},
			formatDeadline(endTime) {
				if (!endTime) return ''
				let d = new Date(endTime.replace(/-/g, '/'))
				let m = (d.getMonth() + 1).toString().padStart(2, '0')
				let day = d.getDate().toString().padStart(2, '0')
				let h = d.getHours().toString().padStart(2, '0')
				let min = d.getMinutes().toString().padStart(2, '0')
				return m + '/' + day + ' ' + h + ':' + min
			},
			goDetail(item) {
				uni.navigateTo({
					url: '/pages/dynamic/funmarket-detail?treasureId=' + item.treasureId
				})
			},
			goCompare() {
				uni.navigateTo({
					url: '/pages/dynamic/funmarket-compare'
				})
			},
			goRank() {
				uni.navigateTo({
					url: '/pages/dynamic/funmarket-rank'
				})
			},
			goPoints() {
				uni.navigateTo({
					url: '/pages/dynamic/funmarket-points'
				})
			}
		},
		onPullDownRefresh() {
			this.page = 1
			this.getTreasureList()
			setTimeout(() => {
				uni.stopPullDownRefresh()
			}, 800)
		},
		onReachBottom() {
			if (this.treasureList.length < this.total) {
				this.page += 1
				this.getTreasureList()
			}
		}
	}
</script>

<style lang="scss" scoped>
	.container {
		background: #f5f5f5;
		min-height: 100vh;
	}

	.nav_center {
		width: 100%;
	}

	.main_content {
		padding: 0 24rpx;
	}

	/* 倒计时横幅 */
	.countdown_banner {
		background: linear-gradient(135deg, #27AE60, #2ECC71);
		border-radius: 16rpx;
		padding: 24rpx 30rpx;
		margin: 20rpx 0;
		box-shadow: 0 4rpx 16rpx rgba(39, 174, 96, 0.3);

		&.countdown_urgent {
			background: linear-gradient(135deg, #E74C3C, #FF6B6B);
			box-shadow: 0 4rpx 16rpx rgba(231, 76, 60, 0.3);
			animation: pulse 1s infinite;
		}
	}

	@keyframes pulse {
		0%, 100% { opacity: 1; }
		50% { opacity: 0.7; }
	}

	.countdown_label {
		color: #fff;
		font-size: 26rpx;
		margin-left: 10rpx;
		font-weight: bold;
	}

	.countdown_value {
		color: #fff;
		font-size: 36rpx;
		font-weight: bold;
		text-shadow: 0 2rpx 8rpx rgba(0, 0, 0, 0.2);
	}

	/* 快捷入口 */
	.quick_entry {
		background: #fff;
		border-radius: 16rpx;
		padding: 24rpx 40rpx;
		margin-bottom: 24rpx;
	}

	.entry_item {
		.entry_icon {
			width: 72rpx;
			height: 72rpx;
			background: #F8F8F8;
			border-radius: 50%;
			display: flex;
			align-items: center;
			justify-content: center;
			margin-bottom: 8rpx;
		}
	}

	.section_title {
		padding: 10rpx 0 20rpx;
	}

	/* 宝藏网格 */
	.treasure_grid {
		display: flex;
		flex-wrap: wrap;
		justify-content: space-between;
	}

	.treasure_item {
		width: calc(50% - 12rpx);
		background: #fff;
		border-radius: 16rpx;
		overflow: hidden;
		margin-bottom: 24rpx;
		box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.06);
	}

	.treasure_img_box {
		width: 100%;
		height: 320rpx;
		position: relative;
		overflow: hidden;
	}

	.treasure_img_blur {
		width: 100%;
		height: 100%;
		position: absolute;
		top: 0;
		left: 0;
		filter: blur(20rpx);
		transform: scale(1.15);
		opacity: 0.6;
	}

	.treasure_img_mask {
		width: 100%;
		height: 100%;
		position: absolute;
		top: 0;
		left: 0;
		background: rgba(0, 0, 0, 0.12);
		z-index: 1;
	}

	.treasure_img_cover {
		width: 200rpx;
		height: 200rpx;
		position: absolute;
		top: 50%;
		left: 50%;
		transform: translate(-50%, -50%);
		border-radius: 12rpx;
		z-index: 2;
		filter: blur(6rpx);
	}

	.treasure_deadline {
		position: absolute;
		bottom: 0;
		left: 0;
		right: 0;
		background: rgba(0, 0, 0, 0.55);
		color: #fff;
		padding: 8rpx 16rpx;
		text-align: center;
		z-index: 3;
	}

	.treasure_info {
		padding: 16rpx 20rpx 20rpx;
	}

	.brand_logo {
		width: 32rpx;
		height: 32rpx;
		border-radius: 50%;
		margin-right: 8rpx;
	}

	.ellipsis {
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}
</style>
