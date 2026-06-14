<template>
	<view class="evaluate container">
		<v-card>
			<view class="model flex sb alic">
				<text class="f32 c333 bold">{{name}}</text>
				<v-button type="inactive" height="70rpx" @click="ghjxBtn">更换机型</v-button>
			</view>
			<view class="collapse" v-for="(item,index) in gglist" :key="index">
				<view class="collapse_board">
					<view class="config_row flex sb alic" v-if="item.typeStatus != 1">
						<view class="config_row_l f30 c333 bold">
							<text class="" style="color:#FF0101">*</text>
							{{item.attributeName}}
						</view>
						<view class="config_row_r flex alic" v-if="item.ggName">
							<text class="f28 c999">{{item.ggName}}</text>
							<view class="f28" style="color:#0084FF;margin-left: 24rpx;" @click="toggleShowDefault(index)">
								修改</view>
						</view>
					</view>
					<view class="config_row  sb alic" v-else style="margin-top: 10rpx;">
						<view class="config_row_l f30 c333 bold">
							<text class="" style="color:#FF0101">*</text>
							{{item.attributeName}}
						</view>
						<view class="config_row_r flex alic" v-if="item.ggName">
							<text class="f28 c999">{{item.ggName}}</text>
							<view class="f28" style="color:#0084FF;margin-left: 24rpx;" @click="toggleShowDefault(index)">
								修改</view>
						</view>
					</view>
				</view>
				<view class="content_c" :class="{ hidden: !item.showDefault }"
					:style="[{ height: item.showDefault ? 'auto' : contentHeight }]" v-if="item.showDefault">
					<view class="content">
						<view class="check_groups" v-for="(items,indexs) in item.attributes" :key="indexs"
							:class="{ active_: item.typeStatus === 1 ? item.selectedAttributes.includes(items) : item.ggIndex === indexs }">
							<view class="check_groups_">
								<image :src="items.img" mode="" style="width: 80rpx;height: 80rpx;border-radius: 12rpx;margin:0 20rpx;"
									v-if="items.img"></image>
								<view class="check_btn bold flex jc alic f28 c333"
									:class="{ active_: item.typeStatus === 1 ? item.selectedAttributes.includes(items) : item.ggIndex === indexs }"
									@click="changeBtn(item,items,indexs,index)"
									:style="{width:items.img!=''?'calc(100% - 90rpx)':'100%',paddingRight:items.img!=''?'105rpx':'0'}">
									{{items.attName}}
								</view>
							</view>

						</view>
					</view>
				</view>
			</view>
		</v-card>
		<view class="footer">
			<v-button type="active" width="686rpx" height="100rpx" fontSize="32rpx" @click="saveRelease()">提交估价信息</v-button>
		</view>
		<!-- 更换机型弹框 -->
		<u-popup mode="right" :show="showPopup" :z-index="zIndex" :overlay-style="{ zIndex: zIndex - 1 }"
			@close="showPopup = false">
			<view class="cate_series" :style="[{ paddingTop: `calc(100vh - ${scrollHeight})` }]">
				<scroll-view class="series_scroll" :scroll-y="true" :style="[{ height: scrollHeight }]">
					<view class="row_series active flex alic" v-for="(item, index) in seriesList" :key="index"
						@click="change(item)">
						<view class="num f28 cfff flex jc slic"
							:class="{ num_f: index === 0, num_s: index === 1, num_t: index === 2 }" style="margin-right: 15rpx;">
							<text>{{index +1 }}</text>
						</view>
						<text class="f28 c333">{{ item.name }}</text>
					</view>
				</scroll-view>
			</view>
		</u-popup>
	</view>
</template>


<script>
	// import configRow from './components/configRow.vue';
	export default {
		components: {
			// configRow
		},
		data() {
			return {
				zIndex: 4,
				showPopup: false,
				active: false,
				activebtn: false,
				jxId: '', //机型id
				gglist: [],
				ggIndex: '0',
				seriesList: [],
				name: '', //
				hidden: false,
				height: 0,
				showContent: false,
				showDefault: true,
				ggName: '',
				goodId: '', //发布成功给的回收商品ID
				brandId: '',
				labelId: '',
				iStatusBarHeight: ''
			}
		},
		computed: {
			scrollHeight() {
				return `calc(100vh - 44px - 36rpx - ${this.iStatusBarHeight}px)`
			},
			contentHeight() {
				return `${this.showContent ? this.height : 0}px`
			},
		},
		onLoad(option) {
			this.iStatusBarHeight = uni.getSystemInfoSync().statusBarHeight + 44;
			this.jxId = option.recoveryId
			this.brandId = option.id
			this.name = option.name
			this.labelId = option.labelId
			this.getSpecificationsList()
			this.getGoodsRecoveryList()
		},
		methods: {
			// 确定评估按钮
			qdpgBtn() {

			},
			ghjxBtn() {
				// this.showPopup = true
				uni.navigateTo({
					url: '/subpackage/recovery/recovery_category?labelId=0'
				})
			},
			change(item) {
				this.name = item.name
				this.showPopup = false
				this.jxId = item.id
				this.gglist = []
				this.seriesList = []
				this.getSpecificationsList()
				this.getGoodsRecoveryList()
			},
			changeBtn(item, items, indexs, listIndex) {
				// 0是 1否
				items.name = item.attributeName
				console.log(items, "itemsitemsitemsitems")
				if (item.typeStatus === 1) {
					const selectedAttributes = item.selectedAttributes || [];
					const indexInSelected = selectedAttributes.findIndex(attr => attr.id === items.id);

					if (indexInSelected === -1) {
						selectedAttributes.push(items);
					} else {
						selectedAttributes.splice(indexInSelected, 1);
					}
					const newItem = {
						...item
					};
					newItem.selectedAttributes = selectedAttributes;
					newItem.ggName = selectedAttributes.map(attr => attr.attName).join(' / ');
					if (newItem.selectedAttributes.length == this.gglist[listIndex].attributes.length) {
						newItem.showDefault = false;
					}
					this.gglist.splice(listIndex, 1, newItem);
				} else {
					// 单选
					const newItem = {
						...this.gglist[listIndex]
					};
					newItem.ggIndex = indexs;
					newItem.ggName = items.attName;
					newItem.showDefault = false;
					// newItem.selectedAttributes.push(items)
					newItem.selectedAttributes.splice(0, newItem.selectedAttributes.length, items);
					console.log(newItem.selectedAttributes, "newItem.selectedAttributes")
					this.gglist.splice(listIndex, 1, newItem);
					console.log(this.gglist, 'this.gglist')
				}
			},
			toggleShowDefault(index) {
				const newItem = {
					...this.gglist[index]
				};
				newItem.showDefault = !newItem.showDefault;
				this.gglist.splice(index, 1, newItem);
			},
			edit() {
				this.$refs.collapse.trigger();
			},
			//获取回收规格
			getSpecificationsList(id) {
				uni.showLoading({
					title: "加载中..."
				})
				let data = {
					goodStatus: '1', //是否回收商品：1是  0否'
					recoveryId: this.jxId
				}
				this.$Request.getT('/app/goodsSpecifications/getSpecificationsList', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.gglist = res.data.list.map(item => ({
							...item,
							showDefault: true,
							selectedAttributes: [],
							ggIndex: -1
						}));
						console.log(res.data, "22222222222")
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 获取商品类型规格
			getGoodsRecoveryList() {
				uni.showLoading({
					title: "加载中..."
				})
				this.$Request.getT('/app/goodsRecovery/getGoodsRecoveryList?brandId=' + this.brandId).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.seriesList = res.data.list
						console.log(res.data, "22222222222")
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			edit() {
				this.$refs.collapse.trigger()
			},
			// 发布回收
			saveRelease() {
				let skuList = [];
				this.gglist.forEach(item => {
					if (item.selectedAttributes.length > 0) {
						skuList.push({
							skuId: item.id,
							skuValue: item.selectedAttributes.map(attr => attr.id).join(',')
						})
					}
				})
				for (let i = 0; i < this.gglist.length; i++) {
					if (this.gglist[i].selectedAttributes.length == 0) {
						uni.showToast({
							title: '请选择' + this.gglist[i].attributeName,
							icon: 'none'
						})
						return
					}
				}
				if (skuList.length == 0) {
					uni.showToast({
						title: '请选择回收的商品规格',
						icon: 'none'
					})
					return
				}
				if (!this.jxId) {
					uni.showToast({
						title: '请选择回收的商品品牌',
						icon: 'none'
					})
					return
				}
				let data = {
					brandId: this.brandId, //品牌ID
					recoveryId: this.jxId,
					skuList: skuList,
					goodStatus: '1',
					labelId: this.labelId,
				}
				uni.showLoading({
					title: '提交评估信息中....'
				})
				this.$Request.postJson('/app/goods/saveGoods', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.showToast({
							title: '提交评估信息成功',
							icon: 'none'
						})
						this.goodId = res.data
						setTimeout(() => {
							uni.navigateTo({
								url: '/subpackage/recovery/recovery_submit?goodId=' + this.goodId + '&totalPrice=' +
									res
									.totalPrice
							})
						}, 500)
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
	.content_c {
		overflow: hidden;
		transition: all .3s;

		.content {
			box-sizing: border-box;
			position: relative;
			padding: 24rpx 0;
		}
	}

	.config_row {
		padding-top: 40rpx;
	}

	.active_ {
		// filter: brightness(.8);
		background-color: #FFE60F;
	}

	.cate_series {
		width: 580rpx;
		height: 100vh;

		.series_scroll {
			box-sizing: border-box;
			padding-bottom: 32rpx;
		}

		.row_series {
			padding: 24rpx 0;
			padding-left: 74rpx;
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

	.evaluate {
		padding: 20rpx 0;

		.model {}

		.check_groups_ {
			display: flex;
			align-items: center;
			justify-content: space-between;
			margin-top: 24rpx;
		}

		.check_groups {
			// display: flex;
			// align-items: center;
			// justify-content: space-between;
			height: 88rpx;
			background: #f4f4f4;

			.check_btn {

				// margin: auto;
				height: 88rpx;
				border-radius: 8rpx;
				background: #f4f4f4;
				// margin-top: 24rpx;
				transition: all .3s;
				// margin-bottom: 10rpx;

				&:first-child {
					margin-top: 0;
				}
			}
		}

		.active_ {
			background: #FFE60F !important;
			color: #333;
		}

		.footer {
			::v-deep.btn {
				margin: 0 auto;
			}
		}
	}
</style>