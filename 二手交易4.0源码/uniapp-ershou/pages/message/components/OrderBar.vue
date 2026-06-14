<template>
	<view class="order_bar flex alic bf">
		<view class="order_image mr18">
			<view style="width:136rpx ;height: 136rpx;" v-if="order.coverImg&&order.coverImg!=null&&order.videoShow == false">
				<image :src="order.coverImg" mode="" style="border-radius: 12rpx;width: 100%;height: 100%;">
				</image>
			</view>
			<view v-else style="width:136rpx ;height: 136rpx;border-radius: 12rpx;">
				<image src="/static/images/sp.png" mode="" style="border-radius: 12rpx;width: 100%;height: 100%;">
				</image>
			</view>
			<!-- <view v-else-if="order.videos&&order.videos!=null&&order.videoShow == false"
				@click.stop="childShowVideo($event,order)" style="border-radius: 12rpx;width: 100%;height: 100%;">
				<image src="/static/images/sp.png" mode="" style="border-radius: 12rpx;width: 100%;height: 100%;">
				</image>
			</view>
			<view v-if="order.videos&&order.videos!=null&&order.videoShow == true"
				style="border-radius: 12rpx;width: 100%;height: 100%;">
				<video id="myVideo" :src="order.videos.split(',')[0]" controls
					style="border-radius: 12rpx;width: 100%;height: 100%;"></video>
			</view> -->
		</view>
		<view class="order_info flex-c" style="width: calc(100% - 150rpx);">
			<text class="order_price f32 bold"><text
					v-if="order.goodPrice">￥</text>{{ order.goodPrice?order.goodPrice:'面议'}}</text>
			<text class="order_send f26 c333"
				style="padding-bottom: 15rpx;">{{order.delivery == 0?'邮寄':(order.delivery == 1?'包邮':'自取')}}&nbsp;&nbsp;&nbsp;含运费{{order.freeMoney?order.freeMoney:'0'}}元</text>
			<view class="order_good_name f30 c333 bold ellipsis" style="width:100%;">{{ order.goodTitle ||''}}</view>
		</view>
	</view>
</template>


<script>
	import {
		getRect
	} from '@/utils'

	export default {
		props: {
			order: {
				type: Object,
				required: true
			}
		},
		mounted() {
			this.$nextTick(() => {
				this.$emit('getHeight', this.getHeight())
			})
		},
		methods: {
			childShowVideo(event, detail) {
				// 原生方法阻止事件冒泡
				event.stopPropagation();
				detail.videoShow = true
			},
			async getHeight() {
				const {
					height
				} = await getRect(this, '.order_bar')
				return height
			}
		}
	}
</script>


<style lang="scss" scoped>
	.ellipsis {
		text-overflow: ellipsis;
		white-space: nowrap;
		overflow: hidden;
		width:100%;
	}

	.order {
		&_bar {
			width: 100%;
			box-sizing: border-box;
			// padding: 32rpx;
		}

		&_image {
			width: 136rpx;
			height: 136rpx;
			border-radius: 24rpx;
			overflow: hidden;
		}

		&_info {}

		&_price {
			color: #FF1B1B;
		}
	}
</style>