<template>
	<view class="container">
		<v-navbar back-text="我的积分" bg-color="#fff"></v-navbar>

		<view class="points_content">
			<!-- 积分余额 -->
			<view class="points_card">
				<view class="points_balance flex-c alic">
					<text class="f26 c999">当前积分</text>
					<text class="points_value">{{ pointsData.totalPoints || 0 }}</text>
					<text class="f26 c999 mt8">累计获得 {{ pointsData.totalEarned || 0 }} 积分</text>
				</view>
			</view>

			<!-- 积分记录列表 -->
			<view class="points_list_title">
				<text class="f30 bold c333">积分记录</text>
			</view>

			<view class="points_list" v-if="pointsList.length > 0">
				<view class="points_item flex sb alic" v-for="(item, index) in pointsList" :key="index">
					<view class="">
						<text class="f28 c333 bold">{{ item.sourceName || item.treasureName || '寻宝奖励' }}</text>
						<view class="flex alic mt8">
							<text class="prize_level_tag" v-if="item.prizeLevel">{{ prizeMap[item.prizeLevel] || item.prizeLevel + '等奖' }}</text>
							<text class="f22 c999" v-if="item.createTime || item.time">{{ formatTime(item.createTime || item.time) }}</text>
						</view>
					</view>
					<text class="f30 bold" :class="item.points > 0 ? 'points_add' : 'points_sub'">
						{{ item.points > 0 ? '+' : '' }}{{ item.points || 0 }}
					</text>
				</view>
			</view>

			<!-- 空状态 -->
			<view class="empty_state flex-c alic jc" v-if="pointsList.length === 0 && !loading">
				<u-icon name="red-packet" color="#ccc" size="80"></u-icon>
				<text class="f28 c999 mt24">暂无积分记录</text>
				<text class="f26 c999 mt10">快去参与寻宝赚积分吧</text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				pointsData: {
					totalPoints: 0,
					totalEarned: 0
				},
				pointsList: [],
				loading: false,
				prizeMap: {
					'1': '一等奖',
					'2': '二等奖',
					'3': '三等奖'
				}
			}
		},
		onLoad() {
			this.getMyPoints()
		},
		methods: {
			getMyPoints() {
				this.loading = true
				this.$Request.getT('/app/funMarket/getMyPoints').then(res => {
					this.loading = false
					if (res.code == 0) {
						let data = res.data
						this.pointsData.totalPoints = data.totalPoints || data.points || 0
						this.pointsData.totalEarned = data.totalEarned || data.earnedPoints || 0
						this.pointsList = data.records || data.list || data || []
						// 确保是数组
						if (!Array.isArray(this.pointsList)) {
							this.pointsList = []
						}
					} else {
						uni.showToast({ title: res.msg, icon: 'none' })
					}
				}).catch(() => {
					this.loading = false
				})
			},
			formatTime(time) {
				if (!time) return ''
				let d = new Date(time.replace(/-/g, '/'))
				let m = (d.getMonth() + 1).toString().padStart(2, '0')
				let day = d.getDate().toString().padStart(2, '0')
				let h = d.getHours().toString().padStart(2, '0')
				let min = d.getMinutes().toString().padStart(2, '0')
				return m + '/' + day + ' ' + h + ':' + min
			}
		}
	}
</script>

<style lang="scss" scoped>
	.container {
		background: #f5f5f5;
		min-height: 100vh;
	}

	.points_content {
		padding: 24rpx;
	}

	.points_card {
		background: linear-gradient(135deg, #27AE60, #2ECC71);
		border-radius: 16rpx;
		padding: 48rpx 24rpx;
		margin-bottom: 24rpx;
		box-shadow: 0 4rpx 20rpx rgba(39, 174, 96, 0.35);
	}

	.points_balance {
		color: #fff;
	}

	.points_value {
		font-size: 80rpx;
		font-weight: bold;
		color: #fff;
		text-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.15);
		line-height: 1.2;
		margin: 8rpx 0;
	}

	.points_list_title {
		margin-bottom: 16rpx;
	}

	.points_list {
		background: #fff;
		border-radius: 16rpx;
		padding: 8rpx 0;
	}

	.points_item {
		padding: 28rpx 24rpx;

		&:not(:last-child) {
			border-bottom: 1rpx solid #f5f5f5;
		}
	}

	.prize_level_tag {
		background: #FDEBD0;
		color: #E67E22;
		font-size: 20rpx;
		padding: 2rpx 12rpx;
		border-radius: 20rpx;
		margin-right: 12rpx;
	}

	.points_add {
		color: #27AE60;
	}

	.points_sub {
		color: #E74C3C;
	}

	.empty_state {
		padding-top: 120rpx;
	}
</style>
