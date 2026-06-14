<template>
	<view class="content">
		<view class="box">
			<view class="search-box">
				<u-search style="width: 100%;" placeholder="输入商品标题" :focus="true" v-model="keyword" :show-action="true"
					:animation="true" shape="square" bg-color="#F7F7F7" color="#1A1A1A" action-text="搜索"
					@search="getGoodsListById(false)"></u-search>
			</view>
			<DaDropdownVue2 :cityName="cityName" :dropdownMenu="dropdownMenuList" @confirm="handleConfirm"
				@close="handleClose" @open="handleOpen" @showDate="showDateChoose">
			</DaDropdownVue2>
		</view>
		<!-- #ifdef MP-WEIXIN -->
		<view style="position: relative;top: 85px;left: 0;right: 0;z-index:1;" v-if="type == 0&&goodsList.length > 0">
		<!-- #endif -->
			<!-- #ifndef MP-WEIXIN -->
			<view style="position: relative;top: 85px;left: 0;right: 0;z-index:1;" v-if="type == 0&&goodsList.length > 0">
			<!-- #endif -->
				<view class="goods_container">
					<view class="goods" v-for="(detail,index) in goodsList" :key="index"
						@click="navigate('/subpackage/goodDetail/goodDetail?goodId='+detail.goodId)">
						<view class="shopImage">
							<!-- 	<image :src="detail.coverImg" mode="aspectFill" style="width: 100%;height: 100%;border-radius: 16rpx;">
							</image>
							<image src="/static/images/sp.png" mode="aspectFill"
								v-else-if="detail.videos&&detail.videos!=null&&detail.videoShow == false"
								style="border-radius: 12rpx;width: 100%;height: 100%;" @click.stop="childShowVideo($event,detail)">
							</image> -->


							<image :src="detail.coverImg" mode="aspectFill" style="width: 100%;height: 100%;border-radius: 16rpx;"
								v-if="detail.coverImg"></image>
							<view v-else-if="detail.videos&&detail.videos!=null&&detail.videoShow == false"
								@click.stop="childShowVideo($event,detail)" style="border-radius: 12rpx;width: 100%;height: 100%;">
								<image src="/static/images/sp.png" mode="aspectFill"
									style="border-radius: 12rpx;width: 100%;height: 100%;">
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
							<view class="goods_description_tags flex"
								style="flex-wrap: nowrap;margin-bottom: 8rpx;align-items: center;"
								v-if="detail.brandName || detail.degreeName">
								<view class="tag nowrap">{{detail.brandName ||''}}</view>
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
			</view>
			<empty v-if="goodsList.length == 0" :height="emptyHeigth"></empty>
			<u-calendar :show="show" :mode="mode" @confirm="confirm" :closeOnClickOverlay="true" @close="calendarShow"
				:disabled-before-today="false" :defaultDate="calendar.defaultDate" :maxDate="calendar.maxDate"
				:minDate="calendar.minDate" :monthNum="calendar.monthNum"></u-calendar>
			<liuCustomizeSel ref="scroll" @change='chooseSuccess' @resultBtn="resultBtn"></liuCustomizeSel>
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
				mode: 'range',
				emptyHeigth: '90vh',
				showPopup: false,
				orderId: '',
				commentText: '',
				fhInfo: {
					orderNumber: ''
				}, //发货信息
				fhShow: false,
				defaultKeyword: "",
				keyword: "",
				oldKeywordList: [], //历史记录
				hotKeywordList: [], //热搜
				keywordList: [], //搜索列表
				forbid: '',
				isShowKeywordList: false,
				limit: 10,
				page: 1,
				userId: '',
				isVip: false,
				value1: '',
				value2: '',
				value3: '',
				defaultIndex: [0, 0, 0],
				type: '',
				goodsList: [],
				commitotal: '',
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
					},
				],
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
		computed: {},
		onLoad(option) {
			this.type = option.type
			let that = this;

			this.chooseTimed()
		},
		onShow() {
			uni.$once('showDateChoose', data => {
				this.show = data
			})
		},
		methods: {
			getLocation() {
				let that = this;
				uni.getLocation({
					type: 'wgs84',
					success: function(res) {
						console.log(res, '99999999')
						that.lat = res.latitude
						that.lng = res.longitude
						that.regionalDetails = res.name ? res.name : ''
						that.getGoodsListById()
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
				console.log('ssssss')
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
			noLogin() {
				let that = this;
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
				// if (uni.getStorageSync('selectedDatetag')) {
				// 	uni.removeStorageSync('dateValue')
				// }
			},
			showDateChoose() {
				// console.log('1111111111')
			},
			callUser(phone) {
				uni.makePhoneCall({
					phoneNumber: phone
				});
			},
			// 移除黑名单
			deleteToBlacklist(id) {
				uni.showLoading({
					title: '请稍后...'
				})
				let data = {
					userId: this.userId,
					id: id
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
								this.getFanList()
							}, 500)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
			},
			close() {
				this.fhShow = false
				// console.log('close');
			},
			getGoodsListById(value) {
				let url;
				let data = {
					page: this.page,
					limit: 10,
				};
				uni.showLoading({
					title: "加载中..."
				})
				if (this.type == 0) {
					data.brandName = this.keyword
					url = '/app/goods/getSearchGoodsList'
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
				data.priceOrder = this.priceOrder ? this.priceOrder : ''
				data.regionalDetails = this.regionalDetails
				data.province = this.province // 省
				data.city = this.city //市
				data.district = this.district //区
				this.$Request.getT(url, data).then(res => {
					uni.hideLoading()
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
						// console.log(this.goodsList, "22222222222")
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
			childShowVideo(event, detail) {
				// 原生方法阻止事件冒泡
				event.stopPropagation();
				detail.videoShow = true
			},
			fhBtn(orderId) {
				this.fhShow = true
				this.orderId = orderId
			},
			// 点击取消返回首页
			goBack() {
				uni.navigateBack()
			},
			handleConfirm(v, selectedValue, searchType, datetag) {
				if (uni.getStorageSync('token')) {
					if (searchType == 0) {
						this.searchType = 1
						this.subSearchType = v.god1
						this.getLocation()
					} else if (searchType == 1) {
						this.searchType = 2
						this.timeRange = datetag
						uni.setStorageSync('datetag', datetag)
						this.getGoodsListById()
					} else if (searchType == 2) {
						this.searchType = 3
						this.priceOrder = v.god3 == "asc" ? '1' : (v.god3 == "desc" ? '2' : '')
						this.getGoodsListById()
					}
					console.log(this.searchType, 'this.searchType')
					this.page = 1
					this.goodsList = []
					console.log('handleConfirm ==>', v, selectedValue, searchType, datetag)
				} else {
					this.noLogin()
				}
			},
			handleClose(v, callbackMenuList) {
				if (v == 3) {
					this.openAddress()
				}
				console.log('handleClose ==>', v, callbackMenuList)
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
				// this.cityName = e.value[2].label ? e.value[2].label : e.value[0].label
				this.cityName = e.value[0].label
				this.getGoodsListById()
			},
			bindmap() {
				var that = this
				uni.chooseLocation({
					success: function(res) {
						console.log('位置名称：' + res.name);
						console.log('详细地址：' + res.address);
						console.log('纬度：' + res.latitude);
						console.log('经度：' + res.longitude);
						that.lat = res.latitude
						that.lng = res.longitude
						that.regionalDetails = res.name ? res.name : ''
						uni.setStorageSync('searchType', 4)
						this.goodsList = []
						that.getGoodsListById()
					}
				})
			},
		},
		onReachBottom: function() {
			let that = this;
			this.page = this.page + 1;
			if (this.goodsList.length > 0) {
				that.getGoodsListById()
			}
		},
		onPullDownRefresh: function() {
			let that = this;
			this.page = 1;
			if (this.goodsList.length > 0) {
				that.getGoodsListById()
			}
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

	/* #ifdef MP-WEIXIN */
	::v-deep .da-dropdown {
		top: 6% !important;
		// padding: 0 30rpx;
	}

	::v-deep  .da-dropdown-cell-item {
		border: none !important;
	}

	::v-deep  .da-dropdown-menu {
		box-shadow: none !important;
	}

	/* #endif */
	/* #ifdef H5 */
	::v-deep .da-dropdown {
		position: relative !important;
		top: 13%;
	}

	/* #endif */
	/* #ifdef APP */
	::v-deep .da-dropdown {
		top: 6% !important;
		// padding: 0 30rpx;
	}

	/* #endif */
	/* #ifdef MP-WEIXIN */
	::v-deep  .da-dropdown-footer--confirm {
		background-color: #27AE60 !important;
		border-color: #27AE60 !important;
		color: #000;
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

	::v-deep  .da-dropdown-cell-item {
		border: none;
	}

	::v-deep .da-dropdown-content.is-visible {
		border-radius: 0 0 30rpx 30rpx;
	}

	::v-deep  .da-dropdown-footer--confirm {
		background-color: #27AE60;
		border-color: #27AE60;
		color: #000;
	}

	::v-deep .da-dropdown-menu {
		box-shadow: none;
	}


	.warp {
		background-color: #fff;

		.transition {
			color: #333;
			padding: 30rpx 0 30rpx 30rpx;
			border-bottom: 1rpx solid #dcdcdc;
		}
	}

	.exchange_card_ {
		width: calc(100% - 60rpx);
		margin: auto;
		border-radius: 20rpx;
		margin-top: 26rpx;
	}

	::v-deep .tab_list {
		width: 100%;
		justify-content: space-between !important;
	}

	.fhBtn {
		width: calc(100% - 120rpx);
		margin: 30rpx auto;
		background-color: #27AE60;
		padding: 30rpx 0;
		border-radius: 20rpx;
		text-align: center;
		font-size: 32rpx;
		font-weight: 600;
	}

	.fhTitle {
		padding: 30rpx 0;
		text-align: center;
		font-size: 34rpx;
		font-weight: 700;
	}

	.inputClass {
		display: flex;
		align-items: baseline;
		padding: 30rpx 0;
		width: calc(100% - 60rpx);
		margin: auto;
		border-bottom: 1rpx #f1f2f4 solid;
		// margin-bottom: 20rpx;
	}

	.fhBtn {
		width: calc(100% - 120rpx);
		margin: 30rpx auto;
		background-color: #27AE60;
		padding: 30rpx 0;
		border-radius: 20rpx;
		text-align: center;
		font-size: 32rpx;
		font-weight: 600;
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

	.custom-tabs {
		position: fixed;
		top: 45px;
		left: 0;
		right: 0;
		z-index: 9;
		/* #ifdef H5 */
		position: fixed;
		top: 90px;
		left: 0;
		right: 0;
		/* #endif */
	}

	.my_exchange {
		background: #F5F5F5;
	}

	.inactive {
		margin-right: 30rpx;
	}

	.active {
		// margin-right: 30rpx;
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

	.search-box {
		width: 100%;
		padding: 0 40rpx;
		/* background-color: rgb(242, 242, 242); */
		padding: 15upx 3.5%;
		display: flex;
		justify-content: space-between;

		background-color: #FFFFFF;

	}

	.box {
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		z-index: 9;
		margin: auto;
		/* #ifdef H5 */
		position: fixed;
		top: 42px;
		left: 0;
		right: 0;
		/* #endif */
	}

	.search-box .mSearch-input-box {
		width: 95%;
	}

	.search-box .input-box {
		width: 85%;
		flex-shrink: 1;
		display: flex;
		justify-content: center;
		align-items: center;
	}

	.search-box .search-btn {
		width: 15%;
		margin: 0 0 0 2%;
		display: flex;
		justify-content: center;
		align-items: center;
		flex-shrink: 0;
		font-size: 28upx;
		color: #fff;
		background: linear-gradient(to right, #ff9801, #ff570a);
		border-radius: 60upx;
	}

	.search-box .input-box>input {
		width: 100%;
		height: 60upx;
		font-size: 32upx;
		border: 0;
		border-radius: 60upx;
		-webkit-appearance: none;
		-moz-appearance: none;
		appearance: none;
		padding: 0 3%;
		margin: 0;
		background-color: #ffffff;
	}

	.placeholder-class {
		color: #9e9e9e;
	}

	.search-keyword {
		width: 100%;

	}

	.keyword-list-box {
		height: calc(100vh - 110upx);
		padding-top: 10upx;
		/* border-radius: 20upx 20upx 0 0; */
		/* background-color: #fff; */
	}

	.keyword-entry-tap {
		background-color: #eee;
	}

	.keyword-entry {
		width: 94%;
		height: 80upx;
		margin: 0 3%;
		font-size: 30upx;
		color: #333;
		display: flex;
		justify-content: space-between;
		align-items: center;
		border-bottom: solid 1upx #e7e7e7;
	}

	.keyword-entry image {
		width: 60upx;
		height: 60upx;
	}

	.keyword-entry .keyword-text,
	.keyword-entry .keyword-img {
		height: 80upx;
		display: flex;
		align-items: center;
	}

	.keyword-entry .keyword-text {
		width: 90%;
	}

	.keyword-entry .keyword-img {
		width: 10%;
		justify-content: center;
	}

	.keyword-box {
		height: calc(100vh - 110upx);
		/* border-radius: 20upx 20upx 0 0; */
		/* background-color: #F7F7F7; */
	}

	.keyword-box .keyword-block {
		padding: 10upx 0;
	}

	.keyword-box .keyword-block .keyword-list-header {
		width: 94%;
		padding: 10upx 3%;
		font-size: 27upx;
		font-weight: 700;
		/* color: #FFFFFF; */
		display: flex;
		justify-content: space-between;
	}

	.keyword-box .keyword-block .keyword-list-header image {
		width: 40upx;
		height: 40upx;
	}

	.keyword-box .keyword-block .keyword {
		width: 94%;
		padding: 3px 3%;
		display: flex;
		flex-flow: wrap;
		justify-content: flex-start;
	}

	.keyword-box .keyword-block .hide-hot-tis {
		display: flex;
		justify-content: center;
		font-size: 28upx;
		color: #FFFFFF;
	}

	.keyword-box .keyword-block .keyword>view {
		display: flex;
		justify-content: center;
		align-items: center;
		border-radius: 10upx;
		padding: 0 20upx;
		margin: 10upx 20upx 10upx 0;
		height: 60upx;
		font-size: 28upx;
		background-color: #ffffff;
		color: #343546;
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
		margin-top: 20rpx;
	}

	@mixin fontStyle() {
		font-size: 24rpx;
		color: #999;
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