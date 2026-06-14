<template>
	<view class="category container">
		<u-navbar bg-color="transparent" :safeAreaInsetTop="false">
			<view slot="left" class="flex " style="margin-top: 40rpx;" :style="[{ marginTop: `${iStatusBarHeight}px` }]">
				<u-icon name="arrow-left" @click="deltaBack(1)"></u-icon>
				<u-search v-model="keyword" :showAction="false" bg-color="#fff" @search="searchTypeName"
					@clear="getGoodsListById"></u-search>
			</view>
		</u-navbar>
		<!-- <view class="back"></view> -->
		<!-- #ifdef MP-WEIXIN -->
		<view class="placeholder" :style="[{ height: `${iStatusBarHeight + 20}px` }]"></view>
		<!-- #endif -->
		<!-- #ifndef MP-WEIXIN -->
		<view class="placeholder" :style="[{ height: placeholderHeihgt }]"></view>
		<!-- #endif -->
		<view class="content flex">
			<!-- #ifdef MP-WEIXIN -->
			<scroll-view class="bf scroll_tab" :scroll-y="true"
				:style="[{ height: `calc(100vh + 37px - ${placeholderHeihgt})`, width: '220rpx' }]">
			<!-- #endif -->
				<!-- #ifndef MP-WEIXIN -->
				<scroll-view class="bf scroll_tab" :scroll-y="true"
					:style="[{ height: `calc(100vh + 2rpx - ${placeholderHeihgt})`, width: '220rpx' }]">
				<!-- #endif -->
					<view class="tab_item flex jc alic f28 c666" :class="[{ active_: current === index }]"
						:id="`tab_item_${index}`" :scroll-into-view="scrollIntoView" :scroll-with-animation="true"
						v-for="(item, index) in tabList" :key="index" @click="handleClick(index,item.labelId)">{{ item.label }}
					</view>
				</scroll-view>
				<!-- #ifdef MP-WEIXIN -->
				<scroll-view class="item_list" :scroll-y="true"
					:style="[{ height: `calc(100vh + 37px - ${placeholderHeihgt})` }]">
				<!-- #endif -->
					<!-- #ifndef MP-WEIXIN -->
					<scroll-view class="item_list" :scroll-y="true"
						:style="[{ height: `calc(100vh + 2rpx - ${placeholderHeihgt})` }]">
					<!-- #endif -->
						<view style="padding: 0 21rpx;" v-if="categoryList&&categoryList.length >0">
							<v-card :title="category.typeName" width="490rpx" v-for="(category, c_index) in categoryList"
								:key="c_index">
								<view class="grid_3">
									<view class="item flex-c alic" v-if="category.brands" v-for="(item, index) in category.brands"
										:key="index"
										@click="navigate('/pages/index/categoryList?brandId='+item.id+'&typeName='+item.brandName+'&pageType=0')">
										<view class="category_cover">
											<u-image :src="item.img" mode="" width="80rpx" height="80rpx"></u-image>
										</view>
										<text class="f26 c666 nowrap" style="margin-top: 5rpx;">{{ item.brandName ||''}}</text>
									</view>
									<view class="item flex-c alic" v-for="(item, index) in category.goodsTypeList" :key="index"
										v-if="category.goodsTypeList"
										@click="navigate('/pages/index/categoryList?typeId='+item.typeId+'&typeName='+item.typeName+'&pageType=0')">
										<view class="category_cover">
											<u-image :src="item.typeImg" mode="" width="80rpx" height="80rpx"></u-image>
										</view>
										<text class="f26 c666 nowrap" style="margin-top: 5rpx;">{{ item.typeName ||''}}</text>
									</view>
								</view>
							</v-card>
						</view>
						<empty v-else></empty>
					</scroll-view>
		</view>
	</view>
</template>


<script>
	import icons from '@/subpackage/recovery/importIcon'
	export default {
		data() {
			return {
				emptyHeigth: '92vh',
				scrollIntoView: '',
				current: 0,
				tabList: [],
				categoryList: [],
				labelId: '',
				keyword: '', //搜索
				iStatusBarHeight: '',
				opacity: 0
			}
		},
		computed: {
			placeholderHeihgt() {
				return `calc(44px - 10px  + ${this.iStatusBarHeight}px)`
			}
		},
		onPageScroll(e) {
			if (e.scrollTop <= 44) {
				this.opacity = e.scrollTop / 44 * 1
			} else if (e.scrollTop > 44) {
				this.opacity = 1
			}
		},
		methods: {
			deltaBack() {
				uni.navigateBack()
			},
			// 左侧分类
			getLabelList() {
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.getT('/app/labelType/getLabelTypeList', {
					page: 1,
					limit: 999
				}).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.tabList = res.data.records
						this.tabList.map((item, index) => {
							if (this.labelId == item.labelId) {
								this.current = index
							}
						})
						this.labelId = res.data.records[0].labelId
						this.getGoodsListById()
						console.log(this.current, "currentcurrentcurrent")
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 搜索框
			searchTypeName() {
				uni.showLoading({
					title: "加载中..."
				})
				let data = {
					typeName: this.keyword
				}
				this.$Request.getT('/app/goodsType/getAppGoodsTypeListByName', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.categoryList = res.data
						if (this.tabList) {
							this.tabList.map((item, index) => {
								if (res.data[0].labelId == item.labelId) {
									this.current = index
								}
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
			// 点击分类获取商品列表
			getGoodsListById() {
				uni.showLoading({
					title: "加载中..."
				})
				let data = {
					labelId: this.labelId
				}
				this.$Request.getT('/app/goodsType/getAppGoodsTypeList', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.categoryList = res.data
						if (this.tabList && res.data.length > 0) {
							this.tabList.map((item, index) => {
								if (res.data[0].labelId == item.labelId) {
									this.current = index
								}
							})
						}
						console.log(res.data, "22222222222")
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			handleClick(index, labelId) {
				this.current = index
				this.labelId = labelId
				this.getGoodsListById()
			},
		},
		watch: {
			current(newv) {
				setTimeout(() => {
					this.scrollIntoView = `tab_item_${newv}`
				}, 1000);
			}
		},
		onLoad(option) {
			console.log(option, "labelId")
			this.labelId = option.labelId
			this.getLabelList()
			this.iStatusBarHeight = uni.getSystemInfoSync().statusBarHeight + 44;
		}
	}
</script>


<style lang="scss" scoped>
	page {
		background: #F5F7FF;
	}

	::v-deep .u-navbar--fixed {
		z-index: 22 !important;
	}

	::v-deep.card_header {
		font-size: 28rpx !important;
	}

	::v-deep .centre image {
		height: 380rpx !important;
	}

	::v-deep.u-navbar--fixed {
		z-index: 0;
		position: absolute;
		width: 100%;
		top: 0;
		left: 0;
		height: 150rpx;
		/* #ifdef MP-WEIXIN */
		height: 200rpx;
		/* #endif */
		/* #ifdef APP */
		height: 220rpx;
		/* #endif */
		background: #FFFBD8;
	}

	.category {
		position: relative;

		.back {
			z-index: 0;
			position: absolute;
			width: 100%;
			top: 0;
			left: 0;
			height: 150rpx;
			/* #ifdef MP-WEIXIN */
			height: 200rpx;
			/* #endif */
			/* #ifdef APP */
			height: 220rpx;
			/* #endif */
			// background: linear-gradient(180deg, #FFFBD8 0%, transparent 100%);
			background: #FFFBD8;
		}

		.content {
			position: relative;
			z-index: 2;
			background-color: #F5F7FF;

			scroll-view {
				box-sizing: border-box;
			}

			.item_list {
				// padding-bottom: 24rpx;
			}

			.scroll_tab {
				// padding: 20rpx 0;
				// border-radius: 0rpx 24rpx 24rpx 0rpx;

				.active_ {
					// @extend .f32, .c000;
					font-size: 32rpx;
					color: #000000;
					background: #F5F7FF;
					font-weight: bold;
				}

				.tab_item {
					height: 123rpx;
					width: 218rpx;
				}
			}

			.grid_3 {
				display: grid;
				grid-template-columns: repeat(3, 1fr);
				grid-column-gap: 40rpx;
				grid-row-gap: 40rpx;
				// grid-layout($col, $colGap, $rowGap: 0rpx)
				// @include grid-layout(3, 40rpx, 40rpx);

				.category_cover {
					width: 80rpx;
					height: 80rpx;
				}
			}
		}
	}
</style>