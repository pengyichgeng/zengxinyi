<template>
	<view class="edit-story container" style="min-height: 100vh; background: #f5f5f5;">
		<view class="edit-content" style="padding: 24rpx 30rpx;">
			<!-- 物品故事 -->
			<view class="form-card" style="background: #fff; border-radius: 20rpx; padding: 30rpx; margin-bottom: 24rpx;">
				<view class="form-title f30 bold c333" style="margin-bottom: 20rpx; display: flex; align-items: center;">
					<u-icon name="edit-pen" color="#27AE60" size="36rpx" style="margin-right: 10rpx;"></u-icon>
					<text>物品故事</text>
				</view>
				<u--textarea
					v-model="story"
					placeholder="不超过500字，写下这件物品陪伴你的故事..."
					:maxlength="500"
					height="260rpx"
					count
					border="surround"
				/>
			</view>

			<!-- 给下一任主人的话 -->
			<view class="form-card" style="background: #fff; border-radius: 20rpx; padding: 30rpx; margin-bottom: 40rpx;">
				<view class="form-title f30 bold c333" style="margin-bottom: 20rpx; display: flex; align-items: center;">
					<u-icon name="chat" color="#27AE60" size="36rpx" style="margin-right: 10rpx;"></u-icon>
					<text>给下一任主人的话</text>
				</view>
				<u--textarea
					v-model="message"
					placeholder="不超过200字"
					:maxlength="200"
					height="200rpx"
					count
					border="surround"
				/>
			</view>

			<!-- 保存按钮 -->
			<view class="btn-wrapper" @click="saveStory">
				<view class="save-btn flex jc alic" style="background: #27AE60;">
					<text class="f30 bold cfff">保存</text>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				story: '',
				message: ''
			}
		},
		onLoad(option) {
			if (!uni.getStorageSync('token')) {
				uni.navigateTo({ url: '/pages/public/login' })
				return
			}
			if (option.id) {
				this.id = option.id
				this.loadStory()
			}
		},
		methods: {
			loadStory() {
				this.$Request.getT('/app/legacy/getCodeByGoodId?goodId=' + this.id).then(res => {
					if (res.code == 0 && res.data) {
						this.story = res.data.story || ''
						this.message = res.data.message || ''
					}
				})
			},
			saveStory() {
				if (!this.story && !this.message) {
					uni.showToast({
						title: '请至少填写一项内容',
						icon: 'none'
					})
					return
				}
				let data = {
					id: this.id,
					story: this.story,
					message: this.message
				}
				uni.showLoading({ title: '保存中...' })
				this.$Request.postT('/app/legacy/updateStory', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.showToast({ title: '保存成功' })
						setTimeout(() => {
							uni.navigateBack()
						}, 1000)
					} else {
						uni.showToast({
							title: res.msg || '保存失败',
							icon: 'none'
						})
					}
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	.save-btn {
		width: 100%;
		height: 90rpx;
		border-radius: 45rpx;
	}

	.form-title {
		border-left: 6rpx solid #27AE60;
		padding-left: 16rpx;
	}
</style>
