<template>
	<view style="text-align: left;padding-bottom: 10rpx;">
		<view v-for="(item, index) in list" :key="index" class="item">
			<view>
				<view style="margin-bottom: 8upx;display: flex;justify-content: space-between;">
					<!-- <text style="margin-bottom: 8upx;color: #557EFD"> {{text(classify)}}</text> -->
					<!-- <view style="margin-bottom: 8upx;text-align: right;"> -->
					<view class="" style="color: #999999;font-size: 28upx;">
						<view style="margin-bottom: 8upx">{{item.createTime}}</view>
						<view style="margin-bottom: 8upx;">{{item.content}}</view>
					</view>
					<text style="color: #e10a07;font-size: 32upx;font-weight: 600"> ￥{{item.money}}</text>
					<!-- </view> -->

				</view>

				<!-- <view style="color: #999999;font-size: 28upx;">
					<view class="">
						<view style="margin-bottom: 8upx">{{item.createTime}}</view>
						<view style="margin-bottom: 8upx;">{{item.content}}</view>
					</view>

				</view> -->
			</view>
		</view>
		<empty v-if="list.length === 0" show="false" :height="emptyH"></empty>

	</view>
</template>

<script>
	import empty from '@/components/empty.vue'
	export default {
		components: {
			empty
		},
		data() {
			return {
				list: [],
				page: 1,
				limit: 10,
				emptyH: '94.5vh'
			}
		},
		onLoad: function(e) {
			this.$queue.showLoading("加载中...");
			this.getMoney();
		},
		methods: {
			text(val) {
				if (val == 0) {
					return '充值余额'
				} else if (val == 1) {
					return '支付订单'
				} else if (val == 3) {
					return '邀请好友'
				} else if (val == 4) {
					return '退款'
				}
			},
			getMoney() {
				let that = this;
				let token = that.$queue.getData("token");
				let userId = that.$queue.getData("userId");
				if (token) {
					//可以提现金额查询预估收入查询
					let data = {
						page: that.page,
						limit: that.limit,
						userId: uni.getStorageSync('userId')
					}
					that.$Request.getT("/app/cash/queryUserMoneyDetails", data).then(res => {
						if (res.code === 0 && res.data) {
							if (this.page == 1) {
								that.list = res.data.records;
							} else {
								that.list = [...that.list, ...res.data.records]
							}
						}
						uni.stopPullDownRefresh();
						uni.hideLoading();
					});
				}

			},
		},
		onReachBottom: function() {
			this.page = this.page + 1;
			this.getMoney();
		},
		onPullDownRefresh: function() {
			this.page = 1;
			this.getMoney();
		}

	}
</script>

<style lang='scss'>
	@import "../../static/css/index.css";

	page {
		background: #F5F5F5;
	}

	.item {
		background: #FFFFFF;
		padding: 32rpx;
		margin: 32rpx;
		font-size: 28rpx;
		/* box-shadow: 7px 9px 34px rgba(0, 0, 0, 0.1); */
		border-radius: 16upx;
	}
</style>