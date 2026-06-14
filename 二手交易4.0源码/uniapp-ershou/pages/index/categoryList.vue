<template>
	<view class="">
		<!-- <view class="flex alic sb pl32 pr32 pt24 bf" style="padding-bottom: 20rpx;">
			<view style="width:100%;">
				<u-search placeholder="搜索我的商品" :show-action="false" :clearabled="false"
					:inputStyle="{ fontSize: '24rpx' }"></u-search>
			</view>
		</view> -->

		<!-- #ifdef MP-WEIXIN -->
		<view class="" style="margin-top: -10%;">
		<!-- #endif -->
			<!-- #ifndef MP-WEIXIN -->
			<view class="">
			<!-- #endif -->
				<DaDropdownVue2 :dropdownMenu="dropdownMenuList" @confirm="handleConfirm" @close="handleClose"
					class="DaDropdownVue" @open="handleOpen" @showDate="showDateChoose" :cityName="cityName">
				</DaDropdownVue2>
			</view>
			<!-- #ifdef MP-WEIXIN -->
			<view class="goods_container" v-if="goodsList&&goodsList.length > 0" style="margin-top: 90px;">
			<!-- #endif -->
				<!-- #ifndef MP-WEIXIN -->
				<view class="goods_container" v-if="goodsList&&goodsList.length > 0" style="margin-top: 50px;">
				<!-- #endif -->
					<view class="goods" v-for="(detail,index) in goodsList" :key="index"
						@click="navigate('/subpackage/goodDetail/goodDetail?goodId='+detail.goodId)">
						<view class="shopImage">
							<image :src="detail.coverImg" mode="aspectFill" style="width: 100%;height: 100%;border-radius: 16rpx;"
								v-if="detail.coverImg"></image>
							<view v-else-if="detail.videos&&detail.videos!=null&&detail.videoShow == false"
								@click.stop="childShowVideo($event,detail)" style="border-radius: 12rpx;width: 100%;height: 100%;">
								<image src="/static/images/sp.png" mode="" style="border-radius: 12rpx;width: 100%;height: 100%;">
								</image>
							</view>
							<view v-if="detail.videos&&detail.videos!=null&&detail.videoShow == true"
								style="border-radius: 12rpx;width: 100%;height: 100%;">
								<video id="myVideo" :src="detail.videos.split(',')[0]" controls
									style="border-radius: 12rpx;width: 100%;height: 100%;"></video>
							</view>
						</view>
						<view class="goods_description">
							<view class="goods_description_title flex" style="margin-bottom: 8rpx;">
								<view class="is_free" v-if="detail.isFreeMail == 0">包邮</view>
								<view class="text ellipsis bold">{{ detail.goodTitle ||''}}</view>
							</view>
							<view class="goods_description_tags flex text-cut" style="flex-wrap: nowrap;margin-bottom: 8rpx;">
								<view class="tag nowrap">{{detail.brandName||''}}</view>
								<view class="tag nowrap">{{ detail.degreeName ||''}}</view>
							</view>
							<view class="goods_description_price_row flex sb alic" style="margin-bottom: 8rpx;">
								<view class="price">
									<text style="font-size: 30rpx;"
										v-if="detail.goodPrice">￥</text>{{ detail.goodPrice?detail.goodPrice:'面议' }}
								</view>
								<text class="inclination">{{ detail.needCount ||'0'}}人想要</text>
							</view>
							<view class="goods_description_seller flex alic">
								<u-image class="avatar" :lazy-load="true" width="40rpx" height="40rpx" shape="circle"
									:src="detail.avatar||'../../static/logo.png'"></u-image>
								<text class="nickName">{{ detail.city?detail.city:detail.userName }}</text>
							</view>
						</view>
					</view>
				</view>
				<empty v-if="goodsList.length == 0" :height="emptyHeigth"></empty>
				<u-calendar :show="show" :mode="mode" @confirm="confirm" :closeOnClickOverlay="true" @close="calendarShow"
					:disabled-before-today="false" :defaultDate="calendar.defaultDate" :maxDate="calendar.maxDate"
					:minDate="calendar.minDate" :monthNum="calendar.monthNum"></u-calendar>
				<liuCustomizeSel ref="scroll" @change='chooseSuccess' @resultBtn="resultBtn"></liuCustomizeSel>
			</view>
		</view>
</template>


<script>
	import empty from '@/components/empty.vue';
	import DaDropdownVue2 from '@/components/da-dropdown-vue2/index.vue';
	import liuCustomizeSel from '@/components/liu-customize-sel/components/liu-customize-sel/liu-customize-sel.vue';
	export default {
		components: {
			empty,
			DaDropdownVue2,
			liuCustomizeSel
		},
		data() {
			return {
				show: false,
				type: 1,
				mode: 'range',
				current: 0,
				page: 1,
				goodsList: [],
				commitotal: 0,
				userToken: uni.getStorageSync('token'),
				labelId: '',
				brandId: '',
				emptyHeigth: '90vh',
				cityName: '地区',
				dropdownMenuList: [{
						title: '综合',
						type: 'cell',
						prop: 'god1',
						showAll: true,
						showIcon: true,
						value: '1', // 默认内容2
						options: [{
								label: '最近活跃',
								value: '1',
							},
							{
								label: '离我最近',
								value: '2'
							},
							{
								label: '信用排序',
								value: '3'
							}
						],
					}, {
						title: '发布时间',
						type: 'daterange',
						prop: 'god1',
						showAll: true,
						showIcon: true,
						value: '2', // 默认内容2
					},
					{
						title: '价格',
						type: 'sort',
						prop: 'god3',
						value: 'asc', // 默认升序
					},
					{
						title: '地区',
						type: ' cell',
						prop: 'god6',
						// 默认选中 2022-01-01到2022-02-01
						value: {
							start: '2022-01-01',
							end: '2022-02-01'
						},
					},
				],
				pageType: '',
				dateEnd: '', //结束日期
				dateStart: '', //开始日期
				subSearchType: '',
				lat: '',
				lng: '',
				token: uni.getStorageSync('token'),
				regionalDetails: '',
				searchType: '',
				timeRange: '',
				priceOrder: '',
				calendar: {
					minDate: '',
					maxDate: '',
					defaultDate: '',
					monthNum: 13,
				},
				province: '', // 省
				city: '', //市
				district: '' //区
			}
		},
		onLoad(options) {
			let that = this;
			if (options.pageType == 0) { //options.typeId || options.brandId
				this.pageType = options.pageType
				this.typeId = options.typeId
				this.brandId = options.brandId
				console.log(this.typeId, "typeId")
				uni.setNavigationBarTitle({
					title: options.typeName
				})
				this.getGoodsList()
			} else if (options.pageType == 2) {
				this.pageType = options.pageType
				uni.setNavigationBarTitle({
					title: '附近捡漏'
				})
				this.jlList()
			} else { //options.labelId && options.labelName
				this.pageType = options.pageType
				this.labelId = options.labelId
				console.log(this.labelId, "labelId")
				uni.setNavigationBarTitle({
					title: options.labelName
				})
				this.getGoodsListByLabel()
			}
			this.chooseTimed()
		},
		onShow() {
			uni.$once('showDateChoose', data => {
				this.show = data
			})
		},
		onPullDownRefresh() {
			this.page = 1
			if (this.goodsList.length > 0) {
				if (this.pageType == 0) {
					this.getGoodsList()
				} else if (this.pageType == 1) {
					this.getGoodsListByLabel()
				} else if (this.pageType == 2) {
					this.jlList()
				}
			}
		},
		onReachBottom() {
			if (this.page < this.commitotal) {
				this.page += 1
				if (this.goodsList.length > 0) {
					if (this.pageType == 0) {
						this.getGoodsList()
					} else if (this.pageType == 1) {
						this.getGoodsListByLabel()
					} else if (this.pageType == 2) {
						this.jlList()
					}
				}
			}
		},
		methods: {
			getLocation() {
				let that = this;
				uni.getLocation({
					type: 'gcj02', //wgs84  gcj02
					success: function(res) {
						console.log(res, '99999999')
						that.lat = res.latitude
						that.lng = res.longitude
						that.regionalDetails = res.name ? res.name : ''
						if (that.pageType == 0) {
							that.getGoodsList()
						} else if (that.pageType == 1) {
							that.getGoodsListByLabel()
						} else if (that.pageType == 2) {
							that.jlList()
						}
					},
					fail: function(ret) {
						console.log('获取地址失败', ret)
					},
					complete: function(ree) {
						console.log('获取地址失败==', ree)
					}
				})
			},
			resultBtn() {
				this.cityName = '地区'
			},
			chooseTimed() {
				let date = new Date();
				let year = date.getFullYear();
				let month = date.getMonth() + 1;
				let day = date.getDate();
				if (month <= 9) {
					month = '0' + month;
				}
				if (day <= 9) {
					day = '0' + day;
				}
				let minyear = year - 1;
				this.calendar.minDate = minyear + '-' + month + '-' + day;
				this.calendar.maxDate = year + '-' + month + '-' + day;
				this.calendar.defaultDate = year + '-' + month + '-' + day;
			},
			calendarShow() {
				this.show = false
			},
			confirm(e) {
				console.log(e);
				this.dateEnd = e[e.length - 1]
				this.dateStart = e[0]
				this.show = false
				uni.$emit('dateValue', {
					dateEnd: e[e.length - 1],
					dateStart: e[0]
				})
			},
			childShowVideo(event, detail) {
				// 原生方法阻止事件冒泡
				event.stopPropagation();
				detail.videoShow = true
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
			handleConfirm(v, selectedValue, searchType, datetag) {
				if (uni.getStorageSync('token')) {
					let data = {};
					if (searchType == 0) {
						this.searchType = 1
						this.subSearchType = v.god1
						this.getLocation()
						console.log(this.pageType, "this.pageType")
					} else if (searchType == 1) {
						this.searchType = 2
						this.timeRange = datetag
						uni.setStorageSync('datetag', datetag)
						if (this.pageType == 0) {
							this.getGoodsList()
						} else if (this.pageType == 1) {
							this.getGoodsListByLabel()
						} else if (this.pageType == 2) {
							this.jlList()
						}
					} else if (searchType == 2) {
						this.searchType = 3
						this.priceOrder = v.god3 == "asc" ? '1' : (v.god3 == "desc" ? '2' : '')
						if (this.pageType == 0) {
							this.getGoodsList()
						} else if (this.pageType == 1) {
							this.getGoodsListByLabel()
						} else if (this.pageType == 2) {
							this.jlList()
						}
					}
					this.goodsList = []
					this.page = 1

					console.log('handleConfirm ==>', v, selectedValue, searchType, datetag)
				} else {
					this.noLogin()
				}
			},
			handleClose(v, callbackMenuList) {
				if (v == 3) {
					this.openAddress()
				}
				console.log('handleClose ==>', v, )
			},
			openAddress() {
				this.$refs.scroll.open()
			},
			handleOpen(v) {
				if (v == 3) {
					this.openAddress()
				}
				console.log('handleOpen ==>', v)
			},
			//地址选择成功
			chooseSuccess(e) {
				let data = e.value
				this.province = data[0] ? data[0].label : '' // 省
				this.city = data[1] ? data[1].label : '' //市
				this.district = data[2] ? data[2].label : '' //区
				this.searchType = 4
				this.cityName = e.value[0].label
				if (this.pageType == 0) {
					this.getGoodsList()
				} else if (this.pageType == 1) {
					this.getGoodsListByLabel()
				} else if (this.pageType == 2) {
					this.jlList()
				}
				console.log('所选择的地址信息:', e)
			},
			bindmap() {
				var that = this
				uni.chooseLocation({
					success: function(res) {
						console.log('位置名称：' + res.name);
						console.log('详细地址：' + res.address);
						console.log('纬度：' + res.latitude);
						console.log('经度：' + res.longitude);
						that.latitude = res.latitude
						that.longitude = res.longitude
						that.regionalDetails = res.name ? res.name : ''
						uni.setStorageSync('searchType', 4)
						that.goodsList = []
						if (that.pageType == 0) {
							that.getGoodsList()
						} else if (that.pageType == 1) {
							that.getGoodsListByLabel()
						} else if (that.pageType == 2) {
							that.jlList()
						}
					}
				})
			},
			// 附近捡漏列表
			jlList() {
				// uni.showLoading({
				// 	title: "加载中..."
				// })
				let data = {
					page: this.page,
					limit: 10,
				}
				data.searchType = uni.getStorageSync('searchType') ? uni.getStorageSync('searchType') : this.searchType
				data.subSearchType = this.subSearchType
				if (this.subSearchType == 2) {
					data.longitude = this.lng ? this.lng : ''
					data.latitude = this.lat ? this.lat : ''
				}
				data.timeRange = uni.getStorageSync('datetag') ? uni.getStorageSync('datetag') : ''
				if (uni.getStorageSync('datetag')) {
					data.startDate = ''
					data.endDate = ''
				} else {
					data.startDate = this.dateStart ? this.dateStart : ''
					data.endDate = this.dateEnd ? this.dateEnd : ''
				}
				data.province = this.province // 省
				data.city = this.city //市
				data.district = this.district //区
				data.priceOrder = this.priceOrder ? this.priceOrder : ''
				data.regionalDetails = this.regionalDetails
				this.$Request.getT('/app/goods/getGoodsListByPrice', data).then(res => {
					if (res.code == 0) {
						res.data.records.map(item => {
							let videoShow;
							item.videoShow = false
						})
						if (this.page == 1) {
							this.goodsList = res.data.records
						} else {
							this.goodsList = [...this.goodsList, ...res.data.records]
						}
						this.commitotal = res.data.total
						console.log(this.goodsList, "22222222222")
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					uni.removeStorageSync('datetag')
					uni.removeStorageSync('searchType')
				})
			},
			// 商品列表
			getGoodsList() {
				// uni.showLoading({
				// 	title: "加载中..."
				// })
				let data;
				if (this.brandId) {
					data = {
						page: this.page,
						limit: 10,
						brandId: this.brandId,
						userId: uni.getStorageSync('userId')
					}
				} else {
					data = {
						page: this.page,
						limit: 10,
						typeId: this.typeId,
						userId: uni.getStorageSync('userId')
					}
				}
				data.searchType = uni.getStorageSync('searchType') ? uni.getStorageSync('searchType') : this.searchType
				data.subSearchType = this.subSearchType
				if (this.subSearchType == 2) {
					data.longitude = this.lng ? this.lng : ''
					data.latitude = this.lat ? this.lat : ''
				}
				data.province = this.province // 省
				data.city = this.city //市
				data.district = this.district //区
				data.timeRange = uni.getStorageSync('datetag') ? uni.getStorageSync('datetag') : ''
				if (uni.getStorageSync('datetag')) {
					data.startDate = ''
					data.endDate = ''
				} else {
					data.startDate = this.dateStart ? this.dateStart : ''
					data.endDate = this.dateEnd ? this.dateEnd : ''
				}
				data.priceOrder = this.priceOrder ? this.priceOrder : ''
				data.regionalDetails = this.regionalDetails
				this.$Request.getT('/app/goods/getGoodsList', data).then(res => {
					// uni.hideLoading()
					if (res.code == 0) {
						res.data.records.map(item => {
							let videoShow;
							item.videoShow = false
						})
						if (this.page == 1) {
							this.goodsList = res.data.records
						} else {
							this.goodsList = [...this.goodsList, ...res.data.records]
						}
						this.commitotal = res.data.total
						console.log(this.goodsList, "22222222222")
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					uni.removeStorageSync('datetag')
					uni.removeStorageSync('searchType')
				})
			},
			// 从首页点击分类进入的商品列表
			getGoodsListByLabel() {
				let data = {
					page: this.page,
					limit: 10,
					labelId: this.labelId
				}
				data.searchType = uni.getStorageSync('searchType') ? uni.getStorageSync('searchType') : this.searchType
				data.subSearchType = this.subSearchType
				if (this.subSearchType == 2) {
					data.longitude = this.lng ? this.lng : ''
					data.latitude = this.lat ? this.lat : ''
				}
				data.province = this.province // 省
				data.city = this.city //市
				data.district = this.district //区
				data.timeRange = uni.getStorageSync('datetag') ? uni.getStorageSync('datetag') : ''
				if (uni.getStorageSync('datetag')) {
					data.startDate = ''
					data.endDate = ''
				} else {
					data.startDate = this.dateStart ? this.dateStart : ''
					data.endDate = this.dateEnd ? this.dateEnd : ''
				}
				data.priceOrder = this.priceOrder ? this.priceOrder : ''
				data.regionalDetails = this.regionalDetails
				this.$Request.getT('/app/goods/getGoodsListByLabel', data).then(res => {
					// uni.hideLoading()
					if (res.code == 0) {
						res.data.records.map(item => {
							let videoShow;
							item.videoShow = false
						})
						if (this.page == 1) {
							this.goodsList = res.data.records
						} else {
							this.goodsList = [...this.goodsList, ...res.data.records]
						}
						this.commitotal = res.data.total
						console.log(this.goodsList, "22222222222")
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					uni.removeStorageSync('datetag')
					uni.removeStorageSync('searchType')
				})
			},

		},
		onUnload() {
			uni.removeStorageSync('selectedDatetag')
			uni.removeStorageSync('dateValue')
		}
	}
</script>


<style lang="scss" scoped>
	page {
		background-color: #F5F7FF;
	}

	/* #ifdef H5 */
	::v-deep .da-dropdown {
		top: 84rpx;
		// padding: 0 30rpx;
	}

	/* #endif */
	/* #ifdef APP */
	::v-deep .da-dropdown {
		top: 0% !important;
		// padding: 0 30rpx;
	}

	/* #endif */
	/* #ifdef MP-WEIXIN */
	::v-deep .da-dropdown-footer--confirm {
		background-color: #27AE60 !important;
		border-color: #27AE60 !important;
		color: #000;
	}

	/* #endif */
	/* #ifdef MP-WEIXIN */
	::v-deep .da-dropdown {
		top: 0% !important;
		// padding: 0 30rpx;
	}

	::v-deep .da-dropdown-cell-item {
		border: none !important;
	}

	::v-deep .da-dropdown-menu {
		box-shadow: none !important;
	}

	/* #endif */

	::v-deep .da-dropdown-cell-item--check::after {
		font-size: 40rpx;
	}

	::v-deep .da-dropdown-menu-item:first-child {
		margin-left: -7%;
		padding-left: 30rpx;
	}

	::v-deep .da-dropdown-menu-item:last-child {
		margin-right: -7%;
		padding-right: 30rpx;
	}

	::v-deep .da-dropdown-cell-item {
		border: none;
	}

	::v-deep .da-dropdown-content.is-visible {
		border-radius: 0 0 30rpx 30rpx;
	}

	::v-deep .da-dropdown-footer--confirm {
		background-color: #27AE60;
		border-color: #27AE60;
		color: #000;
	}

	::v-deep .da-dropdown-menu {
		box-shadow: none;
	}

	::v-deep .uni-video-cover {
		z-index: 0;
	}

	::v-deep .uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	.shopImage {
		width: 100%;
		height: 300rpx;
		border-radius: 8rpx;
	}

	.goods {
		// width: 331rpx;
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

	.goods_container {
		width: calc(100% - 30rpx);
		margin: auto;
		display: flex;
		justify-content: space-between;
		flex-wrap: wrap;
		margin-top: 20rpx;
	}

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

	.my_exchange {
		background: #F5F5F5;
	}

	.inactive {
		margin-right: 30rpx;
	}

	.active {
		margin-right: 30rpx;
	}

	::v-deep .u-cell__body {
		padding: 0 !important;
	}

	.type_1 {
		::v-deep .u-tabs__wrapper__nav__item {
			padding-left: 60rpx;
			padding-right: 60rpx;
		}
	}
</style>