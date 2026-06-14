<template>
	<view class="container">
		<v-navbar back-text="积分排行榜" bg-color="#fff"></v-navbar>

		<view class="rank_content">
			<!-- Tab切换 -->
			<view class="rank_tabs flex jc alic">
				<view class="rank_tab" :class="{ active: rankType === 'week' }" @click="switchTab('week')">
					<text class="f28">周榜</text>
				</view>
				<view class="rank_tab" :class="{ active: rankType === 'month' }" @click="switchTab('month')">
					<text class="f28">月榜</text>
				</view>
				<view class="rank_tab" :class="{ active: rankType === 'all' }" @click="switchTab('all')">
					<text class="f28">总榜</text>
				</view>
			</view>

			<!-- 前三名 -->
			<view class="top_three flex alic jc" v-if="rankList.length > 0">
				<!-- 第2名 -->
				<view class="top_user top_user_2 flex-c alic" v-if="rankList.length > 1" @click="goUser(rankList[1])">
					<view class="top_avatar_box silver">
						<image :src="rankList[1].avatar || '/static/logo.png'" mode="aspectFill" class="top_avatar"></image>
						<view class="top_medal">🥈</view>
					</view>
					<text class="f24 bold c333 ellipsis mt10" style="max-width:120rpx;">{{ rankList[1].nickName || '' }}</text>
					<text class="f22 c999">{{ rankList[1].points || 0 }}分</text>
				</view>

				<!-- 第1名 -->
				<view class="top_user top_user_1 flex-c alic" v-if="rankList.length > 0" @click="goUser(rankList[0])">
					<view class="top_avatar_box gold">
						<image :src="rankList[0].avatar || '/static/logo.png'" mode="aspectFill" class="top_avatar"></image>
						<view class="top_medal">🥇</view>
					</view>
					<text class="f28 bold c333 ellipsis mt10" style="max-width:120rpx;">{{ rankList[0].nickName || '' }}</text>
					<text class="f24 c999">{{ rankList[0].points || 0 }}分</text>
				</view>

				<!-- 第3名 -->
				<view class="top_user top_user_3 flex-c alic" v-if="rankList.length > 2" @click="goUser(rankList[2])">
					<view class="top_avatar_box bronze">
						<image :src="rankList[2].avatar || '/static/logo.png'" mode="aspectFill" class="top_avatar"></image>
						<view class="top_medal">🥉</view>
					</view>
					<text class="f24 bold c333 ellipsis mt10" style="max-width:120rpx;">{{ rankList[2].nickName || '' }}</text>
					<text class="f22 c999">{{ rankList[2].points || 0 }}分</text>
				</view>
			</view>

			<!-- 排行列表（第4名及以后） -->
			<view class="rank_list" v-if="rankList.length > 3">
				<view class="rank_list_item flex alic sb" v-for="(item, index) in rankList.slice(3)" :key="index"
					@click="goUser(item)">
					<view class="flex alic">
						<text class="rank_num f30 bold" :class="getRankClass(index + 4)">{{ index + 4 }}</text>
						<image :src="item.avatar || '/static/logo.png'" mode="aspectFill" class="rank_avatar"></image>
						<text class="f28 c333 ml16">{{ item.nickName || '' }}</text>
					</view>
					<text class="f28 bold" style="color: #27AE60;">{{ item.points || 0 }}分</text>
				</view>
			</view>

			<!-- 空状态 -->
			<view class="empty_state flex-c alic jc" v-if="rankList.length === 0">
				<text class="f28 c999">暂无排行数据</text>
			</view>

			<!-- 自己的排名（不在top50时底部显示） -->
			<view class="my_rank flex alic sb" v-if="myRank && myRank > 0 && (!myRankList || myRankList.length === 0)">
				<text class="f26 c666">您当前排名</text>
				<text class="f32 bold" style="color: #27AE60;">第{{ myRank }}名</text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				rankType: 'week',
				rankList: [],
				myRank: 0,
				myRankList: []
			}
		},
		onLoad() {
			this.getRankList()
		},
		methods: {
			switchTab(type) {
				if (this.rankType === type) return
				this.rankType = type
				this.rankList = []
				this.getRankList()
			},
			getRankList() {
				uni.showLoading({ title: '加载中...' })
				this.$Request.getT('/app/funMarket/getPointsRank', { type: this.rankType }).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						let data = res.data
						this.rankList = data.records || data.list || data || []
						this.myRank = data.myRank || data.userRank || 0
						// 检查自己是否在前50
						let userId = uni.getStorageSync('userId')
						if (this.myRank === 0 && userId) {
							// 在列表中查找自己
							let selfIdx = this.rankList.findIndex(item => item.userId == userId)
							if (selfIdx >= 0) {
								this.myRank = selfIdx + 1
							}
						}
						// 构建myRankList：如果自己不在列表中
						if (this.myRank > 0 && this.rankList.findIndex(item => item.userId == userId) < 0) {
							this.myRankList = [{}]
						}
					} else {
						uni.showToast({ title: res.msg, icon: 'none' })
					}
				}).catch(() => {
					uni.hideLoading()
				})
			},
			getRankClass(rank) {
				if (rank <= 3) return ''
				return ''
			},
			goUser(item) {
				// 可选：跳转到个人主页
			}
		}
	}
</script>

<style lang="scss" scoped>
	.container {
		background: #f5f5f5;
		min-height: 100vh;
	}

	.rank_content {
		padding: 24rpx 24rpx 60rpx;
	}

	.rank_tabs {
		background: #F0F0F0;
		border-radius: 40rpx;
		padding: 6rpx;
		margin-bottom: 30rpx;
	}

	.rank_tab {
		flex: 1;
		text-align: center;
		padding: 14rpx 0;
		border-radius: 36rpx;
		color: #999;

		&.active {
			background: #fff;
			color: #27AE60;
			font-weight: bold;
			box-shadow: 0 2rpx 8rpx rgba(0, 0, 0, 0.08);
		}
	}

	.top_three {
		padding: 30rpx 0;
		background: #fff;
		border-radius: 16rpx;
		margin-bottom: 20rpx;
	}

	.top_user {
		padding: 0 10rpx;

		&.top_user_2 {
			margin-top: 40rpx;
			margin-right: 10rpx;
		}

		&.top_user_1 {
			margin-right: 10rpx;
		}

		&.top_user_3 {
			margin-top: 40rpx;
		}
	}

	.top_avatar_box {
		position: relative;
		padding: 4rpx;
		border-radius: 50%;

		&.gold {
			background: linear-gradient(135deg, #F1C40F, #F39C12);
		}

		&.silver {
			background: linear-gradient(135deg, #BDC3C7, #95A5A6);
		}

		&.bronze {
			background: linear-gradient(135deg, #E67E22, #D35400);
		}
	}

	.top_user_1 .top_avatar_box {
		width: 120rpx;
		height: 120rpx;
	}

	.top_user_2 .top_avatar_box,
	.top_user_3 .top_avatar_box {
		width: 96rpx;
		height: 96rpx;
	}

	.top_avatar {
		width: 100%;
		height: 100%;
		border-radius: 50%;
		background: #fff;
	}

	.top_medal {
		position: absolute;
		bottom: -10rpx;
		right: -10rpx;
		font-size: 32rpx;
	}

	.rank_list {
		background: #fff;
		border-radius: 16rpx;
		padding: 12rpx 0;
	}

	.rank_list_item {
		padding: 24rpx;

		&:not(:last-child) {
			border-bottom: 1rpx solid #f5f5f5;
		}
	}

	.rank_num {
		width: 48rpx;
		text-align: center;
		color: #999;
	}

	.rank_avatar {
		width: 64rpx;
		height: 64rpx;
		border-radius: 50%;
		margin-left: 20rpx;
	}

	.my_rank {
		background: #fff;
		border-radius: 16rpx;
		padding: 24rpx;
		margin-top: 20rpx;
	}

	.empty_state {
		padding-top: 200rpx;
	}

	.ellipsis {
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}
</style>
