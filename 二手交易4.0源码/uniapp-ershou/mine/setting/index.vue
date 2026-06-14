<template>
	<view class="padding-lr">
		<!-- #ifdef APP-PLUS -->
		<view class="flex  padding-tb">
			<view class="flex-sub text-df" style="line-height: 50upx;">个性化推荐</view>
			<u-switch v-model="checkedgx" @change="changegx" activeColor="#FFE60F"></u-switch>
		</view>
		<!-- #endif -->
		<view class="flex  padding-tb" @click="goNav('/mine/setting/fuwu')">
			<view class="flex-sub text-df" style="line-height: 50upx;">服务协议</view>
			<u-icon name="arrow-right"></u-icon>
		</view>
		<view class="flex  padding-tb" @click="goNav('/mine/setting/xieyi?type=515')">
			<view class="flex-sub text-df" style="line-height: 50upx;">用户协议</view>
			<u-icon name="arrow-right"></u-icon>
		</view>
		<view class="flex  padding-tb" @click="goNav('/mine/setting/xieyi?type=176')">
			<view class="flex-sub text-df" style="line-height: 50upx;">隐私政策</view>
			<u-icon name="arrow-right"></u-icon>
		</view>
		<view class="flex  padding-tb" @click="goNav('/mine/setting/xieyi?type=187')">
			<view class="flex-sub text-df" style="line-height: 50upx;">关于我们</view>
			<u-icon name="arrow-right"></u-icon>
		</view>
		<view class="flex  padding-tb" @click="goNav('/mine/setting/logOff')">
			<view class="flex-sub text-df" style="line-height: 50upx;">注销账号</view>
			<u-icon name="arrow-right"></u-icon>
		</view>
		<view class="flex  padding-tb" @click="TuiLogin()" v-if="token">
			<view class="flex-sub text-df" style="line-height: 50upx;">退出登录</view>
			<u-icon name="arrow-right"></u-icon>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				token: uni.getStorageSync('token'),
				checkedgx: true
			}
		},
		onLoad() {
			// #ifdef APP-PLUS
			// console.log(this.$queue.getData('gexing'))
			let gexing = this.$queue.getData('gexing');
			if (gexing == 1) {
				this.checkedgx = true;
			} else if (gexing == 2) {
				this.checkedgx = false;
			} else {
				this.checkedgx = true;
			}
			// #endif
		},
		methods: {
			changegx(status) {
				console.log(status)
				if (status) {
					this.$queue.setData('gexing', 1);
				} else {
					this.$queue.setData('gexing', 2);
				}
			},
			goNav(e) {
				uni.navigateTo({
					url: e
				})
			},
			//退出登录
			TuiLogin() {
				let that = this
				if (uni.getStorageSync('token')) {
					uni.showModal({
						title: '提示',
						content: '确定退出登录吗？',
						success: function(res) {
							if (res.confirm) {
								uni.removeStorageSync('token')
								uni.removeStorageSync('userId')
								uni.removeStorageSync('isMysf')
								uni.removeStorageSync('userInfo')
								uni.removeStorageSync('typeId')
								uni.removeStorageSync('currents')
								uni.removeStorageSync('recycleStatus')
								uni.removeStorageSync('locationCity')
								uni.removeStorageSync('taskid')
								uni.reLaunch({
									url: '/pages/index/index'
								})

							} else if (res.cancel) {
								console.log('用户点击取消');
							}
						}
					})
				}
			},
		}

	}
</script>

<style>
	page {
		background: #FFFFFF;
	}

	.btn {
		width: 100%;
		height: 80upx;
		background: #005dff;
		border-radius: 6upx;
		text-align: center;
		line-height: 80upx;
		margin-top: 40upx;
		font-size: 34upx;
		color: #fff;
	}
</style>