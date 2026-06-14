<template>
	<view>
		<view class="icon flex align-center justify-center">
			<u-icon name="info-circle-fill" color="#FFE60F" size="100"></u-icon>
		</view>
		<view class="title">
			注销{{appName}}账号
		</view>
		<view class="shuoming">
			账号注销后，您将放弃以下权益且无法找回
		</view>
		<view class="list flex align-center justify-center">
			<view class="list-box">
				<view class="list-box-item">
					·<text style="margin-left: 10rpx;">您将无法通过该账号登录、使用{{appName}}平台；</text>
				</view>
				<view class="list-box-item">
					·<text style="margin-left: 10rpx;">您将无法访问账号的个人信息（包括账号名称、昵称、头像等）；</text>
				</view>
				<view class="list-box-item">
					·<text style="margin-left: 10rpx;">您账号的所有权益，将视为主动放弃</text>
				</view>
			</view>
		</view>
		<view class="tishi">
			点击【确认注销】即代表您已同意<text @click="goXieOff()">《用户注销协议》</text>
		</view>
		<view class="submit flex align-center justify-center">
			<view class="submit-box flex align-center justify-center" @click="submit()">
				确认注销
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				appName: ''
			};
		},
		onLoad() {
			// app名称
			this.$Request.getT('/app/common/type/818').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.appName = res.data.value
					}
				}
			});
		},
		methods: {
			//用户注销协议
			goXieOff() {
				uni.navigateTo({
					url: '/mine/setting/xieyi?type=293'
				})
			},
			//确认注销
			submit() {
				let that = this
				uni.showModal({
					title: '提示',
					content: '确认注销后，您将退出登录，并清除所有数据！',
					cancelText: '我再想想',
					confirmText: '确认注销',
					confirmColor: '#FFE60F',
					complete(ret) {
						if (ret.confirm) {
							let data = {
								state: 8,
							}
							that.$Request.postJson('/app/message/insertMessage', {
								state: 8
							}).then(res => {
								if (res.code == 0) {
									// uni.showModal({
									// 	title:'提示',
									// 	content:'注销申请已提交，等待系统确认',
									// 	showCancel:false,
									// 	confirmText:'确认',
									// 	confirmColor:'#FFE60F'
									// })
									// uni.showToast({
									// 	title:'注销申请已提交，等待系统确认',
									// 	icon:'none',
									// 	duration:2000
									// })
									uni.removeStorageSync('token')
									uni.removeStorageSync('userId')
									uni.removeStorageSync('userInfo')
									uni.removeStorageSync('currents')
									uni.removeStorageSync('recycleStatus')
									uni.removeStorageSync('locationCity')
									uni.removeStorageSync('taskid')

									uni.showToast({
										title: '提交成功！',
										icon: 'none'
									})
									uni.switchTab({
										url: '/pages/mine/mine'
									})
								} else {
									uni.showToast({
										title: res.msg,
										icon: 'none'
									})
								}
							})
						}
					}
				})
			},
		},
	}
</script>

<style lang="scss">
	page {
		background: #F5F7FF;
	}

	.icon {
		width: 100%;
		padding-top: 100rpx;
	}

	.title {
		width: 100%;
		text-align: center;
		margin-top: 20rpx;
		font-weight: bold;
		font-size: 40rpx;
	}

	.shuoming {
		font-size: 24rpx;
		color: #333333;
		margin-top: 20rpx;
		text-align: center;
	}

	.list {
		width: 100%;
		// height: 100rpx;
		margin-top: 20rpx;

		.list-box {
			padding: 20rpx;
			width: 686rpx;
			height: 100%;
			border-radius: 24rpx;
			background: #ffffff;

			.list-box-item {
				margin-top: 10rpx;
				font-size: 24rpx;
				color: #333333;
			}
		}
	}

	.tishi {
		width: 100%;
		text-align: center;
		color: #999999;
		margin-top: 40rpx;
		font-size: 24rpx;

		text {
			color: #FFE60F;
		}
	}

	.submit {
		width: 100%;
		height: 88rpx;
		margin-top: 60rpx;

		.submit-box {
			width: 686rpx;
			height: 88rpx;
			border-radius: 16rpx;
			color: #333333;
			background-color: #FFE60F;
		}
	}
</style>