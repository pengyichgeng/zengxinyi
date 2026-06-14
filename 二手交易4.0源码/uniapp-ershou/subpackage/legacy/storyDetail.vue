<template>
	<view class="story-detail container" style="min-height: 100vh; background-color: #A8E6CF;">
		<view class="story-content" style="padding: 24rpx;">
			<!-- 物品信息头部 -->
			<view class="goods-header flex alic" style="background: #fff; border-radius: 20rpx; padding: 30rpx; margin-bottom: 30rpx;"
				v-if="storyInfo.goodsInfo">
				<image :src="storyInfo.goodsInfo.coverImg || '../../static/logo.png'" mode="aspectFill"
					style="width: 160rpx; height: 160rpx; border-radius: 16rpx; margin-right: 24rpx;" />
				<view class="flex-c" style="flex: 1;">
					<text class="f34 bold c333" style="margin-bottom: 12rpx;">{{ storyInfo.goodsInfo.goodTitle || '未知物品' }}</text>
					<text class="f26 c999">传承码：{{ storyInfo.code || code }}</text>
				</view>
			</view>

			<!-- 物品故事 -->
			<view class="story-section" style="background: #fff; border-radius: 20rpx; padding: 30rpx; margin-bottom: 30rpx;"
				v-if="storyInfo.story">
				<view class="section-title f30 bold c333" style="margin-bottom: 20rpx; display: flex; align-items: center;">
					<u-icon name="edit-pen" color="#27AE60" size="36rpx" style="margin-right: 10rpx;"></u-icon>
					<text>物品故事</text>
				</view>
				<view class="story-text f28 c333" style="line-height: 48rpx; background: #A8E6CF; border-radius: 16rpx; padding: 24rpx;">
					{{ storyInfo.story }}
				</view>
			</view>

			<!-- 上一任主人说 -->
			<view class="message-section" style="background: #fff; border-radius: 20rpx; padding: 30rpx; margin-bottom: 30rpx;"
				v-if="storyInfo.message">
				<view class="section-title f30 bold c333" style="margin-bottom: 20rpx; display: flex; align-items: center;">
					<u-icon name="chat" color="#27AE60" size="36rpx" style="margin-right: 10rpx;"></u-icon>
					<text>上一任主人说</text>
				</view>
				<view class="message-text f28 c666" style="line-height: 48rpx; padding: 24rpx; border: 2rpx dashed #27AE60; border-radius: 16rpx;">
					{{ storyInfo.message }}
				</view>
			</view>

			<!-- 解锁时间 -->
			<view class="unlock-time" style="background: #fff; border-radius: 20rpx; padding: 24rpx 30rpx; margin-bottom: 30rpx;"
				v-if="storyInfo.createTime">
				<view class="flex alic f26 c999">
					<u-icon name="clock" color="#999" size="30rpx" style="margin-right: 10rpx;"></u-icon>
					<text>解锁于 {{ storyInfo.createTime }}</text>
				</view>
			</view>

			<!-- 传承足迹 - 时间线 -->
			<view class="footprint-section" style="background: #fff; border-radius: 20rpx; padding: 30rpx; margin-bottom: 30rpx;"
				v-if="storyInfo.historyList && storyInfo.historyList.length > 1">
				<view class="section-title f30 bold c333" style="margin-bottom: 24rpx; display: flex; align-items: center;">
					<u-icon name="map" color="#27AE60" size="36rpx" style="margin-right: 10rpx;"></u-icon>
					<text>传承足迹</text>
				</view>
				<view class="timeline">
					<u-steps :current="displayHistory.length - 1" direction="column" active-color="#27AE60" inactive-color="#ccc">
						<u-steps-item v-for="(item, index) in displayHistory" :key="index"
							:title="'第' + item.generation + '任'"
							content="" />
					</u-steps>
					<view class="timeline-detail" style="margin-top: 10rpx;">
						<view v-for="(item, index) in displayHistory" :key="index"
							class="flex sb alic" style="padding: 16rpx 0 16rpx 40rpx; position: relative;">
							<view style="position: absolute; left: 8rpx; top: 22rpx; width: 16rpx; height: 16rpx; border-radius: 50%; background: #27AE60;"></view>
							<view class="flex-c" style="flex: 1; margin-left: 20rpx;">
								<text class="f26 c333 bold">第{{ item.generation }}任 · {{ item.ownerName || '一位热心学长/学姐' }}</text>
								<text class="f24 c999" style="margin-top: 6rpx;">{{ item.message || '留下了传承故事' }}</text>
							</view>
							<text class="f22 c999" v-if="item.createTime">{{ item.createTime }}</text>
						</view>
					</view>
				</view>
				<!-- 折叠/展开 -->
				<view v-if="storyInfo.historyList && storyInfo.historyList.length > 5 && !showAll"
					class="flex jc alic" style="padding: 20rpx 0 0 0;"
					@click="showAll = true">
					<text class="f24 c999" style="color: #27AE60;">还有{{ storyInfo.historyList.length - 5 }}段故事... 点击展开</text>
					<u-icon name="arrow-down" color="#27AE60" size="24rpx"></u-icon>
				</view>
				<view v-if="showAll && storyInfo.historyList && storyInfo.historyList.length > 5"
					class="flex jc alic" style="padding: 20rpx 0 0 0;"
					@click="showAll = false">
					<text class="f24" style="color: #27AE60;">收起</text>
					<u-icon name="arrow-up" color="#27AE60" size="24rpx"></u-icon>
				</view>
			</view>
		</view>
		<view class="" style="height: 50rpx;"></view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				code: '',
				storyInfo: {},
				showAll: false
			}
		},
		computed: {
			displayHistory() {
				if (!this.storyInfo.historyList || this.storyInfo.historyList.length === 0) {
					return []
				}
				if (this.showAll) {
					return this.storyInfo.historyList
				}
				return this.storyInfo.historyList.slice(-5)
			}
		},
		onLoad(option) {
			if (option.code) {
				this.code = option.code
				this.getStoryDetail()
			}
		},
		methods: {
			getStoryDetail() {
				this.$Request.getT('/app/legacy/checkCode?code=' + this.code).then(res => {
					if (res.code == 0) {
						this.storyInfo = res.data
					} else {
						uni.showToast({
							title: res.msg || '获取故事失败',
							icon: 'none'
						})
					}
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	.story-detail {
		.story-content {
			/* 整体在青绿色背景上 */
		}

		.section-title {
			border-left: 6rpx solid #27AE60;
			padding-left: 16rpx;
		}
	}

	::v-deep .u-steps-item__content {
		color: #999 !important;
		font-size: 24rpx;
	}
</style>
