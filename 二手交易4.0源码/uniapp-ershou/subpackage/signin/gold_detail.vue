<template>
	<view class="gold_detail container">
		<v-navbar back-text="金币明细" bg-color="#FFFAD4"></v-navbar>
		<view class="back"></view>
		<!-- #ifdef MP-WEIXIN -->
		<view class="content pt64 back" style="position: absolute;z-index: 1;top: 11%;">
		<!-- #endif -->
			<!-- #ifndef MP-WEIXIN -->
			<view class="content pt64 back" style="position: absolute;z-index: 1;top: 5%;">
			<!-- #endif -->
				<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/fe99f6543a68147d7c5756f377a4c8cb.png"
					style="position: absolute;z-index: 0;top: 0;right: 60rpx;top: 84rpx;width: 240rpx;height: 156rpx;"
					mode="scaleToFill" />
			</view>
			<!-- #ifdef MP-WEIXIN -->
			<view style="position: absolute;z-index: 1;top: 15%;left: 4%;">
			<!-- #endif -->
				<!-- #ifndef MP-WEIXIN -->
				<view style="position: absolute;z-index: 1;top: 9%;left: 4%;">
				<!-- #endif -->
					<view class="flex alic pl32 mb10">
						<text>我的金币</text>
						<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/14/d30db1f71e67f46944698b35bd462117.png"
							style="width: 52rpx;height: 40rpx;" mode="scaleToFill" />
					</view>
					<view class="pl32 mb42 f66 bold" style="color:#282829;">{{goldCount||'0'}}</view>
					<v-card>
						<u-cell-group :border="false">
							<u-cell :border="false" :label="item.createTime" v-for="(item, index) in detailList" :key="index">
								<text slot="title" class="f30 c333 bold">{{ item.remark }}</text>
								<text slot="value" class="f36 bold" style="color:#FF2E2E;">{{ item.goldCoins }}</text>
							</u-cell>
						</u-cell-group>
					</v-card>
					<empty v-if="detailList.length ==0"></empty>
				</view>
			</view>
</template>


<script>
	export default {
		data() {
			return {
				page: 1,
				detailList: [],
				commitotal: 0,
				goldCount: uni.getStorageSync('goldCount'),
				// emptyH: '50vh',
				// emptyT: '200rpx',
			}
		},
		onLoad() {
			this.getFanList()
		},
		onPullDownRefresh() {
			this.page = 1
			this.getFanList()
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				this.getFanList()
			}
		},
		methods: {
			getFanList() {
				uni.showLoading({
					title: '加载中...'
				})
				let data = {
					pageNum: this.page,
					pageSize: 11,
					userId: uni.getStorageSync('userId')
				}
				this.$Request.postT('/app/tbSignIn/getListByRecords', data).then(
					res => {
						uni.hideLoading()
						if (res.code == 0) {
							if (this.page == 1) {
								this.detailList = res.data.list
							} else {
								this.detailList = [...this.detailList, ...res.data.list]
							}
							this.commitotal = res.data.pages
							console.log(this.detailList, ":this.detailList")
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
	::v-deep.u-cell__body {
		padding-left: 0 !important;
		padding-right: 0 !important;
	}

	::v-deep.u-navbar--fixed {
		z-index: 2;
		// position: absolute;
		// width: 100%;
		// top: 0;
		// left: 0;
		// height: 357rpx;
		// background: linear-gradient(180deg, #FFFBD8 0%, transparent 100%);
	}

	.gold_detail {
		position: relative;
		background: #F5F5F5;

		.back {
			position: absolute;
			top: 0;
			left: 0;
			width: 100%;
			height: 500rpx;
			background: linear-gradient(0deg, transparent 0%, #FFFAD4 100%);
			z-index: 1;
		}

		.content {
			position: relative;
			z-index: 2;
		}
	}
</style>