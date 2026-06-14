<template>
	<view>
		<view class="blocks flex sb">
			<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/30d590230ba670758a5fb568a90bcfe0.png" mode=""
				@click="goPage(0)"></image>
			<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/f20782be26ba247a1db8a5d17fa04ac5.png" mode=""
				@click="goPage(1)"></image>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				isAuthOpen: '是',
				hshwText:'',
			}
		},
		mounted() {
			this.isAuthOpen = uni.getStorageSync('isAuthOpen')
			console.log(this.isAuthOpen,"this.isAuthOpen")
			// 回收好物未实名提示文字
			this.$Request.getT('/app/common/type/822').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.hshwText = res.data.value
					}
				}
			});
		},
		methods: {
			goPage(type) {
				if (!uni.getStorageSync('token')) {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				} else {
					if (type == 0) {
						uni.navigateTo({
							url: '/pages/index/categoryList?pageType=2'
						})
					} else {
						if (this.isAuthOpen == '否') {
							if (uni.getStorageSync('isAuth') == 0) {
								uni.showModal({
									title: '温馨提示',
									content: this.hshwText,
									showCancel: true,
									cancelText: '取消',
									confirmText: '去认证',
									success: res => {
										if (res.confirm) {
											uni.navigateTo({
												url: '/subpackage/authentication/authentication'
											});
										}
									}
								});
							} else if (uni.getStorageSync('isAuth') == 1) {
								if (uni.getStorageSync('status1') == 0) {
									uni.showToast({
										title: '实名认证信息审核中...',
										icon: 'none'
									})
								} else if (uni.getStorageSync('status1') == 1) {
									uni.navigateTo({
										url: '/subpackage/recovery/recovery'
									})
								}
							} else if (uni.getStorageSync('isAuth') == 2) {
								// status1  0--待审核  1--已通过  2--未通过
								if (uni.getStorageSync('status1') == 2) {
									uni.showToast({
										title: '实名认证信息未通过,请重新提交',
										icon: 'none'
									})
								}
							}
						} else {
							uni.navigateTo({
								url: '/subpackage/recovery/recovery'
							})
						}
					}
				}
			},
			noLogin() {
				uni.showModal({
					title: '提示',
					content: '您还未登录,请先登录！',
					showCancel: false, // 是否显示取消按钮，默认为 true
					success: function(res) {
						if (res.confirm) {
							uni.redirectTo({
								url: '/pages/public/login'
							})
						}
					}
				});
			},
		}
	}
</script>

<style lang="scss" scoped>
	.blocks {
		width: calc(100% - 30rpx);
		margin: auto;

		image {
			width: calc((100%/2) - 8rpx);
			height: 130rpx;
		}
	}
</style>