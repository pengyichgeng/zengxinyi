<template>
	<view class="recovery_category container">
		<v-navbar bg-color="#fff">
			<view slot="left" class="flex">
				<view class="flex alic" @click.stop="deltaBack(1)">
					<u-icon name="arrow-left"></u-icon>
					<text class="f32 c333" style="line-height: 0;margin-right: 18rpx;">极速回收</text>
				</view>
			</view>
			<view class="" slot="center" style="margin-left: 20rpx;width: 300rpx;margin-right: -15%;">
				<u-search :showAction="false" v-model="keyValue" @search="searchInput" @clear="getGoodsListById"></u-search>
			</view>
		</v-navbar>
		<view class="content flex">
			<scroll-view class="bf scroll_tab" :scroll-y="true" :style="[{ height: scrollHeight }]">
				<view class="tab_item flex jc alic f28 c666" :class="[{ active_: current === index }]" :id="`tab_item_${index}`"
					:scroll-into-view="scrollIntoView" :scroll-with-animation="true" v-for="(item, index) in tabList" :key="index"
					@click="handleClick(index,item.labelId)">{{ item.label }}</view>
			</scroll-view>
			<scroll-view class="item_list" :scroll-y="true" :style="'height:'+viewclass+'px'">
				<!-- 热门回收品牌 -->
				<view style="padding: 0 21rpx;" v-if="categoryList&&categoryList.length>0">
					<view>
						<view class="cate_title f30 c000 bold">热门回收品牌</view>
						<v-card width="490rpx">
							<view class="grid_4">
								<view class="item flex-c alic" style="padding-top: 8rpx;" v-for="(category, c_index) in categoryList"
									:key="c_index" @click="getGoodsRecoveryList(category)" v-if="category.isHot == 1">
									<view class="category_cover">
										<u-image :src="category.img" mode="aspectFit" width="66rpx" height="66rpx" radius="4"></u-image>
									</view>
									<text class="f26 c333 nowrap ellipsis2"
										style="margin-top: 5rpx;text-align: center;">{{ category.brandName }}</text>
								</view>
							</view>
						</v-card>
					</view>
				</view>
				<view style="padding: 0 21rpx;margin-top: 50rpx;" v-if="categoryList&&categoryList.length>0">
					<view @click="showPopup = true">
						<view class="cate_title f30 c000 bold">全部品牌</view>
						<v-card width="490rpx">
							<view class="grid_4 ">
								<view class="item flex-c alic " style="padding-top: 8rpx;" v-for="(category, c_index) in categoryList"
									:key="c_index" @click="getGoodsRecoveryList(category)">
									<view class="category_cover">
										<u-image :src="category.img" mode="aspectFit" width="66rpx" height="66rpx" radius="4"></u-image>
									</view>
									<view class="f26 c333 nowrap ellipsis2" style="margin-top: 5rpx;text-align: center;">
										{{ category.brandName }}
									</view>
								</view>
							</view>
						</v-card>
					</view>
				</view>
				<empty v-else :content="emptyText"></empty>
			</scroll-view>
		</view>
		<u-popup mode="right" :show="showPopup" :z-index="zIndex" :overlay-style="{ zIndex: zIndex - 1 }" @close="close">
			<!-- #ifdef MP-WEIXIN -->
			<view class="cate_series" :style="{marginTop:`${iStatusBarHeight}px`}">
			<!-- #endif -->
				<!-- #ifndef MP-WEIXIN -->
				<view class="cate_series">
				<!-- #endif -->
					<scroll-view class="series_scroll" :scroll-y="true" :style="'height:'+viewclass+'px'">
						<view class="searchItem">
							<u-search :showAction="false" v-model="itemValue" @search="recoveryList" style="" @clear="clearValue"
								class="uSearch "></u-search>
						</view>
						<view class="" style="padding-top: 15%;padding-bottom: 150rpx;">
							<view class="row_series active flex alic" v-for="(item, index) in seriesList" :key="index"
								@click="navigate('/subpackage/recovery/evaluate?id='+item.brandId+'&name='+ item.name+'&recoveryId='+item.id+'&labelId='+labelId)"
								v-if="seriesList&&seriesList.length>0">
								<view class="num f28 cfff flex jc slic"
									:class="{ num_f: index === 0, num_s: index === 1, num_t: index === 2 ,morePadding:index >= 99}"
									style="margin-right: 15rpx;">
									<text>{{index +1 }}</text>
								</view>
								<text class="ellipsis c333 ellipsis2" style="font-size: 30rpx;">{{ item.name }}</text>
							</view>
						</view>
					</scroll-view>

				</view>
		</u-popup>
	</view>
</template>
<script>
	export default {
		data() {
			return {
				emptyText: '暂无分类',
				zIndex: 4,
				showPopup: false,
				scrollIntoView: '',
				current: 0,
				tabList: [],
				categoryList: [],
				seriesList: [],
				keyValue: '',
				labelId: '',
				iStatusBarHeight: '',
				filter: {},
				itemValue: '',
				viewclass: null,
				recoveryid: ''
			}
		},
		onLoad(option) {
			if (option.brandName && option.labelId) {
				this.keyValue = option.brandName
				this.searchInput()
			}
			// this.labelId = option.labelId
			this.getLabelList()
			this.iStatusBarHeight = uni.getSystemInfoSync().statusBarHeight + 44;
			this.viewclass = uni.getSystemInfoSync().windowHeight - 44
		},
		methods: {
			deltaBack() {
				uni.navigateBack()
			},
			searchInput() {
				if (!this.keyValue) {
					this.getGoodsListById()
					return;
				}
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.getT('/app/brand/selectByTypeIdByBrandName', {
					brandName: this.keyValue
				}).then(res => {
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
			// 左侧分类
			getLabelList() {
				uni.showLoading({
					title: '加载中...'
				})
				this.$Request.getT('/app/labelType/getLabelTypeList', {
					page: 1,
					limit: 999,
					isRecovery: '1'
				}).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						// 精选推荐tab
						this.tabList = res.data.records
						this.tabList.map((item, index) => {
							if (this.labelId == item.labelId) {
								this.current = index
							}
						})
						if (!this.labelId) {
							this.labelId = res.data.records[0].labelId
						}
						this.getGoodsListById(this.labelId)
						console.log(this.current, "currentcurrentcurrent")
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},

			// 点击分类获取商品列表
			getGoodsListById(id) {
				uni.showLoading({
					title: "加载中..."
				})
				let data = {
					labelId: id || this.tabList[this.current].labelId,
					isRecovery: '1'
				}
				this.$Request.getT('/app/brand/selectByLabelId', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.categoryList = res.data


					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			close() {
				this.showPopup = false
				this.itemValue = ''
			},
			clearValue() {
				this.recoveryList()
			},
			recoveryList() {
				this.showPopup = true
				uni.showLoading({
					title: "加载中..."
				})
				let data = {
					brandId: this.recoveryid,
					name: this.itemValue
				}
				this.$Request.getT('/app/goodsRecovery/getGoodsRecoveryList', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.seriesList = res.data.list
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 获取商品类型规格
			getGoodsRecoveryList(item) {
				this.recoveryid = item.id
				this.showPopup = true
				uni.showLoading({
					title: "加载中..."
				})
				let data = {
					brandId: this.recoveryid,
					name: this.itemValue
				}
				this.$Request.getT('/app/goodsRecovery/getGoodsRecoveryList', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.seriesList = res.data.list
						this.labelId = item.labelId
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
				this.getGoodsListById(labelId)
			},
		},
		computed: {
			scrollHeight() {
				return `calc(100vh - 44px- ${this.iStatusBarHeight}px)`
			}
		},
		onHide() {
			this.close()
		},
		watch: {
			current(newv) {
				setTimeout(() => {
					this.scrollIntoView = `tab_item_${newv}`
				}, 1000);
			}
		},
	}
</script>


<style lang="scss" scoped>
	.morePadding {
		padding: 0 28rpx;
	}

	.uSearch {
		width: 95%;
		margin: auto;
	}

	::v-deep.u-search {
		width: 95% !important;
		margin: auto !important;
	}

	.searchItem {
		position: fixed;
		margin: auto;
		width: 64%;
		z-index: 99;
		background-color: #ffffff;
	}

	.ellipsis2 {
		text-overflow: ellipsis;
		white-space: nowrap;
		overflow: hidden;
		width: 100rpx;
	}

	.ellipsis {
		text-overflow: ellipsis;
		white-space: nowrap;
		overflow: hidden;
		width: 95%;
	}

	.recovery_category {
		position: relative;

		.back {
			z-index: 0;
			position: absolute;
			width: 100%;
			top: 0;
			left: 0;
			height: 357rpx;
			background: linear-gradient(180deg, #FFFBD8 0%, transparent 100%);
		}

		.content {
			position: relative;
			z-index: 1;
			margin-top: 36rpx;
			background: #F5F7FF;

			scroll-view {
				box-sizing: border-box;
			}

			.item_list {
				padding-bottom: 24rpx;

				.cate_title {
					margin-bottom: 26rpx;

					&:not(:first-child) {
						margin-top: 56rpx;
					}
				}
			}

			.scroll_tab {
				width: 220rpx;
				// padding: 20rpx 0;
				border-radius: 0rpx 24rpx 24rpx 0rpx;
				height: 92vh;

				.active_ {
					font-size: 32rpx;
					color: #000000;
					background: #F5F7FF;
				}

				.tab_item {
					height: 123rpx;
					width: 218rpx;
				}
			}

			.grid_4 {
				// @include grid-layout(4, 50rpx, 36rpx);
				display: grid;
				grid-template-columns: repeat(4, 1fr);
				// grid-column-gap: 50rpx;
				grid-row-gap: 36rpx;

				// grid-layout($col, $colGap, $rowGap: 0rpx)
				// @include grid-layout(3, 40rpx, 40rpx);
				.category_cover {
					width: 66rpx;
					height: 66rpx;
				}
			}
		}

		.cate_series {
			width: 480rpx;
			padding-top: 17%;
			height: 100vh;

			.series_scroll {
				// box-sizing: border-box;
				// padding-bottom: 32rpx;
				// height: 95%;
			}

			.row_series {
				padding: 24rpx 0;
				padding-left: 20rpx;
				box-sizing: border-box;
				background-color: #fff;

				.num {
					width: 30rpx;
					height: 30rpx;
					border-radius: 2rpx;
					background: #ccc;

					text {
						position: relative;
						transform: scale(.8);
					}

					&_f {
						background: #FE5127;
					}

					&_s {
						background: #FE9C13;
					}

					&_t {
						background: #FE9C13;
					}
				}
			}
		}
	}
</style>