<template>
	<view class="">
		<u-navbar :autoBack="true">
			<view class="" slot="center" style="display: flex;align-items: center;" @click="dianji">
				<view>{{titleName}}</view>
				<view :class="['rotate_icon', { rotate_icon_show: show }]">
					<u-icon name="arrow-down" size="24rpx"></u-icon>
				</view>
			</view>
		</u-navbar>

		<view v-if="value == 4" :style="[{ marginTop: `${iStatusBarHeight>0?iStatusBarHeight:'44'}px` }]">
			<!-- 动态列表 -->
			<v-card v-for="(detail,index) in dtList" :key="index" @click="goDtxq(detail)">
				<u-cell-group :border="false">
					<u-cell :label="detail.createTime" :border="false">
						<view slot="icon" style="width: 78rpx;height: 78rpx;">
							<u-image width="78rpx" height="78rpx" shape="circle" :src="detail.avatar || '../../static/logo.png'"
								mode="scaleToFill" />
						</view>
						<view slot="title">
							{{detail.userName}}
						</view>
						<view slot="value">
							<v-button type="active" v-if="detail.isFollow == 0" @click="followUser(detail.userId)">
								<view class="flex">
									<u-icon name="plus" color="#000" size="10"></u-icon>
									<text style="margin-left: 9rpx;">关注</text>
								</view>
							</v-button>
							<v-button type="inactive" v-if="detail.isFollow == 1" @click="followUser(detail.userId)">
								<view class="flex">
									<u-icon name="plus" color="#000" size="10"></u-icon>
									<text style="margin-left: 9rpx;">关注</text>
								</view>
							</v-button>
						</view>
					</u-cell>
				</u-cell-group>
				<view class="">
					<view class="">
						<view class="desc">{{detail.trendsContent}}</view>
						<view class="grid_item">
							<template v-if="detail.trendsImage&&detail.trendsImage!=null">
								<image :src="item" mode="aspectFill" v-for="(item, index) in detail.trendsImage.split(',')"
									:key="index">
								</image>
							</template>
							<template v-if="detail.videoUrl&&detail.videoUrl!=null">
								<!-- <video id="myVideo" :src="item" controls v-for="(item, index) in detail.videoUrl.split(',')"
									:key="index"></video> -->
								<image src="/static/images/sp.png" mode="" v-for="(item, index) in detail.videoUrl.split(',')"
									:key="index"></image>
								<image src="/static/images/sp.png" mode="" v-for="(item, index) in detail.videoUrl.split(',')"
									:key="index"></image>
							</template>
						</view>
					</view>
					<view class="flex sb alic">
						<text class="label">浏览{{detail.browseCount || '0'}}</text>
						<view class="flex">
							<view class="operate_item flex alic f24">
								<image src="../../static/d_comment.png" mode="scaleToFill" />
								<text>{{detail.commentsCount || '0'}}</text>
							</view>
							<!-- isLike是否点赞 -->
							<view class="operate_item flex alic f24" @click="dzTrendsLike(detail.trendsId,detail.userId)">
								<image src="../../static/d_like.png" mode="scaleToFill"></image>
								<text>{{detail.likeCount||''}}</text>
							</view>
						</view>
					</view>
				</view>
			</v-card>
			<empty v-if="dtList.length == 0" :height="emptyH"></empty>
		</view>
		<!-- 收藏和想要的商品列表 -->
		<view class="" v-else>
			<view class="goods_container" v-if="goodsDatas&&goodsDatas.length > 0"
				:style="[{ marginTop: `${iStatusBarHeight>0?iStatusBarHeight:'44'}px` }]">
				<view class="goods" v-for="(detail,index) in goodsDatas" :key="index" @click="routerGo(detail)">
					<view class="shopImage">
						<image :src="detail.coverImg" mode="aspectFill" style="width: 100%;height: 100%;border-radius: 16rpx;"
							v-if="detail.coverImg"></image>
						<video id="myVideo" :src="detail.videos.split(',')[0]" v-else controls
							style="width: 100%;height: 100%;border-radius: 16rpx;"></video>
					</view>
					<view class="goods_description" style="padding: 20rpx 18rpx 10rpx 18rpx;">
						<view class="goods_description_title flex" style="margin-bottom: 8rpx;">
							<view class="is_free" v-if="detail.isFreeMail == 0">包邮</view>
							<view class="text ellipsis bold">{{ detail.goodTitle ||''}}</view>
						</view>
						<view class="goods_description_tags flex" style="flex-wrap: nowrap;margin-bottom: 8rpx;"
							v-if="detail.brandName || detail.degreeName ">
							<view class="tag nowrap">{{detail.brandName||''}}</view>
							<view class="tag nowrap">{{ detail.degreeName ||''}}</view>
						</view>
						<view class="goods_description_price_row flex sb alic" style="margin-bottom: 0rpx;">
							<view class="price">
								<text style="font-size: 30rpx;"
									v-if=" detail.goodPrice">￥</text>{{ detail.goodPrice? detail.goodPrice:'面议' }}
							</view>
							<text class="inclination">{{ detail.needCount || '0' }}人想要</text>
						</view>
					</view>
				</view>
			</view>
			<empty v-if="goodsDatas.length == 0" :height="emptyH"></empty>
		</view>
		<u-overlay :show="overlayshow" @click="close">
			<view class="warp">
				<!-- <view class="rect" @tap.stop></view> -->
				<u-transition :show="show" mode="fade-down">
					<view class="transition" v-for="(item,index) in options" :key="index" @click="changeTitle(item)">
						{{item.name}}
					</view>
				</u-transition>
			</view>
		</u-overlay>

	</view>
</template>


<script>
	export default {
		components: {},
		data() {
			return {
				emptyH: '100vh',
				overlayshow: false,
				show: false,
				value: 1,
				options: [{
						name: '我收藏的商品',
						value: 1
					}, {
						name: '我想要的商品',
						value: 2
					}, {
						name: '我收藏的动态',
						value: 4
					},

				],
				goodsDatas: [],
				dtList: [],
				page: 1,
				commitotal: 0,
				titleName: '我收藏的商品',
				iStatusBarHeight: ''
			}
		},
		methods: {
			goDtxq(detail) {
				uni.navigateTo({
					url: '/subpackage/dynamic/dynamicDetail?trendsId=' + detail.trendsId
				})
				uni.setStorageSync('setValue', this.value)
			},
			changeTitle(item) {
				this.titleName = item.name
				this.value = item.value
				this.page = 1
				if (this.value == 4) {
					this.dtList = []
					this.dtscFollow()
				} else {
					this.goodsDatas = []
					this.getFollowList()
				}
			},
			close() {
				this.overlayshow = false
				this.show = false
			},
			dianji() {
				this.overlayshow = !this.overlayshow
				this.show = !this.show
				console.log('open', this.show)
			},
			routerGo(detail) {
				this.navigate('/subpackage/goodDetail/goodDetail?goodId=' + detail.goodId)
				console.log('detaildetail', detail)
				uni.setStorageSync('setValue', this.value)
			},
			// 点赞动态
			dzTrendsLike(trendsId, byUserId) {
				let data = {
					userId: uni.getStorageSync('userId'),
					trendsId: trendsId,
					byUserId: byUserId //被点赞的用户id
				}
				this.$Request.postT('/app/trendsLike/saveTrendsLike', data).then(res => {
					if (res.code == 0) {
						this.dtList = []
						this.page = 1
						setTimeout(() => {
							this.dtscFollow()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 顶部下拉切换
			change(e) {
				this.page = 1
				this.value = e.value
				if (this.value == 4) {
					this.dtscFollow()
				} else {
					this.goodsDatas = []
					this.getFollowList()
				}
			},
			// 我收藏的动态
			dtscFollow() {
				let data = {
					page: this.page,
					limit: 10,
					classify: this.value
				}
				this.$Request.postT('/app/scFollow/selectByMyCollect', data).then(res => {
					if (res.code == 0) {
						if (this.page == 1 && this.dtList.length == 0) {
							this.dtList = res.data.records
						} else {
							this.dtList = [...this.dtList, ...res.data.records]
						}
					}
					this.commitotal = res.data.pages
				})
			},
			// 获取商品列表
			getFollowList() {
				//   classify=3是关注的用户
				let data = {
					userId: uni.getStorageSync('userId'),
					page: this.page,
					limit: 10,
					classify: this.value
				}
				this.$Request.postT('/app/scFollow/getFollowGoodsList', data).then(res => {
					if (res.code == 0) {
						if (this.page == 1 && this.goodsDatas.length == 0) {
							this.goodsDatas = res.data.records
						} else {
							this.goodsDatas = [...this.goodsDatas, ...res.data.records]
						}
					}
					this.commitotal = res.data.pages
				})
			}
		},
		onLoad() {
			this.iStatusBarHeight = uni.getSystemInfoSync().statusBarHeight + 55;
			console.log(this.iStatusBarHeight, 'this.iStatusBarHeight')
		},
		onShow() {
			this.page = 1
			this.goodsDatas = []
			this.dtList = []
			if (uni.getStorageSync('setValue')) {
				this.value = uni.getStorageSync('setValue')
				if (this.value == 4) {
					this.dtscFollow()
				} else {
					this.getFollowList()
				}
			} else {
				this.getFollowList()
			}
		},
		onUnload() {
			uni.removeStorageSync('setValue')
		},
		onPullDownRefresh() {
			this.page = 1
			if (this.value == 4) {
				this.dtscFollow()
			} else {
				this.getFollowList()
			}
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				if (this.value == 4) {
					this.dtscFollow()
				} else {
					this.getFollowList()
				}
			}
		},
	}
</script>


<style lang="scss" scoped>
	::v-deep .u-navbar--fixed {
		z-index: 999999999;
	}

	::v-deep .page-box {
		z-index: -1;
	}

	::v-deep .uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	.rotate_icon {
		position: relative;
		transition: all .3s;
		transform: rotate(0deg);

		&_show {
			transform: rotate(180deg) !important;
		}
	}

	.show {
		transform: translateY(0) !important;
	}

	.warp {
		background-color: #fff;

		.transition {
			color: #333;
			padding: 30rpx 0 30rpx 30rpx;
			border-bottom: 1rpx solid #dcdcdc;
		}
	}

	::v-deep .u-fade-enter-active {
		top: 5% !important;
	}

	.grid_item {
		display: flex;
		width: 100%;
		margin: 30rpx 0;
		flex-wrap: wrap;

		image {
			width: calc((100%/3) - 10rpx);
			height: 220rpx;
			border-radius: 12rpx;
			margin-right: 10rpx;
			margin-bottom: 10rpx;
		}

		video {
			width: calc((100%/3) - 10rpx);
			height: 220rpx;
			border-radius: 12rpx;
			margin-right: 10rpx;
			margin-bottom: 10rpx;
		}
	}

	.grid_item image:nth-child(3n) {
		margin-right: 0 !important;
	}

	.operate_item {
		margin-left: 75rpx;

		image {
			width: 38rpx;
			height: 38rpx;
		}

		text {
			margin-left: 12rpx;
		}
	}

	.my_collect {
		.grid_2 {
			// @include grid-layout(2, 24rpx, 24rpx);
			display: grid;
			grid-template-columns: repeat(2, 1fr);
			grid-column-gap: 24rpx;
			grid-row-gap: 24rpx;
			// grid-layout($col, $colGap, $rowGap: 0rpx)
			// @include grid-layout(3, 40rpx, 40rpx);
		}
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