<template>
	<view class="message">
		<!-- <view class="top_bar bf mb22">
			<view style="width: 686rpx;margin: 0 auto;" class="">
				<u-search :show-action="false"></u-search>
			</view>
		</view> -->
		<view class="" style="margin-top: 30rpx;">
			<!-- @click="goIM(item)" -->
			<v-card v-for="(item, index) in msgList" :key="index">
				<view class="message_bar flex sb alic">
					<view class="user flex alic">
						<view class="user_cover">
							<u-image :src="item.avatar || '/static/logo.png'" width="88rpx" height="88rpx" shape="circle"></u-image>
						</view>
						<view class="user_info flex-c">
							<text class="f28 c333 bold">{{ item.title }}</text>
							<view class="text-grey">{{ item.content }}</view>
							<text class="f24 c999">{{ item.createAt }}</text>
						</view>
					</view>
				</view>
			</v-card>
		</view>
	</view>
</template>
<script>
	import hideTabbar from '@/mixins/hideTabbar'
	import {
		mapGetters
	} from 'vuex'
	export default {
		mixins: [hideTabbar],
		data() {
			return {
				page: 1,
				GoodsList: [],
				commitotal: 0,
				msgList: {
					title: '',
					content: '',
				},
			}
		},
		onLoad() {
			this.getFootprintList()
		},
		onPullDownRefresh() {
			this.page = 1
			this.getFootprintList()
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				this.getFootprintList()
			}
		},
		methods: {
			getFootprintList() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					page: this.page,
					limit: 10,
					userId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/message/getUserMessageInfoList', data).then(
					res => {
						uni.hideLoading()
						if (this.page == 1) {
							this.msgList = res.data.records
						} else {
							this.msgList = [...this.msgList, ...res.data.records]
						}
						this.commitotal = res.data.total
					})
			},
		}
	}
</script>

<style lang="scss" scoped>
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