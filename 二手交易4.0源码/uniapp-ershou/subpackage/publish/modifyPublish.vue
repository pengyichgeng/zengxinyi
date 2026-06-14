<template>
	<view class="publish container">
		<view
			style="margin: 0 auto;margin-bottom: 22rpx;background: #fff;width: calc(100% - 60rpx);border-radius: 30rpx;padding: 36rpx;">
			<textarea class="f28" placeholder="描述一下宝贝的品牌型号、货品来源..." placeholder-style="font-size:28rpx;color:#b3b3b3;"
				v-model="goodInfo.goodTitle" @input="descriptionText" :maxlength="-1"></textarea>
			<view class="" style="display: flex;flex-wrap: wrap;align-items: center;margin-top: 40rpx;">
				<!-- 图片 -->
				<view class="flex  flex-wrap" style="margin-bottom: 10rpx;">
					<view class="flex"
						style="width: 190rpx;height: 210rpx;margin-right: 15rpx;position: relative;margin-bottom: 10rpx;"
						v-for="(item,index) in goodInfo.descImg" :key="index">
						<image :src="item" style="width: 100%;height: 100%;border-radius: 12rpx;" mode="aspectFill"></image>
						<view style="z-index: 9;position: absolute;top: -15rpx;right: -15rpx;" @click="removeImg(0,index)">
							<u-icon name="close-circle-fill" color="#27AE60" size="50rpx"></u-icon>
						</view>
					</view>
					<view class="flex"
						style="width: 190rpx;height: 210rpx;margin-right: 15rpx;position: relative;margin-bottom: 10rpx;"
						v-for="(item,index) in goodInfo.videos" :key="index">
						<video id="myVideo" enable-danmu danmu-btn :src="item" controls
							style="width:180rpx;height: 210rpx;border-radius: 12rpx;margin-bottom: 10rpx;"></video>
						<view style="z-index: 9;position: absolute;top: -15rpx;right: -15rpx;" @click="removeImg(1,index)">
							<u-icon name="close-circle-fill" color="#27AE60" size="50rpx"></u-icon>
						</view>
					</view>
					<view class="upload_style flex-c alic jc" @click="chooseVideoImage"
						v-if="(goodInfo.videos?Number(goodInfo.videos.length):0)+(goodInfo.descImg?Number(goodInfo.descImg.length):0) <= 8">
						<u-icon name="plus"></u-icon>
						<text class="f24 c666" style="margin-top: 14rpx;">添加图片</text>
					</view>
				</view>
			</view>
			<v-button type="disabled" :bold="false" width="182rpx" height="56rpx" v-if="!goodInfo.city" @click="addLocation">
				<view class="flex alic">
					<image :src="icons.p_local" mode="scaleToFill" />
					<text class="f26 c666 nowrap" style="margin-left: 14rpx;">添加位置</text>
				</view>
			</v-button>
			<v-button type="disabled" :bold="false" width="182rpx" height="56rpx" @click="addLocation" v-else>
				<view class="flex alic">
					<image src="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/15/82926ff3a675ae42a617b613d3c44f59.png"
						mode="scaleToFill" class="p_local"></image>
					<text class="f26 c666 nowrap" style="margin-left: 14rpx;">{{goodInfo.city}}</text>
				</view>
			</v-button>
		</view>
		<view
			style="background-color: #ffffff;margin: 0 auto;margin-bottom: 22rpx;background: #fff;width: calc(100% - 60rpx);border-radius: 30rpx;margin-bottom: 200rpx;padding:0 30rpx;padding-top: 25rpx;">
			<view style="display: flex;align-items: center;justify-content:flex-end;">
				<u-checkbox-group v-model="checkboxValue1" placement="row" shape="circle" active-color="#27AE60"
					icon-size="24rpx">
					<u-checkbox :customStyle="{ marginBottom: '8px' }" v-for="(item, index) in checkboxList" :key="index"
						:label="item.name" :name="item.name" @change="checkboxChange($event,item)">
					</u-checkbox>
				</u-checkbox-group>
				<image src="/static/wenhao.png" mode="" style="width: 30rpx;height: 30rpx;margin-left: 10rpx;"
					@click="showGz = true"></image>
			</view>
			<!-- 分类选择 -->
			<view class="taglist" v-if="flListAdios&&flListAdios.length">
				<view style="margin-right: 20rpx;">分类</view>
				<view style="width: 86%;">
					<scroll-view class="bf scroll_tab" :scroll-x="true">
						<view class="listfl">
							<u-tag :text="item.typeName" :plain="!item.checked" shape="circle" type="warning"
								v-for="(item, index) in flListAdios" :key="index" :name="index" @click="radioClick"
								style="margin-right: 20rpx;">
							</u-tag>
							<u-tag text="更多分类" plain="" shape="circle" type="warning" @click="flClick(1)"
								icon="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/19/d037bcfd4678abfba3ae87afaf82a02c.png"
								class="tagMore" style="margin-right: 20rpx;flex-direction: row-reverse;">
							</u-tag>
						</view>
					</scroll-view>
				</view>
			</view>
			<!-- 品牌选择 -->
			<view class="taglist" v-if="ppListAdios&&ppListAdios.length">
				<view style="margin-right: 20rpx;">品牌</view>
				<view style="width: 86%;">
					<scroll-view class="bf scroll_tab" :scroll-x="true">
						<view class="listfl">
							<u-tag :text="item.brandName" :plain="!item.checked" shape="circle" type="warning"
								v-for="(item, index) in ppListAdios" :key="index" :name="index" @click="ppradioClick"
								style="margin: 30rpx 20rpx 30rpx 0;">
							</u-tag>
							<u-tag text="更多品牌" plain="" shape="circle" type="warning" @click="ppClick(1)"
								v-if="ppListAdios.length > 3"
								icon="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/19/d037bcfd4678abfba3ae87afaf82a02c.png"
								class="tagMore" style="margin-right: 20rpx;flex-direction: row-reverse;">
							</u-tag>
						</view>
					</scroll-view>
				</view>
			</view>
			<!-- 如果分类是手机的话显示这个型号选项 -->
			<view class="taglist" v-if="xhListAdios&&xhListAdios.length">
				<view style="margin-right: 20rpx;">型号</view>
				<view style="width: 86%;">
					<scroll-view class="bf scroll_tab" :scroll-x="true">
						<view class="listfl">
							<u-tag :text="item.name" :plain="!item.checked" shape="circle" type="warning"
								v-for="(item, index) in xhListAdios" :key="index" :name="index" @click="xhradioClick"
								style="margin-right: 20rpx;">
							</u-tag>
							<u-tag text="更多型号" plain="" shape="circle" type="warning" @click="ppClick(2)"
								v-if="xhListAdios.length > 3"
								icon="https://xianyu.xianmaxiong.com/file/uploadPath/2024/11/19/d037bcfd4678abfba3ae87afaf82a02c.png"
								class="tagMore" style="margin-right: 20rpx;flex-direction: row-reverse;">
							</u-tag>
						</view>
					</scroll-view>
				</view>
			</view>
			<!-- 成色选择 -->
			<view class="taglist" v-if="csListAdios&&csListAdios.length">
				<view style="margin-right: 20rpx;">成色</view>
				<view style="width: 86%;">
					<scroll-view class="bf scroll_tab" :scroll-x="true">
						<view class="listfl">
							<u-tag :text="item.degreeName" :plain="!item.checked" shape="circle" type="warning"
								v-for="(item, index) in csListAdios" :key="index" :name="index" @click="csradioClick"
								style="margin-right: 20rpx;">
							</u-tag>
						</view>
					</scroll-view>
				</view>
			</view>
			<!-- 所有的规格 -->
			<view class="taglist" v-if="allGglist&&allGglist.length" v-for="(item, index) in allGglist" :key="index">
				<view style="margin-right: 20rpx;">{{item.attributeName}}</view>
				<view style="width: 86%;">
					<scroll-view class="bf scroll_tab" :scroll-x="true">
						<view class="listfl">
							<u-tag :text="itm.attName" :plain="!itm.checked" shape="circle" type="warning"
								v-for="(itm, attIndex) in item.attributes" :key="attIndex" :name="index"
								@click="allradioClick(itm, index, attIndex)" style="margin-right: 20rpx;">
							</u-tag>
						</view>
					</scroll-view>
				</view>
			</view>

			<view class="usermain-item item-padding ">
				<view style="width: 12%;">标价</view>
				<view>
					<view class="cu-form-group" style="	margin-right: -10rpx;">
						<input v-model="goodInfo.goodPrice" type="digit" placeholder="请输入商品价格"
							style="margin-right: -10rpx;text-align: right;" />
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding" v-if="goodInfo.isStock == 2">
				<view style="width: 12%;">库存</view>
				<view>
					<view class="cu-form-group" style="	margin-right: -10rpx;">
						<input v-model="goodInfo.stock" type="digit" placeholder="请输入商品库存"
							style="margin-right: -10rpx;text-align: right;" />
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding " @click="fahfs"
				:style="{borderBottom:goodInfo.delivery == 0? '1rpx solid #e5e5e5':'none'}">
				<view>发货方式</view>
				<view>
					<!-- delivery发货方式：0自提  1邮寄、 -->
					<view class="cu-form-group">
						{{goodInfo.delivery==0?'邮寄':(goodInfo.delivery==1?'包邮':'自取')}}
					</view>
				</view>
			</view>
			<view class="usermain-item item-padding " v-if="goodInfo.delivery == 0" @click="showPopup = true"
				:style="{borderBottom:goodInfo.freeMoney ? 'none':'none'}">
				<view>邮费</view>
				<view>
					<view class="cu-form-group">{{goodInfo.freeMoney || '请输入邮费(必填)'}}<text v-if="goodInfo.freeMoney > 0">元</text>
					</view>
				</view>
			</view>
			<!-- 传承码 - 物品故事 -->
			<view class="legacy-section" style="padding: 20rpx 0; border-top: 1rpx solid #e5e5e5; margin-top: 10rpx;">
				<view class="f28 c333 bold" style="margin-bottom: 16rpx; display: flex; align-items: center;">
					<u-icon name="edit-pen" color="#27AE60" size="32rpx" style="margin-right: 8rpx;"></u-icon>
					<text>物品故事</text>
				</view>
				<u--textarea
					v-model="goodInfo.legacyStory"
					placeholder="不超过500字，写下这件物品陪伴你的故事..."
					:maxlength="500"
					height="160rpx"
					count
					border="surround"
				/>
			</view>
			<!-- 传承码 - 给下一任主人的话 -->
			<view class="legacy-section" style="padding: 10rpx 0 20rpx 0;">
				<view class="f28 c333 bold" style="margin-bottom: 16rpx; display: flex; align-items: center;">
					<u-icon name="chat" color="#27AE60" size="32rpx" style="margin-right: 8rpx;"></u-icon>
					<text>给下一任主人的话</text>
				</view>
				<u--textarea
					v-model="goodInfo.legacyMessage"
					placeholder="不超过200字"
					:maxlength="200"
					height="120rpx"
					count
					border="surround"
				/>
			</view>
		</view>
		<view class="" style="height: 120rpx;"></view>
		<view class="footer">
			<v-button width="686rpx" height="100rpx" type="active" font-size="32rpx" @click="saveRelease">修改发布</v-button>
		</view>
		<!-- 发货方式弹框 -->
		<u-picker keyName="label" :show="deliveryShow" :columns="deliveryList" @cancel="cancelBtn"
			@confirm="confirmBtn"></u-picker>
		<!-- 邮费输入框 -->
		<u-popup :show="showPopup" mode="bottom" @close="close" :closeOnClickOverlay="true">
			<view class="fabBtn_">
				<u--input placeholder="商品邮费~" border="surround" v-model="goodInfo.freeMoney" class="input"
					type="digit"></u--input>
				<view class="fabBtn" @click="saveTrendsComment">确认</view>
			</view>
		</u-popup>
		<!-- 宝贝的分类，品牌等更多展示 -->
		<u-popup :show="showAllGg" @close="closeAllGgPopup" :closeable="true" :closeOnClickOverlay="true" :round="10">
			<view>
				<view class="" style="font-size: 32rpx;font-weight: bold;text-align: center;padding: 30rpx 0;">
					更多{{allGgPopupType==1?'品牌':'型号'}}</view>
				<u-search style="width: 100%;" :placeholder="'请输入宝贝的' + (allGgPopupType == 1 ? '品牌' : '型号')" :focus="false"
					v-model="searchPopup" :show-action="true" :animation="true" shape="square" bg-color="#F7F7F7" color="#1A1A1A"
					action-text="搜索" @search="searchGgPopup"></u-search>
				<view class="" style="height: 800rpx;">
					<scroll-view :scroll-y="true" style="height: 100%;">
						<view class="" @click="allGgPopupItem(item)" v-for="(item,index) in allGgPopupData"
							style="font-size: 28rpx;margin: 20rpx 0 20rpx 30rpx;">
							{{allGgPopupType==1?item.brandName:item.name}}
						</view>
					</scroll-view>
				</view>
			</view>
		</u-popup>
		<u-popup :show="showAllFl" @close="closeAllFl" :closeable="true" :closeOnClickOverlay="true" :round="10">
			<view>
				<view class="" style="font-size: 32rpx;font-weight: bold;text-align: center;padding: 30rpx 0;">
					更多分类</view>
				<u-search style="width: 100%;" placeholder="请输入搜索的分类" :focus="false" v-model="searchPopupFl" :show-action="true"
					:animation="true" shape="square" bg-color="#F7F7F7" color="#1A1A1A" action-text="搜索"
					@search="flSearch"></u-search>
				<view class="" style="height: 800rpx;display: flex;">
					<scroll-view :scroll-y="true" style="height: 100%;">
						<view @click="FlPopupItem(item,index)" v-for="(item,index) in AllFlList"
							style="font-size: 28rpx;margin: 20rpx 0 20rpx 30rpx;padding: 15rpx 0 15rpx 15rpx;"
							:class="flIndex == index?'flAic':'flAicItem'">
							{{item.typeName}}
						</view>
					</scroll-view>
					<scroll-view :scroll-y="true" style="height: 100%;">
						<view @click="FlItem(item,index)" v-for="(item,index) in AllFlItemList"
							style="font-size: 28rpx;margin: 20rpx 0 20rpx 30rpx;padding: 15rpx 0 15rpx 15rpx;"
							:class="flItemIndex == index?'flAic':'flAicItem'">
							{{item.typeName}}
						</view>
					</scroll-view>
				</view>
			</view>
		</u-popup>
		<!-- 库存规则 -->
		<u-popup :show="showGz" @close="closeshowGz" :round="10" :closeable="true">
			<view class="" style="text-align: center;font-weight: bold;padding: 20rpx 0;font-size: 38rpx;">库存规则</view>
			<view style="padding: 30rpx; 40rpx 30rpx 40rpx; overflow: scroll;height: 600rpx;">
				<view class="" style="padding-top: 0rpx;">
					{{gzText}}
				</view>
			</view>
		</u-popup>
		<!-- <u-modal :show="isShowTips" title="提示" content='申请(获取定位)权限，便于您使用该功能用于发布商品展示给附近用户' @confirm="confirmQx"></u-modal>
		<u-modal :show="isShowTipXc" title="提示" content='申请(获取相册/相机)权限，便于您使用该功能用于发布商品展示给附近用户'
			@confirm="confirmQxXc"></u-modal> -->
		<u-popup :show="isShowTipXc" mode="top" :closeOnClickOverlay="true">
			<view class="tips">
				申请(获取相册/相机)权限，便于您使用该功能用于修改商品信息
			</view>
		</u-popup>
		<u-popup :show="isShowTips" mode="top" :closeOnClickOverlay="true">
			<view class="tips">
				申请(获取定位)权限，便于您使用该功能用于修改商品信息
			</view>
		</u-popup>
	</view>
</template>


<script>
	import icons from './importIcon'
	import wInput from '@/components/watch-login/watch-input.vue' //input
	import configdata from "@/common/config.js"
	import cache from '@/common/cache'
	export default {
		components: {
			wInput
		},
		data() {
			return {
				descriptionTimer: null,
				checkboxValue1: [],
				smhsdate: '', //上门回收时间
				checkboxValue2: '',
				checkboxList: [{
						name: '添加库存',
						id: '2'
					},
					// {
					// 	name: '快递邮寄',
					// 	id: '2'
					// }
				],
				stockStatus: '', //是否添加库存
				itemStatus: false,
				showPopup: false,
				icons: Object.freeze(icons),
				location: {
					city: '西安市'
				},
				searchPopup: '', //更多弹框搜索
				allGgPopupData: [], //弹框里面的
				allGgPopupType: '',
				showAllGg: false,
				lng: '',
				lat: '',
				deliveryShow: false,
				deliveryList: [
					[{
						label: '邮寄',
						id: '0'
					}, {
						label: '包邮',
						id: '1'
					}, {
						label: '自取',
						id: '2'
					}]
				], //发货方式
				goodInfo: {
					// degree: '', //商品成色
					// brandName: '', //商品品牌
					// price: '',
					// delivery: '',
					// description: '',
					// typeId: '',
					// deliveryId: '',
					// brandId: '', //品牌id
					// descImg:'',
					// videoList: [],
					// degreeId: '', //成色id
				},
				flListAdios: [], //分类
				ppListAdios: [], //品牌
				csListAdios: [], //成色
				xhListAdios: [], //型号
				allGglist: [], //所有的规格
				goodId: '', //修改发布商品的id
				typeId: '',
				typeName: '',
				timer: '',
				lng: '',
				lat: '',
				gzText: '',
				showGz: false,
				isShowTips: false,
				isShowTipXc: false,
				showAllFl: false,
				searchPopupFl: '',
				AllFlList: [],
				flIndex: -1,
				AllFlItemList: [],
				flItemIndex: -1,
				legacyStory: '', //物品故事
				legacyMessage: '' //给下一任主人的话
			}
		},
		onLoad(option) {
			let that = this
			if (option.goodId) {
				this.goodId = option.goodId
				this.goodInfo.typeId = option.typeId
				this.goodInfo.goodTitle = option.typeName
				this.getGoodsById()
				this.getFlList()
			}
			this.$Request.getT('/app/common/type/815').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.gzText = res.data.value
					}
				}
			});
		},
		methods: {
			closeAllFl() {
				this.showAllFl = false
			},
			// 选择分类
			FlPopupItem(detail, index) {
				this.flIndex = index
				this.flItemIndex = -1
				this.goodInfo.typeId = detail.typeId
				this.goodInfo.labelId = detail.labelId
				if (this.goodInfo.typeId == 35) {
					this.AllFlItemList = [detail]
				} else {
					this.getFlSecordList(this.goodInfo.typeId)
				}
			},
			FlItem(detail, index) {
				this.flItemIndex = index
				let foundItem = this.flListAdios.some(item => item.typeId === detail.typeId);
				if (foundItem == false) {
					this.flListAdios[this.flListAdios.length - 1] = detail
				}
				this.flListAdios.map(item => {
					if (detail.typeId == item.typeId) {
						item.checked = true
						this.goodInfo.typeId = item.typeId
						this.goodInfo.labelId = item.labelId
						this.goodInfo.brandId = ''
						this.brandByTypeId(item.typeId)
						this.goodNewOld()
					} else {
						item.checked = false
					}
				})
				this.showAllFl = false
			},
			// 一级分类搜索
			flSearch() {
				let data = {
					typeName: this.searchPopupFl
				}
				this.$Request.getT('/app/goods/getGoodsByTypes', data).then(res => {
					if (res.code == 0) {
						this.AllFlList = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 获取一级分类
			getFlList() {
				this.$Request.getT('/app/goods/getGoodsByTypes').then(res => {
					if (res.code == 0) {
						this.AllFlList = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 通过一级分类查询二级分类
			getFlSecordList(typeId) {
				let data = {
					typeId: typeId
				}
				this.$Request.getT('/app/goods/selectByType', data).then(res => {
					if (res.code == 0) {
						this.AllFlItemList = res.data
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 点击更多分类
			flClick() {
				this.showAllFl = true
			},
			closeshowGz() {
				this.showGz = false
			},
			checkboxChange(e, item) {
				// 1否 2是
				this.goodInfo.isStock = e == true ? 2 : 1
				console.log(this.goodInfo.isStock, "this.this.goodInfo.isStock.stockStatus");
				this.itemStatus = e
			},
			openAppSettings() {
				uni.showModal({
					title: '提示',
					content: '您已拒绝APP获取定位权限,该功能需要定位才能使用',
					confirmText: '开启',
					success: e => {
						if (e.confirm) {
							uni.openAppAuthorizeSetting({
								success(res) {
									console.log(res)
								}
							})
						}
					}
				});
			},
			// 选择地址
			addLocation() {
				let that = this
				// #ifdef APP
				// 在弹出选择弹框之前先判断一下是否获取了相册权限
				const sysInfo = uni.getSystemInfoSync()
				if (sysInfo.osName == 'ios') { //ios

				} else { //安卓
					console.log('走这里了')
					var Manifest = plus.android.importClass("android.Manifest");
					var MainActivity = plus.android.runtimeMainActivity();
					let flag = MainActivity.checkSelfPermission(Manifest.permission
						.ACCESS_FINE_LOCATION)
					console.log(flag); // 查看是否拥有相机权限 -1/0
					if (flag == -1) { //没有授权
						that.isShowTips = true
						plus.android.requestPermissions(['android.permission.ACCESS_FINE_LOCATION'], (
							success) => {
							if (success.deniedAlways && success.deniedAlways.length > 0) {
								that.isShowTips = true
								uni.showModal({
									title: '获取您的位置信息',
									content: '您是否允许申请(获取定位)权限，便于您使用该功能用于修改商品信息',
									success: function(res) {
										if (res.confirm) {
											uni.openAppAuthorizeSetting({
												success(res) {
													console.log(res)
												}
											})
										} else if (res.cancel) {
											// console.log('用户点击取消');
										}
										that.isShowTips = false
									}
								});

							} else {
								that.isShowTips = false
							}
						}, (err) => {
							console.log(err)
							that.isShowTips = false
						})
						return
					} else {
						that.isShowTips = false
					}
				}
				that.isShowTips = false
				uni.chooseLocation({
					success: function(res) {
						console.log('位置名称：' + res.name);
						console.log('详细地址：' + res.address);
						console.log('纬度：' + res.latitude);
						console.log('经度：' + res.longitude);
						this.lng = res.longitude
						this.lat = res.latitude
						that.selectCity(res.longitude, res.latitude);
					}
				});
				// #endif
				// #ifndef APP
				uni.chooseLocation({
					success: function(res) {
						console.log('位置名称：' + res.name);
						console.log('详细地址：' + res.address);
						console.log('纬度：' + res.latitude);
						console.log('经度：' + res.longitude);
						this.lng = res.longitude
						this.lat = res.latitude
						that.selectCity(res.longitude, res.latitude);
					}
				});
				// #endif
			},
			// 获取城市
			selectCity(longitude, latitude) {
				let data = {
					lat: latitude,
					lng: longitude
				}
				this.$Request.getT('/app/Login/selectCity', data).then(res => {
					if (res.code == 0) {
						// this.location = res.data
						this.goodInfo.location = res.data.city
						this.goodInfo.city = res.data.city
						this.goodInfo.district = res.data.district
						this.goodInfo.province = res.data.province
						this.goodInfo.address = res.data.formatted_address
						console.log(this.goodInfo, "this.goodInfo")
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			fahfs() {
				this.deliveryShow = true
			},
			// 弹框选择
			allGgPopupItem(detail) {
				if (this.allGgPopupType == 2) {
					let foundItem = this.xhListAdios.some(item => item.id === detail.id);
					if (foundItem == false) {
						this.xhListAdios[this.xhListAdios.length - 1] = detail
					}
					this.xhListAdios.map(item => {
						if (detail.id == item.id) {
							item.checked = true
							this.goodInfo.recoveryId = item.id
						} else {
							item.checked = false
						}
					})
				} else {
					let foundItem = this.ppListAdios.some(item => item.id === detail.id);
					if (foundItem == false) {
						this.ppListAdios[this.ppListAdios.length - 1] = detail
					}
					this.ppListAdios.map(item => {
						if (detail.id == item.id) {
							item.checked = true
							this.goodInfo.brandId = item.id
						} else {
							item.checked = false
						}
					})
				}
				this.showAllGg = false
			},
			// 弹框中搜索
			searchGgPopup() {
				let data = {}
				let url;
				if (this.allGgPopupType == 1) {
					url = '/app/goods/selectBrandByTypeId'
					data.typeId = this.goodInfo.typeId
					data.brandName = this.searchPopup
				} else {
					url = '/app/goodsRecovery/getRecoveryListByBrandId'
					data.brandId = this.goodInfo.brandId
					data.name = this.searchPopup
				}
				this.$Request.getT(url, data).then(res => {
					if (res.code == 0) {
						if (this.allGgPopupType == 1) {
							this.allGgPopupData = res.data
						} else {
							this.allGgPopupData = res.data.list
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 点击更多显示弹框
			ppClick(type) {
				this.showAllGg = true
				this.allGgPopupType = type
				let data = {}
				let url;
				if (type == 1) {
					url = '/app/goods/selectBrandByTypeId'
					data.typeId = this.goodInfo.typeId
				} else {
					url = '/app/goodsRecovery/getRecoveryListByBrandId'
					data.brandId = this.goodInfo.brandId
				}
				this.$Request.getT(url, data).then(res => {
					if (res.code == 0) {
						// res.data.map((item, index) => {
						// 	item.checked = false
						// })
						if (type == 1) {
							this.allGgPopupData = res.data
						} else {
							this.allGgPopupData = res.data.list
						}
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},

			closeAllGgPopup() {
				this.showAllGg = false
				this.searchPopup = ''
			},
			// 详情图删除
			removeImg(type, index) {
				console.log(index)
				if (type == 0) {
					this.goodInfo.descImg.splice(index, 1)
				} else {
					this.goodInfo.videos.splice(index, 1)
				}
			},
			close() {
				this.showPopup = false
			},
			saveTrendsComment() {
				if (Number(this.goodInfo.freeMoney) < 0) {
					uni.showToast({
						title: '请重新输入邮费金额',
						icon: 'none'
					})
					return
				} else {
					this.showPopup = false
				}
			},
			recoveryList() {
				this.$Request.getT('/app/goodsRecovery/getRecoveryListByBrandId?brandId=' + this.goodInfo.brandId).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						res.data.list.map((item, index) => {
							item.checked = false
						})
						this.xhListAdios = res.data.list.slice(0, 4)
						if (this.xhListAdios.length > 0) {
							this.xhListAdios.map(item => {
								if (this.goodInfo.recoveryId == item.id) {
									item.checked = true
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
			// 获取商品详情
			getGoodsById() {
				let data = {
					goodId: this.goodId,
					loginUserId: uni.getStorageSync('userId')
				}
				this.$Request.getT('/app/goods/getGoodsById', data).then(res => {
					if (res.code == 0) {
						this.goodInfo = res.data.data
						if (this.goodInfo.isStock == 2) {
							this.checkboxValue1 = ['添加库存']
						} else {
							this.checkboxValue1 = []
						}

						if (res.data.data.descImg) {
							this.goodInfo.descImg = res.data.data.descImg.split(',')
						} else {
							this.goodInfo.descImg = []
						}
						if (res.data.data.videos) {
							this.goodInfo.videos = res.data.data.videos.split(',')
						} else {
							this.goodInfo.videos = []
						}
						console.log(this.goodInfo, "this.goodInfo")
						this.typeByName()
						this.brandByTypeId(res.data.data.typeId)
						this.goodNewOld()
						this.recoveryList()
						if (this.goodInfo.recoveryId) {
							this.getSpecificationsList()
						}
						this.loadLegacyStory()
					if (!res.data.data.firstTypeId) {
						this.getFlSecordList(res.data.data.typeId)
					} else {
							this.getFlSecordList(res.data.data.firstTypeId)
						}
						console.log(res.data, "res.datares.data")
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			//获取闲置商品规格
			getSpecificationsList() {
				uni.showLoading({
					title: "加载中..."
				})
				let data = {
					goodStatus: '0', //是否回收商品：1是  0否'
					recoveryId: this.goodInfo.recoveryId
				}
				this.$Request.getT('/app/goodsSpecifications/getSpecificationsList', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						res.data.list.map(item => {
							item.attributes.map(itm => {
								itm.checked = false
							})
							item.selected = []
							console.log(item.attributes, "item.attributes")
						});
						this.allGglist = res.data.list
						console.log(res.data.list, "22222222222")
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			// 发货方式取消
			cancelBtn() {
				this.deliveryShow = false
			},
			confirmBtn(e) {
				this.deliveryShow = false
				// this.goodInfo.deliveryId = e.value[0].id
				this.goodInfo.delivery = e.value[0].id
				if (e.value[0].id != 0) {
					this.goodInfo.freeMoney = ''
				}
				console.log(e, "1111111111")
				console.log(this.goodInfo.freeMoney, "goodInfo.freeMoney")
			},
			// 选择上传图片或视频
			chooseVideoImage() {
				let that = this;
				// #ifdef APP
				// 在弹出选择弹框之前先判断一下是否获取了相册权限
				const sysInfo = uni.getSystemInfoSync()
				if (sysInfo.osName == 'ios') { //ios

				} else { //安卓
					console.log('走这里了')
					var Manifest = plus.android.importClass("android.Manifest");
					var MainActivity = plus.android.runtimeMainActivity();
					let flag = MainActivity.checkSelfPermission(Manifest.permission
						.READ_EXTERNAL_STORAGE)
					console.log(flag); // 查看是否拥有相机权限 -1/0
					if (flag == -1) { //没有授权
						that.isShowTipXc = true
						plus.android.requestPermissions(['android.permission.READ_EXTERNAL_STORAGE'], (
							success) => {
							if (success.deniedAlways && success.deniedAlways.length > 0) {
								that.isShowTipXc = true
								uni.showModal({
									title: '获取您的相册/相机信息',
									content: '您是否允许码兄申请(获取相册/相机)权限，便于您使用该功能用于修改商品信息',
									success: function(res) {
										if (res.confirm) {
											uni.openAppAuthorizeSetting({
												success(res) {
													console.log(res)
												}
											})
										} else if (res.cancel) {
											// console.log('用户点击取消');
										}
										that.isShowTipXc = false
									}
								});

							} else {
								that.isShowTipXc = false
							}
						}, (err) => {
							console.log(err)
							that.isShowTipXc = false
						})
						return
					} else {
						that.isShowTipXc = false
					}
				}
				that.isShowTipXc = false
				uni.showActionSheet({
					title: '选择上传类型',
					itemList: ['图片', '视频'],
					success: res => {
						console.log(res);
						if (res.tapIndex == 0) {
							this.chooseImages();
						} else {
							this.chooseVideo();
						}
					}
				});
				// #endif
				// #ifndef APP
				uni.showActionSheet({
					title: '选择上传类型',
					itemList: ['图片', '视频'],
					success: res => {
						console.log(res);
						if (res.tapIndex == 0) {
							this.chooseImages();
						} else {
							this.chooseVideo();
						}
					}
				});
				// #endif
			},

			// 上传图片
			chooseImages(url) {
				let that = this
				uni.chooseImage({
					count: 9,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							that.$queue.showLoading("上传中...");
							uni.uploadFile({ // 上传接口
								// url: 'http://192.168.0.129:8081/alioss/upload', //真实的接口地址
								url: that.config("APIHOSTA") + '/alioss/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									let isImagegs = '';
									let url = JSON.parse(uploadFileRes.data).data;
									if (url) {
										isImagegs = this.isImage(url)
										if (isImagegs == false) {
											uni.showToast({
												title: '不支持上传当前图片格式',
												icon: 'none'
											})
										} else {
											that.goodInfo.descImg.push(url)
										}
									}
									uni.hideLoading();
								}
							});
						}
					}
				})
			},
			isImage(url) {
				return url.endsWith('.jpg') || url.endsWith('.jpeg') || url.endsWith('.png') || url.endsWith('.gif') || url
					.endsWith('.JPG') || url.endsWith('.JPEG') || url.endsWith('.PNG') || url.endsWith('.GIF') || url.endsWith(
						'.bmp');
			},
			// 上传视频
			chooseVideo() {
				let that = this
				uni.chooseVideo({
					maxDuration: 60,
					count: 1,
					sourceType: ['camera', 'album'],
					success: res => {
						uni.showLoading({
							title: "上传中..."
						})
						console.log(res.tempFilePath);
						this.res_url2 = res.tempFilePath;
						console.log(this.res_url2)
						var that = this;
						uni.uploadFile({
							url: that.config("APIHOSTA") + '/alioss/uploadMusic',
							filePath: that.res_url2,
							name: 'file',
							success(res1) {
								uni.hideLoading();
								let a = JSON.parse(res1.data);

								that.goodInfo.videos.push(a.data.url)
								console.log(that.goodInfo.videoList.length, "dddddddddddd")
								console.log(that.goodInfo.contentImage.length, "that.goodInfo.contentImage")
							},
							fail(res) {
								uni.hideLoading();
								console.log(res)
							}
						});
					}
				});
			},
			config: function(name) {
				var info = null;
				if (name) {
					var name2 = name.split("."); //字符分割
					if (name2.length > 1) {
						info = configdata[name2[0]][name2[1]] || null;
					} else {
						info = configdata[name] || null;
					}
					if (info == null) {
						let web_config = cache.get("web_config");
						if (web_config) {
							if (name2.length > 1) {
								info = web_config[name2[0]][name2[1]] || null;
							} else {
								info = web_config[name] || null;
							}
						}
					}
				}
				return info;
			},
			descriptionText(e) {
				console.log(e, "2222222222")
				if (e.detail.value) {
					if (this.descriptionTimer) clearTimeout(this.descriptionTimer)
					this.descriptionTimer = setTimeout(() => {
						this.typeByName()
					}, 300)
				}
			},
			// 分类选择
			radioClick(name) {
				this.flListAdios.map((item, index) => {
					item.checked = index === name ? true : false
				})
				this.goodInfo.typeId = this.flListAdios[name].typeId
				this.brandByTypeId(this.flListAdios[name].typeId)
				this.goodNewOld()
			},
			ppradioClick(name) {
				this.ppListAdios.map((item, index) => {
					item.checked = index === name ? true : false
				})
				this.goodInfo.brandId = this.ppListAdios[name].id
				this.goodInfo.recoveryId = ''
				this.allGglist = []
				this.recoveryList()
			},
			csradioClick(name) {
				this.csListAdios.map((item, index) => {
					item.checked = index === name ? true : false
				})
				this.goodInfo.degreeId = this.csListAdios[name].id
			},
			xhradioClick(name) {
				this.xhListAdios.map((item, index) => {
					item.checked = index === name ? true : false
				})
				this.goodInfo.recoveryId = this.xhListAdios[name].id
				this.getSpecificationsList()
			},
			// 所有的规格选择
			allradioClick(item, index, attIndex) {
				console.log(item, "itemitemitem")
				// 根据索引找到当前点击的规格组
				const specGroup = this.allGglist[index];
				// 检查当前规格组是否允许多选
				if (specGroup.typeStatus === 1) {
					// 多选情况下，处理选中状态
					const existingIndex = specGroup.selected.findIndex(selectedAttName => selectedAttName.name === item.attName);

					if (existingIndex === -1) {
						// 如果当前项不在已选中项中，则添加到已选中项
						specGroup.selected.push({
							id: item.id,
							name: item.attName
						});
						specGroup.attributes[attIndex].checked = true;
					} else {
						// 如果当前项已经在已选中项中，则移除已选中项
						specGroup.selected.splice(existingIndex, 1);
						specGroup.attributes[attIndex].checked = false;
					}
				} else {
					// 单选情况下，处理选中状态
					specGroup.selected = [];
					specGroup.attributes.forEach(att => {
						att.checked = att.attName === item.attName;
					});
					if (item.attName) {
						specGroup.selected.push({
							id: item.id,
							name: item.attName
						});
					}
				}
			},
			// 根据用户输入的商品名称查分类
			typeByName() {
				let data = {
					typeName: this.goodInfo.goodTitle
				}
				this.$Request.getT('/app/goods/selectTypeByName', data).then(res => {
					if (res.code == 0) {
						res.data.map((item, index) => {
							item.checked = false
						})
						this.flListAdios = res.data
						if (this.flListAdios.length > 0) {
							this.flListAdios.map(item => {
								if (this.goodInfo.typeId == item.typeId) {
									item.checked = true
								} else {
									this.flListAdios = [{
										typeName: this.goodInfo.typeName,
										typeId: this.goodInfo.typeId,
										checked: true
									}]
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
			// 根据分类(typeByName)查品牌
			brandByTypeId(typeId) {
				let data = {
					typeId: typeId
				}
				this.$Request.getT('/app/goods/selectBrandByTypeId', data).then(res => {
					if (res.code == 0) {
						res.data.map((item, index) => {
							item.checked = false
						})
						this.ppListAdios = res.data.slice(0, 4)
						if (this.ppListAdios.length > 0) {
							this.ppListAdios.map(item => {
								if (this.goodInfo.brandId == item.id) {
									console.log(this.goodInfo.brandId, "this.goodInfo.brandId")
									console.log(item.id, "item.id")
									item.checked = true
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
			// 查询商品的新旧程度
			goodNewOld() {
				let data = {
					typeId: this.goodInfo.typeId
				}
				this.$Request.getT('/app/goods/selectNewOld', data).then(res => {
					if (res.code == 0) {
						res.data.map((item, index) => {
							item.checked = false
						})
						this.csListAdios = res.data
						if (this.csListAdios.length > 0 && this.goodInfo) {
							this.csListAdios.map(item => {
								if (this.goodInfo.degreeId == item.id) {
									item.checked = true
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
			// 加载传承故事
			loadLegacyStory() {
				this.$Request.getT('/app/legacy/getCodeByGoodId?goodId=' + this.goodId).then(res => {
					if (res.code == 0 && res.data) {
						this.legacyStory = res.data.story || ''
						this.legacyMessage = res.data.message || ''
					}
				})
			},
			// 发布闲置
			saveRelease() {
				let skuList = [];
				this.allGglist.forEach(item => {
					if (item.selected.length > 0) {
						skuList.push({
							skuId: item.id,
							skuValue: item.selected.map(attr => attr.id).join(',')
						})
					}
					console.log(skuList, "skuListskuList")
				})
				if (!this.goodInfo.goodTitle) {
					uni.showToast({
						title: '描述一下宝贝的品牌型号、货品来源...',
						icon: 'none'
					})
					return
				}
				if ((this.goodInfo.videos == '' || this.goodInfo.videos == null) && (this.goodInfo.descImg == '' ||
						this.goodInfo.descImg == null)) {
					uni.showToast({
						title: '还需要图片/视频才能发布哦~',
						icon: 'none'
					})
					return
				}
				console.log(this.goodInfo.delivery, "this.goodInfo.delivery")
				if (this.goodInfo.delivery == null) {
					uni.showToast({
						title: '请选择发货方式',
						icon: 'none'
					})
					return
				}
				if (!this.goodInfo.brandId) {
					uni.showToast({
						title: '请选择商品品牌',
						icon: 'none'
					})
					return
				}
				if (Number(this.goodInfo.goodPrice) < 0) {
					uni.showToast({
						title: '请重新输入商品价格！',
						icon: 'none'
					})
					return
				}
				if (this.goodInfo.delivery == 0) {
					if (this.goodInfo.freeMoney && parseFloat(this.goodInfo.freeMoney) > 0) {
						console.log(this.goodInfo.freeMoney)
					} else {
						uni.showToast({
							title: '请重新输入邮费金额',
							icon: 'none'
						})
						return
					}
				}
				if (this.goodInfo.stock < 1) {
					uni.showToast({
						title: '发布商品至少添加一件库存',
						icon: 'none'
					})
					return
				}
				if (this.goodInfo.isStock == 1) {
					this.goodInfo.stock = 1
				}
				let data = {
					goodId: this.goodInfo.goodId,
					goodTitle: this.goodInfo.goodTitle, //描述，
					coverImg: this.goodInfo.descImg[0] || '',
					descImg: this.goodInfo.descImg ? this.goodInfo.descImg.toString() : '', //描述图
					city: this.goodInfo.city,
					district: this.goodInfo.district,
					province: this.goodInfo.province,
					address: this.goodInfo.address,
					goodPrice: this.goodInfo.goodPrice,
					delivery: this.goodInfo.delivery,
					degree: this.goodInfo.degree,
					brandName: this.goodInfo.brandName,
					brandId: this.goodInfo.brandId,
					typeId: this.goodInfo.typeId, //分类
					goodStatus: '0',
					degreeId: this.goodInfo.degreeId,
					freeMoney: this.goodInfo.freeMoney,
					videos: this.goodInfo.videos ? this.goodInfo.videos.toString() : '',
					stock: this.goodInfo.stock,
					isStock: this.goodInfo.isStock,
					recoveryId: this.goodInfo.recoveryId,
					skuList: skuList,
				}
				uni.showLoading({
					title: '修改中....'
				})
				this.timer = setTimeout(() => {
					uni.showLoading({
						title: 'AI正在审核中....'
					})
				}, 3000);
				this.$Request.postJson('/app/goods/saveGoods', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						uni.showToast({
							title: '修改成功',
							icon: 'none'
						})
						// 如果填写了故事或留言，更新传承码内容
						if ((this.legacyStory && this.legacyStory.trim()) || (this.legacyMessage && this.legacyMessage.trim())) {
							this.$Request.postT('/app/legacy/updateStory', {
								id: this.goodId,
								story: this.legacyStory || '',
								message: this.legacyMessage || ''
							}).then(legacyRes => {
								if (legacyRes.code == 0) {
									console.log('传承故事更新成功')
								}
							})
						}
						setTimeout(() => {
							uni.navigateBack()
						}, 500)
						clearTimeout(this.timer);
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 3000
						})
						clearTimeout(this.timer);
					}
				})
			},
			beforeDestroy() {
				// 组件销毁前清理定时器
				if (this.timer) {
					clearTimeout(this.timer);
				}
			}
		}
	}
</script>


<style lang="scss" scoped>
	.flAic {
		background-color: #efefef;
		width: 85%;
	}

	.tips {
		width: 100%;
		padding: 30rpx;
		font-size: 26rpx;
		color: #333333;
		position: fixed;
		top: 0rpx;
		left: 0;
		z-index: 99999 !important;
		background-color: #ffffff;
	}

	.flAicItem {
		// text-align: center;
		width: 85%;
	}

	::v-deep .u-radio__text {
		font-size: 28rpx !important;
	}

	::v-deep .u-checkbox-group {
		// padding-top: 12rpx;
		// justify-content: space-between;
		justify-content: flex-end;

		.u-checkbox {
			margin-bottom: 0 !important;
		}
	}

	/* #ifdef MP-WEIXIN */
	::v-deep .u-tag {
		flex-direction: row-reverse !important;
	}

	::v-deep .u-tag--warning--plain {
		flex-direction: row-reverse !important;
	}


	::v-deep .u-tag__icon {
		width: 15rpx !important;
		height: 20rpx !important;
		margin-left: 10rpx;
	}

	/* #endif */
	.tagMore {
		::v-deep .u-tag {
			flex-direction: row-reverse !important;
		}

		::v-deep .u-tag__icon {
			margin-left: 8rpx;
			margin-right: 0;
		}

		::v-deep uni-image {
			width: 15rpx !important;
			height: 20rpx !important;
		}
	}

	::v-deep .main-input {
		text-align: end !important;
		margin-right: -10rpx;
	}

	::v-deep .uni-video-cover-play-button {
		width: 40rpx;
		height: 40rpx;
	}

	.fabBtn_ {
		width: calc(100% - 60rpx);
		margin: auto;
		display: flex;
		justify-content: space-between;
		align-items: center;
	}

	.grid_item {
		display: flex;
		width: 100%;
		margin: 30rpx 0;

		image {
			width: calc((100%/3) - 20rpx);
			height: 220rpx;
			border-radius: 12rpx;
			margin-right: 10rpx;
		}

		video {
			width: calc((100%/3) - 20rpx);
			height: 220rpx;
			border-radius: 12rpx;
			margin-right: 10rpx;
		}
	}

	.fabBtn {
		background-color: #27AE60;
		color: #333333;
		margin: 30rpx auto;
		padding: 0 30rpx;
		text-align: center;
		border-radius: 12rpx;
		font-weight: 600;
		margin-left: 20rpx;
		line-height: 80rpx;
		height: 80rpx;
	}

	.input {
		width: calc(100% - 180rpx);
		margin: 50rpx auto;
	}

	.listfl {
		display: flex;
		// flex-wrap: wrap;
		align-items: center;
	}

	::v-deep .u-tag-wrapper {
		margin-bottom: 20rpx;
		margin-right: 10rpx;
	}

	::v-deep .u-transition {
		margin: 0 !important;
	}

	.taglist {
		display: flex;
		align-items: baseline;
	}

	::v-deep .oBorder {
		border-bottom: none;
	}

	::v-deep .cu-form-group {
		min-height: 80rpx;
		color: grey;

	}

	::v-deep .main-list {
		padding: 0;
		height: auto;
	}

	// ::v-deep .uni-input-wrapper {
	// 	text-align: end;
	// }

	.usermain-item {
		display: flex;
		align-items: center;
		// margin: 0 40rpx;
		padding: 10rpx 0;
		justify-content: space-between;
		border-bottom: 1rpx solid #e5e5e5;
		/* border-bottom: 2rpx solid #f2f2f2; */
	}

	.footer {
		position: fixed;
		bottom: 20rpx;
		left: 0;
		right: 0;
		z-index: 7;

		::v-deep .btn {
			margin: 0 auto;
		}
	}

	.publish {
		padding-top: 24rpx;

		.upload_style {
			width: 200rpx;
			height: 220rpx;
			border-radius: 12rpx;
			background: #f5f5f5;
			margin-bottom: 20rpx;
		}

		image {
			width: 26rpx;
			height: 26rpx;
		}

		::v-deep .btn {
			margin-top: 34rpx;
		}
	}

	::v-deep .u-cell-group {
		.u-cell {
			.u-cell__body {
				padding-left: 0 !important;
				padding-right: 0 !important;
			}

			&:first-child {
				.u-cell__body {
					padding-top: 0 !important;
				}
			}

			&:last-child {
				.u-cell__body {
					padding-bottom: 0 !important;
				}
			}
		}
	}
</style>