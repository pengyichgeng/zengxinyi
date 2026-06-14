<template>
	<view class="">
		<view class="operater flex sb alic">
			<view class="grid_3">
				<icon-check v-for="(item, index) in checkList" :key="index" font-size="26rpx" width="45rpx" height="45rpx"
					:check-obj="item" />
			</view>
			<!-- <view class="btn_buy flex jc alic">立即购买</view> -->
			<v-button type="active" width="340rpx" height="70rpx">立即购买</v-button>
		</view>
		<view class="operater_placeholder" :style="[{ height: `${operaterHeight}px` }]"></view>
	</view>
</template>

<script>
import comment from '@/static/comment.png'
import star from '@/static/star.png'
import like from '@/static/like.png'
export default {
	components: {
	},
	data() {
		return {
			operaterHeight: 0,
			checkList: [{
				name: '留言',
				icon: comment
			},
			{
				name: '收藏',
				icon: star
			},
			{
				name: '想要',
				icon: like
			}
			]
		}
	},
	onReady() {
		uni.createSelectorQuery().in(this).select('.operater').boundingClientRect(data => {
			this.operaterHeight = data.height
		}).exec()
	}
}
</script>

<style lang="scss" scoped>
.operater {
	position: fixed;
	bottom: 0;
	left: 0;
	right: 0;
	padding: 27rpx 0;
	padding-left: 50rpx;
	padding-right: 36rpx;
	background: #fff;

	.grid_3 {
		// @include grid-layout(3, 62rpx);
		display: grid;
		grid-template-columns: repeat(3, 1fr);
		grid-column-gap: 62rpx;
		grid-row-gap: 0rpx;
		// grid-layout($col, $colGap, $rowGap: 0rpx)
		// @include grid-layout(3, 40rpx, 40rpx);
	}

	.btn_buy {
		width: 339rpx;
		height: 70rpx;
		background: yellow;
		border-radius: 35rpx;
		font-size: 26rpx;
		margin-left: 54rpx;

		&:active {
			filter: brightness(.8);
		}
	}
}
</style>