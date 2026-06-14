<template>
	<view class="container recovery">
		<v-navbar back-text="极速回收" bg-color="#A8E6CF"></v-navbar>
		<!-- <view class="back"></view> -->
		<view class="content back">
			<view class="search">
				<u-search :show-action="false" border-color="#333" bg-color="#fff" search-icon-color="#000"
					:inputStyle="{ fontSize: '26rpx' }" v-model="keyValue" @search="searchInput"></u-search>
			</view>
			<v-card>
				<view class="grid_5">
					<view class="icon_check flex-c alic" v-for="(item, index) in listCategory" :key="index"
						@click="userToken?navigate(item.url):noLogin()">
						<view>
							<u-image width="94rpx" height="94rpx" :src="item.imageUrl || '/static/logo.png'"
								style="margin-bottom: 10rpx;" radius="4"></u-image>
						</view>
						<text class="label">{{item.name}}</text>
					</view>
				</view>
			</v-card>
			<view style="width: 686rpx;height: 230rpx;margin: 22rpx auto;">
				<swiper class="swiper radius" :autoplay="true" interval="2000" duration="500" :circular="true">
					<swiper-item v-for="(item,index) in bannerList" @click="goBanner(item)" :key='index'>
						<image :src="item" class="radius" style="width: 100%;height: 230rpx;"></image>
					</swiper-item>
				</swiper>
			</view>
			<v-card title="回收流程与指南" class="flow" :header-border="false">
				<view class="step">
					<view class="step_item flex jc alic">1.估价下单</view>
					<view class="step_item flex jc alic">2.上门/到店</view>
					<view class="step_item flex jc alic">3.专业质检</view>
					<view class="step_item flex jc alic">4.收款到账</view>
				</view>
				<u-collapse :border="false">
					<u-collapse-item :icon="icons.r_ques" :title="cspfTitle" :border="false">

						<text>{{cspf}}</text>
					</u-collapse-item>
					<u-collapse-item :icon="icons.r_ques" :title="ygjsmTitle" :border="false">
						<text>{{ygjsm}}</text>

					</u-collapse-item>
				</u-collapse>
			</v-card>
			<v-card :header-border="false" title="最近成交" v-if="ljList&&ljList.length>0">
				<view slot="more" class="flex alic f24 c999" @click="navigate('/subpackage/recovery/recoverypjList?type=0')">
					<text>更多</text>
					<u-icon name="arrow-right" size="12"></u-icon>
				</view>
				<view>
					<view class="total f24 c999">累计成交<text class="c000">{{total}}</text>件</view>
					<view class="item" v-for="(item,index) in ljList" :key="index">
						<u-cell-group :border="false">
							<u-cell :border="false">
								<view slot="icon" style="width: 60rpx;height: 60rpx;margin-right: 10rpx;">
									<u-image :src="item.avatar || '/static/logo.png'" mode="scaleToFill" width="60rpx" height="60rpx"
										shape="circle" />
								</view>
								<view slot="title" class="flex sb alic">
									<text class="f26 c333">{{item.userName}}</text>
									<text class="f24 c999">{{item.createTime}}</text>
								</view>
								<view slot="label" class="f24 c999">上门回收{{item.goodsTitle || ''}}</view>
							</u-cell>
						</u-cell-group>
						<view class="f28 c333" style="margin-top: 28rpx;">{{item.evaluateMessage}}</view>
						<view class="grid_item_" v-if="item.evaluateImg&&item.evaluateImg != null">
							<image :src="item" v-for="(item, index) in item.evaluateImg.split(',')" :key="index">
							</image>
						</view>
					</view>
				</view>
			</v-card>
			<v-button type="active" width="686rpx" height="100rpx" font-size="32rpx" @click="ljhsBtn">立即回收</v-button>
		</view>
	</view>
</template>


<script>
	import icons from './importIcon'

	export default {
		components: {},
		data() {
			return {
				icons: Object.freeze(icons),
				list: [],
				ljList: [],
				listCategory: [],
				total: '0', //最近成交数
				keyValue: '',
				page: 1,
				userToken: uni.getStorageSync('token'),
				cspf: '',
				ygjsm: '',
				cspfTitle: '',
				ygjsmTitle: '',
				bannerList: []
			}
		},
		onLoad() {
			// this.getSigninList()
			let userId = uni.getStorageSync('userId')
			if (userId) {
				this.lListByStatus()
				this.getCategoryList()
			}

			// 超时赔付内容说明
			this.$Request.getT('/app/common/type/805').then(res => {
				if (res.code == 0) {
					this.cspf = res.data.value
				}
			});
			// 预估价内容说明
			this.$Request.getT('/app/common/type/806').then(res => {
				if (res.code == 0) {
					this.ygjsm = res.data.value
				}
			});
			// 超时赔付标题
			this.$Request.getT('/app/common/type/809').then(res => {
				if (res.code == 0) {
					this.cspfTitle = res.data.value
				}
			});
			// 预估价标题
			this.$Request.getT('/app/common/type/810').then(res => {
				if (res.code == 0) {
					this.ygjsmTitle = res.data.value
				}
			});
			// 回收轮播图
			this.$Request.getT('/app/common/type/808').then(res => {
				if (res.code == 0) {
					this.bannerList.push(res.data.value)
				}
			});
		},
		methods: {
			// 查看个人主页前,看是否被拉黑
			selectBlackByUserIdTo(userId) {
				let data = {
					byUserId: userId
				}
				this.$Request.getT('/app/user/selectBlackByUserId', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.navigateTo({
							url: '/subpackage/dynamic/dynamic?userId=' + userId
						})
						console.log(res.code, 'res.code')
					} else {
						uni.showToast({
							title: '您已被拉黑不能查看该用户主页',
							icon: 'none'
						})
					}
				})
			},
			ljhsBtn() {
				if (this.userToken) {
					uni.navigateTo({
						url: '/subpackage/recovery/recovery_category'
					})
				} else {
					this.noLogin()
				}
			},
			// 金刚区
			getCategoryList() {
				this.$Request.getT('/app/banner/selectBannerList?classify=2&type=2').then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.listCategory = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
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
			// 搜索框
			searchInput() {
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.getT('/app/brand/selectByTypeIdByBrandName', {
					brandName: this.keyValue
				}).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						if (res.data) {
							uni.navigateTo({
								url: '/subpackage/recovery/recovery_category?labelId=' + res.data[0].labelId + '&brandName=' +
									this.keyValue
							})
						} else {
							uni.showToast({
								title: '暂无搜索结果',
								icon: 'none'
							})
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// getCategoryList() {
			// 	let data = {
			// 		isRecovery: '1'
			// 	}
			// 	this.$Request.getT('/app/labelType/getLabelTypeList', data).then(res => {
			// 		uni.hideLoading()
			// 		if (res.code == 0) {
			// 			this.listCategory = res.data.records
			// 		} else {
			// 			uni.showToast({
			// 				title: res.msg,
			// 				icon: 'none'
			// 			})
			// 		}
			// 	})
			// },
			// 累计成交评论列表
			lListByStatus() {
				let data = {
					page: this.page,
					limit: 10
				}
				this.$Request.getT('/app/orders/getTbOrdersListByStatus', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						if (res.data.length > 2) {
							this.ljList = res.data.slice(0, 2)
						} else {
							this.ljList = res.data
						}
						console.log(this.ljList, "this.ljList")
						this.total = res.total
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			}

		}
	}
</script>


<style lang="scss" scoped>
	.grid_item_ {
		display: flex;
		width: 90%;
		margin-top: 30rpx;
		flex-wrap: wrap;
		justify-content: space-between;
		// padding-bottom: 20rpx;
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

	::v-deep .u-navbar--fixed {
		z-index: 9 !important;
	}

	.recovery {
		position: relative;

		.back {
			position: absolute;
			z-index: 0;
			width: 100%;
			height: 200rpx;
			background: linear-gradient(#A8E6CF, transparent);
		}

		.content {
			position: relative;
			z-index: 2;
			padding-bottom: 28rpx;

			.search {
				padding: 0 32rpx;
				margin-bottom: 26rpx;
			}

			.grid_5 {
				// @include grid-layout(5, 40rpx, 40rpx);
				display: grid;
				grid-template-columns: repeat(5, 1fr);
				grid-column-gap: 40rpx;
				grid-row-gap: 40rpx;
				// grid-layout($col, $colGap, $rowGap: 0rpx)
				// @include grid-layout(3, 40rpx, 40rpx);
			}

			.flow {
				.step {
					display: flex;
					position: relative;
					height: 50rpx;

					.step_item {
						$item_distance: 150rpx;

						position: absolute;
						min-width: 176rpx;
						height: 50rpx;
						font-size: 24rpx;
						background: #F5F5F5;
						clip-path: polygon(0 0, 159rpx 0, 176rpx 25rpx, 159rpx 50rpx, 0 50rpx, 17rpx 25rpx);

						&:first-child,
						&:last-child {
							min-width: 162rpx;
						}

						&:first-child {
							left: 0;
							clip-path: polygon(0 0, 145rpx 0, 162rpx 25rpx, 145rpx 50rpx, 0 50rpx);
						}

						&:last-child {
							right: 0;
							clip-path: polygon(0 0, 100% 0, 100% 100%, 0 100%, 10% 50%);
						}

						&:nth-child(2) {
							left: $item_distance;
						}

						&:nth-child(3) {
							right: $item_distance;
						}
					}
				}

				image {
					width: 36rpx;
					height: 36rpx;
				}

				::v-deep.u-collapse-item__content__text {
					padding: 0 !important;
					padding-left: 45rpx !important;
					color: #999 !important;
					font-size: 24rpx !important;
				}
			}
		}
	}

	::v-deep.u-cell__title-text {
		font-size: 28rpx !important;
	}

	::v-deep.u-cell__body {
		padding: 0 !important;
		padding-top: 24rpx !important;
	}

	::v-deep.card_header {
		font-size: 28rpx !important;
		padding-top: 24rpx !important;
		height: 60rpx !important;
		padding-left: 24rpx;
	}

	::v-deep.card_content {
		padding-top: 10rpx !important;
	}

	::v-deep.btn {
		margin: 0 auto;
		font-size: 32rpx;
	}
</style>