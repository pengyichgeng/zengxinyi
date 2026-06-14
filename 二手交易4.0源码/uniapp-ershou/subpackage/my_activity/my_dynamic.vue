<template>
	<view class="my_dynamic container pb24">
		<view class="">
			<custom-tabs :data="tabItem" :current="tabIndex" @changeTab="onclickItem" scroll-into-view>
			</custom-tabs>
		</view>
		<view class="" style="margin-top: 24rpx;" v-if="trendsList&&trendsList.length > 0">
			<v-card @click="navigate('/subpackage/dynamic/dynamicDetail?trendsId='+item.trendsId)"
				v-for="(item,index) in trendsList" :key="index">
				<!-- <view class="flex sb alie price_row mt10 mb14">
					<v-price-format>{{item.price || '0'}}</v-price-format>
					<text class="label">{{item.wantCount || '0'}}人想要</text>
				</view> -->
				<view class="" style="margin-bottom: 20rpx;display: flex;justify-content: space-between;">
					<view class="" style="display: flex;">
						<u-image :src="item.avatar || '/static/logo.png'" mode="scaleToFill" width="60rpx" height="60rpx"
							shape="circle" />
						<view class="" style="margin-left: 20rpx;">
							<view class="">{{item.userName}}</view>
							<view class="" style="color: #999999;font-size: 28rpx;">{{item.createTime}}</view>
						</view>
					</view>
					<view @click.stop="detTrends(item)"
						style="color: #939393;background-color:#e3e3e3;border-radius: 40rpx;padding: 0 40rpx;line-height: 50rpx;height: 50rpx;">
						删除
					</view>
				</view>
				<view class="desc">{{item.trendsContent}}</view>
				<view class="grid_item">
					<template v-if="item.trendsImage">
						<image :src="items" mode="aspectFill" v-for="(items, ind) in item.trendsImage.split(',')" :key="ind">
						</image>
					</template>
					<template v-if="item.videoUrl&&item.videoList">
						<view class="videoBox" v-for="(ite, index) in item.videoList" :key="index">
							<video id="myVideo" :src="ite" controls></video>
						</view>
						<!-- <video id="myVideo" src="https://waposs.wjhzm.cn/20250115/68ba6294357848c0a6fee12d3a57df3b.mp4" controls ></video> -->

					</template>
				</view>
				<view class=" " style="background-color: #f7f7f7;padding: 20rpx;border-radius: 20rpx;margin-bottom: 20rpx;"
					v-if="item.goods">
					<view class="good_info flex alic"
						@click.stop="navigate('/subpackage/goodDetail/goodDetail?goodId='+item.goods.goodId)">
						<view style="width: 90rpx;height: 90rpx;">
							<image :src="item.goods.coverImg" style="border-radius: 12rpx;width: 100%;height: 100%;"
								v-if="item.goods.coverImg" mode="aspectFill">
							</image>
							<image src="/static/images/sp.png" mode="aspectFill"
								style="border-radius: 12rpx;width: 100%;height: 100%;" v-else>
							</image>
						</view>
						<view class="flex-c sb ml24" style="height: 100%;margin-top: -10rpx;width:calc(100% - 110rpx);">
							<text class="f30 c333 bold text-cut" style="padding-bottom: 10rpx;">{{item.goods.goodTitle}}</text>
							<view class="price f32 bold" style="color: red;"
								:style="{fontSize:item.goods.goodPrice == '0'?'30rpx':'32rpx'}"><text
									v-if="item.goods.goodPrice">￥</text>{{ item.goods.goodPrice?item.goods.goodPrice:'面议'}}</view>
						</view>
					</view>
				</view>
				<view class="f26 c999	" style="margin-top:20rpx ;" v-if="item.status == 2"><text
						style="color: red;">拒绝原因：</text>{{item.auditContent}}
				</view>
				<view class="flex sb alic" style="margin-top:10rpx ;">
					<text class="label">浏览{{item.browseCount || '0'}}</text>
					<view class="flex">
						<view class="operate_item flex alic f24">
							<image src="/static/d_comment.png" mode="scaleToFill" />
							<text>{{item.commentsCount||'0'}}</text>
						</view>
						<view class="operate_item flex alic f24">
							<image src="/static/d_like.png" mode="scaleToFill" />
							<text>{{item.likeCount||'0'}}</text>
						</view>
					</view>
				</view>
			</v-card>
		</view>

		<empty v-if="trendsList.length == 0"></empty>
	</view>
</template>


<script>
	export default {
		components: {},
		data() {
			return {
				page: 1,
				list: [],
				trendsList: [],
				commitotal: 0,
				page: 1,
				tabIndex: 0,
				tabsList: [{
					name: '全部',
					id: ''
				}, {
					name: '审核中',
					id: '0'
				}, {
					name: '已发布',
					id: '1'
				}, {
					name: '已拒绝',
					id: '2'
				}],
				id: ''
			}
		},
		computed: {
			tabItem() {
				return [...this.tabsList.map(item => ({
					name: item.name,
					id: item.id
				}))]
			},
		},
		onLoad() {
			this.getFootprintList()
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
			// 删除
			detTrends(item) {
				let data = {
					trendsId: item.trendsId
				}
				uni.showLoading({
					title: '删除中...'
				})
				this.$Request.getT('/app/trends/deleteTrends', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '删除成功！',
								icon: 'none'
							})
							setTimeout(() => {
								this.page = 1
								this.getFootprintList()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						console.log(res, "ddddddddddd")
					})
			},
			onclickItem(val, index) {
				if (uni.getStorageSync('userId')) {
					this.id = val.id
					this.tabIndex = index
					console.log(val, 'val')
					console.log(index, 'index')
					this.trendsList = []
					this.page = 1
					this.getFootprintList()
				} else {
					uni.showModal({
						title: '提示',
						content: '您还未登录,请先登录',
						success: function(res) {
							if (res.confirm) {
								console.log('用户点击确定');
								uni.reLaunch({
									url: '/pages/public/login'
								})
							} else if (res.cancel) {
								console.log('用户点击取消');
							}
						}
					})
				}
			},
			getFootprintList() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					userId: uni.getStorageSync('userId'),
					page: this.page,
					limit: 10
				}
				if (this.tabIndex == 0) {
					data.status = ''
				} else {
					data.status = this.id
				}
				this.$Request.getT('/app/trends/getMyTrendsList', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							if (this.page == 1) {
								this.trendsList = res.data.records
							} else {
								this.trendsList = [...this.trendsList, ...res.data.records]
							}
							this.trendsList.map(item => {
								item.videoList = item.videoUrl.split(',')
							})
							this.commitotal = res.data.total
							console.log(this.trendsList, "this.trendsList")
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						console.log(res, "ddddddddddd")
					})
			},
		}
	}
</script>


<style lang="scss" scoped>
	::v-deep .tab_list {
		width: 100%;
		justify-content: space-between !important;
	}

	::v-deep .uni-video-control-button {
		width: 20rpx;
		height: 25rpx;
		margin-left: -26rpx;
	}

	::v-deep .uni-video-current-time {
		display: none !important;
	}

	::v-deep .uni-video-progress-container {
		display: none !important;
	}

	::v-deep .uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	.grid_item {
		display: flex;
		width: 100%;
		margin: 30rpx 0;
		flex-wrap: wrap;

		image {
			width: calc((100%/3) - 15rpx);
			height: 220rpx;
			border-radius: 12rpx;
			margin-right: 15rpx;
			margin-bottom: 10rpx;
		}

		.videoBox {
			width: calc((100%/3) - 15rpx);
			height: 220rpx;
			border-radius: 12rpx;
			margin-right: 15rpx;
			margin-bottom: 10rpx;
			overflow: hidden;
		}

		video {
			width: 100%;
			height: 100%;
		}
	}

	::v-deep .u-cell-group {
		display: none;
	}

	::v-deep .price_row {
		display: none !important;
	}

	::v-deep .u-cell__body {
		padding: 0 !important;

		.u-cell__label {
			margin-top: 0;
		}
	}

	::v-deep .u-cell__title-text {
		font-size: 28rpx !important;
		font-weight: bold !important;
		color: #000 !important;
	}

	.label {
		font-size: 24rpx;
		color: #999;
	}

	.desc {
		font-size: 30rpx;
		color: #000;
	}

	v-card {
		.price_row {
			padding-top: 20rpx;
			padding-bottom: 26rpx;
		}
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
</style>