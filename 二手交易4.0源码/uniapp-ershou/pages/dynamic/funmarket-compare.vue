<template>
	<view class="container">
		<v-navbar back-text="比价中心" bg-color="#fff"></v-navbar>

		<view class="compare_content">
			<!-- 品类筛选按钮 -->
			<view class="filter_btns flex" v-if="categoryList.length > 0">
				<view class="filter_btn" :class="{ active: currentCategory === '' }" @click="filterCategory('')">
					<text class="f24">全部</text>
				</view>
				<view class="filter_btn" v-for="(cat, idx) in categoryList" :key="idx"
					:class="{ active: currentCategory === cat.id }" @click="filterCategory(cat.id)">
					<text class="f24">{{ cat.name }}</text>
				</view>
			</view>

			<!-- 比价列表 -->
			<view class="compare_list" v-if="compareList.length > 0">
				<view class="compare_item" v-for="(item, index) in filteredList" :key="index">
					<view class="compare_header flex sb alic">
						<text class="f28 bold c333">{{ item.categoryName || item.productName || '商品' }}</text>
						<text class="f22 c999" v-if="item.collectTime">{{ formatCollectTime(item.collectTime) }}</text>
					</view>
					<view class="price_row flex">
						<view class="price_cell" v-for="(store, sIdx) in item.stores" :key="sIdx"
							:class="{ lowest: store.isLowest }">
							<text class="f22 c666 mb8">{{ store.storeName || '' }}</text>
							<text class="price_value" :class="{ lowest_price: store.isLowest }">¥{{ store.price }}</text>
						</view>
					</view>
				</view>
			</view>

			<!-- 空状态 -->
			<view class="empty_state flex-c alic jc" v-if="compareList.length === 0">
				<u-icon name="data" color="#ccc" size="80"></u-icon>
				<text class="f28 c999 mt24">暂无比价数据</text>
				<text class="f26 c999 mt10">快来参与寻宝吧</text>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				compareList: [],
				categoryList: [],
				currentCategory: ''
			}
		},
		computed: {
			filteredList() {
				if (!this.currentCategory) return this.compareList
				return this.compareList.filter(item => item.categoryId === this.currentCategory || item.category === this.currentCategory)
			}
		},
		onLoad() {
			this.getPriceCompare()
		},
		methods: {
			getPriceCompare() {
				uni.showLoading({ title: '加载中...' })
				this.$Request.getT('/app/funMarket/getPriceCompare').then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.compareList = res.data.records || res.data || []
						// 提取品类
						let catMap = {}
						this.compareList.forEach(item => {
							let catId = item.categoryId || item.category
							let catName = item.categoryName || item.category
							if (catId && !catMap[catId]) {
								catMap[catId] = { id: catId, name: catName || catId }
							}
						})
						this.categoryList = Object.values(catMap)
						// 处理stores数据，标注最低价
						this.compareList.forEach(item => {
							if (item.stores && item.stores.length > 0) {
								let minPrice = Math.min(...item.stores.map(s => Number(s.price) || 0))
								item.stores.forEach(s => {
									s.isLowest = (Number(s.price) || 0) === minPrice && minPrice > 0
								})
							}
						})
					} else {
						uni.showToast({ title: res.msg, icon: 'none' })
					}
				}).catch(() => {
					uni.hideLoading()
				})
			},
			filterCategory(id) {
				this.currentCategory = id
			},
			formatCollectTime(time) {
				if (!time) return ''
				let d = new Date(time.replace(/-/g, '/'))
				let now = new Date()
				let diff = Math.floor((now - d) / (1000 * 60 * 60 * 24))
				if (diff === 0) return '今天采集'
				if (diff === 1) return '1天前采集'
				return diff + '天前采集'
			}
		}
	}
</script>

<style lang="scss" scoped>
	.container {
		background: #f5f5f5;
		min-height: 100vh;
	}

	.compare_content {
		padding: 24rpx;
	}

	.filter_btns {
		flex-wrap: wrap;
		margin-bottom: 20rpx;
	}

	.filter_btn {
		padding: 12rpx 28rpx;
		background: #fff;
		border-radius: 30rpx;
		margin-right: 16rpx;
		margin-bottom: 12rpx;
		border: 2rpx solid #eee;
		color: #666;

		&.active {
			background: #27AE60;
			border-color: #27AE60;
			color: #fff;
		}
	}

	.compare_list {
	}

	.compare_item {
		background: #fff;
		border-radius: 16rpx;
		padding: 24rpx;
		margin-bottom: 16rpx;
	}

	.compare_header {
		margin-bottom: 20rpx;
		padding-bottom: 16rpx;
		border-bottom: 1rpx solid #f0f0f0;
	}

	.price_row {
		overflow-x: auto;
	}

	.price_cell {
		flex-shrink: 0;
		width: 160rpx;
		text-align: center;
		padding: 12rpx 8rpx;
		background: #F8F8F8;
		border-radius: 12rpx;
		margin-right: 12rpx;

		&.lowest {
			background: #E8F8F0;
			border: 2rpx solid #27AE60;
		}
	}

	.price_value {
		font-size: 30rpx;
		font-weight: bold;
		color: #333;
		display: block;

		&.lowest_price {
			color: #27AE60;
			font-size: 32rpx;
		}
	}

	.empty_state {
		padding-top: 200rpx;
	}
</style>
