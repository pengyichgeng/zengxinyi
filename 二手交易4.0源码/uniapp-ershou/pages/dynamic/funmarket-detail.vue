<template>
	<view class="container">
		<v-navbar back-text="宝藏详情" bg-color="#fff"></v-navbar>

		<view class="detail_content" v-if="detail">
			<!-- 顶部大图 -->
			<view class="detail_img_box">
				<image :src="detail.productImage || '/static/logo.png'" mode="aspectFill" class="detail_img"></image>
				<view class="detail_img_overlay"></view>
				<text class="detail_product_name">{{ detail.productName || '神秘宝藏' }}</text>
			</view>

			<!-- 超市品牌 -->
			<view class="brand_section flex alic">
				<image v-if="detail.brandLogo" :src="detail.brandLogo" mode="aspectFill" class="brand_logo"></image>
				<text class="f28 c333 bold">{{ detail.brandName || '' }}</text>
			</view>

			<!-- 参与信息 -->
			<view class="info_section">
				<view class="flex sb alic info_row">
					<text class="f26 c666">已参与</text>
					<text class="f28 bold c333">{{ detail.joinCount || 0 }}人</text>
				</view>
				<view class="flex sb alic info_row">
					<text class="f26 c666">一等奖</text>
					<text class="f28 bold" style="color: #F39C12;">{{ detail.firstPrizeCount || 0 }}个名额</text>
				</view>
				<view class="flex sb alic info_row" v-if="detail.secondPrizeCount">
					<text class="f26 c666">二等奖</text>
					<text class="f28 bold" style="color: #95A5A6;">{{ detail.secondPrizeCount }}个名额</text>
				</view>
				<view class="flex sb alic info_row" v-if="detail.endTime">
					<text class="f26 c666">截止时间</text>
					<text class="f28 bold c333">{{ formatTime(detail.endTime) }}</text>
				</view>
			</view>

			<!-- 参与规则说明 -->
			<view class="rule_section">
				<text class="f30 bold c333" style="display: block; margin-bottom: 16rpx;">参与规则</text>
				<view class="rule_item flex alic" v-for="(rule, idx) in rules" :key="idx">
					<text class="rule_num">{{ idx + 1 }}</text>
					<text class="f26 c666">{{ rule }}</text>
				</view>
			</view>

			<!-- 按钮区域 -->
			<view class="btn_section">
				<view v-if="detail.isJoined" class="joined_btn flex jc alic">
					<u-icon name="checkbox-mark" color="#27AE60" size="22"></u-icon>
					<text class="f30">已参与</text>
				</view>
				<view v-else class="join_btn flex jc alic" @click="goCamera">
					<text class="f32 bold" style="color: #fff;">立即参与</text>
				</view>
			</view>
		</view>

		<empty v-if="!detail" :height="emptyHeight"></empty>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				emptyHeight: '60vh',
				detail: null,
				rules: [
					'前往指定超市，拍摄超市门面照片',
					'拍摄目标商品的实物照片',
					'拍摄商品的价格标签照片',
					'提交后等待审核，审核通过即可获得积分奖励'
				]
			}
		},
		onLoad(options) {
			if (options.treasureId) {
				this.getDetail(options.treasureId)
			}
		},
		methods: {
			getDetail(treasureId) {
				uni.showLoading({ title: '加载中...' })
				this.$Request.getT('/app/funMarket/getTreasureDetail', { treasureId: treasureId }).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.detail = res.data
					} else {
						uni.showToast({ title: res.msg, icon: 'none' })
					}
				}).catch(() => {
					uni.hideLoading()
				})
			},
			formatTime(time) {
				if (!time) return ''
				if (typeof time !== 'string') {
					time = String(time)
				}
				let d = new Date(time.replace(/-/g, '/'))
				let y = d.getFullYear()
				let m = (d.getMonth() + 1).toString().padStart(2, '0')
				let day = d.getDate().toString().padStart(2, '0')
				let h = d.getHours().toString().padStart(2, '0')
				let min = d.getMinutes().toString().padStart(2, '0')
				return y + '-' + m + '-' + day + ' ' + h + ':' + min
			},
			goCamera() {
				if (!uni.getStorageSync('token')) {
					uni.navigateTo({ url: '/pages/public/login' })
					return
				}
				uni.navigateTo({
					url: '/pages/dynamic/funmarket-camera?treasureId=' + this.detail.treasureId + '&productName=' + encodeURIComponent(this.detail.productName || '')
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	.container {
		background: #f5f5f5;
		min-height: 100vh;
	}

	.detail_content {
		padding: 0 24rpx 140rpx;
	}

	.detail_img_box {
		width: 100%;
		height: 500rpx;
		border-radius: 16rpx;
		overflow: hidden;
		position: relative;
		margin-top: 16rpx;
	}

	.detail_img {
		width: 100%;
		height: 100%;
	}

	.detail_img_overlay {
		position: absolute;
		bottom: 0;
		left: 0;
		right: 0;
		height: 160rpx;
		background: linear-gradient(transparent, rgba(0, 0, 0, 0.6));
	}

	.detail_product_name {
		position: absolute;
		bottom: 24rpx;
		left: 24rpx;
		right: 24rpx;
		color: #fff;
		font-size: 34rpx;
		font-weight: bold;
	}

	.brand_section {
		background: #fff;
		border-radius: 16rpx;
		padding: 24rpx;
		margin-top: 20rpx;
	}

	.brand_logo {
		width: 48rpx;
		height: 48rpx;
		border-radius: 50%;
		margin-right: 16rpx;
	}

	.info_section {
		background: #fff;
		border-radius: 16rpx;
		padding: 24rpx;
		margin-top: 16rpx;
	}

	.info_row {
		padding: 16rpx 0;
		border-bottom: 1rpx solid #f0f0f0;

		&:last-child {
			border-bottom: none;
		}
	}

	.rule_section {
		background: #fff;
		border-radius: 16rpx;
		padding: 24rpx;
		margin-top: 16rpx;
	}

	.rule_item {
		margin-bottom: 16rpx;

		&:last-child {
			margin-bottom: 0;
		}
	}

	.rule_num {
		width: 36rpx;
		height: 36rpx;
		background: #27AE60;
		color: #fff;
		border-radius: 50%;
		text-align: center;
		line-height: 36rpx;
		font-size: 22rpx;
		margin-right: 16rpx;
		flex-shrink: 0;
	}

	.btn_section {
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		padding: 20rpx 24rpx;
		padding-bottom: calc(20rpx + env(safe-area-inset-bottom));
		background: #fff;
		box-shadow: 0 -2rpx 12rpx rgba(0, 0, 0, 0.06);
	}

	.join_btn {
		width: 100%;
		height: 88rpx;
		background: linear-gradient(135deg, #27AE60, #2ECC71);
		border-radius: 44rpx;
	}

	.joined_btn {
		width: 100%;
		height: 88rpx;
		background: #F0F0F0;
		border-radius: 44rpx;
		color: #27AE60;

		text {
			margin-left: 10rpx;
		}
	}
</style>
