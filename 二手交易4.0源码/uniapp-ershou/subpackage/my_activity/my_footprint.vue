<template>
	<view class="my_footprint container  pb24">
		<view class="" style="margin-top: 24rpx;" v-if="GoodsList&&GoodsList.length > 0">
			<view class="day" v-for="(detail,index) in GoodsList" :key="index">
				<view class="f24 c666 mb20 ml34">{{ detail.date }}</view>
				<view class="goods_container">
					<view class="goods" v-for="(item,idx) in detail.data" :key="idx"
						@click="navigate('/subpackage/goodDetail/goodDetail?goodId='+item.goodId)">
						<!-- <view class=""
					style="width: 331rpx;height: 300rpx;background-color: #333;opacity: 0.1;border-radius: 8rpx;position: absolute;">
					<image src="../../static/images/mdl.png" mode="" style="width: 100%;height: 100%;border-radius: 8rpx;">
					</image>
				</view> -->
						<view class="shopImage">
							<image :src="item.coverImg" mode="aspectFill" style="width: 100%;height: 100%;border-radius: 16rpx;"
								v-if="item.coverImg"></image>
							<video id="myVideo" :src="item.videos.split(',')[0]" v-else-if="item.videos" controls
								style="width: 100%;height: 100%;border-radius: 16rpx;"></video>
						</view>
						<view class="goods_description" style="padding: 20rpx 18rpx 10rpx 18rpx;">
							<view class="goods_description_title flex" style="margin-bottom: 8rpx;">
								<view class="is_free" v-if="item.isFreeMail == 0">包邮</view>
								<view class="text ellipsis bold">{{ item.goodTitle ||''}}</view>
							</view>
							<view class="goods_description_tags flex" style="flex-wrap: nowrap;margin-bottom: 8rpx;"
								v-if="item.brandName || item.degreeName ">
								<view class="tag nowrap">{{item.brandName||''}}</view>
								<view class="tag nowrap">{{ item.degreeName ||''}}</view>
							</view>
							<view class="goods_description_price_row flex sb alic" style="margin-bottom: 0rpx;">
								<view class="price">
									<text style="font-size: 30rpx;" v-if="item.price">￥</text>{{ item.price?item.price:'面议' }}
								</view>
								<text class="inclination">{{ item.needCount || item.followCount}}人想要</text>
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>

		<empty v-if="GoodsList.length == 0" :height="emptyH"></empty>
	</view>
</template>


<script>
	export default {
		data() {
			return {
				page: 1,
				GoodsList: [],
				commitotal: 0,
				emptyH: '95vh'
			}
		},
		onLoad() {
			this.getFootprintList()
		},
		onShow() {
			// this.getFootprintList()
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
					pageNum: this.page,
					pageSize: 10
				}
				this.$Request.getT('/app/scFollow/selectMyFootprintList', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							if (this.page == 1) {
								this.GoodsList = res.data.list
							} else {
								this.GoodsList = [...this.GoodsList, ...res.data.list]
							}
							this.commitotal = res.data.total
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
		}
	}
</script>

<style lang="scss" scoped>
	.goods_description_price_row {
		margin-bottom: 0;
	}

	::v-deep.uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	@mixin fontStyle() {
		font-size: 24rpx;
		color: #999;
	}

	.shopImage {
		width: 100%;
		height: 300rpx;
		border-radius: 8rpx;
	}

	.goods_container {
		width: calc(100% - 30rpx);
		margin: auto;
		display: flex;
		justify-content: space-between;
		flex-wrap: wrap;
	}

	.goods {
		width: calc((100%/2) - 8rpx);
		border-radius: 16rpx;
		background: #fff;
		margin-bottom: 18rpx;

		&_cover {
			width: 100%;
			height: 400rpx;
			border-radius: 8rpx;
		}

		&_description {
			padding: 20rpx 17rpx;

			&_title {
				font-size: 30rpx;
				margin-bottom: 16rpx;

				.is_free {
					padding: 4rpx 7rpx;
					background: #27AE60;
					font-size: 24rpx;
					color: #000;
					margin-right: 13rpx;
				}

				.text {
					flex: 1;
				}
			}

			&_tags {
				margin-bottom: 20rpx;

				.tag {
					@include fontStyle;
					position: relative;

					&:not(:first-child) {
						margin-left: 30rpx;

						&::before {
							content: '';
							position: absolute;
							width: 2rpx;
							height: 20rpx;
							left: -14rpx;
							top: 50%;
							transform: translateY(-50%);
							background: #999;
						}
					}
				}
			}

			&_price_row {
				margin-bottom: 23rpx;

				.price {
					font-size: 34rpx;
					font-weight: 800;
					color: #F93D3C;
					margin-bottom: 10rpx
				}

				.inclination {
					@include fontStyle;
				}
			}

			&_seller {
				.avatar {}

				.nickName {
					@include fontStyle;
					margin-left: 8rpx;
				}
			}
		}
	}
</style>