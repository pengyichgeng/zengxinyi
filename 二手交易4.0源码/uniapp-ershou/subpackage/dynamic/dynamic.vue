<template>
	<view class="container dynamic">
		<view class="user_content">
			<view class="back">
				<image src="https://img1.baidu.com/it/u=1253825143,1004407298&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=594"
					mode="" class="backimage"></image>
			</view>
			<view class="">
				<view class="backIcon" @click="backCilck">
					<u-icon name="arrow-left" color="#FFFFFF" size="20"></u-icon>
				</view>
				<view class="backBox">
					<u-cell-group :border="false">
						<u-cell :border="false">
							<u-image slot="icon" width="134rpx" height="134rpx" shape="circle"
								:src="dynamicInfo.avatar || '../../static/logo.png'" mode="scaleToFill" />
							<view slot="title" class="f f38 bold" style="margin-bottom: 20rpx;">{{dynamicInfo.userName}}</view>
							<view slot="value" class="flex align-center">
								<!-- isFollow1关注  0未关注 -->
								<template v-if="userId != dynamicInfo.userId">
									<v-button type="active" v-if="dynamicInfo.isFollow == 0"
										@click="followUser(dynamicInfo.userId)">关注</v-button>
									<v-button type="inactive" v-else-if="dynamicInfo.isFollow == 1"
										@click="followUser(dynamicInfo.userId)">已关注</v-button>
									<image src="/static/images/msg/gd.png" mode="" style="width: 50rpx;height: 50rpx;margin-left: 15rpx;"
										@click="showPopupTs = true">
									</image>
								</template>
							</view>
						</u-cell>
					</u-cell-group>
					<view class="description f f26" style="line-height: 48rpx;">{{dynamicInfo.profile||'这家伙很神秘，没有写个人简介。'}}
					</view>
				</view>
				<view class="user_numerical flex alic" style="width:87%;justify-content: space-between;">
					<view class="item flex-c alic">
						<text style="margin-bottom: 11rpx;" class="bold f30 f">{{dynamicInfo.followCount || '0'}}</text>
						<text class="f f26">关注</text>
					</view>
					<view class="item flex-c alic">
						<text style="margin-bottom: 11rpx;" class="bold f30 f">{{dynamicInfo.fansCount || '0'}}</text>
						<text class="f f26">粉丝</text>
					</view>
					<view class="item flex-c alic" @click="showGz = true">
						<text style="margin-bottom: 11rpx;" class="bold f30 f">{{dynamicInfo.creditScore || '0'}}</text>
						<view class="f f26" style="display: flex;align-items: center;">
							<text>信用分</text>
							<image src="/static/images/gz.png" mode="" style="width: 40rpx;height: 40rpx;"></image>
						</view>
					</view>
				</view>
			</view>
			<view class="pane_header" style="background-color: #F5F7FF;margin-bottom: 10rpx;">
				<u-tabs
					:list="[{ name: '商品'+dynamicInfo.goodsCount}, { name: '动态 '+dynamicInfo.trendsCount},{ name: '评论 '+dynamicInfo.commentsCount }]"
					line-color="#FFE60F" line-width="63rpx" line-height="9rpx"
					:active-style="{ fontWeight: 'bold', color: '#333' }" @click="change" :scrollable="false"></u-tabs>
			</view>
		</view>
		<view class="pane" style="background-color: rgb(245, 247, 255);min-height: 75vh;">
			<view class="pane_content" style="padding: 10rpx 15rpx 32rpx 15rpx;">
				<!-- 商品列表 -->
				<view v-if="current == 0">
					<view class="goods_container">
						<view class="goods" v-for="(detail,index) in goodsList" :key="index"
							@click="navigate('/subpackage/goodDetail/goodDetail?goodId='+detail.goodId)">
							<view class="shopImage">
								<image :src="detail.coverImg" mode="aspectFill" style="width: 100%;height: 100%;border-radius: 16rpx;"
									v-if="detail.coverImg"></image>

								<image src="/static/images/sp.png" mode="aspectFill"
									v-else-if="detail.videos&&detail.videos!=null&&detail.videoShow == false"
									style="border-radius: 12rpx;width: 100%;height: 100%;" @click.stop="childShowVideo($event,detail)">
								</image>
								<video id="myVideo" :src="detail.videos.split(',')[0]"
									v-else-if="detail.videos&&detail.videoShow == true" controls
									style="border-radius: 12rpx;width: 100%;height: 100%;"></video>
							</view>
							<view class="goods_description">
								<view class="goods_description_title flex" style="margin-bottom: 8rpx;">
									<view class="is_free" v-if="detail.isFreeMail == 0">包邮</view>
									<view class="text ellipsis bold">{{ detail.goodTitle }}</view>
								</view>
								<view class="goods_description_tags flex" style="flex-wrap: nowrap;margin-bottom: 8rpx;"
									v-if="detail.brandName|| detail.degreeName">
									<view class="tag nowrap">{{detail.brandName}}</view>
									<view class="tag nowrap">{{ detail.degreeName }}</view>
								</view>
								<view class="goods_description_price_row flex sb alic" style="margin-bottom: 8rpx;">
									<view class="price" v-if="detail.goodPrice">
										<text style="font-size: 30rpx;">￥</text>{{ detail.goodPrice }}
									</view>
									<view class="price" v-else>面议 </view>
									<text class="inclination">{{ detail.needCount  ||'0'}}人想要</text>
								</view>
								<view class="goods_description_seller flex alic">
									<u-image class="avatar" :lazy-load="true" width="40rpx" height="40rpx" shape="circle"
										:src="detail.avatar||'../../static/logo.png'"></u-image>
									<text class="nickName">{{ detail.userName ||'匿名'}}</text>
								</view>
							</view>
						</view>
					</view>
					<empty v-if="goodsList&&goodsList.length == 0" :content="emptyText" :height="emptyH" :top="emptyT"></empty>
				</view>
				<!-- 动态列表 -->
				<view v-else-if="current == 1">
					<v-card @click="navigate('/subpackage/dynamic/dynamicDetail?trendsId='+detail.trendsId)"
						v-for="(detail,index) in trendsList" :key="index">
						<u-cell-group :border="false">
							<u-cell :label="detail.createTime" :border="false">
								<view slot="icon" style="width: 78rpx;height: 78rpx;"
									@click.stop="navigate('/subpackage/dynamic/dynamic?userId='+detail.userId)">
									<u-image width="78rpx" height="78rpx" shape="circle" :src="detail.avatar || '../../static/logo.png'"
										mode="scaleToFill" />
								</view>
								<view slot="title" @click.stop="navigate('/subpackage/dynamic/dynamic?userId='+detail.userId)">
									{{dynamicInfo.userName}}
								</view>
							</u-cell>
						</u-cell-group>
						<view class="desc">{{detail.trendsContent}}</view>
						<view class="grid_item" v-if=" detail.trendsImage&&detail.trendsImage != null">
							<image :src="item" mode="aspectFill" v-for="(item, index) in detail.trendsImage.split(',')" :key="index">
							</image>
						</view>
						<view class="grid_item" v-else-if="detail.videoUrl&&detail.videoUrl != null">
							<video id="myVideo" :src="item" controls v-for="(item, index) in detail.videoUrl.split(',')"
								:key="index"></video>
						</view>
						<view class=" " v-if="detail.goods&&detail.goods.coverImg&&detail.goods.coverImg!=null"
							style="margin-top: 20rpx;background-color: #f7f7f7;padding: 20rpx;border-radius: 20rpx;" v>
							<view class="good_info flex alic"
								@click.stop="navigate('/subpackage/goodDetail/goodDetail?goodId='+detail.goods.goodId)">
								<view style="width: 90rpx;height: 90rpx;">
									<image :src="detail.goods.coverImg" style="border-radius: 12rpx;width: 100%;height: 100%;" mode="">
									</image>
								</view>
								<view class="flex-c sb ml24" style="height: 100%;margin-top: -10rpx;">
									<u-cell-group :border="false">
										<u-cell :border="false">
											<text slot="title" class="f30 c333 bold"
												style="padding-bottom: 10rpx;">{{detail.goods.goodTitle}}</text>
										</u-cell>
									</u-cell-group>
									<view class="price f32 bold" style="color: red;" v-if=" detail.goods.goodPrice">
										￥{{ detail.goods.goodPrice}}</view>
									<view class="price f32 bold" style="color: red;" v-else>面议</view>
								</view>
							</view>
						</view>
						<view class="flex sb alic" style="margin-top:20rpx ;">
							<text class="label">浏览{{detail.browseCount || '0'}}</text>
							<view class="flex">
								<view class="operate_item flex alic f24">
									<image src="../../static/d_comment.png" mode="scaleToFill" />
									<text>{{detail.commentsCount || '0'}}</text>
								</view>
								<view class="operate_item flex alic f24">
									<image src="../../static/d_like.png" mode="scaleToFill"></image>
									<text>{{detail.likeCount || '0'}}</text>
								</view>
								<!-- isLike是否点赞 -->
							</view>
						</view>
					</v-card>
					<empty v-if="trendsList&&trendsList.length == 0" :content="emptyTextDt" :height="emptyH" :top="emptyT">
					</empty>
				</view>
				<!-- 评论列表 -->
				<view class="" v-else>
					<view class="comment_list">
						<view class="list" v-if="sysEvaluateList&&sysEvaluateList.length > 0">
							<view class=" " v-for="(item, index) in sysEvaluateList">
								<view class="swipe-action">
									<u-image class="icon" width="76rpx" height="76rpx" shape="circle"
										:src="item.avatar||'../../static/logo.png'"></u-image>
									<view class="">
										<view class="" style="color: #666666;font-size: 28rpx;">{{item.userName}}</view>
										<view class="label">{{ item.evaluateMessage }}</view>
									</view>
									<view class="value">{{ item.createTime }}</view>
								</view>
								<view class="grid_item_" v-if="item.evaluateImg&&item.evaluateImg != null">
									<image :src="item" v-for="(item, index) in item.evaluateImg.split(',')" :key="index">
									</image>
								</view>
							</view>
						</view>
					</view>
					<empty v-if="sysEvaluateList&&sysEvaluateList.length == 0" :height="emptyH" :top="emptyT">
					</empty>
				</view>

			</view>
		</view>
		<!-- 投诉和黑名单弹框 -->
		<u-popup :show="showPopupTs" mode="bottom" @close="closeshowPopupTs" :round="10" :closeOnClickOverlay="true">
			<view class="transition" style="padding-top: 50rpx;" @click="addToBlacklist" v-if="selectBlackStatus==false">
				加入黑名单
			</view>
			<!-- -->
			<view class="transition" style="padding-top: 50rpx;" @click="deleteToBlacklist" v-if="selectBlackStatus==true">
				移除黑名单
			</view>
			<view class="transition"
				@click="navigate('/pages/message/complain?complaintId='+dynamicInfo.userId+'&orderType=3')"
				style="color: #ff3f38;"> 投诉 </view>
			<view class="" style="color: #666666;font-size: 36rpx;text-align: center;padding-bottom: 30rpx;"
				@click="showPopupTs = false"> 取消</view>
		</u-popup>
		<!-- 信用分规则 -->
		<u-popup :show="showGz" @close="close" :round="10" :closeable="true">
			<view style="padding: 70rpx; 30rpx 30rpx 30rpx; overflow: scroll;height: 600rpx;">
				<view class="" style="text-align: center;font-weight: bold;padding: 20rpx 0;font-size: 38rpx;">信用分规则</view>
				<view class="" style="padding-top: 30rpx;">
					{{gzText}}
				</view>
			</view>
		</u-popup>
	</view>
</template>


<script>
	export default {
		components: {},
		data() {
			return {
				showGz: false,
				showPopupTs: false,
				titleStyle: {
					fontSize: '28rpx',
					color: '#ffffff'
				},
				current: 0,
				goodsList: [],
				byUserId: '', //发布动态的用户主页
				page: 1,
				dynamicInfo: {
					goodsCount: '0',
					trendsCount: '0',
					commentsCount: '0'
				},
				emptyText: '他还没有发布任何商品~',
				emptyTextDt: '他还没有发布任何动态~',
				emptyH: '75vh',
				emptyT: '60rpx',
				userId: uni.getStorageSync('userId'),
				iStatusBarHeight: '',
				selectBlackStatus: '',
				gzText: '',
				commitotal: '',
				trendsList: [],
				sysEvaluateList: []
			}
		},
		computed: {
			paddingTop() {
				return `calc(44px + 22rpx + ${this.iStatusBarHeight}px)`
			},
			backHeight() {
				return `calc(44px + 650rpx + ${this.iStatusBarHeight}px)`
			}
		},
		onLoad(option) {
			this.byUserId = option.userId
			console.log(option.userId, "option.userId")
			this.iStatusBarHeight = uni.getSystemInfoSync().statusBarHeight - 5;
			this.$Request.getT('/app/common/type/519').then(res => { //信用分规则
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.gzText = res.data.value
					}
				}
			})
			this.getZyInfo()
			// this.getTrendsList()
			// this.getCommentsList()
		},
		methods: {
			childShowVideo(event, detail) {
				// 原生方法阻止事件冒泡
				event.stopPropagation();
				detail.videoShow = true
				console.log('2222222222',detail.videoShow)
			},
			backCilck() {
				uni.navigateBack()
			},
			close() {
				this.showGz = false
			},
			// 移除黑名单
			deleteToBlacklist(id) {
				uni.showLoading({
					title: '请稍后...'
				})
				let data = {
					userId: this.userId,
					byUserId: this.dynamicInfo.userId
				}
				this.$Request.postT('/app/user/deleteToBlacklist', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '移除成功',
								icon: 'none'
							})
							setTimeout(() => {
								this.selectBlackByUserId()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						this.showPopupTs = false
					})
			},
			// 查看商品详情前,看是否被拉黑
			selectBlackByUserId() {
				let data = {
					byUserId: this.dynamicInfo.userId
				}
				this.$Request.getT('/app/user/selectBlackByUserId', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.selectBlackStatus = false
					} else {
						this.selectBlackStatus = true
					}
				})
			},
			closeshowPopupTs() {
				this.showPopupTs = false
			},
			// 加入黑名单
			addToBlacklist() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					userId: this.userId,
					blockUserId: this.dynamicInfo.userId
				}
				this.$Request.postT('/app/user/addToBlacklist', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							uni.showToast({
								title: '已加入黑名单',
								icon: 'none'
							})
							setTimeout(() => {
								this.selectBlackByUserId()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
						console.log(res, "ddddddddddd")
						this.showPopupTs = false
					})
			},
			// 关注
			followUser(id) {
				let data = {
					byId: id,
					classify: '3',
					userId: uni.getStorageSync('userId'),
				}
				this.$Request.postT('/app/scFollow/updateFollow', data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
						setTimeout(() => {
							this.getZyInfo()
						}, 500)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			change(e) {
				this.current = e.index
				this.page = 1
				if (this.current == 0) {
					this.getGoodList()
				} else if (this.current == 1) {
					this.getTrendsList()
				} else if (this.current == 2) {
					this.getCommentsList()
				}
			},
			getZyInfo() {
				uni.showLoading({
					title: '加载中......'
				})
				this.$Request.getT('/app/trends/selectDynamicCount?byUserId=' + this.byUserId).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.dynamicInfo = res.data
						this.selectBlackByUserId()
						this.getGoodList()
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					uni.hideLoading()
				})
			},
			// 查看商品列表
			getGoodList() {
				let data = {
					byUserId: this.byUserId,
					page: this.page,
					limit: 10
				}
				this.$Request.getT('/app/trends/selectDynamicGoods', data).then(res => {
					if (res.code == 0) {
						if (this.page == 1) {
							res.data.records.map(item => {
								let videoShow;
								item.videoShow = false
							})
							this.goodsList = res.data.records
						} else {
							this.goodsList = [...this.goodsList, ...res.data.records]
						}
						
						console.log(res.data.records, 'this.goodsList')
						this.commitotal = res.data.total
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 查看动态类别
			getTrendsList() {
				let data = {
					byUserId: this.byUserId,
					page: this.page,
					limit: 10
				}
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.getT('/app/trends/selectDynamicTrends', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						if (this.page == 1) {
							this.trendsList = res.data.records
						} else {
							this.trendsList = [...this.trendsList, ...res.data.records]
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
			// 查看评论
			getCommentsList() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					byUserId: this.byUserId,
					page: this.page,
					limit: 10
				}
				this.$Request.getT('/app/trends/selectDynamicComments', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						if (this.page == 1) {
							this.sysEvaluateList = res.data
						} else {
							this.sysEvaluateList = [...this.sysEvaluateList, ...res.data]
						}
						this.commitotal = res.total
						this.selectBlackByUserId()
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			}
		},
		onPullDownRefresh() {
			this.page = 1
			if (this.current == 0) {
				this.getGoodList()
			} else if (this.current == 1) {
				this.getTrendsList()
			} else if (this.current == 2) {
				this.getCommentsList()
			}
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				if (this.current == 0) {
					this.getGoodList()
				} else if (this.current == 1) {
					this.getTrendsList()
				} else if (this.current == 2) {
					this.getCommentsList()
				}
			}
		},
	}
</script>


<style lang="scss" scoped>
	page {
		background-color: rgb(245, 247, 255);
	}

	.backBox {
		/* #ifdef MP-WEIXIN */
		padding: 24% 30rpx 0 30rpx;
		/* #endif */
		/* #ifdef APP */
		padding: 24% 30rpx 0 30rpx;
		/* #endif */
		/* #ifdef H5 */
		padding: 17% 30rpx 0 30rpx;
		/* #endif */
	}

	.user_numerical {
		/* #ifdef MP-WEIXIN */
		margin: 13% auto 30rpx auto;
		/* #endif */
		/* #ifndef MP-WEIXIN */
		margin: 20% auto 30rpx auto;
		/* #endif */
	}

	.backIcon {
		position: absolute;
		left: 30rpx;
		/* #ifdef MP-WEIXIN */
		top: 120rpx;
		/* #endif */
		/* #ifdef APP */
		top: 120rpx;
		/* #endif */
		/* #ifdef H5 */
		top: 30rpx;
		/* #endif */
	}

	::v-deep .u-tabs {
		margin-left: -55rpx !important;
		margin-right: -20rpx !important;
	}

	::v-deep .pane_content {
		padding: 0 !important;
		width: calc(100% - 30rpx);
		margin: auto;
	}

	.grid_item_ {
		display: flex;
		width: 86%;
		margin: 30rpx 0;
		flex-wrap: wrap;
		justify-content: space-between;
		padding-bottom: 20rpx;
		margin-left: auto;

		image {
			width: calc((100%/3) - 20rpx);
			height: 160rpx;
			border-radius: 12rpx;
			margin-right: 10rpx;
			margin-bottom: 10rpx;
		}

		video {
			width: calc((100%/3) - 20rpx);
			height: 160rpx;
			border-radius: 12rpx;
			margin-right: 10rpx;
			margin-bottom: 10rpx;
		}
	}

	::v-deep.uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	.swipe-action {
		display: flex;
		align-items: center;
		padding: 34rpx 0;
		border-bottom: 1px solid #F5F5F5;

		.icon {
			margin-right: 20rpx;
		}
	}

	.comment_list {
		padding: 0 20rpx;
		padding-bottom: 0;
		background: #fff;
		border-radius: 40rpx;

		.title {
			font-size: 28rpx;
			font-weight: bold;
		}

		.list {
			::v-deep.u-cell-group {
				.u-line {
					background: #f5f5f5 !important;
				}

				.u-cell__body {
					padding: 36rpx 0 !important;
				}
			}
		}

		.icon {
			margin-right: 14rpx;
		}

		.label {
			font-size: 26rpx !important;
			color: #000 !important;
			padding-top: 13rpx;
		}

		.value {
			font-size: 24rpx;
			color: #999;
			margin-left: auto;
		}
	}

	::v-deep.u-cell__body {
		padding: 20rpx 0;
	}

	::v-deep.u-tabs__wrapper__nav {
		// justify-content: space-between;
	}

	.transition {
		color: #333;
		text-align: center;
		font-size: 36rpx;
		margin-bottom: 50rpx;
		// font-weight: 600;
	}

	::v-deep.u-tabs__wrapper__nav__item {
		width: 200rpx;
	}

	::v-deep .u-tabs__wrapper__nav__line {
		bottom: 10% !important;
	}

	.shopImage {
		width: 100%;
		height: 300rpx;
		border-radius: 8rpx;
	}

	.goods_container {
		width: 100%;
		margin: auto;
		display: flex;
		justify-content: space-between;
		flex-wrap: wrap;
	}

	.follow {
		padding: 10rpx 30rpx;
		background-color: #ebebeb;
		border-radius: 30rpx;
		font-size: 26rpx;
	}

	.grid_item {
		display: flex;
		width: 100%;
		margin: 30rpx 0;
		flex-wrap: wrap;
		justify-content: space-between;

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
		margin-right: 0rpx !important;
	}

	.grid_item video:nth-child(3n) {
		margin-right: 0rpx !important;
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

	.user_content {
		position: fixed;
		/* #ifdef MP-WEIXIN */
		top: 0;
		/* #endif */
		/* #ifndef MP-WEIXIN */
		top: 0;
		/* #endif */
		width: 100%;
		z-index: 999;
		// height: 100%;
	}

	.backimage {
		width: 100%;
		height: 100%;
	}

	.back {
		position: absolute;
		width: 100%;
		height: 600rpx;
		filter: brightness(.5);
	}

	.dynamic {
		position: relative;



		.user {
			&_content {
				// padding: 0 40rpx;
				// position: relative;
				// z-index: 1;
				// margin-bottom: 36rpx;

				::v-deep.u-cell__body {
					padding: 0 !important;

					.u-cell__left-icon-wrap {
						margin-right: 18rpx !important;
					}
				}

				.signature {
					margin-top: 27rpx;
					margin-bottom: 22rpx;
				}

				.description {
					/* #ifdef MP-WEIXIN */
					padding-top: 30rpx;
					/* #endif */
					/* #ifndef MP-WEIXIN */
					padding-top: 50rpx;
					/* #endif */
					position: absolute;
					z-index: 2;
				}
			}

			&_numerical {
				position: relative;
				z-index: 2;
			}
		}

		.pane {
			/* #ifdef MP-WEIXIN */
			margin-top: 82%;
			/* #endif */
			/* #ifdef H5 */
			margin-top: 82%;
			/* #endif */
			/* #ifdef APP */
			margin-top: 89%;
			/* #endif */
			position: relative;
			z-index: 2;

			&_header {
				border-radius: 32rpx 32rpx 0 0;
				transition: all .3s;
				position: relative;
			}

			&_content {
				padding: 36rpx;
			}

			.grid_2 {
				// @include grid-layout(2, 20rpx, 0rpx);
				display: grid;
				grid-template-columns: repeat(2, 1fr);
				grid-column-gap: 20rpx;
				grid-row-gap: 0rpx;
				// grid-layout($col, $colGap, $rowGap: 0rpx)
				// @include grid-layout(3, 40rpx, 40rpx);
			}
		}
	}

	::v-deep.u-tabs__wrapper__nav {
		transform-style: preserve-3d;
	}

	::v-deep.u-tabs__wrapper__nav__line {
		bottom: 30%;
		transform: translateZ(0rpx);
	}

	::v-deep.u-tabs__wrapper__nav__item {
		transform: translateZ(10rpx) !important;
		padding: 0 36rpx !important;
	}

	.goods {
		width: calc((100%/2) - 8rpx);
		border-radius: 16rpx;
		background: #fff;
		margin-bottom: 26rpx;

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
					background: #FFE60F;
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
					font-size: 24rpx;
					color: #999;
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
					font-size: 24rpx;
					color: #999;
				}
			}

			&_seller {
				.avatar {}

				.nickName {
					font-size: 24rpx;
					color: #999;
					margin-left: 8rpx;
				}
			}
		}
	}

	::v-deep.goods_description_tags {
		margin-bottom: 0 !important;
	}
</style>